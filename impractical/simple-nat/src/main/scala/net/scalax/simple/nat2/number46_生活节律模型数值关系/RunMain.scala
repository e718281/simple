package net.scalax.simple
package nat
package number46

import scala.annotation.tailrec
import Num46._

object RunTest1 {

  def build(current1: Long, current2: Long): Number = {
    def buildImpl(appender: (() => Number) => Number, numLong: Long, zero: () => Number): Number = {
      if (numLong > 0) {
        appender(() => buildImpl(appender, numLong - 1, zero))
      } else {
        zero()
      }
    }

    lazy val build_1: Number = buildImpl(appender = Num46.tail2Num, numLong = current1, zero = () => build_2)
    lazy val build_2: Number = buildImpl(appender = Num46.tail1Num, numLong = current2, zero = () => build_1)

    build_1
  }

  @tailrec
  def countImpl(
    num: Number,
    current1: Long,
    current2: Long,
    except: BigDecimal,
    wucha: BigDecimal,
    speed: Long
  ): Boolean = {
    val needPrintln: Boolean    = (current1 + current2) % speed == 0
    def currentNum: BigDecimal  = BigDecimal(current1) / BigDecimal(current2)
    val actualWucha: BigDecimal = (currentNum - except).abs
    val finished: Boolean       = actualWucha <= wucha

    if (needPrintln || finished) {
      println(s"current: $currentNum, except: $except, finished: $finished")
    }

    if (finished) {
      finished
    } else {
      val (nextCount1, numType1) = num.unsafeRun
      countImpl(
        nextCount1(),
        current1 = if (numType1 == Num46.tail1Num) current1 + 1 else current1,
        current2 = if (numType1 == Num46.tail1Num) current2 else current2 + 1,
        except = except,
        wucha = wucha,
        speed = speed
      )
    }
  }

  def count(num: Number, except: BigDecimal, wucha: BigDecimal, speed: Long = 10000): Boolean = countImpl(
    num = num,
    current1 = 1,
    current2 = 1,
    except = except,
    wucha = wucha.abs,
    speed = speed
  )

  def main1(arr: Array[String]): Unit = {
    def countIns(a1: Long, a2: Long, b1: Long, b2: Long, c1: Long, c2: Long, d1: Long, d2: Long): Unit = {
      val num1: Num46.Number  = build(current1 = a1, current2 = a2)
      val result1: BigDecimal = BigDecimal(a2) / BigDecimal(a1)
      count(
        num1,
        except = result1,
        wucha = result1 / BigDecimal(100000)
      )
      println("passed param 1")

      val num2: Num46.Number  = build(current1 = b1, current2 = b2)
      val result2: BigDecimal = BigDecimal(b2) / BigDecimal(b1)
      count(
        num2,
        except = result2,
        wucha = result2 / BigDecimal(100000)
      )
      println("passed param 2")

      val num3: Num46.Number  = build(current1 = c1, current2 = c2)
      val result3: BigDecimal = BigDecimal(c2) / BigDecimal(c1)
      count(
        num3,
        except = result3,
        wucha = result3 / BigDecimal(100000)
      )
      println("passed param 3")

      val num4: Num46.Number  = build(current1 = d1, current2 = d2)
      val result4: BigDecimal = BigDecimal(d2) / BigDecimal(d1)
      count(
        num4,
        except = result4,
        wucha = result4 / BigDecimal(100000)
      )
      println("passed param 4")

      val num5: Num46.Number = num1.other(Num46.tail1Num, num2, Num46.tail2Num, num3, Num46.tail1Num, num4, Num46.tail2Num)
      val result5            = (result1 + result3) / (result2 + result4)
      count(
        num5,
        except = result5,
        wucha = result5 / BigDecimal(100000)
      )
      println("passed result 1")

      val num6: Num46.Number = num5.other(Num46.tail1Num, num2, Num46.tail1Num, num3, Num46.tail2Num, num3, Num46.tail2Num)
      val result6            = (result5 + result2) / (result3 + result3)
      count(
        num6,
        except = result6,
        wucha = result5 / BigDecimal(100000)
      )
      println("passed result 2")

    }

    countIns(a1 = 127, a2 = 87, b1 = 79, b2 = 42, c1 = 3, c2 = 46, d1 = 32, d2 = 16)
    println("=== finished 1 ===")
    countIns(a1 = 32, a2 = 23, b1 = 12, b2 = 5, c1 = 7, c2 = 12, d1 = 18, d2 = 36)
    println("=== finished 2 ===")

  }

}
