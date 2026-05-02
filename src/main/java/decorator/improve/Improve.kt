package decorator.improve

import java.util.UUID

private class Clock{
    companion object{
        val Default = Clock()
    }
    fun now() = System.currentTimeMillis()
}

// component
interface Logger {
    fun log(message: String)
}

// concrete component
private class ConsoleLogger: Logger{
    override fun log(message: String){
        print(message)
        println()
    }
}

// Decorator
private abstract class LoggerDecorator(protected val logger: Logger): Logger

// concrete decorator
private class UniqueIdLogger(logger: Logger): LoggerDecorator(logger){
    override fun log(message: String) = logger.log("${UUID.randomUUID()} $message")
}

private class ThreadNameLogger(logger: Logger): LoggerDecorator(logger){
    override fun log(message: String) = logger.log("$message (on ${Thread.currentThread().name} thread)")
}

private class TimeLogger(logger: Logger, private val clock: Clock): LoggerDecorator(logger){
    override fun log(message: String) = logger.log("${clock.now()} $message")
}

fun main(){
    val logger = TimeLogger(UniqueIdLogger(ConsoleLogger()), Clock.Default)

    logger.log("Application initialized")
}
