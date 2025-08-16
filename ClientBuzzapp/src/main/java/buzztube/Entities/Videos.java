/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.Entities;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author Jose
 */
@Entity
@Table(name = "videos")
@NamedQueries({
    @NamedQuery(name = "Videos.findAll", query = "SELECT v FROM Videos v"),
    @NamedQuery(name = "Videos.findByIdVideo", query = "SELECT v FROM Videos v WHERE v.idVideo = :idVideo"),
    @NamedQuery(name = "Videos.findByDuracion", query = "SELECT v FROM Videos v WHERE v.duracion = :duracion"),
    @NamedQuery(name = "Videos.findByFechaCarga", query = "SELECT v FROM Videos v WHERE v.fechaCarga = :fechaCarga"),
    @NamedQuery(name = "Videos.findByNumLikes", query = "SELECT v FROM Videos v WHERE v.numLikes = :numLikes"),
    @NamedQuery(name = "Videos.findByNumVisitas", query = "SELECT v FROM Videos v WHERE v.numVisitas = :numVisitas"),
    @NamedQuery(name = "Videos.findByTitulo", query = "SELECT v FROM Videos v WHERE v.titulo = :titulo"),
    @NamedQuery(name = "Videos.findByURLVideo", query = "SELECT v FROM Videos v WHERE v.uRLVideo = :uRLVideo"),
    @NamedQuery(name = "Videos.findByURLimagen", query = "SELECT v FROM Videos v WHERE v.uRLimagen = :uRLimagen")})
public class Videos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_video")
    private Integer idVideo;
    @Column(name = "Duracion")
    @Temporal(TemporalType.TIME)
    private Date duracion;
    @Basic(optional = false)
    @Column(name = "FechaCarga")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCarga;
    @Column(name = "num_likes")
    private Integer numLikes;
    @Column(name = "num_visitas")
    private Integer numVisitas;
    @Basic(optional = false)
    @Column(name = "titulo")
    private String titulo;
    @Basic(optional = false)
    @Column(name = "URLVideo")
    private String uRLVideo;
    @Basic(optional = false)
    @Column(name = "URLimagen")
    private String uRLimagen;
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_user")
    @ManyToOne
    private Usuarios idUsuario;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "videoId")
    private Collection<Likes> likesCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "videoId")
    private Collection<Visitas> visitasCollection;


    public Videos() {
        
        
    }

    public Videos(Integer idVideo) {
        this.idVideo = idVideo;
    }

    public Videos(Integer idVideo, Date fechaCarga, String titulo, String uRLVideo, String uRLimagen) {
        this.idVideo = idVideo;
        this.fechaCarga = fechaCarga;
        this.titulo = titulo;
        this.uRLVideo = uRLVideo;
        this.uRLimagen = uRLimagen;
    }

    public Integer getIdVideo() {
        return idVideo;
    }

    public void setIdVideo(Integer idVideo) {
        this.idVideo = idVideo;
    }

    public Date getDuracion() {
        return duracion;
    }

    public void setDuracion(Date duracion) {
        this.duracion = duracion;
    }

    public Date getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(Date fechaCarga) {
        this.fechaCarga = fechaCarga;
    }

    public Integer getNumLikes() {
        return numLikes;
    }

    public void setNumLikes(Integer numLikes) {
        this.numLikes = numLikes;
    }

    public Integer getNumVisitas() {
        return numVisitas;
    }

    public void setNumVisitas(Integer numVisitas) {
        this.numVisitas = numVisitas;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getURLVideo() {
        return uRLVideo;
    }

    public void setURLVideo(String uRLVideo) {
        this.uRLVideo = uRLVideo;
    }

    public String getURLimagen() {
        return uRLimagen;
    }

    public void setURLimagen(String uRLimagen) {
        this.uRLimagen = uRLimagen;
    }

    public Usuarios getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Usuarios idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Collection<Likes> getLikesCollection() {
        return likesCollection;
    }

    public void setLikesCollection(Collection<Likes> likesCollection) {
        this.likesCollection = likesCollection;
    }

    public Collection<Visitas> getVisitasCollection() {
        return visitasCollection;
    }

    public void setVisitasCollection(Collection<Visitas> visitasCollection) {
        this.visitasCollection = visitasCollection;
    }


    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idVideo != null ? idVideo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Videos)) {
            return false;
        }
        Videos other = (Videos) object;
        if ((this.idVideo == null && other.idVideo != null) || (this.idVideo != null && !this.idVideo.equals(other.idVideo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "buzztube.Entities.Videos[ idVideo=" + idVideo + " ]";
    }
    
}