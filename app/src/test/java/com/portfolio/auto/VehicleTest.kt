package com.portfolio.auto
import org.junit.Test
import org.junit.Assert.*
class VehicleTest { @Test fun rangeClamped() { assertEquals(400,VehicleMath.range(120));assertEquals(0,VehicleMath.range(-1)) } }
