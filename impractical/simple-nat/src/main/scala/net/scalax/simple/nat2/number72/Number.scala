package net.scalax.simple
package nat
package number72

// === 部门
trait 班子成员
trait 分管部门

case class 班子成员1(下一个班子成员: 班子成员, 该班子成员分管部门: 分管部门)      extends 班子成员
case class 分管部门1(该分管部门辖下人员: 班子成员, 该班子成员下一个分管部门: 分管部门) extends 分管部门

case object 班子成员Zero extends 班子成员
case object 分管部门Zero extends 分管部门

// === 家族
trait 本族
trait 外族

case class 本族1(下一个弟妹: 本族, 正室: 外族)    extends 本族
case class 外族1(第一个子女: 本族, 下一个侧室: 外族) extends 外族

case object 本族Zero extends 本族
case object 外族Zero extends 外族
