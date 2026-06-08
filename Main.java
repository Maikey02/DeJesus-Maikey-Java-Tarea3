import java.util.Scanner;

public class Main 
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do
        {
            System.out.println("=====================");
            System.out.println("-REGISTRO DE USUARIO-");
            System.out.println("=====================");

            System.out.println("1- Registrar Usuario");
            System.out.println("2- Salir");

            opcion = scanner.nextInt();
            scanner.nextLine();


            switch (opcion) {
                case 1:
                    try
                    {
                        System.out.println("Nombre: ");
                        String nombre = scanner.nextLine();

                        System.out.println("Ingrese Edad: ");
                        int edad = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Ingrese Correo: ");
                        String correo = scanner.nextLine();

                        System.out.println("Ingrese Salario: ");
                        Double salario = scanner.nextDouble();
                        scanner.nextLine();

                        Usuario usuario = new Usuario(nombre, edad, correo, salario);

                        ValidadorUsuario.validarUsuario(usuario);

                        System.out.println("Usuario Registrado Correctamente...");
                    }   catch (NombreInvalidoException | EdadInvalidaException |
                                CorreoInvalidoException | SalarioInvalidoException e )
                                {
                                    System.out.println("Error: " + e.getMessage());
                                } finally 
                                {
                                    System.out.println("Proceso Finalizado...");
                                }
                                break;   
                case 2:
                    System.out.println("Saliendo Del Sistema...");
                    break;
            
                default:
                    System.out.println("Opcion Invalida (Elige 1 o 2");
            }
        } while (opcion != 2);

        scanner.close();
    }    
}
