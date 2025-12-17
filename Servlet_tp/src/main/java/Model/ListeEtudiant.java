package Model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListeEtudiant {
    List<Etudiant> list = new ArrayList<>();

    public ListeEtudiant(){
        list.add(new Etudiant("p1","abarki","jamal","math"));
        list.add(new Etudiant("p2","maimouni","douae","info"));
        list.add(new Etudiant("p3","hachimi","manal","info"));
        list.add(new Etudiant("p4","amrani","imad","math"));
    }

    public List<Etudiant>GetByFilliere(String Filliere){
        List<Etudiant> EtudiantFilliere = new ArrayList<Etudiant>();
        Iterator<Etudiant> it = list.iterator();
        while (it.hasNext()){
            Etudiant e = it.next();
            if(e.getFiliere().equals(Filliere)){
                EtudiantFilliere.add(e);
                System.out.println("Etudiant ajouté avec succcé");
            }
        }
        return EtudiantFilliere;
    }
}
