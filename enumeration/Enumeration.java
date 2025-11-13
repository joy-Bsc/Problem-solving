package enumeration;

enum Teams{
    MCI,MU,LFC,ARC,EVE
}
enum LaLiga{
    Barcelona(26) ,RealMadrid(15),Athletico(12);

    private int numOfTitleWon;

    LaLiga(int titles){
         numOfTitleWon = titles;
    }

    public int getNumOfTitleWon(){
        return numOfTitleWon;
    }
}
public class Enumeration {
    public static void main(String[] args) {
        Teams team = Teams.MCI;
        System.out.println(team);

        Teams[] EPL = Teams.values();
        for (Teams teams : EPL) {
            System.out.println(teams);
        }

         LaLiga spanishTeam = LaLiga.RealMadrid;
         System.out.println(spanishTeam.getNumOfTitleWon());

          for(LaLiga laLiga : LaLiga.values()){
              System.out.println(laLiga);
              System.out.println(laLiga.getNumOfTitleWon());
          }
    }
}
