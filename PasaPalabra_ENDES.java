package PasaPalabra;
import java.util.Scanner;

public class PasaPalabra_ENDES {
	private static String PREGUNTA_A = "Con A: Líquido transparente sin olor ni color";
	private static String RESPUESTA_A = "Agua";
	private static String PREGUNTA_E = "Con E: Animal muy grande que tiene trompa";
	private static String RESPUESTA_E = "Elefante";
	private static String PREGUNTA_I = "Con I: Porción de tierra rodeada de agua por todas partes";
	private static String RESPUESTA_I = "Isla";
	private static String PREGUNTA_O = "Con O: Parte del cuerpo situada en la cara que nos permite ver";
	private static String RESPUESTA_O = "Ojo";
	private static String PREGUNTA_U = "Con U: Fruta morada o verde que crece en racimos y con la que se hace el vino";
	private static String RESPUESTA_U = "Uva";
	private static String PASAPALABRA = "Paso palabra";
	private static int ESTADO_SIN_CONTESTAR = 0;
	private static int ESTADO_ACERTADA = 1;
	private static int ESTADO_FALLADA = 2;
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Bienvenido a pasapalabra, cuanto quieres ganar hoy?");
		int estadoA = ESTADO_SIN_CONTESTAR;
		int estadoE = ESTADO_SIN_CONTESTAR;
		int estadoI = ESTADO_SIN_CONTESTAR;
		int estadoO = ESTADO_SIN_CONTESTAR;
		int estadoU = ESTADO_SIN_CONTESTAR;
		int aciertos = 0;
		int fallos = 0;
		// PREGUNTA A
		do {
			String respuesta;
			if (estadoA == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_A);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_A)) {
						System.out.println("Acertaste");
						estadoA = ESTADO_ACERTADA;
						aciertos++;
					} else {
						System.out.println("Fallaste");
						estadoA = ESTADO_FALLADA;
						fallos++;
					}
				}
			}
			// PREGUNTA E
			if (estadoE == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_E);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_E)) {
						System.out.println("Acertaste");
						estadoE = ESTADO_ACERTADA;
						aciertos++;
					} else {
						System.out.println("Fallaste");
						estadoE = ESTADO_FALLADA;
						fallos++;
					}
				}
			}
			// PREGUNTA I
			if (estadoI == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_I);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_I)) {
						System.out.println("Acertaste");
						estadoI = ESTADO_ACERTADA;
						aciertos++;
					} else {
						System.out.println("Fallaste");
						estadoI = ESTADO_FALLADA;
						fallos++;
					}
				}
			}
			// PREGUNTA O
			if (estadoO == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_O);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_O)) {
						System.out.println("Acertaste");
						estadoO = ESTADO_ACERTADA;
						aciertos++;
					} else {
						System.out.println("Fallaste");
						estadoO = ESTADO_FALLADA;
						fallos++;
					}
				}
			}
			// PREGUNTA U
			if (estadoU == ESTADO_SIN_CONTESTAR) {
				System.out.println(PREGUNTA_U);
				respuesta = teclado.nextLine();
				if (respuesta.equalsIgnoreCase(PASAPALABRA)) {
					System.out.println("Siguiente pregunta");
				} else {
					if (respuesta.equalsIgnoreCase(RESPUESTA_U)) {
						System.out.println("Acertaste");
						estadoU = ESTADO_ACERTADA;
						aciertos++;
					} else {
						System.out.println("Fallaste");
						estadoU = ESTADO_FALLADA;
						fallos++;
					}
				}
			}
		} while (estadoA == ESTADO_SIN_CONTESTAR || estadoE == ESTADO_SIN_CONTESTAR || estadoI == ESTADO_SIN_CONTESTAR
				|| estadoO == ESTADO_SIN_CONTESTAR || estadoU == ESTADO_SIN_CONTESTAR);
		System.out.println("Ha tenido " + aciertos + " aciertos");
		System.out.println("Ha tenido " + fallos + " fallos");

	}

}
