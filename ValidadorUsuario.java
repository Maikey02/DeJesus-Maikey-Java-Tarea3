
public class ValidadorUsuario 
{
    public static void validarUsuario(Usuario usuario)
    throws NombreInvalidoException, EdadInvalidaException,
           CorreoInvalidoException, SalarioInvalidoException
           {
            if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty() || usuario.getNombre().length() < 3)
                {
                    throw new NombreInvalidoException("El Nombre Debe Tener Al Menos 3 Caracteres");
                }

            if (usuario.getEdad() < 18 || usuario.getEdad() > 100)
                {
                    throw new EdadInvalidaException("La edad Deber Estar Entre 18 y 100 Años");
                }
                
            if (!usuario.getCorreo().contains("@") || !usuario.getCorreo().contains("."))
                {
                    throw new CorreoInvalidoException("El Correo Electronico Es Invalido");
                }

            if (usuario.getSalario() <= 0)
            {
                throw new SalarioInvalidoException("El Salario Debe Ser Mayor Que Cero");
            }
           }
}
