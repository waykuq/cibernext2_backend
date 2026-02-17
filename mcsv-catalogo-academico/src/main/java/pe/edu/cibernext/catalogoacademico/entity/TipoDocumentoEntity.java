package pe.edu.cibernext.catalogoacademico.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Set;

@Getter
@Setter
@ToString(exclude = "documentos")
@EqualsAndHashCode(exclude = "documentos")
@Entity
@Table(name = "tipo_documento")
public class TipoDocumentoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    private String extension;

    // Relaciones .............................................................

    @OneToMany(mappedBy = "tipoDocumento", fetch = FetchType.LAZY)
    private Set<DocumentoEntity> documentos;
}