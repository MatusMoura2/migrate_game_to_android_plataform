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
            }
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
            joiMov?.let { canvas.drawBitmap(it, 40f, height - it.height - 40f, null) }
            joiAct?.let { canvas.drawBitmap(it, width - it.width - 40f, height - it.height - 40f, null) }

            // HUD
            val hudPaint = Paint().apply {
                color = Color.WHITE
                textSize = 40f
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }
            canvas.drawText("Munição: ${Donn.ammunition}", width - 350f, 70f, hudPaint)
            
        } else if (gameState == "MENU") {
            val bgPaint = Paint().apply { color = Color.argb(200, 0, 0, 0) }
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)
            
            val textPaint = Paint().apply {
                color = Color.WHITE
                textSize = 100f
                textAlign = Paint.Align.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
            }
            canvas.drawText("BROTHERS ANDROID", width / 2f, height / 2f - 40f, textPaint)
            textPaint.textSize = 50f
            canvas.drawText("> Toque para Iniciar <", width / 2f, height / 2f + 80f, textPaint)
            
        } else if (gameState == "GAME_OVER") {
            val bgPaint = Paint().apply { color = Color.argb(200, 0, 0, 0) }
            canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)
            
            val textPaint = Paint().apply {
                color = Color.RED
                textSize = 100f
                textAlign = Paint.Align.CENTER
                typeface = android.graphics.Typeface.DEFAULT_BOLD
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
                if (gameState == "MENU") {
                    if (event.actionMasked == MotionEvent.ACTION_DOWN) {
                        restartGame("phase1.png")
                        gameState = "NORMAL"
                    }
                    return true
                } else if (gameState == "GAME_OVER") {
                    if (event.actionMasked == MotionEvent.ACTION_DOWN) {
                        CUR_LEVEL = 1
                        restartGame("phase1.png")
                        gameState = "NORMAL"
                    }
                    return true
                }

                var isShooting = false
                var isMoving = false
                
                val joiMovW = joiMov?.width ?: 150
                val joiMovH = joiMov?.height ?: 150
                val joiMovX = 40f
                val joiMovY = height - joiMovH - 40f
                val movCenterX = joiMovX + joiMovW / 2
                val movCenterY = joiMovY + joiMovH / 2

                val joiActW = joiAct?.width ?: 150
                val joiActH = joiAct?.height ?: 150
                val joiActX = width - joiActW - 40f
                val joiActY = height - joiActH - 40f

                for (i in 0 until event.pointerCount) {
                    val px = event.getX(i)
                    val py = event.getY(i)
                    
                    // Checa toque no joi_act (Área direita)
                    if (px >= joiActX - 40 && px <= joiActX + joiActW + 40 && py >= joiActY - 40 && py <= joiActY + joiActH + 40) {
                        isShooting = true
                    }
                    
                    // Checa toque no joi_mov (Área esquerda)
                    if (px >= joiMovX - 40 && px <= joiMovX + joiMovW + 40 && py >= joiMovY - 40 && py <= joiMovY + joiMovH + 40) {
                        isMoving = true
                        val dx = px - movCenterX
                        val dy = py - movCenterY
                        val threshold = joiMovW / 6f
                        
                        donn?.left = dx < -threshold
                        donn?.right = dx > threshold
                        donn?.up = dy < -threshold
                        donn?.down = dy > threshold
                    }
                }
                donn?.shoot = isShooting
                if (!isMoving) {
                    donn?.up = false; donn?.down = false; donn?.left = false; donn?.right = false
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_POINTER_UP -> {
                if (event.pointerCount <= 1) {
                    donn?.right = false
                    donn?.left = false
                    donn?.up = false
                    donn?.down = false
                    donn?.shoot = false
                }
            }
        }
        return true
    }
}
