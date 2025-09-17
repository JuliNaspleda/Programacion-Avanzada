package pa.matrix;

/**
 * Neo debe localizar al Agente Smith en los registros de la Matrix. Los datos
 * están organizados en una matriz de enteros sin elementos repetidos, donde
 * cada fila está ordenada de menor a mayor, y cada columna también está
 * ordenada de menor a mayor.
 * 
 * Esta clase implementa un algoritmo de división y conquista recursivo para
 * buscar un valor objetivo en una matriz N×N ordenada por filas y columnas en
 * tiempo menor a O(n^2).
 * 
 * @author JuliNaspleda
 * @version 1.0
 */
public class Neo {

	/**
	 * Busca al Agente Smith en la matriz de datos de Matrix usando divide y
	 * vencerás recursivo. La matriz debe estar ordenada: cada fila creciente y cada
	 * columna creciente.
	 * 
	 * @param matrizDatos matriz ordenada que representa los registros de Matrix
	 * @param codigoSmith código único del Agente Smith a buscar
	 * @return array de 2 posiciones [fila, columna] donde está Smith, o [-1, -1] si
	 *         no se encuentra
	 */
	public int[] buscarAgenteSmith(int[][] matrizDatos, int codigoSmith) {

		int[] resultado = buscarRec(matrizDatos, codigoSmith, 0, matrizDatos.length - 1, 0, matrizDatos[0].length - 1);

		if (resultado == null) {
			int[] noEncontrado = { -1, -1 };
			return noEncontrado;
		}

		return resultado;
	}

	private int[] buscarRec(int[][] matrizDatos, int codigoSmith, int filaIni, int filaFin, int colIni, int colFin) {

		if (filaIni > filaFin || colIni > colFin) {
			return null;
		}

		if (codigoSmith < matrizDatos[filaIni][colIni] || codigoSmith > matrizDatos[filaFin][colFin]) {
			return null;
		}

		// Si queda un unico elemento
		if (filaIni == filaFin && colIni == colFin) {
			if (codigoSmith == matrizDatos[filaIni][colIni]) {
				int[] resultado = { filaIni, colIni };
				return resultado;
			}
			return null;
		}

		int filaMedio = filaIni + (filaFin - filaIni) / 2;
		int colMedio = colIni + (colFin - colIni) / 2;
		int elemMedio = matrizDatos[filaMedio][colMedio];

		// DIVIDO LA MATRIZ EN 4
		// Si o si se descartará o la matriz superior izquierda o la matriz inferior
		// derecha
		int[] resSubMat;
		if (codigoSmith < elemMedio) {
			// Matriz superior izquierda
			resSubMat = buscarRec(matrizDatos, codigoSmith, filaIni, filaMedio, colIni, colMedio);
		} else if (codigoSmith > elemMedio) {
			// Matriz inferior derecha
			resSubMat = buscarRec(matrizDatos, codigoSmith, filaMedio + 1, filaFin, colMedio + 1, colFin);
		} else {
			int[] resultado = { filaMedio, colMedio };
			return resultado;
		}
		if (resSubMat != null) {
			return resSubMat;
		}

		// Matriz superior derecha
		int[] resArrDer = buscarRec(matrizDatos, codigoSmith, filaIni, filaMedio, colMedio + 1, colFin);
		if (resArrDer != null) {
			return resArrDer;
		}

		// Matriz inferior izquierda
		return buscarRec(matrizDatos, codigoSmith, filaMedio + 1, filaFin, colIni, colMedio);
	}
}