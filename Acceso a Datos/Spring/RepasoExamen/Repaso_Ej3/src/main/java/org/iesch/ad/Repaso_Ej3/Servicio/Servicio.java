package org.iesch.ad.Repaso_Ej3.Servicio;


import org.iesch.ad.Repaso_Ej3.Modelo.Cliente;
import org.iesch.ad.Repaso_Ej3.Modelo.Coche;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class Servicio {


    public List<Cliente> clientesPorColor(String color) {

        return null;

    }

    public List<Cliente> clientesPorPrecioMayorQue(BigDecimal precio) {

        return null;

    }

    public List<Object> clientesConMasCoches() {

        return null;

    }

    public List<Coche> cochesConMenosRevisiones() {

        return null;

    }

    public List<Object> revisionesPorCoche() {

        return null;

    }

    public Optional<Cliente> clientePorMatricula(String matricula) {

        return null;

    }

    public Optional<Cliente> clientePorCodigoRevision(String codigo) {

        return null;

    }

    public Optional<Object> resumenPorCodigoRevision(String codigo) {

        return null;

    }
}
