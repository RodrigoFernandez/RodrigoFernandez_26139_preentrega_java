package com.techlab.articulos.menu.acciones.articulos;

import com.techlab.articulos.enums.TipoArticulo;
import com.techlab.articulos.menu.Menu;
import com.techlab.articulos.menu.acciones.AbstractAccion;
import com.techlab.articulos.model.Articulo;
import com.techlab.articulos.model.ArticuloAlimenticio;
import com.techlab.articulos.model.ArticuloElectronico;
import com.techlab.articulos.model.Categoria;
import com.techlab.articulos.utils.ConsolaUtils;
import com.techlab.articulos.utils.Validaciones;

public class AccionModificarArticulo extends AbstractAccion {

    public AccionModificarArticulo(Menu menu) {
        super(menu);
    }

    @Override
    protected String leerTexto(String mensaje) {
        boolean continuoPidiendoIngreso = true;
        String texto = "";

        do {
            System.out.print(mensaje);
            texto = this.getMenu().getScanner().nextLine().trim();

            if(!Validaciones.validarTextoNoVacio(texto)){
                System.out.println("El texto no puede estar vacío. Por favor, ingrese un valor válido.");
            } else {
                continuoPidiendoIngreso = false;
            }
        } while (continuoPidiendoIngreso);

        return texto;
    }
    
    protected Double leerPrecio(String mensaje) {
        Double precio = Double.valueOf(-1);
        boolean ingresoValido = false;

        do {
            precio = this.leerDouble(mensaje);
            
            if (Validaciones.validarNoNegativo(precio)) {
                ingresoValido = true;
            } else {
                System.out.println("El precio no puede ser negativo. Por favor, ingrese un valor válido.");
            }
            
        } while (!ingresoValido);

        return precio;
    }

    protected Categoria leerCategoria(String mensaje) {
        boolean ingresoValido = false;
        Categoria categoria = null;

        do {
            Integer codigo = this.leerEntero(mensaje);

            categoria = this.getMenu().getRepositorioCategorias().buscarPorCodigo(codigo);
            if(categoria == null){
                System.out.println("Categoría no encontrada. Por favor, ingrese un código de categoría válido.");
            } else {
                ingresoValido = true;
            }
            
        } while (!ingresoValido);

        return categoria;
    }

    protected Integer leerGarantia(String mensaje) {
        Integer garantia = -1;
        boolean ingresoValido = false;

        do {
            garantia = this.leerEntero(mensaje);
            
            if (Validaciones.validarNoNegativo(garantia)) {
                ingresoValido = true;
            } else {
                System.out.println("La garantía no puede ser negativa. Por favor, ingrese un valor válido.");
            }
            
        } while (!ingresoValido);

        return garantia;
    }

     protected Integer leerDiasVencimiento(String mensaje) {
        Integer diasVencimiento = -1;
        boolean ingresoValido = false;

        do {
            diasVencimiento = this.leerEntero(mensaje);
            
            if (Validaciones.validarNoNegativo(diasVencimiento)) {
                ingresoValido = true;
            } else {
                System.out.println("Los días de vencimiento no pueden ser negativos. Por favor, ingrese un valor válido.");
            }
            
        } while (!ingresoValido);

        return diasVencimiento;
    }

    @Override
    public void ejecutar() {
        ConsolaUtils.limpiarConsola();

        System.out.println(ConsolaUtils.formatearTitulo("Modificar artículo por código"));
        int codigo = this.leerEntero("Ingrese código de artículo: ");

        Articulo articulo = this.getMenu().getRepositorioArticulos().buscarPorCodigo(codigo);

        if(articulo != null){
            System.out.println("\nArtículo encontrado:");
            System.out.printf("Código: %d (%s)%n", articulo.getCodigo(), articulo.getTipoArticulo());
            String nombre = this.leerTexto("Nombre (" + articulo.getNombre() + "): ");
            Double precio = this.leerPrecio("Precio (" + articulo.getPrecio() + "): ");
            Categoria categoria = this.leerCategoria("Categoría (" + articulo.getCategoria().getCodigo() + "-" + articulo.getCategoria().getNombre() + ", ingrese código): ");

            articulo.setNombre(nombre);
            articulo.setPrecio(precio);
            articulo.setCategoria(categoria);

            if(TipoArticulo.ALIMENTICIO.getDescripcion().equals(articulo.getTipoArticulo())){
                Integer diasVencimiento = this.leerDiasVencimiento("Días de vencimiento (" + articulo.getDetalleEspecifico() + "): ");
                ((ArticuloAlimenticio) articulo).setDiasParaVencimiento(diasVencimiento);
            } else {
                Integer garantiaMeses = this.leerGarantia("Garantía (meses) (" + articulo.getDetalleEspecifico() + "): ");
                ((ArticuloElectronico) articulo).setGarantiaMeses(garantiaMeses);
            }

            //TODO Revisar esto
            this.menu.getRepositorioArticulos().eliminar(articulo.getCodigo());

            this.menu.getRepositorioArticulos().agregar(articulo);
            
            System.out.println("Artículo modificado exitosamente.");
        } else {
            System.out.println("No se encontró un artículo con el código proporcionado.");
        }

        this.esperarEnterParaContinuar();
    }

}
