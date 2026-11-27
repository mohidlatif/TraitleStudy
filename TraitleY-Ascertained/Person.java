//true = affected allele, false = unaffected allele
import java.util.*;
public class Person{
private boolean allele1;
private boolean allele2;
private boolean gender;
private Disease disease; 
private boolean isAffected;
private static int type;
private Couple parent;
private ArrayList<Person> children;
private double penetrace;
private static double penetraces;

public Person(boolean a1, boolean a2, boolean g, Disease d, double penetrace){
    allele1=a1;
    allele2=a2;
    gender=g;
    disease=d;
    type = disease.getType();
    parent =null;
    children = new ArrayList<>();
    this.penetrace = penetrace;
    this.setPenetranceAffected();
    penetraces=penetrace;
}
public Person(boolean a1, boolean a2, boolean g, Disease d, Couple p){
    allele1=a1;
    allele2=a2;
    gender=g;
    disease=d;
    type = disease.getType();
    parent = p;
    children = new ArrayList<>();
}

public Person(boolean a1, boolean a2, boolean g, Disease d, Couple p, ArrayList<Person> c){
    allele1=a1;
    allele2=a2;
    gender=g;
    disease=d;
    type = disease.getType();
    parent =null;
    parent = p;
    children = c;
}

public boolean getA1(){
    return allele1;
}

public boolean getA2(){
    return allele2;
}

public boolean getGender(){
    return gender;
}

public Disease getDisease(){
    return disease;
}

public void addParent(Couple p){
    parent = p;
}

public void addChild(Person p){
    children.add(p);
}

public Couple getParent(){
    if(parent!=null)
        return parent;
    else
        throw new NullPointerException("No Parent Saved");
}

public boolean isPenetranceAffected(){
    return isAffected;
}

public void setPenetranceAffected(){
    isAffected=isAffected() && Math.random()<penetrace;
}

public boolean hasParent(){
    return parent!=null;
}

public ArrayList<Person> getChildren(){
    if(!children.isEmpty())
        return children;
    else
        throw new NullPointerException("No Child Saved");
}

public boolean hasChildren(){
    return !children.isEmpty();
}

public boolean sameParent(Person p){
    return this.parent == p.getParent();
}

 public boolean isAffected(){
    switch(disease.getDiseaseType()){
        case M -> {
            return allele1||allele2;
        }
        case  XLD -> {
            return gender ? allele1 : (allele1 || allele2);
        }
        case XLR -> {
            return gender ? allele1 : allele1 && allele2;
        }
        case YL -> {
            return gender && (allele1||allele2);
        }
        case AD -> {
            return allele1||allele2;
        }
        case AR -> {
            return allele1 && allele2;
        }
        default -> throw new IllegalArgumentException("Disease Type does not exsist");
    }
}

    public static Person random(boolean gender){ 
        Disease disease = new Disease(type);
        double penetrance = penetraces;
        double q = 0.01;
            switch(disease.getDiseaseType()){
            case M -> {
                boolean a1 = Math.random()<q;
                return new Person(a1, false, gender, disease, penetrance);
            }
            case XLD -> {
            if(gender){
                    boolean a1 = Math.random()<q;
                    return new Person(a1, false, gender, disease, penetrance);
                }
                else{
                    boolean a1 = Math.random()<q;
                    boolean a2 = Math.random()<q;
                    return new Person(a1, a2, gender, disease, penetrance);
                }
            }   
            case XLR -> {
                if(gender){
                    boolean a1 = Math.random()<q;
                    return new Person(a1, false, gender, disease, penetrance);
                }
                else{
                    boolean a1 = Math.random()<q;
                    boolean a2 = Math.random()<q;
                    return new Person(a1, a2, gender, disease, penetrance);
                }
            }
            case YL -> {
                if(!gender)
                    return new Person(false, false, gender, disease, penetrance);
                else{
                    boolean a1 = Math.random()<q;
                    return new Person(a1, false, gender, disease, penetrance);
                }
            }
            case AD -> {
                boolean a1 = Math.random()<q;
                boolean a2 = Math.random()<q;
                return new Person(a1, a2, gender, disease, penetrance);
            }
            case AR -> {
                boolean a1 = Math.random()<q;
                boolean a2 = Math.random()<q;
                return new Person(a1, a2, gender, disease, penetrance);
            }
            default -> throw new IllegalArgumentException("Disease Type does not exsist");
            }
    }


public String toString(){
    String s = "";
    if(allele1){
        s = s + "Domiant ";
    }
    else{
        s = s+"Recessive ";
    }
    if(allele2){
        s = s + "Domiant ";
    }
    else{
        s = s+"Recessive ";
    }
    if(gender){
        s = s + "Male ";
    }
    else{
        s = s+"Female ";
    }
    return s;
} 
}