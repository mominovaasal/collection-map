//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //MAp-> kalit va qiymat juftliklari (Key,Value)
//    val fruits = mutableMapOf<Int, String>(1 to "Apple", 2 to "Banana")
//    ///qoshish put
//    fruits.put(3, "Lemon")
//    fruits.remove(1)
//
//    println(fruits)

    //map index bilan emas key bn ishlaydi
//
//    val people = mutableMapOf<Int, Person>(
//        1 to Person("Javohir", 15),
//        2 to Person("Navroz", 12)
//    )

//    //filtrlash (mapper->map)
//    val numbers = listOf(1, 2, 3, 4, 5)
//    val numberString = numbers.map { "Number $it" }
//    println(numberString)

    //flatmap-> ichma -ich listni 1 talik listga otkazadi
//    val listofList = listOf(
//        listOf(1, 2),
//        listOf(3, 4),
//        listOf(5, 6)
//
//    )
//    val flatList = listofList.flatMap { it }
//    println(flatList)

//    val numberDupLicate = listOf(1, 2, 3, 4, 5, 1, 2, 3)
//    val distincNumber = numberDupLicate.distinct()
//    println(distincNumber)


//    //filter
//    val number = listOf(1, 2, 3, 4, 5)
////    val newNumbers = number.filter { it % 2 == 0 }
////    println(newNumbers)
//
//    //filterNot
//
//    val newNumbers = number.filterNot { it % 2 == 0 }
//    println(newNumbers)
//

//    //qoshish
//    val list1 = listOf(1, 2, 3)
//    val list2 = listOf(4, 5, 6)
//    val lists = list1 + list2
//    println(lists)
//
    //ayirish
//    val list1 = listOf(1, 2, 3, 4, 5, 6)
//    val list2 = listOf(4, 5, 6)
//    val lists = list1 - list2
//    println(lists)
//

//
    val numbers = listOf(1, 2, 3, 4, 5, 6)
    val maxNumber = numbers.max()
    println(maxNumber)

}