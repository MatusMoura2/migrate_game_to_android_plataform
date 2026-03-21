package com.furiosnerd.game

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint

class BulletShoot(x: Int, y: Int, width: Int, height: Int, val directionX: Int, val directionY: Int) 
    : Entity(x.toDouble(), y.toDouble(), width, height, null) {
    
    private val speed = 4.0
    private val maxLife = 40
    private var currentLife = 0

    override fun spin() {
        x += directionX * speed
        y += directionY * speed
        currentLife++
        if (currentLife >= maxLife) {
            GameView.bulletShoots.remove(this)
        }
    }

    override fun render(canvas: Canvas) {
        val paint = Paint()
        paint.color = Color.rgb(255, 165, 0) // ORANGE
        canvas.drawOval(
            (x - Camera.x).toFloat(), 
            (y - Camera.y).toFloat(), 
            (x - Camera.x + width).toFloat(), 
            (y - Camera.y + height).toFloat(), 
            paint
        )
    }
}
