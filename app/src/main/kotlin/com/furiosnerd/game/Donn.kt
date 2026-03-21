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
        // Movimento com colisão
        if (right && Map.isFree(x + speed, y)) x += speed
        if (left && Map.isFree(x - speed, y)) x -= speed
        if (up && Map.isFree(x, y - speed)) y -= speed
        if (down && Map.isFree(x, y + speed)) y += speed

        // Fazer a camera seguir o Donn respeitando o limite do mapa
        val maxCamX = Math.max(0, Map.mapWidthGlobal * 16 - 260)
        val maxCamY = Math.max(0, Map.mapHeightGlobal * 16 - 140)
        Camera.x = Camera.clamp(x.toInt() - (260 / 2), 0, maxCamX)
        Camera.y = Camera.clamp(y.toInt() - (140 / 2), 0, maxCamY)
    }

    override fun render(canvas: Canvas) {
        super.render(canvas)
    }
}
