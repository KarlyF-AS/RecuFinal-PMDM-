package gz.dam.recufinal.data.DAO;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example
import com.example.RecuFinal.data.Entity.PuntosEntity;

@Dao
interface PuntosDAO {
    @Query("SELECT maxPoints FROM puntos WHERE id = 10")
    suspend fun getMaxPoints(): Int?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPuntos(puntos:PuntosEntity)
}