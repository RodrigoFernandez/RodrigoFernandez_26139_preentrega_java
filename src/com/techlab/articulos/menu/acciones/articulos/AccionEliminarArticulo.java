package com.techlab.articulos.menu.acciones.articulos;

import com.techlab.articulos.menu.Menu;
import com.techlab.articulos.menu.acciones.AbstractAccion;
import com.techlab.articulos.utils.ConsolaUtils;

public class AccionEliminarArticulo extends AbstractAccion {

    public AccionEliminarArticulo(Menu menu) {
        super(menu);
    }

    @Override
    public void ejecutar() {
        ConsolaUtils.limpiarConsola();

        System.out.println(ConsolaUtils.formatearTitulo("Eliminar artículo por código"));
        int codigo = this.leerEntero("Ingrese código de artículo: ");

        if(this.getMenu().getRepositorioArticulos().eliminar(codigo)){
            System.out.println("\nArtículo eliminado con éxito. Con código: " + codigo);
        } else {
            System.out.println("\nNo se encontró un artículo con el código proporcionado (" + codigo + ").");
        }

        this.esperarEnterParaContinuar();
    }

}
