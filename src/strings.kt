fun main() {
    var firstname = "Malvon"
    var lastname = "Wambugu"
    var language = "Kotlin"

    println(firstname[0])

    println(lastname.uppercase())
    println(firstname.lowercase())

    //sting Concatenation - joining strings
    println(firstname + lastname)
    println(firstname + " " + lastname)

    //sting interpolation
    println("My full name is $firstname $lastname. I`m learning $language")



}