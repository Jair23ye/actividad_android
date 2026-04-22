package com.example.ej26cardexroom.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MateriaDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(materias: List<MateriaEntity>)

    @Query("SELECT COUNT(*) FROM materias")
    suspend fun countMaterias(): Int

    @Query("SELECT * FROM materias ORDER BY semestrePlan, clave")
    fun getAllMaterias(): Flow<List<MateriaEntity>>

    @Query("""
    SELECT * FROM materias
    WHERE clave NOT IN (SELECT materiaClave FROM cardex)
    AND semestrePlan = 9
    ORDER BY semestrePlan, clave
""")
    fun getMateriasFaltantes(): Flow<List<MateriaEntity>>

    @Query("SELECT COALESCE(SUM(m.creditos), 0) FROM cardex c INNER JOIN materias m ON m.clave = c.materiaClave WHERE c.semestreCursado = :semestre")
    fun getCreditosBySemestre(semestre: Int): Flow<Int>

    @Query("SELECT COALESCE(SUM(creditos), 0) FROM materias WHERE clave NOT IN (SELECT materiaClave FROM cardex) AND semestrePlan = 9")
    fun getCreditosFaltantes(): Flow<Int>

}
