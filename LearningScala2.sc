//if / else:
if(1 > 3) println("impossivble") else println("The world makes sense")

if(1 > 3){
  println("WHAT ??")
  println("it's not correct")
} else {
  println("the world make sense")
  println("Still")
}

// Matching ( Switch )

val number = 3
number match {
  case 1 => println("One")
  case 2 => println("two")
  case 3 => println("three")
  case _ => println("Something else")
}

// loops -> for

for (x <- 1 to 4) {
  val squared = x * x
  println(squared)
}

// loops: while
var x = 10
while (x >= 0){
  println(x)
  x -= 1
}

// fibonacci sequence
def fibSeq(n: Int): List[BigInt] = {
  require(n >= 0, "n deve ser >= 0")
  @annotation.tailrec
  def loop(i: Int, a: BigInt, b: BigInt, acc: List[BigInt]): List[BigInt] =
    if (i == 0) acc.reverse
    else loop(i - 1, b, a + b, a :: acc)

  loop(n, 0, 1, Nil)
}

println(fibSeq(10))
