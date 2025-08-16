
package buzztube.Modelo;

import buzztube.Entities.Usuarios;
import java.io.Serializable;

public class Usuario implements Serializable{
    
    private Usuarios usuarioObject;
    
    public Usuario(Usuarios u){
    
        usuarioObject = u;
    
    }

    public Usuarios getUsuarioObject() {
        return usuarioObject;
    }

    public void setUsuarioObject(Usuarios usuarioObject) {
        this.usuarioObject = usuarioObject;
    }
    
    
    
}
