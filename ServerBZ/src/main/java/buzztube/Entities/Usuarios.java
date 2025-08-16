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
@Table(name = "usuarios")
@NamedQueries({
    @NamedQuery(name = "Usuarios.findAll", query = "SELECT u FROM Usuarios u"),
    @NamedQuery(name = "Usuarios.findByIdUser", query = "SELECT u FROM Usuarios u WHERE u.idUser = :idUser"),
    @NamedQuery(name = "Usuarios.findByCorreo", query = "SELECT u FROM Usuarios u WHERE u.correo = :correo"),
    @NamedQuery(name = "Usuarios.findByFechaRegistro", query = "SELECT u FROM Usuarios u WHERE u.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "Usuarios.findByNombre", query = "SELECT u FROM Usuarios u WHERE u.nombre = :nombre"),
    @NamedQuery(name = "Usuarios.findByNumFollowers", query = "SELECT u FROM Usuarios u WHERE u.numFollowers = :numFollowers"),
    @NamedQuery(name = "Usuarios.findByPass", query = "SELECT u FROM Usuarios u WHERE u.pass = :pass")})
public class Usuarios implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_user")
    private Integer idUser;
    @Basic(optional = false)
    @Column(name = "correo")
    private String correo;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "num_followers")
    private Integer numFollowers;
    @Basic(optional = false)
    @Column(name = "pass")
    private String pass;
    @Column(name = "passrecovery")
    private String passrecovery;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "followerUser")
    private Collection<Foll0ws> foll0wsCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "followedUser")
    private Collection<Foll0ws> foll0wsCollection1;
    @OneToMany(mappedBy = "idUsuario")
    private Collection<Videos> videosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Collection<Likes> likesCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "userId")
    private Collection<Visitas> visitasCollection;

    public Usuarios() {
    }

    public Usuarios(Integer idUser) {
        this.idUser = idUser;
    }
    
//    public Usuarios(int idUser) {
//        this.idUser = idUser;
//    }

    public Usuarios(Integer idUser, String correo, Date fechaRegistro, String nombre, String pass) {
        this.idUser = idUser;
        this.correo = correo;
        this.fechaRegistro = fechaRegistro;
        this.nombre = nombre;
        this.pass = pass;
    }
    
//    public Usuarios(int idUser, String correo, Date fechaRegistro, String nombre, String pass) {
//        this.idUser = idUser;
//        this.correo = correo;
//        this.fechaRegistro = fechaRegistro;
//        this.nombre = nombre;
//        this.pass = pass;
//    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }
    
//     public int getIdUser() {
//        return idUser;
//    }
//
//    public void setIdUser(int idUser) {
//        this.idUser = idUser;
//    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNumFollowers() {
        return numFollowers;
    }

    public void setNumFollowers(Integer numFollowers) {
        this.numFollowers = numFollowers;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
    
    public String getPassrecovery() {
        return passrecovery;
    }

    public void setPassrecovery(String passrecovery) {
        this.passrecovery = passrecovery;
    }

    public Collection<Foll0ws> getFoll0wsCollection() {
        return foll0wsCollection;
    }

    public void setFoll0wsCollection(Collection<Foll0ws> foll0wsCollection) {
        this.foll0wsCollection = foll0wsCollection;
    }

    public Collection<Foll0ws> getFoll0wsCollection1() {
        return foll0wsCollection1;
    }

    public void setFoll0wsCollection1(Collection<Foll0ws> foll0wsCollection1) {
        this.foll0wsCollection1 = foll0wsCollection1;
    }

    public Collection<Videos> getVideosCollection() {
        return videosCollection;
    }

    public void setVideosCollection(Collection<Videos> videosCollection) {
        this.videosCollection = videosCollection;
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
        hash += (idUser != null ? idUser.hashCode() : 0);
        return hash;
    }
    
//    @Override
//    public int hashCode() {
//        int hash = 0;
//        hash += idUser;
//        return hash;
//    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Usuarios)) {
            return false;
        }
        Usuarios other = (Usuarios) object;
        if ((this.idUser == null && other.idUser != null) || (this.idUser != null && !this.idUser.equals(other.idUser))) {
            return false;
        }
        return true;
    }
    
//    @Override
//public boolean equals(Object object) {
//    if (!(object instanceof Usuarios)) {
//        return false;
//    }
//    Usuarios other = (Usuarios) object;
//    return this.idUser == other.idUser;
//}
    
//    @Override
//public boolean equals(Object object) {
//    if (!(object instanceof Usuarios)) {
//        return false;
//    }
//    Usuarios other = (Usuarios) object;
//    return this.idUser == other.idUser;
//}
//
//@Override
//public int hashCode() {
//    int hash = 7;
//    hash = 31 * hash + this.idUser;
//    return hash;
//}

    @Override
    public String toString() {
        return "buzztube.Entities.Usuarios[ idUser=" + idUser + " ]";
    }
    
}
