package com.mx.ApiRestCinepolis.ApiRestCinepolis.dao;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepolis.ApiRestCinepolis.model.Peliculas;

public interface PeliculasDao extends JpaRepository<Peliculas, Integer>{
	
	//Buscar por FECHA_LANZ
	List<Peliculas> findByFechaLanz(Date fechaLanz);
	
	//Buscar por STOCK
	List<Peliculas> findByStock(Integer stock);
	
	
	//Eliminar por nombre de la pelicula
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM PELICULAS WHERE NOMBRE = :NOMBRE", nativeQuery = true)
	public void eliminaXnombre(@Param("NOMBRE") String nombre);
	
	//Valida antes de eliminar
	List<Peliculas> findByNombre(String nombre);

}
