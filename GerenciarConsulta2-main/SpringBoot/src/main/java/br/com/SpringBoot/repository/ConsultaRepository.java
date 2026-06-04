package br.com.SpringBoot.repository;

import br.com.SpringBoot.model.Consulta;
import br.com.SpringBoot.enums.StatusConsulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    boolean existsByMedicoIdAndDataConsultaAndHoraConsultaAndStatus(
            Integer medicoId,
            LocalDate dataConsulta,
            LocalTime horaConsulta,
            StatusConsulta status
    );

    List<Consulta> findByClienteId(Integer idCliente);

    List<Consulta> findByMedicoId(Integer idMedico);

    List<Consulta> findByDataConsulta(LocalDate dataConsulta);
}