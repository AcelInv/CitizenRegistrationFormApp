package com.my.p4

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.my.p4.data.Warga

@Dao
interface WargaDao {
    @Insert
    suspend fun insertWarga(warga: Warga)

    @Query("SELECT * FROM warga ORDER BY id DESC")
    suspend fun getAllWarga(): List<Warga>

    @Query("DELETE FROM warga WHERE id = :id")
    suspend fun deleteWarga(id: Int)
}
