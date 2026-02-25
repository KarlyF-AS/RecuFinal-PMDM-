package gz.dam.recufinal.data.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.recufinal.data.Entity.PuntosEntity;

@Dao
interface PuntosDAO {
    @Query("SELECT maxPoints FROM puntos WHERE id = 10")
    suspend fun getMaxPoints(): Int?

    @Query("SELECT descripcion FROM puntos;")
    suspend fun getdescripcion(): String?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPuntos(puntos:PuntosEntity)
}