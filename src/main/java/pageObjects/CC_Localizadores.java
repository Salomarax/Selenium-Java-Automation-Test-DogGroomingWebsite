package main.java.pageObjects;
//Dentro de esta clase se almacenaran todos los localizadores que se ocuparan.
public interface CC_Localizadores {

	//catalogo y buscador
	String btnAgregarBaYPe = "/html/body/main/div[2]/div[2]/button"; //XPATH boton baño y peinado
	String inputSearchBar = "//*[@id=\"search-input\"]"; //XPATH barra de busqueda
	String inputSearchBtn = "/html/body/main/div[1]/button"; //XPATH boton de busqueda
	
	
	//Lista de Productos
	
	String btnAgregarBaYCort = "/html/body/main/div[2]/div[1]/button"; //XPATH producto baño y corte
	String btnAgregarCortU = "/html/body/main/div[2]/div[2]/button";//XPATH producto corte de uñas
	String btnCarroCompras = "/html/body/header/div/div[2]";//XPATH icono carrito
	String btnBolsaCompras = "/html/body/main/button";//XPATH boton ir a bolsa de compras
	
	//Resumen de compra
	String btnVolverCatalogo = "/html/body/main/button[1]";//XPATH boton volver al catalogo
	String btnIrReservar = "/html/body/main/button[2]";//XPATH boton ir a formulario de reserva
	String btnRestarUno = "/html/body/main/div/div/div[2]/button[1]";//XPATH boton restar un corte de uñas
	String btnEliminar = "/html/body/main/div/div/div[1]/button[3]";//XPATH boton eliminar corte y peinado
	
	
	
	//Formulario de reserva
	String labelPaginaResumenSev = "/html/body/main/div[2]/h2";//XPATH titulo de página 
	String inputName = "/html/body/main/form/input[1]";//XPATH ingreso de nombre del cliente
	String dateReserva = "/html/body/main/form/input[2]";//XPATH ingreso fecha de reserva
	String inputProf = "/html/body/main/form/select[1]";//XPATH seleccionar profesional
	String inputPetName = "/html/body/main/form/input[3]";//XPATH ingreso nombre de mascota
	String inputPetAge = "/html/body/main/form/input[4]";//XPATH ingreso edad de mascota
	String inputYearsMonths = "/html/body/main/form/select[2]";//XPATH ingreso medida de tiempo
	String inputPetBreed = "/html/body/main/form/input[5]";//XPATH ingreso raza de mascota
	String btnFinReserva = "/html/body/main/form/button";//XPATH boton finalizar reserva
	
	
	
	//String listProductos = "//html/body/div/div/div/div[2]/div/div/div/div/div/div/a/div";
}