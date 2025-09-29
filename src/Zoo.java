public class Zoo  {
    Animal[] animals;
    String name;
    String city;
    public static final int nbrCges=25;
    int count=0;

    Zoo(String name,String city,int nbrCges){

        animals=new Animal[nbrCges];
       this.name=name;
       this.city=city;
       // tableau fixe de taille constante
        animals =new Animal[nbrCges];
    }
    void displayZoo (){
        System.out.print("name:"+name+ "city:"+city+ "nbr cges: "+nbrCges);//sout
    }

    @Override
    public String toString() {
        return ("name:"+name+ "city:"+city+ "nbr cges: "+nbrCges);

    } // instruction 10
  boolean addAnimal(Animal animal){
        // instruction 12
      if (count> animals.length){
          System.out.println("zoo plein");
          return false;
      }
      if( searchAnimal(animal)!=-1){
          System.out.println("animal exist");
          return false;
      }
        animals[count]=animal;
        count++;
        return true;

    } // instruction 11
int searchAnimal(Animal animal){
         for (int i=0;i<animals.length;i++) {
             if (animals[i] != null && animals[i].name.equals(animal.name)) {
                 return i;
             }
         }
             return -1;
         }
         //instruction 13
    boolean removeAnimal(Animal animal){
        int index = searchAnimal(animal); // cherche l'animal
        if (index == -1) return false;    // non trouvé

        // décale les animaux suivants
        for (int i = index; i < count - 1; i++) {
            animals[i] = animals[i + 1];
        }

        animals[count - 1] = null; // dernière case vide
        count--;                   // décrémente le compteur
        return true;               // succès
    }

    boolean iszoofull(){
        return count >= nbrCges;
    }
    static Zoo comparerZoo(Zoo z1, Zoo z2) {
        if (z1.count >= z2.count) {
            return z1; // Zoo avec le plus d’animaux
        } else {
            return z2;
        }
    }

}


