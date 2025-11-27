package proyecto304;



public class libro {
   int idlibro;
   String titulo;
   String autor;
   String fecha;
   double precio;
   int stock;
public libro(int idlibro, String titulo, String autor, String fecha, double precio, int stock) {
	super();
	this.idlibro = idlibro;
	this.titulo = titulo;
	this.autor = autor;
	this.fecha = fecha;
	this.precio = precio;
	this.stock = stock;
}
public int getIdlibro() {
	return idlibro;
}
public void setIdlibro(int idlibro) {
	this.idlibro = idlibro;
}
public String getTitulo() {
	return titulo;
}
public void setTitulo(String titulo) {
	this.titulo = titulo;
}
public String getAutor() {
	return autor;
}
public void setAutor(String autor) {
	this.autor = autor;
}
public String getFecha() {
	return fecha;
}
public void setFecha(String fecha) {
	this.fecha = fecha;
}
public double getPrecio() {
	return precio;
}
public void setPrecio(double precio) {
	this.precio = precio;
}
public int getStock() {
	return stock;
}
public void setStock(int stock) {
	this.stock = stock;
}
   
   
}
