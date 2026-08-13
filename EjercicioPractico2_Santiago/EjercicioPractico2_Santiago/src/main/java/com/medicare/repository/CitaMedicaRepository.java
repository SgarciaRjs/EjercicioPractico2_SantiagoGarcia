package com.medicare.repository;

import com.medicare.domain.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CitaMedicaRepository extends JpaRepository<CitaMedica, Long> {

    List<CitaMedica> findByActiva(boolean activa);

    @Query("SELECT c FROM CitaMedica c WHERE c.fechaCita BETWEEN :desde AND :hasta ORDER BY c.fechaCita ASC")
    List<CitaMedica> findByRangoFechas(@Param("desde") LocalDateTime desde,
                                       @Param("hasta") LocalDateTime hasta);

    @Query("SELECT c FROM CitaMedica c WHERE LOWER(c.especialidad) LIKE LOWER(CONCAT('%', :especialidad, '%')) ORDER BY c.especialidad ASC")
    List<CitaMedica> findByEspecialidadContaining(@Param("especialidad") String especialidad);

    @Query("SELECT COUNT(c) FROM CitaMedica c WHERE c.activa = true")
    long contarCitasActivas();

    List<CitaMedica> findByNombrePacienteContainingIgnoreCase(String nombrePaciente);
}
