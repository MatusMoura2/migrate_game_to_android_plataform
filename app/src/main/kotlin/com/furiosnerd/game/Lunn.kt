package com.furiosnerd.game

import android.graphics.Bitmap
import android.graphics.Canvas

class Lunn(x: Int, y: Int, width: Int, height: Int, sprite: Bitmap?) : Entity(x.toDouble(), y.toDouble(), width, height, sprite) {
    var speed = 1.2
    var life = 100.0

    override fun spin() {
        // IA da Lunn que segue o Donn:
        GameView.donn?.let { target ->
            val distance = Math.sqrt(Math.pow(this.x - target.x, 2.0) + Math.pow(this.y - target.y, 2.0))
            if (distance > 15) {
                if (this.x < target.x && Map.isFree(x + speed, y)) x += speed
                else if (this.x > target.x && Map.isFree(x - speed, y)) x -= speed

                if (this.y < target.y && Map.isFree(x, y + speed)) y += speed
                else if (this.y > target.y && Map.isFree(x, y - speed)) y -= speed
            }
        }
    }

    override fun render(canvas: Canvas) {
        super.render(canvas)
    }
}
