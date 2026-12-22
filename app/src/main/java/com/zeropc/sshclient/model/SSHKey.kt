package com.zeropc.sshclient.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ssh_keys")
data class SSHKey(
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0,
    var name: String = "",
    var keyType: KeyType = KeyType.ED25519,
    var privateKey: String = "", // Encrypted
    var publicKey: String = "",
    var fingerprint: String = "",
    var passphrase: String = "", // Encrypted, empty if no passphrase
    var createdAt: Long = System.currentTimeMillis(),
    var updatedAt: Long = System.currentTimeMillis(),
    var source: KeySource = KeySource.IMPORTED
)
enum class KeyType {
    RSA,
    ED25519,
    ECDSA,
    DSA
}
enum class KeySource {
    GENERATED,
    IMPORTED
}