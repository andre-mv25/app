package com.utc.guerrarobots.rules

import com.utc.guerrarobots.domain.model.CategoriasBase
import com.utc.guerrarobots.domain.model.ClaveCategoria
import org.junit.Assert.assertEquals
import org.junit.Test

class ParticipantesLimitesTest {

    @Test
    fun combate_permiteHastaCuatroParticipantes() {
        val combate = CategoriasBase.de(ClaveCategoria.COMBATE)
        assertEquals(4, combate.maxParticipantes)
    }

    @Test
    fun futbolYDemasCategorias_permitenHastaDosParticipantes() {
        assertEquals(2, CategoriasBase.de(ClaveCategoria.FUTBOL).maxParticipantes)
        assertEquals(2, CategoriasBase.de(ClaveCategoria.SIGUE_LINEAS).maxParticipantes)
        assertEquals(2, CategoriasBase.de(ClaveCategoria.LABERINTO).maxParticipantes)
        assertEquals(2, CategoriasBase.de(ClaveCategoria.VELOCIDAD).maxParticipantes)
    }
}
