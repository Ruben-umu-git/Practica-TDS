package tds.practica_final;

import tds.practica_final.controladores.ControladorGastos;

/*
  Da acceso a los controladores desde cualquier parte de la aplicación (patrón Singleton).
  Las subclases deciden qué repositorios se usan.
 */
public abstract class Configuracion {
    private static Configuracion instancia;

    // Solo la debe llamar App al arrancar, por eso no es pública
    static void setInstancia(Configuracion configuracion) {
        instancia = configuracion;
    }

    public static Configuracion getInstancia() {
        return instancia;
    }

    public abstract ControladorGastos getControladorGastos();
}