import SubsecuenciaMasLarga._

println("=== PROBAME EL PENE ===")

subindices(2,3)
subindices(0,3)

val s = Seq (20, 30 , 10 , 40 , 15 , 16 , 17)
subSecuenciaAsoc(s, Seq())
subSecuenciaAsoc(s, Seq(0,2,4))
subSecuenciaAsoc(s, Seq(1,2,4,6))

val s1 : Seq [Int] = List(20,30,10)
val s2 = Seq(20, 30, 10, 40, 15, 16, 17)
val s3 = Seq(10,9,8,7,6,5,4,3,2,1,22,21,20,19,18,17,16,15,14,13,12,11)

subSecuenciasDe(s1)

incremental(Seq())
incremental(Seq(11))
incremental(Seq(10, 20, 17))
incremental(Seq(20, 15, 30))
incremental(Seq(10, 10, 12))
incremental(Seq(5, 6, 7, 8))


subSecuenciasInc(s1)
subSecuenciasInc(s2)

subsecuenciaIncrementalMasLarga(s1)
subsecuenciaIncrementalMasLarga(s2)


ssimlComenzandoEn(4, s3)
ssimlComenzandoEn(12, s3)
ssimlComenzandoEn(0, Seq(20, 30, 10, 40, 15, 16, 17))

subSecIncMasLargaV2(s1)
subSecIncMasLargaV2(s2)