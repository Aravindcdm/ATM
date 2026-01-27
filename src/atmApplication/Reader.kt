package atmApplication

object Reader {

     fun readLine(prompt : String): String {
        do {
            print(prompt)
            val input = readln().trim()
            if (input.isEmpty()) {
                println("Input cannot be empty")
            } else{
                return input
            }
        } while (true)
    }

     fun readInt(prompt: String): Int {
        do{
            try {
                print(prompt)
                val input : Int = readln().trim().toInt()
                return input
            }   catch (e : NumberFormatException) {
                println("Invalid input")
            }
        } while (true)
    }

      fun readDouble(prompt: String): Double {
        do{
            try {
                print(prompt)
                val input : Double = readln().trim().toDouble()
                return input
            }   catch (e : NumberFormatException) {
                println("Invalid input")
            }
        } while (true)
    }

    fun getAmount(prompt: String): Double {
        do{
            try {
                print(prompt)
                val input : Double = readln().trim().toDouble()
                if (input <= 0.0) throw NegativeAmountException("Amount should be positive")
                return input
            }   catch (e : NumberFormatException) {
                println("Invalid input")
            } catch (e : NegativeAmountException) {
                println(e.message)
            }
        } while (true)
    }
    fun getAccountNo(prompt: String): AccountNumber {
        do{
            try {
                print(prompt)
                val input : String = readln().trim()
                return AccountNumber(input)
            }   catch (e : Exception) {
                println(e.message)
            }
        } while (true)
    }
}
