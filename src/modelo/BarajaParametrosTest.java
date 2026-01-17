package modelo;

import static org.junit.Assert.assertEquals;

import java.util.Collection;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;



import java.util.Arrays;




@RunWith(Parameterized.class)
public class BarajaParametrosTest {
	
	private int cartasApedir;
	private int resultadoEsperado;
	private Baraja b;
	

	public BarajaParametrosTest(int cartasApedir, int resultadoEsperado) {
		this.cartasApedir = cartasApedir;
		this.resultadoEsperado = resultadoEsperado;
		}

	@Parameters
	public static Collection<Object[]>numeros()
	{
		return Arrays.asList(new Object[][] {
			{1,1},
			{2,2},
			{5,5},
			{10,10}	
		});
	}	
	@Before
	public void inicio () {
	b= new Baraja()	;
	}
	
	@Test
	public void testDarCartasParametrizado()
	{
		assertEquals(resultadoEsperado, b.darCartas(cartasApedir).size());
	}	
	}


