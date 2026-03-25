package com.example.finmanager.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.finmanager.data.local.entities.InvestmentLocalEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface InvestmentDao {
    @Query("SELECT * FROM investments")
    fun getAll(): Flow<List<InvestmentLocalEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(investment: InvestmentLocalEntity): Long

    @Delete
    suspend fun delete(investment: InvestmentLocalEntity)
}