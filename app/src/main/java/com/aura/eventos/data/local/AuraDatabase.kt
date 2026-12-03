package com.aura.eventos.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

/**
 * [AURA DATABASE] Configuración de la base de datos local Room (aura.db) para persistencia offline.
 */
@Database(entities = [EvidenceEntity::class], version = 1, exportSchema = false)
abstract class AuraDatabase : RoomDatabase() {
    abstract fun evidenceDao(): EvidenceDao
}
