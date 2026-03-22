package com.furiosnerd.game

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.MotionEvent
import android.view.SurfaceHolder
import android.view.SurfaceView

class GameView(context: Context) : SurfaceView(context), SurfaceHolder.Callback, Runnable {
    private var thread: Thread? = null
    private var isRunning = false

    // Referencias globais do Jogo
    companion object {
        var donn: Donn? = null
        var lunn: Lunn? = null
        var spritesheet: Spritesheet? = null
        var map: Map? = null
        val enemies = java.util.concurrent.CopyOnWriteArrayList<Enemy>()
        val bulletShoots = java.util.concurrent.CopyOnWriteArrayList<BulletShoot>()
        val items = java.util.concurrent.CopyOnWriteArrayList<Entity>()
        
        var joiMov: Bitmap? = null
        var joiAct: Bitmap? = null
        var joiOk: Bitmap? = null
        var gameOverImg: Bitmap? = null
        
        var audioPlayer: AudioPlayer? = null
        
        var gameMenu = Menu()
        
        var gameState = "MENU"
        var CUR_LEVEL = 1
        var MAX_LEVEL = 2
    }

    init {
        holder.addCallback(this)
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        // Inicializar recursos (Sprites, Entidades)
        spritesheet = Spritesheet(context, "spritesheet.png")
        
        try {
            joiMov = BitmapFactory.decodeStream(context.assets.open("joi_mov.png"))
            joiAct = BitmapFactory.decodeStream(context.assets.open("joi_act.png"))
            joiOk = BitmapFactory.decodeStream(context.assets.open("joi_ok.png"))
            gameOverImg = BitmapFactory.decodeStream(context.assets.open("game over.png"))
        } catch (e: Exception) {
            e.printStackTrace()
        }
        
        Tile.TILE_FLOOR = spritesheet?.getSprite(16, 0, 16, 16)
        Tile.TILE_WALL = spritesheet?.getSprite(0, 0, 16, 16)
        
        donn = Donn(0, 0, 16, 16)
        lunn = Lunn(0, 0, 16, 16)
        
        Entity.LIFEPACK_EN = spritesheet?.getSprite(0, 16, 16, 16)
        Entity.WEAPON_EN = spritesheet?.getSprite(16, 16, 16, 16)
        Entity.BULLET_EN = spritesheet?.getSprite(96, 0, 16, 16)
        
        Entity.ENEMY_EN = spritesheet?.getSprite(112, 0, 16, 16)
        Entity.ENEMY_FEEDBACK = spritesheet?.getSprite(112, 16, 16, 16)
        Entity.GUN_RIGHT = spritesheet?.getSprite(32, 32, 16, 16)
        Entity.GUN_LEFT = spritesheet?.getSprite(48, 32, 16, 16)
        Entity.GUN_DAMAGE_RIGHT = spritesheet?.getSprite(128, 16, 16, 16)
        Entity.GUN_DAMAGE_LEFT = spritesheet?.getSprite(144, 16, 16, 16)
        
        audioPlayer = AudioPlayer(context)
        audioPlayer?.playMusic("songs/brahms-menu.wav")
        
        restartGame("phase1.png")

        // Start Game Loop
        isRunning = true
        thread = Thread(this)
        thread?.start()
    }

    fun restartGame(phase: String) {
        enemies.clear()
        bulletShoots.clear()
        items.clear()
        
        donn = Donn(0, 0, 16, 16)
        Donn.ammunition = 0
        lunn = Lunn(0, 0, 16, 16)
        
        try {
            map = Map(context, phase)
        } catch (e: Exception) {
            e.printStackTrace()
            CUR_LEVEL = 1
            map = Map(context, "phase1.png")
        }
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {}

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        audioPlayer?.stopMusic()
        var retry = true
        isRunning = false
        while (retry) {
            try {
                thread?.join()
                retry = false
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }
    }

    override fun run() {
        // Game Loop a ~60 FPS
        val targetTime = 1000 / 60
        while (isRunning) {
            val startTime = System.currentTimeMillis()

            spin()
            render()

            val timeMillis = System.currentTimeMillis() - startTime
            val waitTime = targetTime - timeMillis

            if (waitTime > 0) {
                try {
                    Thread.sleep(waitTime)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    private fun spin() {
        if (gameState == "NORMAL") {
            donn?.spin()
            lunn?.spin()
            enemies.forEach { it.spin() }
            bulletShoots.forEach { it.spin() }

            if (enemies.isEmpty()) {
                CUR_LEVEL++
                if (CUR_LEVEL > MAX_LEVEL) CUR_LEVEL = 1
                restartGame("phase$CUR_LEVEL.png")
            }

            if ((donn?.life ?: 0.0) <= 0.0) {
                gameState = "GAME_OVER"
                audioPlayer?.playMusic("songs/SadGameOver01.wav")
            }
        } else if (gameState == "MENU") {
            gameMenu.spin(context)
        }
    }

    private fun render() {
        if (!holder.surface.isValid) return
        val canvas: Canvas = holder.lockCanvas()

        // 1. Limpar Tela
        canvas.drawColor(Color.rgb(0, 255, 0)) // Fundo verde

        // 2. Desenhar Entidades (com scale da camera)
        // Calcula scale baseado na resolucao fixa do desktop (260x140)
        canvas.save()
        val scaleX = width.toFloat() / 260f
        val scaleY = height.toFloat() / 140f
        canvas.scale(scaleX, scaleY)
        
        val mapPaint = Paint()
        map?.render(canvas, mapPaint)
        
        items.forEach { it.render(canvas) }
        donn?.render(canvas)
        lunn?.render(canvas)
        enemies.forEach { it.render(canvas) }
        bulletShoots.forEach { it.render(canvas) }
        
        canvas.restore()

        if (gameState == "NORMAL") {
            // 3. UI - Joysticks Touch Reais
            joiMov?.let { canvas.drawBitmap(it, 150f, height - it.height - 40f, null) }
            joiAct?.let { canvas.drawBitmap(it, width - it.width - 150f, height - it.height - 40f, null) }

            // HUD
            val hudPaint = Paint().apply {
                color = Color.WHITE
                textSize = 40f
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }
            canvas.drawText("Munição: ${Donn.ammunition}", width - 350f, 70f, hudPaint)
            
            // Barra de Vida
            val lifeMax = 100.0
            val currentLife = donn?.life ?: 0.0
            val barWidth = 300f
            val barHeight = 40f
            val startX = 50f
            val startY = 40f
            
            // Background da barra
            val bgBarPaint = Paint().apply { color = Color.GRAY }
            canvas.drawRect(startX, startY, startX + barWidth, startY + barHeight, bgBarPaint)
            
            // Vida Atual
            val lifeRatio = Math.max(0.0, currentLife / lifeMax).toFloat()
            val lifeBarPaint = Paint().apply { color = Color.GREEN }
            canvas.drawRect(startX, startY, startX + (barWidth * lifeRatio), startY + barHeight, lifeBarPaint)
            
            // Borda da barra
            val borderPaint = Paint().apply { 
                color = Color.WHITE
                style = Paint.Style.STROKE
                strokeWidth = 3f 
            }
            canvas.drawRect(startX, startY, startX + barWidth, startY + barHeight, borderPaint)
            
            // Texto da barra
            val textLifePaint = Paint().apply {
                color = Color.WHITE
                textSize = 28f
                textAlign = Paint.Align.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }
            canvas.drawText("HP: ${currentLife.toInt()}/100", startX + barWidth / 2f, startY + 30f, textLifePaint)
            
        } else if (gameState == "MENU") {
            gameMenu.render(canvas)
            // Joysticks
            joiMov?.let { canvas.drawBitmap(it, 150f, height - it.height - 40f, null) }
            joiOk?.let { canvas.drawBitmap(it, width - it.width - 150f, height - it.height - 40f, null) }
            
        } else if (gameState == "GAME_OVER") {
            gameOverImg?.let {
                val src = android.graphics.Rect(0, 0, it.width, it.height)
                val dst = android.graphics.Rect(0, 0, width, height)
                canvas.drawBitmap(it, src, dst, null)
            } ?: run {
                val bgPaint = Paint().apply { color = Color.argb(200, 0, 0, 0) }
                canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)
            }
            
            val textPaint = Paint().apply {
                color = Color.RED
                textSize = 100f
                textAlign = Paint.Align.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
                setShadowLayer(5f, 2f, 2f, Color.BLACK)
            }
            canvas.drawText("GAME OVER!", width / 2f, height / 2f - 40f, textPaint)
            textPaint.color = Color.WHITE
            textPaint.textSize = 50f
            canvas.drawText("> Toque para Reiniciar <", width / 2f, height / 2f + 80f, textPaint)
        }

        holder.unlockCanvasAndPost(canvas)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN, MotionEvent.ACTION_MOVE, MotionEvent.ACTION_POINTER_DOWN -> {
                if (gameState == "GAME_OVER") {
                    if (event.actionMasked == MotionEvent.ACTION_DOWN) {
                        CUR_LEVEL = 1
                        restartGame("phase1.png")
                        gameState = "NORMAL"
                        audioPlayer?.playMusic("songs/brahms-game01.wav")
                    }
                    return true
                }

                var isShooting = false
                var isMoving = false
                var menuClick = false
                
                val joiMovW = joiMov?.width ?: 150
                val joiMovH = joiMov?.height ?: 150
                val joiMovX = 150f
                val joiMovY = height - joiMovH - 40f
                val movCenterX = joiMovX + joiMovW / 2
                val movCenterY = joiMovY + joiMovH / 2

                // For Normal mode shooting
                val joiActW = joiAct?.width ?: 150
                val joiActH = joiAct?.height ?: 150
                val joiActX = width - joiActW - 150f
                val joiActY = height - joiActH - 40f

                // For Menu mode Ok
                val joiOkW = joiOk?.width ?: 150
                val joiOkH = joiOk?.height ?: 150
                val joiOkX = width - joiOkW - 150f
                val joiOkY = height - joiOkH - 40f

                for (i in 0 until event.pointerCount) {
                    val px = event.getX(i)
                    val py = event.getY(i)
                    
                    if (gameState == "NORMAL") {
                        if (px >= joiActX - 40 && px <= joiActX + joiActW + 40 && py >= joiActY - 40 && py <= joiActY + joiActH + 40) {
                            isShooting = true
                        }
                    } else if (gameState == "MENU") {
                        if (px >= joiOkX - 40 && px <= joiOkX + joiOkW + 40 && py >= joiOkY - 40 && py <= joiOkY + joiOkH + 40) {
                            menuClick = true
                        }
                    }
                    
                    // Checa toque no joi_mov (Área esquerda)
                    if (px >= joiMovX - 40 && px <= joiMovX + joiMovW + 40 && py >= joiMovY - 40 && py <= joiMovY + joiMovH + 40) {
                        isMoving = true
                        val dx = px - movCenterX
                        val dy = py - movCenterY
                        val threshold = joiMovW / 6f
                        
                        if (gameState == "NORMAL") {
                            donn?.left = dx < -threshold
                            donn?.right = dx > threshold
                            donn?.up = dy < -threshold
                            donn?.down = dy > threshold
                        } else if (gameState == "MENU") {
                            gameMenu.up = dy < -threshold
                            gameMenu.down = dy > threshold
                        }
                    }
                }
                
                if (gameState == "NORMAL") {
                    donn?.shoot = isShooting
                    if (!isMoving) {
                        donn?.up = false; donn?.down = false; donn?.left = false; donn?.right = false
                    }
                } else if (gameState == "MENU") {
                    gameMenu.clickEnter = menuClick
                    if (!isMoving) {
                        gameMenu.up = false; gameMenu.down = false
                    }
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP -> {
                if (event.pointerCount <= 1) {
                    donn?.right = false
                    donn?.left = false
                    donn?.up = false
                    donn?.down = false
                    donn?.shoot = false
                    
                    gameMenu.up = false
                    gameMenu.down = false
                    gameMenu.clickEnter = false
                }
            }
        }
        return true
    }
}
