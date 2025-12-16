import java.util.ArrayList;

public class GestionProducto {

    ArrayList<Producto> lista = new ArrayList<>();

    public void agregar(Producto p) {
        lista.add(p);
    }

    public void mostrar() {
        for (int i = 0; i < lista.size(); i++) {
            Producto p = lista.get(i);
            System.out.println(p.id + " " + p.nombre + "$" + p.precio + " Stock:" + p.stock);
        }
    }

    public Producto buscar(int id) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).id == id) {
                return lista.get(i);
            }
        }
        return null;
    }

    public void eliminar(int id) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).id == id) {
                lista.remove(i);
            }
        }
    }
}