package com.furiosnerd.game

object Camera {
    var x: Int = 0
    var y: Int = 0

    fun clamp(atual: Int, min: Int, max: Int): Int {
        if (atual < min) return min
        if (atual > max) return max
        return atual
    }
}
