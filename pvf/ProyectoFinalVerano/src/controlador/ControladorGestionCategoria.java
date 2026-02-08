/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import excepciones.ExceptionCategoriaExistente;
import excepciones.ExceptionCategoriaNoEncontrada;
import java.util.ArrayList;
import modelado.Categoria;


public class ControladorGestionCategoria {
    private ArrayList<Categoria> listaCategorias;

    public ControladorGestionCategoria(){
        this.listaCategorias = singleton.Singleton.getINSTANCIA().getCategorias();
    }

    public ArrayList<Categoria> getListaCategorias() {
        return listaCategorias;
    }
    
   
     
    public Categoria buscarCategoria(String nombre){
        for (int i = 0; i < listaCategorias.size(); i++) {
            if (listaCategorias.get(i).getNombre().equals(nombre)) {
                return listaCategorias.get(i);
            }
        }
        return null;
    }
    
    public void guardarCategoria(Categoria categoria) throws ExceptionCategoriaExistente{
        Categoria aux = buscarCategoria(categoria.getNombre());
        if(aux==null){
            listaCategorias.add(categoria);
            singleton.Singleton.getINSTANCIA().escribirCategorias();
        }else{
            throw new ExceptionCategoriaExistente();
        }
    }
    
    public void eliminarCategoria(String nombre)throws ExceptionCategoriaNoEncontrada{
        Categoria aux = buscarCategoria(nombre);
        if(aux!=null){
            for (int i = 0; i < listaCategorias.size(); i++){
               Categoria categoria = listaCategorias.get(i);
                if(categoria.getNombre().equals(aux.getNombre())){
                    listaCategorias.remove(aux);
                    singleton.Singleton.getINSTANCIA().escribirCategorias();
                }
            }
        }else{
            throw new ExceptionCategoriaNoEncontrada();
        }
    }
    
    public void editarCategoria(Categoria categoria)throws ExceptionCategoriaNoEncontrada{
            Categoria aux = buscarCategoria(categoria.getNombre());
        if(aux!=null){
            aux.setDescripcion(categoria.getDescripcion());
            singleton.Singleton.getINSTANCIA().escribirCategorias();
        }else{
            throw new ExceptionCategoriaNoEncontrada();
        }
         
    }
}
