package net.scalax.simple
package nat
package number71

import number71.Num71._

import scala.util.Random

object RunTest1 {
  def build: Number = {
    val gen: Long = Random.nextLong()
    if (gen % 3 == 0 || gen % 3 == 1) Successor(() => build, () => build) else One
  }

  def main(arr: Array[String]): Unit = {
    val num1_1: Number =
      Successor(
        () => Successor(() => Successor(() => Successor(() => Successor(() => One, () => One), () => One), () => One), () => One),
        () => Successor(() => One, () => Successor(() => One, () => One))
      )
    val num1_2: Number      = num1_1.minus(One).minus(One).minus(One)
    val num1: DecimalNumber = DecimalNumber(分子 = num1_1, 分母 = num1_2)
    val result1: BigDecimal = BigDecimal(num1_1.unsafeRun) / BigDecimal(num1_2.unsafeRun)
    println(s"result1: ${num1.bigDecimal}, autal1: $result1")

    val num2_1: Number = num1_1
      .minus(Zero.minus(num1_1))
      .minus(Zero.minus(num1_1))
      .minus(Zero.minus(num1_1))
      .minus(Zero.minus(num1_1))
      .minus(Zero.minus(num1_1))
      .minus(Zero.minus(One))
      .minus(Zero.minus(One))
    val num2_2: Number      = Zero.minus(num1_2)
    val num2: DecimalNumber = DecimalNumber(分子 = num2_1, 分母 = num2_2)
    val result2: BigDecimal = BigDecimal(num2_1.unsafeRun) / BigDecimal(num2_2.unsafeRun)
    println(s"result2: ${num2.bigDecimal}, autal2: $result2")

    val num3: DecimalNumber = DecimalNumber.加(num1, num2)
    val result3: BigDecimal = num1.bigDecimal + num2.bigDecimal
    println(s"result3: ${num3.bigDecimal}, autal3: $result3")

    val num4: DecimalNumber = DecimalNumber.减(DecimalNumber.减(num3, num2), num2)
    val result4: BigDecimal = num3.bigDecimal - num2.bigDecimal - num2.bigDecimal
    println(s"result4: ${num4.bigDecimal}, autal4: $result4")

    val num5: DecimalNumber = DecimalNumber.乘(num3, num4)
    val result5: BigDecimal = num3.bigDecimal * num4.bigDecimal
    println(s"result5: ${num5.bigDecimal}, autal5: $result5")

    val num6: DecimalNumber = DecimalNumber.除(num4, num3)
    val result6: BigDecimal = num4.bigDecimal / num3.bigDecimal
    println(s"result6: ${num6.bigDecimal}, autal6: $result6")
  }

}
