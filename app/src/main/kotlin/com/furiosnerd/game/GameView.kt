package com.furiosnerd.game

import android.content.Context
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
    }

    init {
        holder.addCallback(this)
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        // Inicializar recursos (Sprites, Entidades)
        spritesheet = Spritesheet(context, "spritesheet.png")
        
        Tile.TILE_FLOOR = spritesheet?.getSprite(16, 0, 16, 16)
        Tile.TILE_WALL = spritesheet?.getSprite(0, 0, 16, 16)
        
        val donnSprite = spritesheet?.getSprite(32, 0, 16, 16)
        donn = Donn(0, 0, 16, 16, donnSprite)
        
        val lunnSprite = spritesheet?.getSprite(0, 48, 16, 16)
        lunn = Lunn(0, 0, 16, 16, lunnSprite)
        
        enemies.clear()
        
        // Mapa carrega as posicoes iniciais de Donn e Lunn baseando nas cores
        map = Map(context, "phase1.png")

        // Start Game Loop
        isRunning = true
        thread = Thread(this)
        thread?.start()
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
        donn?.spin()
        lunn?.spin()
        enemies.forEach { it.spin() }
    }

    private fun render() {
        if (!holder.surface.isValid) return
        val canvas: Canvas = holder.lockCanvas()

        // 1. Limpar Tela
        canvas.drawColor(Color.rgb(0, 255, 0)) // Fundo verde

        // 2. Desenhar Entidades (com scale da camera)
        // Calcula scale baseado na resolucao fixa do desktop (260x140)
        val scaleX = width.toFloat() / 260f
        val scaleY = height.toFloat() / 140f
        canvas.scale(scaleX, scaleY)
        
        val mapPaint = Paint()
        map?.render(canvas, mapPaint)
        
        donn?.render(canvas)
        lunn?.render(canvas)
        enemies.forEach { it.render(canvas) }

        // 3. UI - Botões Touch (Placeholder)
        val paint = Paint().apply { color = Color.argb(100, 255, 255, 255) }
        canvas.drawCircle(30f, 100f, 20f, paint) // Direcional Touch Simulado

        holder.unlockCanvasAndPost(canvas)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        // Lógica de Controles de Toque (Substitui o KeyListener do Java)
        val x = event.x
        val y = event.y

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                // Se tocou no lado direito da tela, anda pra direita (Exemplo)
                if (x > width / 2) donn?.right = true
                else donn?.left = true
            }
            MotionEvent.ACTION_UP -> {
                donn?.right = false
                donn?.left = false
            }
        }
        return true
    }
}
