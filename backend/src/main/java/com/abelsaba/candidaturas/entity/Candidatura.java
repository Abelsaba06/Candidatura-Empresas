package com.abelsaba.candidaturas.entity;
import com.abelsaba.candidaturas.EstadoCandidatura;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import java.time.Instant;
import java.time.LocalDate;


@Entity
@Table(name = "candidaturas")
public class Candidatura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String empresa;

    @Column(nullable = false)
    private String puesto;

    private String url;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoCandidatura estado = EstadoCandidatura.GUARDADA;

    private LocalDate fechaAplicacion;

    @Column(columnDefinition = "TEXT")
    private String notas;

    @Column(nullable = false, updatable = false)
    private Instant creadaEn;

    @Column(nullable = false)
    private Instant actualizadaEn;

    protected Candidatura() {
    }

    public Candidatura(String empresa, String puesto, String url, String descripcion,
                       EstadoCandidatura estado, LocalDate fechaAplicacion, String notas) {
        this.empresa = empresa;
        this.puesto = puesto;
        this.url = url;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaAplicacion = fechaAplicacion;
        this.notas = notas;
    }

    @PrePersist
    void alCrear() {
        creadaEn = Instant.now();
        actualizadaEn = creadaEn;
    }

    @PreUpdate
    void alActualizar() {
        actualizadaEn = Instant.now();
    }

    public Long getId() { 
        return id; 
    }
    public String getEmpresa() {
        return empresa; 
    }
    public String getPuesto(){
        return puesto; 
    }
    public String getUrl() { 
        return url; 
    }
    public String getDescripcion() { 
        return descripcion; 
    }
    public EstadoCandidatura getEstado() { 
        return estado; 
    }
    public LocalDate getFechaAplicacion() { 
        return fechaAplicacion; 
    }
    public String getNotas() { 
        return notas; 
    }
    public Instant getCreadaEn() { 
        return creadaEn; 
    }
    public Instant getActualizadaEn() { 
        return actualizadaEn; 
    }

    public void setEmpresa(String empresa) { 
        this.empresa = empresa; 
    }
    public void setPuesto(String puesto) { 
        this.puesto = puesto; 
    }
    public void setUrl(String url) { 
        this.url = url; 
    }
    public void setDescripcion(String descripcion) { 
        this.descripcion = descripcion; 
    }
    public void setEstado(EstadoCandidatura estado) { 
        this.estado = estado; 
    }
    public void setFechaAplicacion(LocalDate fechaAplicacion) { 
        this.fechaAplicacion = fechaAplicacion; 
    }
    public void setNotas(String notas) { 
        this.notas = notas; 
    }
}
