package com.furiosnerd.game

import android.graphics.Bitmap

open class Collectible(x: Int, y: Int, width: Int, height: Int, sprite: Bitmap?) : Entity(x.toDouble(), y.toDouble(), width, height, sprite)

class Weapon(x: Int, y: Int, width: Int, height: Int, sprite: Bitmap?) : Collectible(x, y, width, height, sprite)

class Bullet(x: Int, y: Int, width: Int, height: Int, sprite: Bitmap?) : Collectible(x, y, width, height, sprite)

class LifePack(x: Int, y: Int, width: Int, height: Int, sprite: Bitmap?) : Collectible(x, y, width, height, sprite)
