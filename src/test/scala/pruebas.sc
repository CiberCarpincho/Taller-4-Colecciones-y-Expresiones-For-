import SubsecuenciaMasLarga._

println("=== Pruebas subindices ===")

println(subindices(2, 3)) // Set(List(), List(2))
println(subindices(0, 1)) // Set(List(), List(0))
println(subindices(0, 2)) // Set(List(), List(0), List(1), List(0,1))
println(subindices(0, 3)) // 8 combinaciones esperadas
println(subindices(1, 4)) // Secuencias desde 1 hasta 3


println("\n=== Pruebas subSecuenciaAsoc ===")

val s0 = Seq(20, 30, 10, 40, 15, 16, 17)

println(subSecuenciaAsoc(s0, Seq()))          // List()
println(subSecuenciaAsoc(s0, Seq(0)))         // List(20)
println(subSecuenciaAsoc(s0, Seq(1, 3)))      // List(30, 40)
println(subSecuenciaAsoc(s0, Seq(0, 2, 4)))   // List(20, 10, 15)
println(subSecuenciaAsoc(s0, Seq(1, 2, 4, 6)))// List(30, 10, 15, 17)


println("\n=== Pruebas subSecuenciasDe ===")

val s1 = Seq(20, 30, 10)
val subs = subSecuenciasDe(s1)
println(subs)                                // Todas las subsecuencias posibles
println(subs.size)                           // Debe ser 2^3 = 8
println(subSecuenciasDe(Seq(10)))            // Set(List(), List(10))
println(subSecuenciasDe(Seq()))              // Set(List())
println(subSecuenciasDe(Seq(1,2)))
println(subSecuenciasDe(Seq(5,6,7)))// Set(List(), List(1), List(2), List(1,2))


println("\n=== Pruebas incremental ===")

println(incremental(Seq()))                  // true (vacía)
println(incremental(Seq(10)))                // true
println(incremental(Seq(10, 15, 17)))        // true
println(incremental(Seq(10, 10, 12)))        // false (no estrictamente creciente)
println(incremental(Seq(30, 20, 10)))        // false



println("\n=== Pruebas subSecuenciasInc ===")

println(subSecuenciasInc(Seq(20, 30, 10)))
// Debe incluir: List(), List(10), List(20), List(30), List(20,30)
println(subSecuenciasInc(Seq(10, 20, 30)))
// Debe incluir List(10,20,30)
println(subSecuenciasInc(Seq(3, 2, 1)))
// Solo listas individuales + vacía
println(subSecuenciasInc(Seq()))
println(subSecuenciasInc(Seq(5)))


println("\n=== Pruebas subsecuenciaIncrementalMasLarga ===")

val s2 = Seq(20, 30, 10, 40, 15, 16, 17)
println(subsecuenciaIncrementalMasLarga(s2)) // List(10, 15, 16, 17)
println(subsecuenciaIncrementalMasLarga(Seq(20,30,10))) // List(20,30)
println(subsecuenciaIncrementalMasLarga(Seq(1,2,3)))    // List(1,2,3)
println(subsecuenciaIncrementalMasLarga(Seq(3,2,1)))    // List(3)
println(subsecuenciaIncrementalMasLarga(Seq()))         // List()


println("\n=== Pruebas ssimlComenzandoEn ===")

val s3 = Seq(10,9,8,7,6,5,4,3,2,1,22,21,20,19,18,17,16,15,14,13,12,11)

println(ssimlComenzandoEn(4, s3))  // List(6, 22)
println(ssimlComenzandoEn(12, s3)) // List(20)
println(ssimlComenzandoEn(0, s2))  // List(20, 30, 40)
println(ssimlComenzandoEn(2, s2))  // List(10, 15, 16, 17)
println(ssimlComenzandoEn(5, s2))  // List(16, 17)


println("\n=== Pruebas subSecIncMasLargaV2 ===")

println(subSecIncMasLargaV2(s2))   // List(10, 15, 16, 17)
println(subSecIncMasLargaV2(s3))   // List(10, 22)
println(subSecIncMasLargaV2(Seq(1,2,3)))  // List(1,2,3)
println(subSecIncMasLargaV2(Seq(3,2,1)))  // List(3)
println(subSecIncMasLargaV2(Seq()))       // List()