package com.furiosnerd.game

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint

open class Tile(var x: Int, var y: Int, var sprite: Bitmap?) {
    companion object {
        var TILE_FLOOR: Bitmap? = null
        var TILE_WALL: Bitmap? = null
    }

    open fun render(canvas: Canvas, paint: Paint) {
        sprite?.let {
            canvas.drawBitmap(it, (x - Camera.x).toFloat(), (y - Camera.y).toFloat(), paint)
        }
    }
}

class FloorTile(x: Int, y: Int, sprite: Bitmap?) : Tile(x, y, sprite)
class WallTile(x: Int, y: Int, sprite: Bitmap?) : Tile(x, y, sprite)
