package net.scalax.simple
package nat
package number43

object Num43 {

  object Append1 {
    trait Number1 {
      def other(num1: Number1, num2: Number1, num3: Number1, num4: Number1, num5: Number1): Append2.Number2
    }

    val appender1_1: Number1 = new Number1 {
      override def other(num1: Number1, num2: Number1, num3: Number1, num4: Number1, num5: Number1): Append2.Number2 =
        Append2.appender2_2(() => num1.other(num2, num3, num4, num5, appender1_1))
    }

    val appender1_2: Number1 = new Number1 {
      override def other(num1: Number1, num2: Number1, num3: Number1, num4: Number1, num5: Number1): Append2.Number2 =
        Append2.appender2_1(() => num5.other(appender1_2, num1, num2, num3, num4))
    }
  }

  object Append2 {
    trait Number2 extends Append1.Number1 {
      val unsafeRun: (() => Number2, (() => Number2) => Number2)
    }

    val appender2_1: (() => Number2) => Number2 = tail =>
      new Number2 {
        override def other(
          num1: Append1.Number1,
          num2: Append1.Number1,
          num3: Append1.Number1,
          num4: Append1.Number1,
          num5: Append1.Number1
        ): Number2                                                          = num1.other(num2, num3, num4, num5, tail())
        override val unsafeRun: (() => Number2, (() => Number2) => Number2) = (tail, appender2_1)
      }

    val appender2_2: (() => Number2) => Number2 = tail =>
      new Number2 {
        override def other(
          num1: Append1.Number1,
          num2: Append1.Number1,
          num3: Append1.Number1,
          num4: Append1.Number1,
          num5: Append1.Number1
        ): Number2                                                          = num5.other(tail(), num1, num2, num3, num4)
        override val unsafeRun: (() => Number2, (() => Number2) => Number2) = (tail, appender2_2)
      }
  }

}
