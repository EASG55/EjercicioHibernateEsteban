package com.example.services;


import com.example.models.Producto;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import java.util.List;

/**
 * Servicio de acceso a datos para la entidad Producto.
 * Implementa CRUD completo y consultas HQL avanzadas.
 */

public class ProductoService {
    /**
     * Crea un nuevo producto en la base de datos.
     * @param p Producto a persistir (no nulo)
     */
    public void crear(Producto p) {
        if (p == null) throw new IllegalArgumentException("Producto no puede ser null");
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            s.beginTransaction();
            s.persist(p);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            throw new RuntimeException("Error al crear producto: " + e.getMessage(), e);
        } finally { s.close(); }
    }

    /**
     * Obtiene un producto por su id.
     * @param id Identificador del producto
     * @return Producto encontrado o null si no existe
     */
    public Producto obtenerPorId(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try { return s.get(Producto.class, id); }
        finally { s.close(); }
    }

    /**
     * Devuelve todos los productos almacenados.
     * @return Lista de productos
     */
    public List<Producto> obtenerTodos() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try { return s.createQuery("FROM Producto", Producto.class).list(); }
        finally { s.close(); }
    }

    /**
     * Actualiza un producto existente usando merge.
     * @param p Producto con cambios (debe tener id válido)
     */
    public void actualizar(Producto p) {
        if (p == null) throw new IllegalArgumentException("Producto no puede ser null");
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            s.beginTransaction();
            s.merge(p);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            throw new RuntimeException("Error al actualizar producto: " + e.getMessage(), e);
        } finally { s.close(); }
    }

    /**
     * Elimina un producto por ID si existe.
     * @param id Identificador del producto
     */
    public void eliminar(int id) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            s.beginTransaction();
            Producto p = s.get(Producto.class, id);
            if (p != null) s.remove(p);
            s.getTransaction().commit();
        } catch (Exception e) {
            s.getTransaction().rollback();
            throw new RuntimeException("Error al eliminar producto: " + e.getMessage(), e);
        } finally { s.close(); }
    }

    /**
     * Consulta HQL con filtro por precio mínimo.
     * @param min Precio mínimo
     * @return Productos con precio mayor al indicado
     */
    public List<Producto> buscarPorPrecio(double min) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            return s.createQuery("FROM Producto WHERE precio > :p", Producto.class)
                    .setParameter("p", min)
                    .list();
        } finally { s.close(); }
    }

    /**
     * Consulta HQL de agregación para contar productos.
     * @return Cantidad total de productos
     */
    public long contarProductos() {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            return s.createQuery("SELECT COUNT(p) FROM Producto p", Long.class).uniqueResult();
        } finally { s.close(); }
    }

    /**
     * Consulta HQL con búsqueda parcial por nombre (case-insensitive).
     * @param texto Fragmento de nombre a buscar
     * @return Productos cuyo nombre contiene el texto
     */
    public List<Producto> buscarPorNombre(String texto) {
        Session s = HibernateUtil.getSessionFactory().openSession();
        try {
            return s.createQuery("FROM Producto WHERE LOWER(nombre) LIKE :t", Producto.class)
                    .setParameter("t", "%" + texto.toLowerCase() + "%")
                    .list();
        } finally { s.close(); }
    }
}