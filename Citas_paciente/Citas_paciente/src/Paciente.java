import java.util.Date;

public class Paciente {
    private String nombre;
    private String apellido;
    private String cedula;
    private String email;
    private String barrio;
    private String telefono;
    private Date fechaNacimineto;
    private String clave;

    public Paciente(){

    }


    public Paciente(String nombre, String apellido, String cedula, String email, String barrio, String telefono, Date fechaNacimineto, String clave) {
        this.nombre = nombre ;
        this.apellido = apellido;
        this.cedula = cedula;
        this.email = email;
        this.barrio = barrio;
        this.telefono = telefono;
        this.fechaNacimineto = fechaNacimineto;
        this.clave = clave;
    }


}
