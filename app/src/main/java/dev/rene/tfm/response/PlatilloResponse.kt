package dev.rene.tfm.response

import dev.rene.tfm.models.Platillo

data class PlatilloResponse(
    val codigo: String,
    val mensaje: String,
    val datos: List<Platillo>
)
