package decorator.modernkotlin

import java.util.UUID
import kotlin.math.log

private class Clock {
    companion object {
        val Default = Clock()
    }

    fun now() = System.currentTimeMillis()
}

// component
fun interface Logger {
    fun log(message: String)
}

// concrete component
private val consoleLogger = Logger { message ->
    println(message)
}

private class uni(private val delegate: Logger) : Logger by delegate{
    override fun log(message: String) {
        delegate.log("")
    }
}

// concrete decorator
private fun Logger.withUniqueId() = Logger { message ->
    log("${UUID.randomUUID()} $message")
}

private fun Logger.withThreadName() = Logger { message ->
    log("$message (on ${Thread.currentThread().name} thread)")
}
private fun Logger.withTime(clock: Clock) = Logger{ message ->
    log("${clock.now()} $message")
}

fun main() {
    val logger = consoleLogger.withUniqueId().withThreadName().withTime(Clock.Default)

    logger.log("Application initialized")
}
