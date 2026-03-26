package com.imzontik.domain.models.enums

enum class RoundingType {
    NONE,
    FLOOR,
    CEIL
}

fun Double.applyRounding(type: RoundingType): Double {
    return when (type) {
        RoundingType.NONE -> this
        RoundingType.FLOOR -> kotlin.math.floor(this)
        RoundingType.CEIL -> kotlin.math.ceil(this)
    }
}