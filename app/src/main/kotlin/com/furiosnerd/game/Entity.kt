package com.furiosnerd.game

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Rect

open class Entity(
    var x: Double,
    var y: Double,
    var width: Int,
    var height: Int,
    var sprite: Bitmap?
) {
    var maskX: Int = 0
    var maskY: Int = 0
    var maskW: Int = width
    var maskH: Int = height

    fun setMask(maskX: Int, maskY: Int, maskW: Int, maskH: Int) {
        this.maskX = maskX
        this.maskY = maskY
        this.maskW = maskW
        this.maskH = maskH
    }

    open fun spin() {}

    open fun render(canvas: Canvas) {
        sprite?.let {
            canvas.drawBitmap(it, (x.toInt() - Camera.x).toFloat(), (y.toInt() - Camera.y).toFloat(), null)
        }
    }

    companion object {
        var LIFEPACK_EN: Bitmap? = null
        var WEAPON_EN: Bitmap? = null
        var BULLET_EN: Bitmap? = null
        var ENEMY_EN: Bitmap? = null
        var ENEMY_FEEDBACK: Bitmap? = null
        var GUN_RIGHT: Bitmap? = null
        var GUN_LEFT: Bitmap? = null
        var GUN_DAMAGE_RIGHT: Bitmap? = null
        var GUN_DAMAGE_LEFT: Bitmap? = null

        fun isColidding(e1: Entity, e2: Entity): Boolean {
            val e1Mask = Rect(e1.x.toInt() + e1.maskX, e1.y.toInt() + e1.maskY, e1.x.toInt() + e1.maskX + e1.maskW, e1.y.toInt() + e1.maskY + e1.maskH)
            val e2Mask = Rect(e2.x.toInt() + e2.maskX, e2.y.toInt() + e2.maskY, e2.x.toInt() + e2.maskX + e2.maskW, e2.y.toInt() + e2.maskY + e2.maskH)
            return Rect.intersects(e1Mask, e2Mask)
        }
    }
}
