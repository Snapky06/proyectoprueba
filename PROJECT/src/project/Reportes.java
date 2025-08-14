package project;

import java.time.LocalDate;
import javax.swing.JOptionPane;

public final class Reportes {

    // FUNCIÓN RECURSIVA 2: Sumar montos de eventos para reportes
    private static double sumarMontosRecursivo(ArrayList<Evento> lista, int index) {
        if (index >= lista.size()) {
            return 0; // Caso base
        }
        return lista.get(index).getMontoRenta() + sumarMontosRecursivo(lista, index + 1); // Llamada recursiva
    }

    public static void listarEventosFuturos() {
        StringBuilder reporte = new StringBuilder("--- Eventos Futuros ---\n\n");
        ArrayList<Evento> futuros = new ArrayList<>();
        
        for (Evento evento : GestionEventos.eventos) {
            if (evento.getFecha().isAfter(LocalDate.now()) && !evento.isCancelado()) {
                futuros.add(evento);
            }
        }
        
        if (futuros.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay eventos futuros programados.");
            return;
        }

        // Ordenar del más reciente al más viejo (en este caso, no aplica tanto, pero se mantiene la lógica)
        futuros.sort((e1, e2) -> e2.getFecha().compareTo(e1.getFecha()));
        
        for (Evento evento : futuros) {
            reporte.append("CODIGO: ").append(evento.getCodigo()).append(" - TIPO: ").append(evento.getClass().getSimpleName())
                   .append(" - TITULO: ").append(evento.getTitulo()).append(" - FECHA: ").append(evento.getFecha())
                   .append(" - MONTO: ").append(evento.getMontoRenta()).append("\n");
        }
        
        reporte.append("\n--- Estadísticas ---\n");
        // Aquí iría el detalle estadístico como pide el PDF [cite: 75]
        
        JOptionPane.showMessageDialog(null, reporte.toString());
    }
    
    // Aquí irían los demás métodos para reportes:
    // - listarEventosRealizados()
    // - listarEventosCancelados()
    // - ingresoGeneradoPorFecha(fechaIni, fechaFin)
    // - verPerfilUsuario(usuario)
}