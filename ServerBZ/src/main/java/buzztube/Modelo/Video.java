/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buzztube.Modelo;

import buzztube.Entities.Videos;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Jose
 */
public class Video implements Serializable{
    
    private Videos videoObject;
    private byte[] imagen;
    private byte[] video;

    public Video(Videos video) {
        
            this.videoObject = video;
            imagen = getArchivo(video.getURLimagen());
            this.video = getArchivo(video.getURLVideo());
        
    }

    public Videos getVideoObject() {
        return videoObject;
    }

    public void setVideoObject(Videos videoObject) {
        this.videoObject = videoObject;
    }

    public byte[] getImagen() {
        return imagen;
    }

    public void setImagen(byte[] imagen) {
        this.imagen = imagen;
    }
    
    public byte[] getVideo() {
        return video;
    }

    public void setVideo(byte[] video) {
        this.video = video;
    }
    
    private byte[] getArchivo(String url) {

        byte[] array;
        try {
            
            File file = new File(url);
            FileInputStream fis;
            fis = new FileInputStream(file);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                baos.write(buffer, 0, bytesRead);
            }
            array = baos.toByteArray();
            return array;
            
        } catch (IOException ex) {
            Logger.getLogger(Video.class.getName()).log(Level.SEVERE, null, ex);
            return null;
        }
        
        
    }
    
    
    
}
