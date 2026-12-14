package com.asierdalmau.chefscanner.data.remote

import com.asierdalmau.chefscanner.BuildConfig
import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient{
    // Aqui, en vez de escribir la URL y la Published key, las cogue de build.gradle.kts
    // y asi si publicamos el proyecto en github, nadie podra copiar las claves privadas
    val client = createSupabaseClient(
        supabaseUrl = BuildConfig.SUPABASE_URL,
        supabaseKey = BuildConfig.SUPABASE_ANON_KEY
    ) {
        // Con esto instalamos la base de datos de Postgrest y Auth,
        // el cual sera el sistema de autentificación
        install(Auth)
        install(Postgrest)
    }
}