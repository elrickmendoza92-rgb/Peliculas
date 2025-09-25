package com.mx.ApiRestCinepolis.ApiRestCinepolis.service;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ApiRestCinepolis.ApiRestCinepolis.dao.PeliculasDao;
import com.mx.ApiRestCinepolis.ApiRestCinepolis.model.Peliculas;

@Service
public class PeliculaSevImp {
	
	@Autowired
	PeliculasDao peliculasDao;
	
	@Transactional(readOnly = true)
	public List<Peliculas> mostrar(){
		List<Peliculas> listaNueva = peliculasDao.findAll();
		return listaNueva;
	}
	
	@Transactional
	public boolean guardar(Peliculas pelicula) {
		boolean bandera = false;
		
		for (Peliculas e : mostrar()) {
			if (e.getNombre().equals(pelicula.getNombre())) {
				bandera = true;
				break;
			}
		}
		if (bandera == false) {
			peliculasDao.save(pelicula);
		}
		return bandera;
	}
	
	@Transactional(readOnly = true)
	public Peliculas buscarXid(Integer idPeli) {
		Peliculas peliculaEncontr = peliculasDao.findById(idPeli).orElseGet(null);
		
		return peliculaEncontr;
	}
	
	//Validar que el idPelicula exista
	@Transactional
	public boolean editar(Peliculas pelicula) {
		
		
		Peliculas peliculaEnco=buscarXid( pelicula.getIdPeli());
			
			if (peliculaEnco!=null) {
				peliculasDao.save(pelicula);
				return true;
			}else
				return false;
		}
	
	@Transactional
	public boolean eliminar(Integer idPelicula) {
		Peliculas peliculaEncontr = buscarXid(idPelicula);
		
		if (peliculaEncontr != null) {
			peliculasDao.deleteById(idPelicula);
			return true;
		}else
			return false;
	}
	
	@Transactional(readOnly = true)
	public List<Peliculas> buscarPorFecha(Date fecha){
			return peliculasDao.findByFechaLanz(fecha);
		}
	
	
	@Transactional(readOnly = true)
	public List<Peliculas> buscarXstock(Integer stock) {
		return peliculasDao.findByStock(stock);
	}
	
	
	@Transactional
	public boolean eliminarXnombre(String nombre) {
		List<Peliculas> peliculas = peliculasDao.findByNombre(nombre);
		
		if (peliculas.isEmpty()) {
			return false; //No hay que eliminar nada
		}
		
		peliculasDao.eliminaXnombre(nombre); //Se hizo la eliminacion
		return true;
	}
	
	

}
