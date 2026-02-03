import java.lang.reflect.Array;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

//1
        ArrayList<String> books=new ArrayList<>();
        books.add("Harry Potter");
        books.add("The Little Prince");
        books.add("Little Women");
        books.add("Pride and Prejudice");
        books.add("Mary Poppins");
        for (int i=0; i<books.size(); i++){
            for(int j=i+1; j<books.size(); j++){
                if
                (books.get(i).equals(books.get(j))){
                    books.remove(j);
                }
            }
        }
        System.out.println("1. Books: "+books);


//2
        ArrayList<String> movies=new ArrayList<>();
        movies.add("Walking Dead");
        movies.add("Interstellar");
        movies.add("Desperate Housewives");
        movies.add("Game of Thrones");
        movies.add("Breaking Bad");
        String longest=movies.get(0);
        for (int i=1; i<movies.size(); i++){
            if
              (movies.get(i).length()>longest.length()){
                longest= movies.get(i);
            }
        }
        System.out.println("2. Longest movie: "+longest);


//3
        ArrayList<String> foods=new ArrayList<>();
        foods.add("Manty");
        foods.add("Burger");
        foods.add("Pizza");
        foods.add("Lagman");
        foods.add("Pizza");
        int count=0;
        for(int i=0; i<foods.size(); i++){
        if
            (foods.get(i).equals("Pizza")){
            count++;
           }
        }
        System.out.println("3. Pizza count "+count);


//4
        ArrayList<String> fruits=new ArrayList<>();
        fruits.add("Apricot");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Kiwi");
        fruits.add("Peach");
        for (int i=0; i<fruits.size(); i++) {
            if
              (fruits.get(i).equals("Banana")) {
                fruits.remove(i);
                i--;
            }
        }
        System.out.println("4. Fruits: "+fruits);


//5
        ArrayList<String> colors=new ArrayList<>();
        colors.add("Red");
        colors.add("blue");
        colors.add("White");
        colors.add("Green");
        colors.add("Orange");
        for (int i=0; i<colors.size(); i++){
            colors.set(i, "Black");
        }
        System.out.println("5. Colors: "+colors);

//6
        ArrayList<String> sports=new ArrayList<>();
        sports.add("Tennis");
        sports.add("Football");
        sports.add("Basketball");

        boolean hasFootball=false;
        boolean hasTennis=false;

        for (int i=0; i<sports.size(); i++){
            if
            (sports.get(i).equals("Football")){
                hasFootball=true;
            }
            if
            (sports.get(i).equals("Tennis")){
                hasTennis=true;
            }
        }
        System.out.println("6. Contains Football and Tennis: "+(hasFootball && hasTennis));



//7
        ArrayList<String> flowers=new ArrayList<>();
        flowers.add("Lily");
        flowers.add("Rose");
        flowers.add("Pion");
        flowers.add("Rose");
        int first=-1;
        int last=-1;
        for (int i=0; i<flowers.size(); i++){
            if (flowers.get(i).equals("Rose")){
                if (first== -1){
                    first=i;
                }
                last=i;
            }
        }
        System.out.println("7. First Rose: "+first);
        System.out.println("7. Last Rose: "+last);



//8
        ArrayList<String> animals=new ArrayList<>();
        animals.add("Lion");
        animals.add("Monkey");
        animals.add("Bear");
        animals.add("Lion");
        animals.add("Fox");
        animals.add("Bear");
        animals.add("Monkey");
        for(int i=0; i<animals.size(); i++){
            for(int j=i+1; j<animals.size(); j++){
                if
                (animals.get(i).equals(animals.get(j))){
                    animals.remove(j);
                }
            }
        }
        System.out.println("8. Animals: "+animals);



//9
        ArrayList<String> cities=new ArrayList<>();
        cities.add("New York");
        cities.add("Berlin");
        cities.add("Parish");
        cities.add("London");
        String[] cityArray=new String[cities.size()];
        for (int i=0; i<cities.size(); i++){
            cityArray[i]=cities.get(i);
        }
        System.out.println("9. Cities arrey: ");
        for (int i=0; i<cityArray.length; i++){
            System.out.println(cityArray[i]);
        }


//10
        int[]nums={1,2,3,4,5,6,7,8,9,10,11};
        ArrayList<Integer> numberList=new ArrayList<>();
        for (int i=0; i<nums.length; i++){
            numberList.add(nums[i]);
        }
        System.out.println("10. Numbers: "+numberList);


//11
        ArrayList<String> countries1=new ArrayList<>();
        countries1.add("USA");
        countries1.add("German");
        countries1.add("Japan");
        countries1.add("Italy");

        ArrayList<String> countries2=new ArrayList<>();
        countries2.add("South Korea");
        countries2.add("Italy");
        countries2.add("Kyrgyzstan");
        countries2.add("German");

        ArrayList<String> common=new ArrayList<>();
        for (int i=0; i<countries1.size(); i++){
            for(int j=0; j<countries2.size(); j++){
                if
                (countries1.get(i).equals(countries2.get(j))){
                    common.add(countries1.get(i));
                }
            }
        }
        System.out.println("11. Common countries: "+common);


//12
        ArrayList<String> names=new ArrayList<>();
        names.add("Sumaya");
        names.add("Aijana");
        names.add("Seyil");
        names.add("Akbermet");
        names.add("Adinay");
        for (int i=0; i<names.size(); i++) {
            if (names.get(i).length() % 2 == 0) {
                names.remove(i);
                i--;
            }
        }
        System.out.println("12. Names: "+names);



 //13
        ArrayList<String> songs=new ArrayList<>();
        songs.add("Diamond");
        songs.add("Heart");
        songs.add("Reflection");

        String shortest=songs.get(0);
        for(int i=1; i<songs.size(); i++){
            if(songs.get(i).length()<shortest.length()){
                shortest=songs.get(i);
            }
        }
        System.out.println("13. Shortest song: "+shortest);



//14
        ArrayList<String> words=new ArrayList<>();
        words.add("computer");
        words.add("cup");
        words.add("coffee");
        words.add("milk");
        for (int i=0; i<words.size(); i++){
            String w= words.get(i);
            w=w.replace("a","*")
                    .replace("o","*")
                    .replace("u","*")
                    .replace("e","*")
                    .replace("i","*");
            words.set(i,w);
        }
        System.out.println("14. Words "+words);



//15
        ArrayList<Integer> numbers=new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);

        ArrayList<Integer> even=new ArrayList<>();
        ArrayList<Integer> odd=new ArrayList<>();
        for(int i=0; i<numbers.size(); i++){
            int n=numbers.get(i);
            if(n%2==0){
                even.add(n);
            }else{
                odd.add(n);
            }
        }
        System.out.println("15. Even: "+even);
        System.out.println("15. Odd: "+odd);



//16
       ArrayList<String> days=new ArrayList<>();
       days.add("Monday");
       days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");
        for (int i=0; i<2; i++){
            String temp = days.remove(days.size()-1);
            days.add(0, temp);
        }
        System.out.println("16. Days: "+days);



//17
        ArrayList<String> students=new ArrayList<>();
        students.add("Aruuke");
        students.add("Sara");
        students.add("Amina");
        for (int i=0; i<students.size(); i++){
            if (students.get(i)==null){
                students.remove(i);
                i--;
            }
        }
        System.out.println("17. Students: "+students);





//18
        ArrayList<String> films = new ArrayList<>();
        films.add("La La Land");
        films.add("Titanic");
        films.add("Heart");

        String firstL = "", secondL = "";
        for (int i = 0; i < films.size(); i++) {
            String f = films.get(i);
            if (f.length() > firstL.length()) {
                secondL = firstL;
                firstL = f;
            } else if (f.length() > secondL.length()) {
                secondL = f;
            }
        }
        System.out.println("18. Second largest: " + secondL);



//19
        ArrayList<String> fr = new ArrayList<>();
        fr.add("Apple");
        fr.add("Banana");

        ArrayList<Integer> len = new ArrayList<>();
        for (int i = 0; i < fr.size(); i++) {
            len.add(fr.get(i).length());
        }
        System.out.println("19. Lengths: " + len);



//20
        ArrayList<ArrayList<String>> departments = new ArrayList<>();
        ArrayList<String> it = new ArrayList<>();
        it.add("Nursultan");
        it.add("Marat");

        ArrayList<String> hr = new ArrayList<>();
        hr.add("Seyil");
        departments.add(it);
        departments.add(hr);

        System.out.println("20. Departments:");
        for (int i = 0; i < departments.size(); i++) {
            System.out.println(departments.get(i));
        }
    }
}
