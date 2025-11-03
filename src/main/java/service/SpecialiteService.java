package service;

import dao.Specialite;
import dao.SpecialiteDao;

import java.util.List;

public class SpecialiteService {
    private final SpecialiteDao dao = new SpecialiteDao();

    public Specialite getById(int id) {
        return dao.getById(id);
    }

    public Specialite add(Specialite specialite) {
        return dao.add(specialite);
    }

    public void update(Specialite specialite) {
        dao.update(specialite);
    }

    public void delete(int id) {
        dao.delete(id);
    }

    public List<Specialite> listAll() {
        return dao.listAll();
    }
}
