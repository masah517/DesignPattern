package decorator.initial

import java.util.UUID

private class Clock{
    companion object{
        val Default = Clock()
    }

    fun now() = System.currentTimeMillis()
}

/**
 * 問題
 * ① 時間が必要なくincludeDateTimeがFalseでも、Clockのインスタンスを渡さないといけない
 * ② log メソッドがコンソールに固く結びついており、メッセージをサーバーなど他の送り先に変更する際の手間がかかる
 */

private class Logger(
    private val includeDateTime: Boolean,
    private val includeThreadName: Boolean,
    private val includeUniqueId: Boolean,
    private val clock: Clock,
){
    fun log(message: String){
        if (includeDateTime) print("${clock.now()}")
        if (includeUniqueId) print("${UUID.randomUUID()}")
        print(message)
        if(includeThreadName) print(" (on ${Thread.currentThread().name} thread)")
        println()
    }
}

fun main(){
    val logger = Logger(
        includeDateTime = true,
        includeThreadName = true,
        includeUniqueId = true,
        clock = Clock.Default,
    )

    logger.log("Application initialized")
}
