package com.zeropc.sshclient.model

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.serialization.json.Json

class Converters {
    private val gson = Gson()
    private val json = Json { ignoreUnknownKeys = true }

    @TypeConverter
    fun fromPortForwardList(value: String?): List<PortForward> {
        if (value.isNullOrBlank()) return emptyList()
        val type = object : TypeToken<List<PortForward>>() {}.type
        return gson.fromJson(value, type)
    }

    @TypeConverter
    fun toPortForwardList(list: List<PortForward>): String {
        return gson.toJson(list)
    }

    @TypeConverter
    fun fromAuthType(value: String?): AuthType {
        return value?.let { AuthType.valueOf(it) } ?: AuthType.PASSWORD
    }

    @TypeConverter
    fun toAuthType(type: AuthType): String {
        return type.name
    }

    @TypeConverter
    fun fromKeyType(value: String?): KeyType {
        return value?.let { KeyType.valueOf(it) } ?: KeyType.ED25519
    }

    @TypeConverter
    fun toKeyType(type: KeyType): String {
        return type.name
    }

    @TypeConverter
    fun fromKeySource(value: String?): KeySource {
        return value?.let { KeySource.valueOf(it) } ?: KeySource.IMPORTED
    }

    @TypeConverter
    fun toKeySource(source: KeySource): String {
        return source.name
    }
}
