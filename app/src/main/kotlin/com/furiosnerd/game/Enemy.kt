package com.furiosnerd.game

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Rect

open class Enemy(
    x: Int, 
    y: Int, 
    width: Int, 
    height: Int, 
    var sprites: Array<Bitmap?>
) : Entity(x.toDouble(), y.toDouble(), width, height, sprites.firstOrNull()) {
    
    var speed = 1.0
    var life = 3
    var isDamaged = false
    
    private var frames = 0
    private val maxFrames = 20
    private var index = 0
    private val maxIndex = 2
    
    open fun updateAI() {
        val target = GameView.donn ?: return
        
        val nextXRight = x + speed
        val nextXLeft = x - speed
        val nextYDown = y + speed
        val nextYUp = y - speed
        
        var movedX = false
        var movedY = false

        // Movimento principal
        if (x < target.x && Map.isFree(nextXRight, y) && !isCollidingWithOtherEnemies(nextXRight, y)) {
            x = nextXRight
            movedX = true
        } else if (x > target.x && Map.isFree(nextXLeft, y) && !isCollidingWithOtherEnemies(nextXLeft, y)) {
            x = nextXLeft
            movedX = true
        }
        
        if (y < target.y && Map.isFree(x, nextYDown) && !isCollidingWithOtherEnemies(x, nextYDown)) {
            y = nextYDown
            movedY = true
        } else if (y > target.y && Map.isFree(x, nextYUp) && !isCollidingWithOtherEnemies(x, nextYUp)) {
            y = nextYUp
            movedY = true
        }

        // Sistema de "Sliding": Se o inimigo não conseguir ir na direção X, ele tenta o eixo Y para contornar
        val distX = Math.abs(x - target.x)
        val distY = Math.abs(y - target.y)

        if (!movedX && distX > speed) {
            if (Map.isFree(x, nextYDown) && !isCollidingWithOtherEnemies(x, nextYDown)) {
                y = nextYDown
            } else if (Map.isFree(x, nextYUp) && !isCollidingWithOtherEnemies(x, nextYUp)) {
                y = nextYUp
            }
        }
        
        if (!movedY && distY > speed) {
            if (Map.isFree(nextXRight, y) && !isCollidingWithOtherEnemies(nextXRight, y)) {
                x = nextXRight
            } else if (Map.isFree(nextXLeft, y) && !isCollidingWithOtherEnemies(nextXLeft, y)) {
                x = nextXLeft
            }
        }
    }

    override fun spin() {
        updateAI()
        
        // Animação
        frames++
        if (frames >= maxFrames) {
            frames = 0
            index++
            if (index > maxIndex) index = 0
        }
        
        // Colisão com o jogador
        if (isCollidingWithPlayer()) {
            if (Math.random() * 100 < 10) {
                GameView.donn?.let {
                    it.life -= 1.0
                    it.isDamaged = true
                }
            }
        }
        
        // Colisão com tiros
        val it = GameView.bulletShoots.iterator()
        while (it.hasNext()) {
            val b = it.next()
            if (Entity.isColidding(this, b)) {
                life--
                isDamaged = true
                GameView.bulletShoots.remove(b)
            }
        }
        
        if (life <= 0) {
            GameView.enemies.remove(this)
            return
        }
    }
    
    fun isCollidingWithPlayer(): Boolean {
        val target = GameView.donn ?: return false
        val enemyRect = Rect(x.toInt() + maskX, y.toInt() + maskY, x.toInt() + maskX + maskW, y.toInt() + maskY + maskH)
        val playerRect = Rect(target.x.toInt() + target.maskX, target.y.toInt() + target.maskY, target.x.toInt() + target.maskX + target.maskW, target.y.toInt() + target.maskY + target.maskH)
        return Rect.intersects(enemyRect, playerRect)
    }

    fun isCollidingWithOtherEnemies(nextX: Double, nextY: Double): Boolean {
        val enemyRect = Rect(nextX.toInt() + maskX, nextY.toInt() + maskY, nextX.toInt() + maskX + maskW, nextY.toInt() + maskY + maskH)
        for (e in GameView.enemies) {
            if (e === this) continue
            val targetRect = Rect(e.x.toInt() + e.maskX, e.y.toInt() + e.maskY, e.x.toInt() + e.maskX + e.maskW, e.y.toInt() + e.maskY + e.maskH)
            if (Rect.intersects(enemyRect, targetRect)) return true
        }
        return false
    }

    override fun render(canvas: Canvas) {
        sprites.getOrNull(index)?.let {
            canvas.drawBitmap(it, (x.toInt() - Camera.x).toFloat(), (y.toInt() - Camera.y).toFloat(), null)
            // Futuro: feedback de dano
        }
    }
}
