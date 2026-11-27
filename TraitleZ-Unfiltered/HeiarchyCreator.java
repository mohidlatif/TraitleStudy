import java.util.*;
public class HeiarchyCreator {
    private Heiarchy heiarchy;   
    public HeiarchyCreator(){
        heiarchy= new Heiarchy();
        heiarchy.addGeneration(0, new Generation());
        heiarchy.addGeneration(1, new Generation());
        heiarchy.addGeneration(2, new Generation());
        heiarchy.addGeneration(3, new Generation());
        heiarchy.addGeneration(4, new Generation());
    }
    public Heiarchy getHeiarchy(){
        return heiarchy;
    }
  public void createHeiarchy(Couple c, int n, Gen gen) {
    if (n == 0) {
        heiarchy.getGeneration(0).addCouple(c);  
    }
    else if (n == 1) {
        heiarchy.getGeneration(1).addCouple(c);
    }
    else if(n==2){
        heiarchy.getGeneration(2).addCouple(c);
    }
    else if(n==3){
        heiarchy.getGeneration(3).addCouple(c);
    }
    else if (n == 4) {
       Person child = (c.getHusband() != null) ? c.getHusband() : c.getWife();
        heiarchy.getGeneration(4).addCouple(new Couple(child, null));
        return;  
    }
    int x = (n==1 || n==2 || n == 3) ? (int)(Math.random() * 3 + 1) : (int)(Math.random() * 2 + 2); 
    Person[] people = gen.nextGen(x);
    ArrayList<Person> tempList = new ArrayList<>(Arrays.asList(people));
    linkParentChild(c, tempList);
    for (int v = 0; v < x; v++) {
        Couple nextCouple;
        if (n + 1 == 4) {
            nextCouple = new Couple(people[v], null);   
        }
        else {
            nextCouple = new Couple(people[v], Person.random(!people[v].getGender()));
        }
        Gen nextGen = new Gen(nextCouple, gen.getDisease(), gen.getPenetrance());
    createHeiarchy(nextCouple, n + 1, nextGen);
    }
}   
    //ensures at least 1 individual is affected in a pedigree
    public boolean checkAscertainment(){
        for(Generation g: heiarchy.getHeiarchy()){
            for(Couple c: g.getGeneration()){
                if((c.getHusband() != null && c.getHusband().isPenetranceAffected()) || (c.getWife() != null &&c.getWife().isPenetranceAffected()))
                    return true;
            }
        }
        return false;
    }

    public void clearHeiarchy(){
        heiarchy.getHeiarchy().clear();
        heiarchy.addGeneration(0, new Generation());
        heiarchy.addGeneration(1, new Generation());
        heiarchy.addGeneration(2, new Generation());
        heiarchy.addGeneration(3, new Generation());
        heiarchy.addGeneration(4, new Generation());
    }

    private void linkParentChild(Couple parents, ArrayList<Person> children){
        for(int x=0; x<children.size(); x++){
            parents.getHusband().addChild(children.get(x));
            parents.getWife().addChild(children.get(x));
            children.get(x).addParent(parents);
        }
    }

}

    