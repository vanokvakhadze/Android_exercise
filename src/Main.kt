import com.sun.org.apache.xml.internal.utils.res.StringArrayWrapper

//1. სტრიქონის შებრუნება
//დაწერეთ ფუნქცია, რომელიც მიიღებს სტრიქონს და დააბრუნებს მას
//შებრუნებულად.

fun reversedText(text: String): String {
    var txt =  ""

    for (x in text) {
        txt = x + txt
    }
    return txt
}


//2. პალინდრომის შემოწმება
//დაწერეთ ფუნქცია, რომელიც ამოწმებს არის თუ არა მოცემული სტრინგი
//პალინდრომი (ერთი და იგივე წაიკითხება წინ და უკან). დიდი/პატარა ასოები
//იგნორირებული უნდა იყოს.

fun isPalindrome(text: String): Boolean {
    val checkingText = text.lowercase().replace(Regex("[^a-zA-Z0-9]"), "")
    return checkingText == checkingText.reversed()
}


//3. ორი რიცხვის პოვნა ჯამით
// მოცემულია მთელი რიცხვების მასივი. იპოვეთ ორი რიცხვი, რომელთა ჯამი უდრის
//მოცემულ მნიშვნელობას. დააბრუნეთ მათი ინდექსები.
//მაგალითი : nums = [2, 7, 11, 15], target = 9 → შედეგი: [0, 1]

fun findNumbers(numbers: IntArray, target: Int): IntArray {
    for (i in 0 until numbers.lastIndex) {
        for (j in i + 1 until numbers.size) {
            if (numbers[i] + numbers[j] == target) return intArrayOf(i, j)
        }
    }
    return intArrayOf()
}


//4. ყველაზე გრძელი საერთო პრეფიქსი
//დაწერეთ ფუნქცია, რომელიც დაადგენს სტრინგების მასივში ყველაზე გრძელ
//საერთო პრეფიქსს.
//მაგალთად : ["android", "andrew", "and"] → შედეგი: "and"

fun longestCommonPrefix(arr: Array<String>): String {
    if (arr.isEmpty()) return ""
    val first = arr[0]
    val sb = StringBuilder()
    for (i in first.indices) {
        val ch = first[i]
        val allMatch = arr.all { it.length > i && it[i] == ch }
        if (allMatch) {
            sb.append(ch)
        } else {
            break
        }
    }
    return sb.toString()
}


//5. მოცემულია ორი binary string a და b, დააბრუნეთ მათი ჯამი, როგორც binary string.
//მაგალითად : a = "1010" b = "1011" , მათი ჯამი იქნება "10101"
fun trimLeadingZeros(s: String): String {
    val firstOne = s.indexOf('1')
    return if (firstOne == -1) "0" else s.substring(firstOne)
}

fun addBinary(s1: String, s2: String): String {
    val string1 = trimLeadingZeros(s1)
    val string2 = trimLeadingZeros(s2)

    val n = string1.length
    val m = string2.length
    if (n < m) return addBinary(string1, string2)

    var j = m - 1
    var carry = 0
    val result = StringBuilder()

    for (i in n - 1 downTo 0) {
        val bit1 = string1[i] - '0'
        var sum = bit1 + carry

        if (j >= 0) {
            val bit2 = s2[j] - '0'
            sum += bit2
            j--
        }

        val bit = sum % 2
        carry = sum / 2
        result.append((bit + '0'.code).toChar())
    }

    if (carry > 0) result.append('1')

    return result.reverse().toString()
}



//6. გვაქვს 1,5,10,20 და 50 თეთრიანი მონეტები. დაწერეთ ფუნქცია, რომელსაც
//გადაეცემა თანხა (თეთრებში) და აბრუნებს მონეტების მინიმალურ რაოდენობას,
//რომლითაც შეგვიძლია ეს თანხა დავახურდავოთ.

fun coiner(x: Int): Int {
    val coins = arrayOf(1,5,10,20, 50)
    var amount = x
    var count = 0

    for (i in coins.reversed()) {
        count += amount / i
        amount %= i

    }
    return  count
}


//7. გვაქვს n სართულიანი კიბე, ერთ მოქმედებაში შეგვიძლია ავიდეთ 1 ან 2
//საფეხურით. დაწერეთ ფუნქცია რომელიც დაითვლის n სართულზე ასვლის
//ვარიანტების რაოდენობას.

fun stairs(x: Int): Int {
    if (x <= 2) return x
    var one = 1
    var two = 2

    for (i in 3..x) {
        val temp = one + two
        one = two
        two = temp
    }
    return two
}


//8. დაწერეთ საკუთარი მონაცემთა სტრუქტურა, რომელიც საშუალებას მოგვცემს
//O(1) დროში წავშალოთ ელემენტი.

class Remover01<T>(items: Array<T>) {
    private val data = items.toMutableList()
    private val pos = HashMap<T, Int>(items.size)

    init {
        for ((i, v) in data.withIndex()) pos[v] = i
    }

    fun remove(value: T): List<T> {
        val i = pos[value]
        if (i != null) {
            val lastIdx = data.lastIndex
            val lastVal = data[lastIdx]
            if (i != lastIdx) { data[i] = lastVal; pos[lastVal] = i }
            data.removeAt(lastIdx)
            pos.remove(value)
        }
        return data  // ← live backing list (order not preserved)
    }
}



fun main() {
    //1
    println("answer: 1")
    println( reversedText("android"))
    println("")

    //2
    println("answer:2)")
    println( isPalindrome("A man, a plan, a canal: Panama"))
    println( isPalindrome("Android"))
    println("")

    //3
    println("answer: 3)")
    println(findNumbers(intArrayOf(1, 2, 5, 6, 3), 5).contentToString())
    println("")

    //4
    println("answer: 4")
    println(longestCommonPrefix(arrayOf("android", "andrew", "and")))
    println("")


    //5
    println("answer: 5")
    println(addBinary("1010", "1011"))
    println("")


    //6
    println("answer: 6")
    println(coiner(16))
    println("")


    //7
    println("answer: 7")
    println(stairs(5))
    println("")


    //8
    println("answer: 8")
    val r = Remover01(arrayOf(1,2,3,4,4,55))
    println(r.remove(3))
}