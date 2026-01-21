package com.example.services;

import com.example.models.Usuario;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import java.util.List;

/**
 * Servicio de acceso a datos para la entidad Usuario.
 * Implementa CRUD completo con manejo de transacciones y excepciones.
 */
public class UsuarioService {

    /**
     * Crea un nuevo usuario en la base de datos.
     * @param u Usuario a persistir (no nulo)
     */
    public void crear(Usuario u) {
        if (u == null) throw new IllegalArgumentException("Usuario no puede ser null");
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            s.beginTransaction();
            s.persist(u);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            throw new RuntimeException("Error al crear usuario: " + e.getMessage(), e);
        } finally { s.close(); }
    }

    /**
     * Obtiene un usuario por su id.
     * @param id Identificador del usuario
     * @return Usuario encontrado o null si no existe
     */
    public Usuario obtenerPorId(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try { return s.get(Usuario.class, id); }
        finally { s.close(); }
    }

    /**
     * Devuelve todos los usuarios almacenados.
     * @return Lista de usuarios
     */
    public List<Usuario> obtenerTodos() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try { return s.createQuery("FROM Usuario", Usuario.class).list(); }
        finally { s.close(); }
    }

    /**
     * Actualiza un usuario existente usando merge.
     * @param u Usuario con cambios (debe tener id válido)
     */
    public void actualizar(Usuario u) {
        if (u == null) throw new IllegalArgumentException("Usuario no puede ser null");
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            s.beginTransaction();
            s.merge(u);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            throw new RuntimeException("Error al actualizar usuario: " + e.getMessage(), e);
        } finally { s.close(); }
    }

    /**
     * Elimina un usuario por ID si existe.
     * @param id Identificador del usuario
     */
    public void eliminar(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            s.beginTransaction();
            Usuario u = s.get(Usuario.class, id);
            if (u != null) s.remove(u);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            throw new RuntimeException("Error al eliminar usuario: " + e.getMessage(), e);
        } finally { s.close(); }
    }
}