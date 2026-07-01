package uni.entity;
 
public class EspecialidadTo {
    // atributos
    private String idespecialidad;
    private String nombre;
    private String descripcion;
    private String area; // CLINICA, QUIRURGICA, DIAGNOSTICO
    private String estado;         // ACTIVO / INACTIVO
    private String fechaRegistro;  // fecha y hora de alta
    private String fechaBaja;      // fecha y hora de baja (null si esta activa)
 
    // constructor vacío
    public EspecialidadTo() {
    }
 
    // constructor completo (sin campos de baja logica, se llenan solos en la BD)
    public EspecialidadTo(String idespecialidad, String nombre,
                          String descripcion, String area) {
        this.idespecialidad = idespecialidad;
        this.nombre         = nombre;
        this.descripcion    = descripcion;
        this.area           = area;
    }
 
    // getters y setters
    public String getIdespecialidad() { return idespecialidad; }
    public void setIdespecialidad(String idespecialidad) { this.idespecialidad = idespecialidad; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public String getFechaBaja() { return fechaBaja; }
    public void setFechaBaja(String fechaBaja) { this.fechaBaja = fechaBaja; }
 
    @Override
    public String toString() {
        return nombre;
    }
}