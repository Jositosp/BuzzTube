/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.Entities;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;



/**
 *
 * @author Jose
 */
@Entity
@Table(name = "foll0ws")
@NamedQueries({
    @NamedQuery(name = "Foll0ws.findAll", query = "SELECT f FROM Foll0ws f"),
    @NamedQuery(name = "Foll0ws.findByIdFollow", query = "SELECT f FROM Foll0ws f WHERE f.idFollow = :idFollow")})
public class Foll0ws implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_follow")
    private Integer idFollow;
    @JoinColumn(name = "follower_user", referencedColumnName = "id_user")
    @ManyToOne(optional = false)
    private Usuarios followerUser;
    @JoinColumn(name = "followed_user", referencedColumnName = "id_user")
    @ManyToOne(optional = false)
    private Usuarios followedUser;

    public Foll0ws() {
    }

    public Foll0ws(Integer idFollow) {
        this.idFollow = idFollow;
    }

    public Integer getIdFollow() {
        return idFollow;
    }

    public void setIdFollow(Integer idFollow) {
        this.idFollow = idFollow;
    }

    public Usuarios getFollowerUser() {
        return followerUser;
    }

    public void setFollowerUser(Usuarios followerUser) {
        this.followerUser = followerUser;
    }

    public Usuarios getFollowedUser() {
        return followedUser;
    }

    public void setFollowedUser(Usuarios followedUser) {
        this.followedUser = followedUser;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFollow != null ? idFollow.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Foll0ws)) {
            return false;
        }
        Foll0ws other = (Foll0ws) object;
        if ((this.idFollow == null && other.idFollow != null) || (this.idFollow != null && !this.idFollow.equals(other.idFollow))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "buzztube.Entities.Foll0ws[ idFollow=" + idFollow + " ]";
    }
    
}
