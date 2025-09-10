// Data Structures

//tuples

val captainStuff = ("Picard","Enterprise-D", "NCC-1701-D")
println(captainStuff)

// refer to the individual fields with a ONE-BASED index
println(captainStuff._1)
println(captainStuff._2)
println(captainStuff._3)

val picardShip = "Picard" -> "Enterprise-D"
println(picardShip._2)

val aBunchOfStuff = ("Kirk", 1964, true)

// List
// like a tuple, but more functionally

val shipList = List("Enterprise","Defiant","Voyager", "Deep learnig")
println(shipList(0))
// zero-based

println(shipList.head)
println(shipList.tail)

for (ship <- shipList) { println(ship)}

val backwardShips = shipList.map((ship: String) => {ship.reverse})

for (ship <- backwardShips) {println(ship)}

// reduce() to combine together all the items in a collection using some function

val numberList = List(1,2,3,4,5)
val sum = numberList.reduce( (x: Int, y: Int) => x + y)
println(sum)

// filter() removes stuff

val iHateFives = numberList.filter( (x:Int) => x != 5)

val iHateThrees = numberList.filter(_ != 3)

// Concatenate lists
val moreNumbers = List(6,7,8)
val lotsOfNumbers = numberList ++ moreNumbers

val reversed = numberList.reverse
val sorted = reversed.sorted
val lotsOfDuplicates = numberList ++ numberList
val distinctValues = lotsOfDuplicates.distinct
val maxValue = numberList.max
val total = numberList.sum
val hasThree = iHateThrees.contains(3)


// Maps
val shipMap = Map("Kirk" -> "Enterprise", "Picard" -> "Enterprise-D", "Sisko" -> "Deep space nine", "Janeway" -> "Voyager")
println(shipMap("Janeway"))
println(shipMap.contains("Archer"))
val archerShip = util.Try(shipMap("Archer")) getOrElse("Unknow")
println(archerShip)