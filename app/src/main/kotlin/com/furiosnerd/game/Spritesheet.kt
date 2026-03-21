package com.furiosnerd.game

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory

class Spritesheet(context: Context, path: String) {
    var spritesheet: Bitmap

    init {
        val inputStream = context.assets.open(path)
        spritesheet = BitmapFactory.decodeStream(inputStream)
        inputStream.close()
    }

    fun getSprite(x: Int, y: Int, width: Int, height: Int): Bitmap {
        return Bitmap.createBitmap(spritesheet, x, y, width, height)
    }
}
