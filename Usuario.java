
public class Usuario 
{//Constructor Para El Usuario
    private String nombre;
    private int edad;
    private String correo;
    private Double salario;

    public Usuario(String nombre, int edad, String correo, Double salario)
    {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
        this.salario = salario;

    }
     
    //Getters De Usuario
    public String getNombre() {return nombre;}
    public int getEdad() {return edad;}
    public String getCorreo() {return correo;}
    public Double getSalario() {return salario;}
}