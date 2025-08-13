package isho.legolasapi.game.domain

/**
 * Domain repository (port) for Game.kt aggregate.
 * This allows the application layer to stay decoupled from Spring Data specifics.
 */
interface GameRepository {
    /**
     * Persist the game and return the same domain object when completed.
     */
    fun save(game: Game): Game

    /**
     * Find a game by its id. Returns empty if not found or if the id is invalid for persistence.
     */
    fun findById(id: GameId): Game?
}
