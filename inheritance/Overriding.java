package inheritance;
class Continent{
    String continentName;

    public Continent(String continentName) {
        this.continentName = continentName;
    }

    public void show(){
        System.out.println(continentName);
    }
}

class Country extends Continent{
    String countryName;

    public Country(String continentName, String countryName) {
        super(continentName);
        this.countryName = countryName;
    }
    @Override
    public void show(){
        System.out.println("Country Name :"+countryName +"|| Continent Name :"+continentName);
    }

    public void showContinent(){
        super.show();

    }
}
public class Overriding {
    public static void main(String[] args) {
          Country country = new Country("Europe", "USA");
          country.show();
          country.showContinent();
    }
}
