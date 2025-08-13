package isho.legolasapi.domain.game

import isho.legolasapi.game.domain.Game
import isho.legolasapi.game.domain.GameId
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class GameDomainTests {

    @Test
    fun `can create new game with random id`() {
        val g1 = Game.new()
        val g2 = Game.new()
        assertNotNull(g1.id)
        assertNotNull(g2.id)
        assertNotEquals(g1.id.value, g2.id.value)
        assertTrue(g1.id.value.isNotBlank())
    }

    @Test
    fun `game id value object equality works`() {
        val id1 = GameId("abc")
        val id2 = GameId("abc")
        val id3 = GameId("xyz")
        assertEquals(id1, id2)
        assertNotEquals(id1, id3)
    }
}
