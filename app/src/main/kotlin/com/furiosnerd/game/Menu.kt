package com.furiosnerd.game

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.net.Uri

class Menu {
    val options = arrayOf("NOVO GAME", "CARREGAR", "SOBRE NÓS", "SAIR")
    var currentOptions = 0
    val maxOptions = options.size - 1
    
    var up = false
    var down = false
    var clickEnter = false
    var pause = false
    var canMove = true

    fun spin(context: Context) {
        if (up) {
            if (canMove) {
                currentOptions--
                if (currentOptions < 0) currentOptions = maxOptions
                canMove = false
            }
        } else if (down) {
            if (canMove) {
                currentOptions++
                if (currentOptions > maxOptions) currentOptions = 0
                canMove = false
            }
        } else {
            canMove = true // debounce
        }

        if (clickEnter) {
            clickEnter = false
            when (options[currentOptions]) {
                "NOVO GAME", "VOLTAR AO GAME" -> {
                    GameView.gameState = "NORMAL"
                    pause = false
                    GameView.audioPlayer?.playMusic("songs/brahms-game01.wav")
                    // O proprio surfaceCreated ja da um restartGame(phase1.png) ao iniciar. 
                    // Entao retomar o jogo para NORMAL ja inicia ou despausa a partida.
                }
                "SOBRE NÓS" -> {
                    try {
                        val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/moura_forte_tecnologia"))
                        browserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        context.startActivity(browserIntent)
                    } catch (e: Exception) { e.printStackTrace() }
                }
                "SAIR" -> {
                    System.exit(0)
                }
            }
        }
    }

    fun render(canvas: Canvas) {
        val width = canvas.width
        val height = canvas.height

        val bgPaint = Paint().apply { color = Color.BLACK }
        canvas.drawRect(0f, 0f, width.toFloat(), height.toFloat(), bgPaint)

        val titlePaint = Paint().apply {
            color = Color.WHITE
            textSize = 80f
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("## Brothers ##", width / 2f, height / 2f - 150f, titlePaint)

        val optionPaint = Paint().apply {
            color = Color.WHITE
            textSize = 50f
            typeface = Typeface.DEFAULT_BOLD
            textAlign = Paint.Align.LEFT
        }
        
        val startY = height / 2f - 40f
        val startX = width / 2f - 200f
        val spacing = 80f
        
        options[0] = if (!pause) "NOVO GAME" else "VOLTAR AO GAME"

        for (i in options.indices) {
            if (currentOptions == i) {
                optionPaint.color = Color.RED
                canvas.drawText("#", startX, startY + (i * spacing), optionPaint)
                optionPaint.color = Color.WHITE
            } else {
                canvas.drawText("#", startX, startY + (i * spacing), optionPaint)
            }
            canvas.drawText(options[i], startX + 60f, startY + (i * spacing), optionPaint)
        }
    }
}
