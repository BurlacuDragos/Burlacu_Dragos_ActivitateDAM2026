package com.example.modulul9;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface DispozitivDao {

    @Insert
    long insert(DispozitivAudio dispozitiv);

    @Query("SELECT * FROM dispozitive_audio")
    List<DispozitivAudio> getAll();

    @Query("SELECT * FROM dispozitive_audio WHERE marca = :marcaCautata LIMIT 1")
    DispozitivAudio getByMarca(String marcaCautata);

    @Update
    int update(DispozitivAudio dispozitiv);

    @Delete
    int delete(DispozitivAudio dispozitiv);

    @Query("DELETE FROM dispozitive_audio WHERE pret > :pretMaxim")
    int deleteByPretMaiMare(float pretMaxim);
}