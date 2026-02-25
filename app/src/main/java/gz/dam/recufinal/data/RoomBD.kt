package gz.dam.recufinal.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.recufinal.data.DAO.PuntosDAO
import com.example.recufinal.data.Entity.PuntosEntity
import kotlin.jvm.java

class RoomBD {
    @Database(entities = [PuntosEntity::class], version = 1)
    abstract class RoomDB : RoomDatabase() {

        abstract fun puntosDAO(): PuntosDAO

        companion object {
            @Volatile
            private var INSTANCE: RoomDB? = null

            fun getDatabase(context: Context): RoomDB {
                return INSTANCE ?: synchronized(this) {
                    val instance = Room.databaseBuilder(
                        context.applicationContext,
                        RoomDB::class.java,
                        "puntos_database"
                    ).build()
                    INSTANCE = instance
                    instance
                }
            }
        }
    }
}