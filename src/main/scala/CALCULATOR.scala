
object CALCULATOR {
def main(args:Array[String]):Unit= {

for (i<-0 to 100){

 var n = i
 while (n != 0) {
  var rem = n % 10
  var rev = 0
  rev = rev * 10 + rem
  n = n / 10
  print(rev)
 }

}

}}


