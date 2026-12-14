package com.qa.steps;

import com.qa.pages.CartPage;
import com.qa.pages.CheckoutPage;
import com.qa.pages.ProductDetailPage;
import com.qa.pages.ProductsPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CatalogoSteps {

    @Cuando("ordena los productos por {string}")
    public void ordenar(String orden) {
        new ProductsPage().sortBy(orden);
    }

    @Entonces("el primer producto debería ser {string} con precio {string}")
    public void primerProducto(String nombre, String precio) {
        ProductsPage productos = new ProductsPage();
        productos.waitForFirstProduct(nombre);
        assertEquals(precio, productos.firstPrice());
    }

    @Cuando("abre el detalle del producto {string}")
    public void abrirDetalle(String nombre) {
        new ProductsPage().openProduct(nombre);
    }

    @Entonces("el detalle debería mostrar {string} con precio {string}")
    public void verDetalle(String nombre, String precio) {
        ProductDetailPage detalle = new ProductDetailPage();
        assertEquals(nombre, detalle.name());
        assertEquals(precio, detalle.price());
    }

    @Cuando("vuelve al catálogo desde el detalle")
    public void volver() {
        new ProductDetailPage().back();
    }

    @Cuando("elige seguir comprando")
    public void seguirComprando() {
        new CartPage().continueShopping();
    }

    @Entonces("el resumen debería mostrar {string}")
    public void resumen(String texto) {
        assertEquals(texto, new CheckoutPage().summaryText(texto));
    }
}
