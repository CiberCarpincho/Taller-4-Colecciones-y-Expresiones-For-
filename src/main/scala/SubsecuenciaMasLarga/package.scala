package object SubsecuenciaMasLarga {

  type Secuencia = Seq[Int]
  type Subsecuencia = Seq[Int]

  def subindices(i: Int, n: Int): Set[Seq[Int]] = {
    if (i == n)
      Set(Seq()) // conjunto inicial de tripi
    else {
      val resto = subindices(i + 1, n)
      // combinamos: sin i y con i
      resto ++ (for (r <- resto) yield i +: r)
    }
  }

  def subSecuenciaAsoc(s: Secuencia, inds: Seq[Int]): Subsecuencia = {

    for (i <- inds) yield s(i)
  }

  def subSecuenciasDe(s: Secuencia): Set[Subsecuencia] = {
    for (inds <- subindices(0, s.length))
      yield subSecuenciaAsoc(s, inds)
  }

  def incremental(s: Subsecuencia): Boolean = {
    if (s.isEmpty || s.length == 1) true
    else {
      val comparaciones = for {
        i <- 0 until s.length - 1
      } yield s(i) < s(i + 1)

      comparaciones.forall(identity)
    }
  }

  def subSecuenciasInc(s: Secuencia): Set[Subsecuencia] = {
    for {
      ss <- subSecuenciasDe(s)
      if incremental(ss)
    } yield ss
  }

  def subsecuenciaIncrementalMasLarga(s: Secuencia): Subsecuencia = {
    val incrementales = for {
      ss <- subSecuenciasDe(s)
      if incremental(ss)
    } yield ss

    if (incrementales.isEmpty) Seq()
    else incrementales.maxBy(_.length)
  }

  def ssimlComenzandoEn(i: Int, s: Secuencia): Subsecuencia = {
    val continuaciones = for {
      j <- (i + 1) until s.length
      if s(j) > s(i)
    } yield ssimlComenzandoEn(j, s)

    if (continuaciones.isEmpty)
      Seq(s(i))
    else
      s(i) +: continuaciones.maxBy(_.length)
  }

  def subSecIncMasLargaV2(s: Secuencia): Subsecuencia = {
    if (s.isEmpty) Seq()
    else {
      val subsecs = for (i <- 0 until s.length) yield ssimlComenzandoEn(i, s)
      subsecs.maxBy(_.length)
    }
  }

}
