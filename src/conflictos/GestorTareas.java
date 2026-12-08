package conflictos;

public class GestorTareas {
	 public static String obtenerEstado(int tareasPendientes) {
		 if(tareasPendientes ==10) {
	        return  "ATENCIÓN: acumulación de tareas" + tareasPendientes;
	 } else {
		 	return  "Total de tareas: X"+tareasPendientes;
	  }
	 }
	    public static void main(String[] args) {
	        System.out.println(obtenerEstado(5));
	    }
	}
