package net.scalax.simple
package nat
package number71

import scala.annotation.tailrec

object Num71 { NumSelf =>

  trait Number {
    def minus(other: Number): Number
    def plus(other: Number): Number = minus(Zero.minus(other))
    def multiply(other: Number): Number
    def unsafeRun: Long
  }

  val Successor: (() => Number, () => Number) => Number = (value1, value2) =>
    new Number {
      override def minus(other: Number): Number    = Successor(() => Successor(value1, value2), () => other)
      override def multiply(other: Number): Number = Successor(() => value1().multiply(other), () => value2().multiply(other))
      override def unsafeRun: Long                 = value1().unsafeRun + value2().unsafeRun * -1L
    }

  val One: Number = new Number {
    override def minus(other: Number): Number    = Successor(() => One, () => other)
    override def multiply(other: Number): Number = other
    override def unsafeRun: Long                 = 1
  }

  val Zero: Number = Successor(() => One, () => One)

  case class DecimalNumber(分子: Number, 分母: Number) {
    def bigDecimal: BigDecimal = BigDecimal(分子.unsafeRun) / BigDecimal(分母.unsafeRun)
  }
  object DecimalNumber {
    def 加(num1: DecimalNumber, num2: DecimalNumber): DecimalNumber =
      DecimalNumber(分子 = num1.分子.multiply(num2.分母).plus(num2.分子.multiply(num1.分母)), 分母 = num1.分母.multiply(num2.分母))
    def 减(num1: DecimalNumber, num2: DecimalNumber): DecimalNumber =
      DecimalNumber(分子 = num1.分子.multiply(num2.分母).minus(num2.分子.multiply(num1.分母)), 分母 = num1.分母.multiply(num2.分母))
    def 乘(num1: DecimalNumber, num2: DecimalNumber): DecimalNumber =
      DecimalNumber(分子 = num1.分子.multiply(num2.分子), 分母 = num1.分母.multiply(num2.分母))
    def 除(num1: DecimalNumber, num2: DecimalNumber): DecimalNumber =
      DecimalNumber(分子 = num1.分子.multiply(num2.分母), 分母 = num1.分母.multiply(num2.分子))
  }

}
