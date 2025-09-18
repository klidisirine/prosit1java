public class Zoo  {
    Animal[] animals;
    String name;
    String city;
    int nbrCges;
    Zoo(String name,String city,int nbrCges){
       this.name=name;
       this.city=city;
       this.nbrCges=nbrCges;
    }
    void displayZoo (){
        System.out.print("name:"+name+ "city:"+city+ "nbr cges: "+nbrCges);
    }

    @Override
    public String toString() {
        return ("name:"+name+ "city:"+city+ "nbr cges: "+nbrCges);

    }
}
