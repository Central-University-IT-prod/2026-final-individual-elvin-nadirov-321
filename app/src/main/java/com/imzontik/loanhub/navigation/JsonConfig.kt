package com.imzontik.loanhub.navigation

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.TypeAdapter
import com.google.gson.stream.JsonReader
import com.google.gson.stream.JsonToken
import com.google.gson.stream.JsonWriter
import java.time.LocalDate

// Было сгенерировано с помощью AI
private class LocalDateTypeAdapter : TypeAdapter<LocalDate>() {
    override fun write(out: JsonWriter, value: LocalDate?) {
        if (value == null) {
            out.nullValue()
        } else {
            out.value(value.toString())
        }
    }

    override fun read(reader: JsonReader): LocalDate? {
        return when (reader.peek()) {
            JsonToken.NULL -> {
                reader.nextNull()
                null
            }
            else -> LocalDate.parse(reader.nextString())
        }
    }
}

val navigationGson: Gson = GsonBuilder()
    .registerTypeAdapter(LocalDate::class.java, LocalDateTypeAdapter())
    .create()
