// #Sireum #Logika

//∀ ∃

import org.sireum._

//add 10 to all elements
def allPlus10(nums: ZS): Unit = {
  //function contract?
  Contract(
    //does not need a requires
    Modifies(nums),
    Ensures(
      //need to describe all values in nums at the end of the function.
      All(0 until nums.size)(k => In (nums)(k) == k + 10)
    )
  )

  var i: Z = 0
  while (i < nums.size) {
    //loop invariant block?
       Invariant(
      Modifies(i, nums),
      i >= 0, 
      i <= nums.size,
      nums.size == In(nums.size),
      //say what has changed in the sequence
      All(0 until i) (k => (nums(k) == In(nums)(k) + 10)),
      All(i until nums.size) (k => (nums(k) == In(nums)(k)))
    )


    nums(i) = nums(i) + 10
    i = i + 1
  }
}

///////////////////////////

var test: ZS = ZS(4,1,3,8,10,2)

allPlus10(test)
assert(test == ZS(14,11,13,18,20,12))
//what do we want to assert?