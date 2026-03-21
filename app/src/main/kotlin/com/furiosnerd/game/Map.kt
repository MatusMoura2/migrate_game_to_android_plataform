package com.furiosnerd.game

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Paint
import java.io.InputStream

class Map(context: Context, path: String) {
    var tiles: Array<Tile?>
    var mapWidth: Int = 0
    var mapHeight: Int = 0
    val TILE_SIZE = 16
    
    companion object {
        var mapWidthGlobal = 0
        var mapHeightGlobal = 0
        var tilesGlobal: Array<Tile?> = emptyArray()

        fun isFree(xNext: Double, yNext: Double): Boolean {
            val TILE_SIZE = 16
            val x1 = (xNext / TILE_SIZE).toInt()
            val y1 = (yNext / TILE_SIZE).toInt()
            val x2 = ((xNext + TILE_SIZE - 1) / TILE_SIZE).toInt()
            val y2 = (yNext / TILE_SIZE).toInt()
            val x3 = (xNext / TILE_SIZE).toInt()
            val y3 = ((yNext + TILE_SIZE - 1) / TILE_SIZE).toInt()
            val x4 = ((xNext + TILE_SIZE - 1) / TILE_SIZE).toInt()
            val y4 = ((yNext + TILE_SIZE - 1) / TILE_SIZE).toInt()

            if (x1 < 0 || y1 < 0 || x4 >= mapWidthGlobal || y4 >= mapHeightGlobal) return false

            val tile1 = tilesGlobal[x1 + y1 * mapWidthGlobal]
            val tile2 = tilesGlobal[x2 + y2 * mapWidthGlobal]
            val tile3 = tilesGlobal[x3 + y3 * mapWidthGlobal]
            val tile4 = tilesGlobal[x4 + y4 * mapWidthGlobal]

            return !(tile1 is WallTile || tile2 is WallTile || tile3 is WallTile || tile4 is WallTile)
        }
    }

    init {
        var map: Bitmap? = null
        try {
            val assetManager = context.assets
            val inputStream: InputStream = assetManager.open(path)
            map = BitmapFactory.decodeStream(inputStream)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        if (map != null) {
            mapWidth = map.width
            mapHeight = map.height
            mapWidthGlobal = mapWidth
            mapHeightGlobal = mapHeight
            
            tiles = arrayOfNulls(mapWidth * mapHeight)
            tilesGlobal = tiles

            val pixels = IntArray(mapWidth * mapHeight)
            map.getPixels(pixels, 0, mapWidth, 0, 0, mapWidth, mapHeight)

            for (x in 0 until mapWidth) {
                for (y in 0 until mapHeight) {
                    val pixelHere = pixels[x + y * mapWidth]
                    
                    // Default is floor
                    tiles[x + y * mapWidth] = FloorTile(x * 16, y * 16, Tile.TILE_FLOOR)
                    
                    if (pixelHere == -0x1000000) { // 0xFF000000 Black implies Floor
                        tiles[x + y * mapWidth] = FloorTile(x * 16, y * 16, Tile.TILE_FLOOR)
                    } else if (pixelHere == -0x1) { // 0xFFFFFFFF White implies Wall
                        tiles[x + y * mapWidth] = WallTile(x * 16, y * 16, Tile.TILE_WALL)
                    } else if (pixelHere == -0xffd901 || pixelHere == 0xFF0026FF.toInt()) { // Donn color
                        GameView.donn?.x = (x * 16).toDouble()
                        GameView.donn?.y = (y * 16).toDouble()
                    } else if (pixelHere == 0x11FFBB.toInt() || pixelHere == -0xee0045) { // Lunn color
                        GameView.lunn?.x = (x * 16).toDouble()
                        GameView.lunn?.y = (y * 16).toDouble()
                    } else if (pixelHere == -0x10000 || pixelHere == 0xFFFF0000.toInt()) { // Enemy (Red pixel)
                        val enemySprites = arrayOf(
                            GameView.spritesheet?.getSprite(112, 0, 16, 16),
                            GameView.spritesheet?.getSprite(128, 0, 16, 16),
                            GameView.spritesheet?.getSprite(144, 0, 16, 16)
                        )
                        GameView.enemies.add(Enemy(x * 16, y * 16, 16, 16, enemySprites))
                    } else if (pixelHere == 0xFFFF00DC.toInt() || pixelHere == -0xff24) { // Weapon
                        GameView.items.add(Weapon(x * 16, y * 16, 16, 16, Entity.WEAPON_EN))
                    } else if (pixelHere == 0xFFF2FF00.toInt() || pixelHere == -0xd0100) { // Bullet (Ammo)
                        GameView.items.add(Bullet(x * 16, y * 16, 16, 16, Entity.BULLET_EN))
                    } else if (pixelHere == 0xFF00FF04.toInt() || pixelHere == -0xff00fc) { // LifePack
                        GameView.items.add(LifePack(x * 16, y * 16, 16, 16, Entity.LIFEPACK_EN))
                    }
                }
            }
        } else {
            tiles = arrayOfNulls(0)
        }
    }

    fun render(canvas: Canvas, paint: Paint) {
        val camPositionX = Camera.x shr 4
        val camPositionY = Camera.y shr 4

        // 260 / 16 = 16, 140 / 16 = 8 (Resolução usada no Game-com-java)
        val camPositionFinalX = camPositionX + (260 shr 4) + 1
        val camPositionFinalY = camPositionY + (140 shr 4) + 1

        for (x in camPositionX..camPositionFinalX) {
            for (y in camPositionY..camPositionFinalY) {
                if (x < 0 || y < 0 || x >= mapWidth || y >= mapHeight) continue
                val tile = tiles[x + y * mapWidth]
                tile?.render(canvas, paint)
            }
        }
    }
}
