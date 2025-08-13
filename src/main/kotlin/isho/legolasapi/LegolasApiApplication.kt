package isho.legolasapi

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableAsync

@EnableAsync
@SpringBootApplication
class LegolasApiApplication

fun main(args: Array<String>) {
    runApplication<LegolasApiApplication>(*args)
}
