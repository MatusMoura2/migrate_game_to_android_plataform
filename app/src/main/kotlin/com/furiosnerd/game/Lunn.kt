package com.furiosnerd.game

import android.graphics.Bitmap
import android.graphics.Canvas

class Lunn(x: Int, y: Int, width: Int, height: Int) : Entity(x.toDouble(), y.toDouble(), width, height, null) {
    var speed = 2.4
    var life = 100.0
    
    var dir = 0
    val rightDir = 0
    val leftDir = 1
    
    private var frames = 0
    private val maxFrames = 10
    private var index = 0
    private val maxIndex = 3
    private var moved = false

    private val rightLunn = arrayOfNulls<Bitmap>(4)
    private val leftLunn = arrayOfNulls<Bitmap>(4)
    
    init {
        for (i in 0..3) {
            rightLunn[i] = GameView.spritesheet?.getSprite(0 + (i * 16), 48, 16, 16)
            leftLunn[i] = GameView.spritesheet?.getSprite(0 + (i * 16), 64, 16, 16)
        }
    }

    override fun spin() {
        moved = false
        // IA da Lunn que segue o Donn:
        GameView.donn?.let { target ->
            val distance = Math.sqrt(Math.pow(this.x - target.x, 2.0) + Math.pow(this.y - target.y, 2.0))
            if (distance > 15) {
                // Só move no eixo X se a distância for maior que a própria velocidade (evita trepidação/overshoot)
                if (Math.abs(this.x - target.x) > speed) {
                    if (this.x < target.x && Map.isFree(x + speed, y)) { x += speed; dir = rightDir; moved = true }
                    else if (this.x > target.x && Map.isFree(x - speed, y)) { x -= speed; dir = leftDir; moved = true }
                }

                // Só move no eixo Y se a distância for maior que a velocidade
                if (Math.abs(this.y - target.y) > speed) {
                    if (this.y < target.y && Map.isFree(x, y + speed)) { y += speed; moved = true }
                    else if (this.y > target.y && Map.isFree(x, y - speed)) { y -= speed; moved = true }
                }
            }
        }
        
        if (moved) {
            frames++
            if (frames >= maxFrames) {
                frames = 0
                index++
                if (index > maxIndex) index = 0
            }
        } else {
            index = 0
        }
    }

    override fun render(canvas: Canvas) {
        val spriteArray = if (dir == rightDir) rightLunn else leftLunn
        spriteArray[index]?.let {
            canvas.drawBitmap(it, (x.toInt() - Camera.x).toFloat(), (y.toInt() - Camera.y).toFloat(), null)
        }
    }
}
