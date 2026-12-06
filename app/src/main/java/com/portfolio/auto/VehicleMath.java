package com.portfolio.auto; public final class VehicleMath { private VehicleMath() {} public static int range(int battery) { return Math.max(0,Math.min(100,battery))*4; } }
