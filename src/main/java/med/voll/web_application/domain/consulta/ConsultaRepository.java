package med.voll.web_application.domain.consulta;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    Page<Consulta> findAllByOrderByData(Pageable paginacao);

    @Query("""
            SELECT new med.voll.web_application.domain.consulta.DadosListagemConsulta(
                c.id, c.medico.nome, c.paciente.nome, c.data, c.medico.especialidade)
            FROM Consulta c
            WHERE c.medico.id = :id OR c.paciente.id = :id
            ORDER BY c.data
            """)
    Page<DadosListagemConsulta> buscarConsultas(Pageable paginacao, @Param("id") Long id);
}
