package com.zeropc.sshclient.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.zeropc.sshclient.model.SSHKey
import kotlinx.coroutines.flow.Flow

@Dao
interface KeyDao {
    @Query("SELECT * FROM ssh_keys ORDER BY updatedAt DESC")
    fun getAllKeys(): Flow<List<SSHKey>>

    @Query("SELECT * FROM ssh_keys WHERE id = :id")
    fun getKeyById(id: Long): Flow<SSHKey?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKey(key: SSHKey): Long

    @Update
    suspend fun updateKey(key: SSHKey): Int

    @Delete
    suspend fun deleteKey(key: SSHKey): Int

    @Query("DELETE FROM ssh_keys WHERE id = :id")
    suspend fun deleteKeyById(id: Long): Int
}
