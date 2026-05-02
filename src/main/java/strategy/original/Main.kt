package strategy.original

interface FormField{
    val name: String
    val value: String
    fun isValid(): Boolean
}

class EmailFormField(override val value: String): FormField{
    override val name: String
        get() = "email"

    override fun isValid(): Boolean {
        return value.contains("@") && value.contains(".")
    }
}

class UsernameField(override val value: String): FormField {
    override val name: String
        get() = "username"

    override fun isValid(): Boolean {
        return value.isNotEmpty()
    }
}

fun main(){

}
