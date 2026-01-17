package modelo;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.Before;
import org.junit.Test;

public class BarajaTest {

	Baraja b;
	
	@Before
	
	public void inicio()
	{
	b= new Baraja();	
		}	
	@Test
	public void testInicioBaraja() {
		assertEquals(40, b. cartasDisponibles());
	}
	@Test
	public void testSiguienteCartaDisminuye () {
		b.siguienteCarta();
		assertEquals(39, b.cartasDisponibles());
	}
	@Test
	public void testSiguienteCartaAumentaMontón() {
		b.siguienteCarta();
		assertEquals(1,b.cartasMonton().size());
	}
	@Test
	public void testSiguienteCartaAumentaMonton() {
	b.siguienteCarta();	
	assertEquals(39,b.cartasDisponibles());
		
	}
	@Test
	public void testDarCartaDisminuye() {
		
	b.darCartas(5)	;
	assertEquals(35,b.cartasDisponibles());
	}
	@Test
	public void testDarCartasRecibidas() {
	ArrayList<Carta>misCartas = b.darCartas(5);
	assertEquals(5, misCartas.size());
		
	}
	@Test
	public void testDarCartasInsuficientes(){
	ArrayList<Carta>misCartas = b.darCartas(41);
	assertNull(misCartas);
		
	}
	@Test
	public void testSinCartas() {
		
		b.darCartas(40);
		Carta c = b.siguienteCarta();
		assertNull(c);
	}
	
	

}
