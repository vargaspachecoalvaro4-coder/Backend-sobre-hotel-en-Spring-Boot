package com.alvaro.demo.service;

import com.alvaro.demo.dto.HuespedRequest;
import com.alvaro.demo.exception.RecursoNoEncontradoException;
import com.alvaro.demo.exception.ReglaNegocioException;
import com.alvaro.demo.model.Huesped;
import com.alvaro.demo.repository.HuespedRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class HuespedService {

    private final HuespedRepository repository;

    public HuespedService(HuespedRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Huesped> listar() {
        return repository.findAll(Sort.by("id"));
    }

    @Transactional(readOnly = true)
    public Huesped obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un huésped con id " + id));
    }

    @Transactional
    public Huesped crear(HuespedRequest datos) {
        validarHoras(datos);
        Huesped huesped = new Huesped();
        copiarDatos(datos, huesped);
        return repository.save(huesped);
    }

    @Transactional
    public Huesped actualizar(Long id, HuespedRequest datos) {
        validarHoras(datos);
        Huesped huesped = obtener(id);
        copiarDatos(datos, huesped);
        return repository.save(huesped);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    // Misma regla que ya valida el formulario de React
    private void validarHoras(HuespedRequest datos) {
        if (!datos.horaSalida().isAfter(datos.horaIngreso())) {
            throw new ReglaNegocioException("horaSalida", "La salida debe ser posterior al ingreso");
        }
    }

    private void copiarDatos(HuespedRequest datos, Huesped huesped) {
        huesped.setNombres(datos.nombres().trim());
        huesped.setApellidos(datos.apellidos().trim());
        huesped.setDni(datos.dni());
        huesped.setPrecio(datos.precio());
        huesped.setHoraIngreso(datos.horaIngreso());
        huesped.setHoraSalida(datos.horaSalida());
    }
}
