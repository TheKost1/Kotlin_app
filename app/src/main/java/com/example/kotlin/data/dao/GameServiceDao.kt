package com.example.kotlin.data.dao

import androidx.room.*
import com.example.kotlin.data.entities.GameServiceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GameServiceDao {
    @Query("SELECT * FROM game_services")
    fun getAllServices(): Flow<List<GameServiceEntity>>

    @Query("SELECT * FROM game_services WHERE id = :id")
    suspend fun getServiceById(id: Int): GameServiceEntity?

    @Insert
    suspend fun insert(service: GameServiceEntity)

    @Update
    suspend fun update(service: GameServiceEntity)

    @Delete
    suspend fun delete(service: GameServiceEntity)
}