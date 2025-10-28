package view;

import controllers.UsuarioController;

public class UsuarioView {
	
	public static void main(String[] args) {
		
		//String usuario= new UsuarioController().createUsuario("Santiago", "Dominguez", "España");
		//String usuario= new UsuarioController().deleteUsuario(2);
		//String usuario= new UsuarioController().updateUsuario(1,"Raul");
		String usuario= new UsuarioController().getUsuario(1);
		System.out.println(usuario);
	}
}
