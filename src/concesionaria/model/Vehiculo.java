package concesionaria.model;

import concesionaria.interfaces.EvaluatableComercial;
import concesionaria.interfaces.Identificable;
import concesionaria.model.enums.EstadoUnidad;
import concesionaria.model.enums.TipoVehiculo;

import java.io.Serializable;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

/**
 * Clase abstracta base que representa un vehículo en el sistema de concesionaria.
 * Implementa los patrones JavaBean/POJO con atributos privados, constructores públicos,
 * getters/setters y uso de Wrappers para tipos numéricos.
 * <p>
 * Esta clase no puede instanciarse directamente; se debe usar una de sus subclases
 * concretas (Automovil, Camioneta, Motocicleta) que implementan el comportamiento
 * específico de cada tipo de vehículo.
 * </p>
 */
public abstract class Vehiculo implements Identificable, EvaluatableComercial, Serializable, Comparable<Vehiculo> {

    private String codigoInventario;
    private String marca;
    private String modelo;
    private Integer anio;
    private String color;
    private EstadoUnidad estado;
    private Integer kilometraje;
    private Double precioLista;
    private Boolean aptoEntregaInmediata;

    /**
     * Constructor público sin argumentos (JavaBean).
     * Crea una instancia con todos los atributos en null.
     * Este constructor es heredado por las subclases.
     */
    public Vehiculo() {
    }

    /**
     * Constructor parametrizado para datos de creación; el código de inventario se asigna
     * una sola vez después de persistir el vehículo.
     *
     * @param marca marca del vehículo (ej. "Toyota")
     * @param modelo modelo del vehículo (ej. "Corolla")
     * @param anio año del vehículo (ej. 2026)
     * @param color color del vehículo (ej. "Blanco")
     * @param estado estado de la unidad (CERO_KM o USADO)
     * @param kilometraje kilometraje recorrido (null o 0 para 0 km, valor positivo para usados)
     * @param precioLista precio de lista del vehículo
     */
    public Vehiculo(String marca, String modelo, Integer anio,
                    String color, EstadoUnidad estado, Integer kilometraje, Double precioLista) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.estado = estado;
        this.kilometraje = kilometraje;
        this.precioLista = precioLista;
        this.aptoEntregaInmediata = calcularAptoEntregaInmediataInicial();
    }

    private Boolean calcularAptoEntregaInmediataInicial() {
        if (estado == null) {
            return false;
        }
        if (estado == EstadoUnidad.CERO_KM) {
            return true;
        }
        if (estado == EstadoUnidad.USADO) {
            boolean kilometrajeValido = kilometraje != null && kilometraje < 50000;
            boolean antiguedadValida = anio != null && (java.time.Year.now().getValue() - anio) <= 5;
            return kilometrajeValido && antiguedadValida;
        }
        return false;
    }

    /**
     * Obtiene el código de inventario único del vehículo.
     *
     * @return código de inventario
     */
    @Override
    public String getCodigoInventario() {
        return codigoInventario;
    }

    /**
     * Asigna una única vez el código generado por la persistencia.
     *
     * @param codigoInventario código generado para el vehículo
     * @throws IllegalStateException si el código ya fue asignado
     * @throws IllegalArgumentException si el código está vacío
     */
    public void asignarCodigoInventario(String codigoInventario) {
        if (this.codigoInventario != null) {
            throw new IllegalStateException("El código de inventario ya fue asignado");
        }
        if (codigoInventario == null || codigoInventario.trim().isEmpty()) {
            throw new IllegalArgumentException("El código de inventario no puede estar vacío");
        }
        this.codigoInventario = codigoInventario.trim();
    }

    /**
     * Obtiene la marca del vehículo.
     *
     * @return marca del vehículo
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Establece la marca del vehículo.
     *
     * @param marca marca a establecer
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * Obtiene el modelo del vehículo.
     *
     * @return modelo del vehículo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Establece el modelo del vehículo.
     *
     * @param modelo modelo a establecer
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     * Obtiene el año del vehículo.
     *
     * @return año del vehículo (puede ser null)
     */
    public Integer getAnio() {
        return anio;
    }

    /**
     * Establece el año del vehículo.
     *
     * @param anio año a establecer (puede ser null)
     */
    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    /**
     * Obtiene el color del vehículo.
     *
     * @return color del vehículo
     */
    public String getColor() {
        return color;
    }

    /**
     * Establece el color del vehículo.
     *
     * @param color color a establecer
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * Obtiene el estado de la unidad (0 km o Usado).
     *
     * @return estado de la unidad
     */
    public EstadoUnidad getEstado() {
        return estado;
    }

    /**
     * Establece el estado de la unidad.
     *
     * @param estado estado a establecer
     */
    public void setEstado(EstadoUnidad estado) {
        this.estado = estado;
    }

    /**
     * Obtiene el kilometraje recorrido del vehículo.
     *
     * @return kilometraje (null o 0 para 0 km, valor positivo para usados)
     */
    public Integer getKilometraje() {
        return kilometraje;
    }

    /**
     * Establece el kilometraje del vehículo.
     *
     * @param kilometraje kilometraje a establecer
     */
    public void setKilometraje(Integer kilometraje) {
        this.kilometraje = kilometraje;
    }

    /**
     * Obtiene el precio de lista del vehículo.
     *
     * @return precio de lista (puede ser null)
     */
    public Double getPrecioLista() {
        return precioLista;
    }

    /**
     * Establece el precio de lista del vehículo.
     *
     * @param precioLista precio a establecer (puede ser null)
     */
    public void setPrecioLista(Double precioLista) {
        this.precioLista = precioLista;
    }

    /**
     * Obtiene el precio de lista formateado como moneda argentina.
     * Evita la notación científica que produce la concatenación directa de un Double
     * para valores mayores o iguales a diez millones.
     *
     * @return precio formateado (ej. "$28.500.000,00") o "-" si no está definido
     */
    public String getPrecioFormateado() {
        if (precioLista == null || !Double.isFinite(precioLista)) {
            return "-";
        }
        NumberFormat formato = NumberFormat.getNumberInstance(Locale.forLanguageTag("es-AR"));
        formato.setMinimumFractionDigits(2);
        formato.setMaximumFractionDigits(2);
        return "$" + formato.format(precioLista);
    }

    /**
     * Obtiene el tipo de vehículo específico de esta instancia.
     * Cada subclase debe implementar este método para devolver su TipoVehiculo correspondiente.
     *
     * @return tipo de vehículo (AUTOMOVIL, CAMIONETA o MOTOCICLETA)
     */
    public abstract TipoVehiculo obtenerTipoVehiculo();

    /**
     * Obtiene una descripción de la estructura del vehículo.
     * Cada subclase debe implementar este método para describir su estructura específica.
     *
     * @return descripción de la estructura (ej. "Automóvil con carrocería Sedán")
     */
    public abstract String obtenerTipoEstructura();

    /**
     * Obtiene la ficha directiva del vehículo para reportes ejecutivos.
     * Cada subclase debe implementar este método para incluir sus atributos específicos.
     *
     * @return resumen ejecutivo con atributos relevantes para directivos
     */
    public abstract String obtenerFichaDirectiva();

    /**
     * Obtiene la categoría comercial del vehículo.
     * La categoría combina el tipo de vehículo con un rango de precio:
     * - Económico: precio &lt; 15.000.000
     * - Medio: precio entre 15.000.000 y 40.000.000
     * - Premium: precio > 40.000.000
     *
     * @return categoría comercial (ej. "Automóvil Premium 0 km", "Camioneta Media Usada")
     */
    @Override
    public String obtenerCategoriaComercial() {
        if (precioLista == null) {
            return obtenerTipoVehiculo().getDescripcion() + " [sin precio] " + (estado != null ? estado.getDescripcion() : "[sin estado]");
        }

        String rangoPrecio;
        if (precioLista < 15000000) {
            rangoPrecio = "Económico";
        } else if (precioLista <= 40000000) {
            rangoPrecio = "Medio";
        } else {
            rangoPrecio = "Premium";
        }

        return obtenerTipoVehiculo().getDescripcion() + " " + rangoPrecio + " " + (estado != null ? estado.getDescripcion() : "[sin estado]");
    }

    /**
     * Obtiene la aptitud de entrega inmediata del vehículo.
     *
     * @return true si es apto para entrega inmediata, false en caso contrario
     */
    @Override
    public boolean esAptoEntregaInmediata() {
        return aptoEntregaInmediata != null && aptoEntregaInmediata;
    }

    /**
     * Establece la aptitud de entrega inmediata del vehículo.
     *
     * @param aptoEntregaInmediata aptitud a establecer
     */
    public void setAptoEntregaInmediata(Boolean aptoEntregaInmediata) {
        this.aptoEntregaInmediata = aptoEntregaInmediata;
    }

    /**
     * Compara esta instancia con otro vehículo por código de inventario normalizado.
     * Los códigos nulos se consideran posteriores a los códigos presentes.
     *
     * @param otro vehículo con el que comparar
     * @return negativo, cero o positivo según el código de inventario
     */
    @Override
    public int compareTo(Vehiculo otro) {
        if (otro == null) {
            throw new NullPointerException("No se puede comparar con un vehículo nulo");
        }
        if (codigoInventario == null || otro.codigoInventario == null) {
            throw new IllegalStateException("Solo vehículos persistidos pueden compararse por código");
        }
        return normalizarCodigo(codigoInventario).compareTo(normalizarCodigo(otro.codigoInventario));
    }

    private static String normalizarCodigo(String codigo) {
        return codigo != null ? codigo.trim().toUpperCase(Locale.ROOT) : null;
    }

    /**
     * Compara esta instancia de Vehiculo con otra objeto basándose en el código de inventario.
     * La comparación normaliza el código de inventario (trim().toUpperCase()) para ignorar
     * diferencias de mayúsculas/minúsculas y espacios.
     *
     * @param o objeto a comparar
     * @return true si el objeto es un Vehiculo con el mismo codigoInventario (normalizado), false en caso contrario
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vehiculo)) {
            return false;
        }
        Vehiculo vehiculo = (Vehiculo) o;
        if (codigoInventario == null || vehiculo.codigoInventario == null) {
            return false;
        }
        String thisCodigo = normalizarCodigo(codigoInventario);
        String otherCodigo = normalizarCodigo(vehiculo.codigoInventario);
        return Objects.equals(thisCodigo, otherCodigo);
    }

    /**
     * Calcula el código hash basándose en el código de inventario normalizado.
     * Es consistente con equals: dos objetos iguales tienen el mismo hashCode.
     *
     * @return código hash basado en codigoInventario
     */
    @Override
    public int hashCode() {
        return Objects.hash(normalizarCodigo(codigoInventario));
    }

    /**
     * Completa la representación de la superclase con un detalle específico de la subclase.
     * Inserta el detalle antes del corchete de cierre para no duplicarlo.
     *
     * @param detalle detalle específico de la subclase (ej. "carrocería=Sedán")
     * @return representación completa con un único corchete de cierre
     */
    protected String completarToString(String detalle) {
        String base = representacionBase();
        if (detalle == null || detalle.isEmpty()) {
            return base;
        }
        return base.substring(0, base.length() - 1) + ", " + detalle + "]";
    }

    /**
     * Devuelve una representación legible del vehículo para debugging.
     * Incluye tipo de vehículo, marca, modelo, año y código de inventario.
     *
     * @return String con formato "Vehiculo[tipo=..., marca=..., modelo=..., anio=..., codigo=...]"
     */
    @Override
    public String toString() {
        return representacionBase();
    }

    /**
     * Construye la representación base sin incluir los atributos de la subclase.
     * Se usa desde {@link #completarToString(String)} para evitar la recursión
     * que produciría llamar a {@code toString()} desde una subclase.
     *
     * @return representación base del vehículo
     */
    private String representacionBase() {
        String tipo = obtenerTipoVehiculo() != null ? obtenerTipoVehiculo().getDescripcion() : "[sin tipo]";
        String marcaVal = marca != null ? marca : "[sin marca]";
        String modeloVal = modelo != null ? modelo : "[sin modelo]";
        String anioVal = anio != null ? anio.toString() : "[sin año]";
        String codigoVal = codigoInventario != null ? codigoInventario : "[sin código]";
        return "Vehiculo[tipo=" + tipo + ", marca=" + marcaVal + ", modelo=" + modeloVal + ", anio=" + anioVal + ", codigo=" + codigoVal + "]";
    }
}
