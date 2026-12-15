package ejerciciosparalacasa12.usuarioduplicado.modulo;

import java.util.ArrayList;

public class RegistroUsuarios {

    private ArrayList<Usuario> usuarios;

    public RegistroUsuarios() {
        usuarios = new ArrayList<>();
    }

    public void agregarUsuario(Usuario usuario)
            throws UsuarioDuplicadoException, CorreoDuplicadoException {

        if (usuario == null) {
            throw new IllegalArgumentException(
                    "El usuario no puede ser nulo");
        }

        for (Usuario u : usuarios) {

            if (u.getUsername().equals(usuario.getUsername())) {
                throw new UsuarioDuplicadoException(
                        "El username ya esta registrado");
            }

            if (u.getCorreo().equals(usuario.getCorreo())) {
                throw new CorreoDuplicadoException(
                        "El correo ya esta registrado");
            }
        }

        usuarios.add(usuario);
    }

    public Usuario buscar(String username) {

        for (Usuario u : usuarios) {

            if (u.getUsername().equals(username)) {
                return u;
            }
        }

        return null;
    }

    public int cantidadUsuarios() {
        return usuarios.size();
    }
}
