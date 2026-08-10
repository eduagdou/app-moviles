fun main() {
    
val evento: String = "Klotin Fest"

val precio: Int = 12500

var cant: Int = 3

var cargo: Int = 1500

val desc: Int = 5000

val disp: Boolean = true
    
val auth: Boolean = true

val chr: Char = 'A'

val edad: Int = 20


   

  println("================================")

  println("   RESUMEN DE LA COMPRA   ")

  println("================================")

  println("Evento: $evento")

  println("Categoria: $chr")

  println("Precio entrada: $precio")

  println("Cantidad Inicial: $cant")
  
  println("")
  
  val subtotal = precio * cant
  println("Subtotal: $subtotal")
  
  cargo = cargo * cant
  println("Cargo por servicio: $cargo")
  
  val pretotal = subtotal + cargo
  println("Total antes del descuento: $pretotal")
  
  println("Descuento : $desc")
  
  val total = pretotal - desc
  println("Total : $total")
  
  println(" ")
  
  val mayor = edad >= 18
  println("Mayor de edad: $mayor")
  
  println("Evento disponible: $disp")
  
  println("Tiene autorización: $auth")
  
  val puedeComprar = mayor && auth && disp
  
  println("Puede comprar: $puedeComprar")
  
  cant = cant +1
    
  println(" ")
 
  println("Cantidad actualizada: $cant")
  
  val compraGrande: Boolean = cant >= 3 && total > 30000
  
  println(" ")
  
  println("Compra grande: $compraGrande")
  
  
  
  
  

   

}