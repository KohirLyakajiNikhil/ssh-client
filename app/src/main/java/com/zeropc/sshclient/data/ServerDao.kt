package com.zeropc.sshclient.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.zeropc.sshclient.model.ServerConfig
import kotlinx.coroutines.flow.Flow

@Dao
interface ServerDao {
    @Query("SELECT * FROM servers ORDER BY updatedAt DESC")
    fun getAllServers(): Flow<List<ServerConfig>>

    @Query("SELECT * FROM servers WHERE id = :id")
    fun getServerById(id: Long): Flow<ServerConfig?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertServer(server: ServerConfig): Long

    @Update
    suspend fun updateServer(server: ServerConfig): Int

    @Delete
    suspend fun deleteServer(server: ServerConfig): Int

    @Query("DELETE FROM servers WHERE id = :id")
    suspend fun deleteServerById(id: Long): Int

    @Query("UPDATE servers SET lastConnectedAt = :time, connectionCount = connectionCount + 1 WHERE id = :id")
    suspend fun updateConnectionStats(id: Long, time: Long): Int
}
