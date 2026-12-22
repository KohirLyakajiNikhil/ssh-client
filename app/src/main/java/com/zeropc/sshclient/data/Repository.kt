package com.zeropc.sshclient.data

import android.content.Context
import com.zeropc.sshclient.model.ServerConfig
import com.zeropc.sshclient.model.SSHKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class Repository(private val context: Context) {
    private val db = AppDatabase.getDatabase(context)

    // Servers
    val allServers: Flow<List<ServerConfig>> = db.serverDao().getAllServers()

    suspend fun getServer(id: Long): ServerConfig? {
        return db.serverDao().getServerById(id).first()
    }

    suspend fun insertServer(server: ServerConfig): Long {
        return db.serverDao().insertServer(server)
    }

    suspend fun updateServer(server: ServerConfig) {
        val updated = server.copy(updatedAt = System.currentTimeMillis())
        db.serverDao().updateServer(updated)
    }

    suspend fun deleteServer(id: Long) {
        db.serverDao().deleteServerById(id)
    }

    suspend fun updateConnectionStats(id: Long) {
        db.serverDao().updateConnectionStats(id, System.currentTimeMillis())
    }

    // SSH Keys
    val allKeys: Flow<List<SSHKey>> = db.keyDao().getAllKeys()

    suspend fun getKey(id: Long): SSHKey? {
        return db.keyDao().getKeyById(id).first()
    }

    suspend fun insertKey(key: SSHKey): Long {
        return db.keyDao().insertKey(key)
    }

    suspend fun updateKey(key: SSHKey) {
        val updated = key.copy(updatedAt = System.currentTimeMillis())
        db.keyDao().updateKey(updated)
    }

    suspend fun deleteKey(id: Long) {
        db.keyDao().deleteKeyById(id)
    }
}
