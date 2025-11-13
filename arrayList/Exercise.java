package arrayList;

import java.util.ArrayList;

public class Exercise {
    public static void main(String[] args) {
        ArrayList<String>author = new ArrayList<>();
        ArrayList<String>authorMod = new ArrayList<>();
        String[] splitted = null;
        String firstName = "";
        String lastName = "";
        String dob = "";
        author.add("jk,rowling,1965");
        author.add("jhDk,rowling,1971");
        author.add("kjhD,rowling,1920");
        author.add("Djhe,rowling,1880");
        author.add("Ijhi,rowling,1885");


        for(String s: author){
            splitted = s.split(",");
            firstName = splitted[0];
            lastName = splitted[1];
            dob = splitted[2];

            authorMod.add(firstName.substring(0,1).toUpperCase()+lastName.substring(0,1).toUpperCase()+","+dob);

        }
        System.out.println(authorMod);

        int max = Integer.parseInt(authorMod.get(0).split(",")[1]);
        int index = -1;

        for (int i = 0; i < authorMod.size(); i++) {
            if(max<Integer.parseInt(authorMod.get(i).split(",")[1])){
                max = Integer.parseInt(authorMod.get(i).split(",")[1]);
                index = i;

            }
        }
        System.out.println(authorMod.get(index));


    }
}
