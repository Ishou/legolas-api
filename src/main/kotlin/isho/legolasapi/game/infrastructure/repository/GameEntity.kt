package isho.legolasapi.game.infrastructure.repository

import isho.legolasapi.game.domain.Game
import isho.legolasapi.game.domain.GameId
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.util.UUID

@Entity
@Table(name = "games")
data class GameEntity(
    @Id
    @Column(name = "id", nullable = false)
    val id: UUID,
) {
    fun toDomain() = Game(GameId(id))

    companion object {
        fun fromDomain(game: Game) =
            GameEntity(
                id = game.id.value,
            )
    }
}
