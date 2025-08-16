/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.ConexionBD;

import buzztube.Entities.Videos;
import buzztube.Entities.Usuarios;
import buzztube.Entities.Likes;
import buzztube.Entities.Visitas;
import buzztube.Modelo.Usuario;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;




public class Queries {
    
    private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("buzztube_jar_1.0-SNAPSHOTPU");
    private static EntityManager em = emf.createEntityManager();
    private static List<Videos> consulta;
    
    public static void insertVisita(Videos video, Usuarios u){
    
        Visitas visita = new Visitas();
        visita.setUserId(u);
        visita.setVideoId(video);
        em.getTransaction().begin();
        em.persist(visita);
        em.getTransaction().commit();
        close();
        
    }
    
    public static void insertLike(Videos video, Usuarios u){
    
        Likes like = new Likes();
        like.setUserId(u);
        like.setVideoId(video);
        em.getTransaction().begin();
        em.persist(like);
        em.getTransaction().commit();
        close();
    
    };
    
    public static void deleteLike(Videos video, Usuarios u){
    
    
        em.getTransaction().begin();
        Likes l;
        String jpql = "SELECT l FROM Likes l WHERE l.videoId = :idV AND l.userId = :idU";
        TypedQuery<Likes> query = em.createQuery(jpql, Likes.class);
        query.setParameter("idV", video);
        query.setParameter("idU", u);
        l = query.getSingleResult();
        em.remove(l);
        em.getTransaction().commit();
        close();
    
    };
    
    public static boolean userLiked(int uId, int vId){
    
        try {
            //Likes l = new Likes();
     
            
 
        em.getTransaction().begin();
        String jpql = "SELECT l FROM Likes l WHERE l.userId.idUser = :id AND l.videoId.idVideo = :idV";
        TypedQuery<Likes> query = em.createQuery(jpql, Likes.class);
        query.setParameter("id", Integer.valueOf(uId));
        query.setParameter("idV",Integer.valueOf(vId));
        List<Likes> like = query.getResultList();
        em.getTransaction().commit();
        close();
        if (!like.isEmpty()) {
                return true;
            } else {
                return false;
            }

        } catch (NoResultException e) {

            em.getTransaction().commit();
            close();
            return false;
            
            
        }
    
    }
    
    public static void insertUser(Usuarios u){
    
        em.getTransaction().begin();
        em.persist(u);
        em.getTransaction().commit();
        close();
    
    }
    
    public static void insertVideo(Videos v){
    
        em.getTransaction().begin();
        em.persist(v);
        em.getTransaction().commit();
        close();
        
    }
    
    public static Usuarios queryLoginUser(String nombre, String pass){
    
        em.getTransaction().begin();
        try {
        
        Usuarios user;
        String jpql = "SELECT u FROM Usuarios u WHERE u.nombre = :nombre AND u.pass = :contrasena";
        TypedQuery<Usuarios> query = em.createQuery(jpql, Usuarios.class);
        query.setParameter("nombre", nombre);
        query.setParameter("contrasena", pass);
        user = query.getSingleResult();
        
        em.getTransaction().commit();
        close();

        return user;
        
        } catch (NoResultException e) {

            em.getTransaction().commit();
            close();
            return null;
        }

    
    }
    
    public static List<Videos> queryVideos(){
    
        em.getTransaction().begin();
        TypedQuery<Videos> query = em.createQuery("SELECT v FROM Videos v", Videos.class);
        consulta = query.getResultList();
        em.getTransaction().commit();
        close();
        
        return consulta;
    
    }
    
    
    public static boolean existeEmail(String email){
    
        em.getTransaction().begin();
        
        try {

            TypedQuery<Usuarios> query = em.createQuery("SELECT u FROM Usuarios u WHERE u.correo = :correo", Usuarios.class);
            query.setParameter("correo", email);
            List<Usuarios> correo = query.getResultList();
            em.getTransaction().commit();
            close();
            if (correo.isEmpty()) {
                return false;
            } else {
                return true;
            }

        } catch (NoResultException e) {

            em.getTransaction().commit();
            close();
            return false;
            
            
        }

    }
    
    public static boolean existeUsername(String userName){
    
        List<Usuarios> user = new ArrayList<>();
        em.getTransaction().begin();
        
        try {

            
            TypedQuery<Usuarios> query = em.createQuery("SELECT u FROM Usuarios u WHERE u.nombre = :nombre", Usuarios.class);
            query.setParameter("nombre", userName);
            user = query.getResultList();
            em.getTransaction().commit();
            close();
            if (user.isEmpty()) {
                return false;
            } else {
                return true;
            }

        } catch (NoResultException e) {

            em.getTransaction().commit();
            close();
            return false;
            
            
        }

    }
    
    public static void setRecoveryCode(String code, String userEmail){
    
        em.getTransaction().begin();
        TypedQuery<Usuarios> query = em.createQuery("SELECT u FROM Usuarios u WHERE u.correo = :email", Usuarios.class);
        query.setParameter("email", userEmail);
        Usuarios user;
        try {
            user = query.getSingleResult();
        } catch (NoResultException e) {
            user = null;
        }

        if (user != null) {

            user.setPassrecovery(code);
            em.merge(user);

        }
        em.getTransaction().commit();
        close();
        
    }
    
    public static boolean validateCode(String code){
    
        List<Usuarios> user = new ArrayList<>();
        em.getTransaction().begin();
    

            
            TypedQuery<Usuarios> query = em.createQuery("SELECT u FROM Usuarios u WHERE u.passrecovery = :code", Usuarios.class);
            query.setParameter("code", code);
            user = query.getResultList();
            em.getTransaction().commit();
    
            if (user.isEmpty()) {
                close();
                return false;
            
            } else {
            
                close();
                return true;
                
            }
     
    
    }
    
    public static boolean changePass(String password, String userEmail) {
    
        em.getTransaction().begin();
        TypedQuery<Usuarios> query = em.createQuery("SELECT u FROM Usuarios u WHERE u.correo = :email", Usuarios.class);
        query.setParameter("email", userEmail);
        Usuarios user;
        try {
            user = query.getSingleResult();
        } catch (NoResultException e) {
            user = null;
            return false;
        }

        if (user != null) {

            user.setPassrecovery(null);
            user.setPass(password);
            em.merge(user);

        }
        em.getTransaction().commit();
        close();
        return false;
    
    }
    
    private static void close(){
    
        em.close();
        emf.close();
        emf = Persistence.createEntityManagerFactory("buzztube_jar_1.0-SNAPSHOTPU");
        em = emf.createEntityManager();
    
    }

}
