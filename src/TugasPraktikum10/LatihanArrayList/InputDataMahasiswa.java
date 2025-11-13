package TugasPraktikum10.LatihanArrayList;

/**
 *
 * @author Defry Ananta
 */

import java.util.ArrayList;
import java.util.List;

public class InputDataMahasiswa {
    private final List<Mahasiswa> list;

    public InputDataMahasiswa() {
        list = new ArrayList<>();
    }


    public void add(Mahasiswa m) {
        list.add(m);
    }


    public void remove(int index) {
        if (index >= 0 && index < list.size()) {
            list.remove(index);
        }
    }

    public List<Mahasiswa> getAll() {
        return list;
    }

    public void clearAll() {
        list.clear();
    }
}