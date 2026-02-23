import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.bertin.Users.User;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestUsuarios {

    List<User> usuarios = new ArrayList<>();

    @BeforeEach
    public void crearLista(){
        User user1 = new User("Bertin",29);
        User user2 = new User();
        user2.setNombre("Frida");
        user2.setEdad(26);

        System.out.println("Creacion de usuarios");
        System.out.println(user1);
        System.out.println(user2);


        usuarios.add(user1);
        usuarios.add(user2);

        System.out.println("\nLista de usuarios");
        System.out.println(usuarios);
    }

    @Test
    public void verificacionUsuarioNombre(){
        //Prueba
        User user3 = new User("Bertin",10);
        assertEquals(user3.getNombre(),usuarios.get(0).getNombre());
    }

    @Test
    public void verificacionUsuarioEdad(){
        //Prueba
        User user3 = new User("Bertin",10);
        System.out.println(user3);
        assertNotEquals(user3.getEdad(),usuarios.get(0).getEdad());
    }
}
