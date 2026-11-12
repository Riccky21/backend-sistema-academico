package com.empresa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.empresa.entity.DataCatalogo;
import com.empresa.service.DataCatalogoService;
import com.empresa.util.AppSettings;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/util")
@RequiredArgsConstructor
@CrossOrigin(AppSettings.URL_CROSS_ORIGIN)
public class UtilController {

	private final DataCatalogoService dataCatalogoService;

	@GetMapping("/listaNivelAcademico")
	@ResponseBody
	public List<DataCatalogo> listaNivelAcademico() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_01_NIVEL_ACADEMICO);
	}

	@GetMapping("/listaPeriodoAcademico")
	@ResponseBody
	public List<DataCatalogo> listaPeriodoAcademico() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_02_PERIODO_ACADEMICO);
	}

	@GetMapping("/listaEstadoDeMatricula")
	@ResponseBody
	public List<DataCatalogo> listaEstadoDeMatricula() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_03_ESTADO_DE_MATRICULA);
	}

	@GetMapping("/listaTurno")
	@ResponseBody
	public List<DataCatalogo> listaTurno() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_05_TURNO);
	}

	@GetMapping("/listaAreaDeCurso")
	@ResponseBody
	public List<DataCatalogo> listaAreaDeCurso() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_06_AREA_DE_CURSO);
	}

	@GetMapping("/listaCarrera")
	@ResponseBody
	public List<DataCatalogo> listaCarrera() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_07_CARRERA);
	}

	@GetMapping("/listaDedicacion")
	@ResponseBody
	public List<DataCatalogo> listaDedicacion() {
		return dataCatalogoService.listaDataCatalogo(AppSettings.CATALOGO_08_DEDICACION);
	}
}