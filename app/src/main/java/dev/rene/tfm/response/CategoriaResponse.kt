package dev.rene.tfm.response

import dev.rene.tfm.models.Categoria

data class CategoriaResponse(
    val codigo: String,
    val mensaje: String,
    val datos: List<Categoria>
)
