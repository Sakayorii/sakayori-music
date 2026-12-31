/**
 * Sakayori Music Project (C) 2027
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.sakayori.music.extensions

fun <T> tryOrNull(block: () -> T): T? =
    try {
        block()
    } catch (e: Exception) {
        null
    }
