package net.scalax.simple
package nat
package number43

import scala.annotation.tailrec
import ghdmzsk._

object RunTest1 {

  def build(分子: Long, 分母: Long): Num43.Append2.Number2 = {
    def buildImpl(isFenmu: Boolean, numLong: Long, zero: () => Num43.Append2.Number2): Num43.Append2.Number2 = {
      if (numLong > 0) {
        if (isFenmu) {
          Num43.Append2.appender2_1(() => buildImpl(isFenmu = isFenmu, numLong = numLong - 1, zero))
        } else {
          Num43.Append2.appender2_2(() => buildImpl(isFenmu = isFenmu, numLong = numLong - 1, zero))
        }
      } else {
        zero()
      }
    }

    lazy val build2_1: Num43.Append2.Number2 = buildImpl(isFenmu = false, numLong = 分子, zero = () => build2_2)
    lazy val build2_2: Num43.Append2.Number2 = buildImpl(isFenmu = true, numLong = 分母, zero = () => build2_1)

    build2_1
  }

  @tailrec
  def countImpl(
    num: () => Num43.Append2.Number2,
    current分子: Long,
    current分母: Long,
    exceptResult: BigDecimal,
    printlnSum: Int,
    speed: Long
  ): Unit = {
    val needPrintln: Boolean = (current分子 + current分母) % speed == 0

    val current: BigDecimal = BigDecimal(current分子) / BigDecimal(current分母)

    if (needPrintln) {
      println(s"except: $exceptResult, current: $current分子 / $current分母 = $current")
    }

    val currentNum = num()

    if (printlnSum > 0) {
      val (current, appenderImpl) = currentNum.unsafeRun
      appenderImpl match {
        case Num43.Append2.appender2_1 =>
          countImpl(
            current,
            current分子 = current分子 + 1,
            current分母 = current分母,
            exceptResult = exceptResult,
            printlnSum = if (needPrintln) printlnSum - 1 else printlnSum,
            speed = speed
          )
        case Num43.Append2.appender2_2 =>
          countImpl(
            current,
            current分子 = current分子,
            current分母 = current分母 + 1,
            exceptResult = exceptResult,
            printlnSum = if (needPrintln) printlnSum - 1 else printlnSum,
            speed = speed
          )
      }
    } else {
      println("== finished ==")
    }
  }

  def count(num: () => Num43.Append2.Number2, except: BigDecimal, printlnSum: Int, speed: Long = 8000000): Unit =
    countImpl(num = num, current分子 = 1, current分母 = 1, exceptResult = except, printlnSum = printlnSum, speed = speed)

  def main1(arr: Array[String]): Unit = {
    println("== start 1 ==")

    val 分子1: Long = 17
    val 分母1: Long = 12

    val 分子2: Long = 11
    val 分母2: Long = 3

    val 分子3: Long = 79
    val 分母3: Long = 65

    val 分子4: Long = 81
    val 分母4: Long = 93

    val num1: Num43.Append2.Number2 = build(分子 = 分母1, 分母 = 分子1)
    val num1Except: BigDecimal      = BigDecimal(分子1) / BigDecimal(分母1)
    count(() => num1, except = num1Except, printlnSum = 5)

    val num2: Num43.Append2.Number2 = build(分子 = 分母2, 分母 = 分子2)
    val num2Except: BigDecimal      = BigDecimal(分子2) / BigDecimal(分母2)
    count(() => num2, except = num2Except, printlnSum = 5)

    val num3: Num43.Append2.Number2 = build(分子 = 分母3, 分母 = 分子3)
    val num3Except: BigDecimal      = BigDecimal(分子3) / BigDecimal(分母3)
    count(() => num3, except = num3Except, printlnSum = 5)

    val num4: Num43.Append2.Number2 = build(分子 = 分母4, 分母 = 分子4)
    val num4Except: BigDecimal      = BigDecimal(分子4) / BigDecimal(分母4)
    count(() => num4, except = num4Except, printlnSum = 5)

    val result1: Num43.Append2.Number2 = Num43.Append1.appender1_1.other(num1, num2, num3, num4, Num43.Append1.appender1_2)
    val result1Except: BigDecimal      = num1Except * num2Except * num3Except * num4Except
    count(() => result1, except = result1Except, printlnSum = 5)

    val result2: Num43.Append2.Number2 = Num43.Append1.appender1_1.other(num1, result1, num3, result1, Num43.Append1.appender1_2)
    val result2Except: BigDecimal      = num1Except * result1Except * num3Except * result1Except
    count(() => result2, except = result2Except, printlnSum = 5)

    val result3: Num43.Append2.Number2 = Num43.Append1.appender1_1.other(result1, result2, num3, num4, Num43.Append1.appender1_2)
    val result3Except: BigDecimal      = result1Except * result2Except * num3Except * num4Except
    count(() => result3, except = result3Except, printlnSum = 20)

    println("== finished 1 ==")
  }

}
