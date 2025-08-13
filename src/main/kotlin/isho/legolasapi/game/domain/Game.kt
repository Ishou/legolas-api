package isho.legolasapi.game.domain

import java.util.UUID

@JvmInline
value class GameId(
    val value: UUID,
) {
    companion object {
        fun new() = GameId(UUID.randomUUID())
    }
}

/**
 * Game aggregate root with only an ID attribute for now.
 */
data class Game(
    val id: GameId,
)
