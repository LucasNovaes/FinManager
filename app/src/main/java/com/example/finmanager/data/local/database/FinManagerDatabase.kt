package com.example.finmanager.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.finmanager.data.local.dao.InvestmentDao
import com.example.finmanager.data.local.entities.InvestmentLocalEntity

@Database(entities = [InvestmentLocalEntity::class], version = 1, exportSchema = false)
abstract class FinManagerDatabase : RoomDatabase() {
    abstract fun investmentDao(): InvestmentDao
}