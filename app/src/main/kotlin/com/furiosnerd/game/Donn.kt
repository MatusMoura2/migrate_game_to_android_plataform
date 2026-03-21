package com.furiosnerd.game

import android.graphics.Bitmap
import android.graphics.Canvas

class Donn(x: Int, y: Int, width: Int, height: Int, sprite: Bitmap?) : Entity(x.toDouble(), y.toDouble(), width, height, sprite) {
    var right = false
    var up = false
    var left = false
    var down = false
    var shoot = false

    var speed = 1.2
    var life = 100.0
    var isDamaged = false
    
    companion object {
        var ammunition = 0
    }

    override fun spin() {
        // Movimento (placeholder adaptado do original)
        if (right) x += speed
        if (left) x -= speed
        if (up) y -= speed
        if (down) y += speed

        // Fazer a camera seguir o Donn
        Camera.x = Camera.clamp(x.toInt() - (260 / 2), 0, 1000)
        Camera.y = Camera.clamp(y.toInt() - (140 / 2), 0, 1000)
    }

    override fun render(canvas: Canvas) {
        super.render(canvas)
    }
}
