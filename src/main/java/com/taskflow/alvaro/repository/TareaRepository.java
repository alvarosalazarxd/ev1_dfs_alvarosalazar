package com.taskflow.alvaro.repository;


import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.taskflow.alvaro.model.Tarea;

@Repository
public class TareaRepository {

    private TareaRepository TareaRepository;

    private List<Tarea> listaTarea = new ArrayList<>();

    private TareaRepository(){
        listaTarea.add(new Tarea(null, null, null, null, null, null, null));
        listaTarea.add(new Tarea(null, null, null, null, null, null, null));
        listaTarea.add(new Tarea(null, null, null, null, null, null, null));
        listaTarea.add(new Tarea(null, null, null, null, null, null, null));
        
    }

    public List<Tarea> obtenerTarea(){
        return listaTarea;
    }

    public Tarea buscarPorId(Long id){
        for(Tarea t: listaTarea){
            if(t.getId() == id){
                return t;
            }
        }
        return null;
    }

    public Tarea buscarPorNombre(String nombre){
        for(Tarea t: listaTarea){
            if(t.getNombre().equalsIgnoreCase(nombre)){
                return t;
            }
        }
        return null;
    }

    public Tarea buscarPorTarea(String tarea){
        for(Tarea t: listaTarea){
            if(t.getTarea().equalsIgnoreCase(tarea)){
                return t;
            }
        }
        return null;
    }
    public Tarea buscarPorEmail(String email){
        for(Tarea t: listaTarea){
            if(t.getTarea().equalsIgnoreCase(email)){
                return t;
            }
        }
        return null;
    }
    public Tarea buscarPorTelefono(String telefono){
        for(Tarea t: listaTarea){
            if(t.getTarea().equalsIgnoreCase(telefono)){
                return t;
            }
        }
        return null;
    }
    public Tarea actualizar(Tarea tarea){
        for(int i = 0; i < listaTarea.size(); i++){
            if(listaTarea.get(i).getId()==tarea.getId()){
                listaTarea.set(i, tarea);
                return tarea;
            }
        }
        return null;
    }
    public void eliminar(int id){
        listaTarea.removeIf(t -> t.getId()== id);
    }
    public Tarea guardar(Tarea tarea){
        listaTarea.add(tarea);
        return tarea;
    }
    public int totalTarea(){
        return TareaRepository.totalTarea();
    }
    
}
