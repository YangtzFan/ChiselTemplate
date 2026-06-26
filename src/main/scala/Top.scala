package template

import chisel3._
import chisel3.util._

class Top extends Module {
  val io = IO(new Bundle {
    val a   = Input(Valid(UInt(32.W)))
    val b   = Input(Valid(UInt(32.W)))
    val out = Output(Valid(UInt(32.W)))
  })

  io.out.valid := io.a.valid & io.b.valid
  io.out.bits := io.a.bits + io.b.bits
}
