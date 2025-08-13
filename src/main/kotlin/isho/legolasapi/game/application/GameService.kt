package isho.legolasapi.game.application

import isho.legolasapi.game.domain.Game
import isho.legolasapi.game.domain.GameId
import isho.legolasapi.game.domain.GameRepository
import org.springframework.stereotype.Service

@Service
class GameService(
    private val gameRepository: GameRepository,
) {
    fun createGame(
        name: String,
        genre: String?,
    ): Game {
        val game = Game(GameId.new())
        return gameRepository.save(game)
    }

    fun getGame(id: GameId): Game? = gameRepository.findById(id) ?: throw NoSuchElementException("Game not found")
}
