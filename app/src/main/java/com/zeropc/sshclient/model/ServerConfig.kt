package com.zeropc.sshclient.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import kotlinx.serialization.Serializable

@Entity(tableName = "servers")
@Serializable
@TypeConverters(Converters::class)
data class ServerConfig(
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0,
    var name: String = "",
    var host: String = "",
    var port: Int = 22,
    var username: String = "",
    var authType: AuthType = AuthType.PASSWORD,
    var password: String = "",
    var keyId: Long? = null,
    var keyPassphrase: String = "",
    var keepAliveInterval: Int = 30,
    var timeout: Int = 10,
    var terminalType: String = "xterm-256color",
    var charset: String = "UTF-8",
    var fontSize: Float = 14f,
    var colorScheme: String = "default",
    var startDirectory: String = "~",
    var environmentVariables: String = "",
    var portForwards: String = "", // JSON array of PortForward
    var createdAt: Long = System.currentTimeMillis(),
    var updatedAt: Long = System.currentTimeMillis(),
    var lastConnectedAt: Long = 0,
    var connectionCount: Int = 0
)

@Serializable
enum class AuthType {
    PASSWORD,
    PUBLIC_KEY,
    KEYBOARD_INTERACTIVE
}

@Serializable
data class PortForward(
    val type: ForwardType = ForwardType.LOCAL,
    val localPort: Int = 0,
    val remoteHost: String = "",
    val remotePort: Int = 0,
    val description: String = ""
)

@Serializable
enum class ForwardType {
    LOCAL,
    REMOTE,
    DYNAMIC
}
