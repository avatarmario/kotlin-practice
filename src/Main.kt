//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Kotlin"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    println("Hello, " + name + "!")

    for (i in 1..5) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
    }

    var sum_value = sum(3,2)
    println("The sum is: $sum_value")


    val a: Int = 10     // immediate assignment
    var b = 2
    b = a               //Reassigning to 'var' is okay

    doSomething()
    println("doSomething output: ${doSomething()}")     //analzye output

    //when
    x = 1
    when(x) {
        1 -> println("x = 1")
        2 -> println("x = 2")
        else -> {
            print("x is neither 1 nor 2")
        }
    }

    //lists

    val items = listOf("apple", "banana", "mango")

    for (item in items){
        println("Item: $item")
    }

}

fun functionExample(n: Int) : Long {
    return if ( n == 0) {
        1
    }else{
        2
    }
}

fun factorial(n: Int) : Long {
    return if (n == 0) {
        1
    } else {
        n * factorial(n - 1)
    }
}

fun doSomething() = println("Do something")

fun sum(a: Int, b: Int) : Int {
    return a + b
}

//unit return type

//paradigms lab

fun getDayOfWeek(obj: Int) : String =
when (obj){
    1->"Monday"
    2->"Tuesday"
    3->"Wednesday"
    4->"Thursday"
    5->"Friday"
    6->"Saturday"
    7->"Sunday"
    else->"Invalid day"
}

class Person(val name: String, var age: Int){
    fun introduce(){
        println("Hello, my name is $name and I am $age years old.")
    }
}

class Calculator(var val_1: Int, var val_2: Int) {

    fun add() : Int {
        return val_1 + val_2
    }

    fun subtract() : Int {
        return val_1 - val_2
    }

    fun multiply() : Int {
        return val_1 * val_2
    }

    fun divide() : Double {
        if(val_2 == 0) {
            throw ArithmeticException("Division by zero is not allowed")
        }
        return val_1.toDouble() / val_2.toDouble()
    }
}

