package com.furiosnerd.game

import android.graphics.Bitmap
import android.graphics.Canvas

class Donn(x: Int, y: Int, width: Int, height: Int) : Entity(x.toDouble(), y.toDouble(), width, height, null) {
    var right = false
    var up = false
    var left = false
    var down = false
    var shoot = false
    var hasGun = false
    
    var dir = 0
    val rightDir = 0
    val leftDir = 1

    var speed = 2.4
    var life = 100.0
    var isDamaged = false
    
    // Animação
    private var frames = 0
    private val maxFrames = 5
    private var index = 0
    private val maxIndex = 3
    private var moved = false

    private val rightDonn = arrayOfNulls<Bitmap>(4)
    private val leftDonn = arrayOfNulls<Bitmap>(4)
    private val sufferingPlayerRight = GameView.spritesheet?.getSprite(16, 32, 16, 16)
    private var sufferingPlayerLeft: Bitmap? = null
    private var damageFrames = 0
    
    companion object {
        var ammunition = 0
    }

    init {
        for (i in 0..3) {
            rightDonn[i] = GameView.spritesheet?.getSprite(32 + (i * 16), 0, 16, 16)
            leftDonn[i] = GameView.spritesheet?.getSprite(32 + (i * 16), 16, 16, 16)
        }
        sufferingPlayerRight?.let {
            val matrix = android.graphics.Matrix()
            matrix.preScale(-1f, 1f)
            sufferingPlayerLeft = Bitmap.createBitmap(it, 0, 0, it.width, it.height, matrix, false)
        }
    }

    override fun spin() {
        moved = false
        // Movimento com colisão
        if (right && Map.isFree(x + speed, y)) {
            x += speed
            dir = rightDir
            moved = true
        }
        if (left && Map.isFree(x - speed, y)) {
            x -= speed
            dir = leftDir
            moved = true
        }
        if (up && Map.isFree(x, y - speed)) { y -= speed; moved = true }
        if (down && Map.isFree(x, y + speed)) { y += speed; moved = true }

        // Fazer a camera seguir o Donn respeitando o limite do mapa
        val maxCamX = Math.max(0, Map.mapWidthGlobal * 16 - 260)
        val maxCamY = Math.max(0, Map.mapHeightGlobal * 16 - 140)
        Camera.x = Camera.clamp(x.toInt() - (260 / 2), 0, maxCamX)
        Camera.y = Camera.clamp(y.toInt() - (140 / 2), 0, maxCamY)
        
        // Coleta de itens
        val iterator = GameView.items.iterator()
        while (iterator.hasNext()) {
            val item = iterator.next()
            if (Entity.isColidding(this, item)) {
                when (item) {
                    is Weapon -> hasGun = true
                    is Bullet -> ammunition += 100
                    is LifePack -> life = Math.min(100.0, life + 15.0)
                }
                GameView.items.remove(item)
            }
        }
        
        // Atirar
        if (shoot) {
            shoot = false
            if (hasGun && ammunition > 0) {
                ammunition--
                GameView.audioPlayer?.playSound("shot")
                val px = if (dir == rightDir) 21 else -8
                val dx = if (dir == rightDir) 1 else -1
                GameView.bulletShoots.add(BulletShoot(x.toInt() + px, y.toInt() + 4, 2, 2, dx, 0))
            }
        }
        
        // Loop de Animação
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
        
        if (isDamaged) {
            damageFrames++
            if (damageFrames >= 15) {
                damageFrames = 0
                isDamaged = false
            }
        }
    }

    override fun render(canvas: Canvas) {
        if (!isDamaged) {
            val spriteArray = if (dir == rightDir) rightDonn else leftDonn
            spriteArray[index]?.let {
                canvas.drawBitmap(it, (x.toInt() - Camera.x).toFloat(), (y.toInt() - Camera.y).toFloat(), null)
            }
            if (hasGun) {
                val gunSprite = if (dir == rightDir) Entity.GUN_RIGHT else Entity.GUN_LEFT
                val px = if (dir == rightDir) 10 else -10
                gunSprite?.let {
                    canvas.drawBitmap(it, (x.toInt() + px - Camera.x).toFloat(), (y.toInt() - Camera.y).toFloat(), null)
                }
            }
        } else {
            val sufferingImg = if (dir == rightDir) sufferingPlayerRight else sufferingPlayerLeft
            sufferingImg?.let {
                canvas.drawBitmap(it, (x.toInt() - Camera.x).toFloat(), (y.toInt() - Camera.y).toFloat(), null)
            }
            if (hasGun) {
                if (dir == leftDir) {
                    Entity.GUN_DAMAGE_LEFT?.let {
                        canvas.drawBitmap(it, (x.toInt() - 8 - Camera.x).toFloat(), (y.toInt() - Camera.y).toFloat(), null)
                    }
                } else {
                    Entity.GUN_DAMAGE_RIGHT?.let {
                        canvas.drawBitmap(it, (x.toInt() + 8 - Camera.x).toFloat(), (y.toInt() - Camera.y).toFloat(), null)
                    }
                }
            }
        }
    }
}
