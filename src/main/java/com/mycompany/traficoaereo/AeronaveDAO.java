
package com.mycompany.traficoaereo;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AeronaveDAO {
    
    public void guardar(Aeronave avion) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction t = null;
        try  {
            t = session.beginTransaction();
            session.merge(avion);
            t.commit();
        } catch (Exception e) {
            if (t != null) t.rollback();
            e.printStackTrace();
        }
    }
    
    public Aeronave buscar(Long id){
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.get(Aeronave.class, id);
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }    
    
    public void eliminar(Long id){
        Transaction t = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            t = session.beginTransaction();
            Aeronave avion = session.get(Aeronave.class, id);
            if(avion != null){
                session.remove(avion);
                t.commit();
                System.out.println("Avión eliminado");
            }
        }catch(Exception e){
            if(t != null) t.rollback();
            e.printStackTrace();
        }
    }
    
    public void editar(Aeronave avion){
        Transaction t = null;
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            t = session.beginTransaction();
            
            session.merge(avion);
            t.commit();
            
            System.out.println("Avión actualizado correctamente");
        }catch(Exception e){
            if(t != null) t.rollback();
            e.printStackTrace();
        }
    }
    
    public List<Aeronave> Listar(){
        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.createQuery("from Aeronave", Aeronave.class).list();
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
