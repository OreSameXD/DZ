import java.util.ArrayList;
import java.util.List;

public class mnogo {
    public static void main(){
        List<String> str = new ArrayList<>();
        str.add("Гена");
        str.add("Гена");
        str.add("Вася");
        str.add("Зига");
        str.add("Елена");
        str.add("Екатя");
        str.add("Екатерина");

         // Проверяет начинается ли хоть 1 элемент с Е
        //System.out.println(str.stream().anyMatch(element-> element.startsWith("Е")));
        //str.stream().filter(su-> su.startsWith("Е")).forEach(su-> System.out.println(su));
        //str.stream().map(element-> element.toUpperCase()).forEach(element-> System.out.println(element));
        //str.stream().sorted().forEach(element-> System.out.println(element));
        //System.out.println(str.stream().distinct().toList()); //distinct - убиарет дубликаты и в лист переводит
        //System.out.println(str.stream().skip(5).toList());
        //System.out.println(str.stream().findAny());
        /*List<String> str2 = new ArrayList<>();
        str2.add("1");
        str2.add("2");
        str2.add("3");
        str2.add("4");
        str2.add("5");
        System.out.println(str2.stream().mapToInt(element -> Integer.parseInt(element)).sum());*/
        List<String> str3 = new ArrayList<>();
        str3.add("Adfdsf");
        str3.add("Adfdsf");
        str3.add("sddfdsf");
        str3.add("sddfdsf");
        System.out.println(str3.stream().filter(element -> element.startsWith("A")).toList());
        List<Integer> str4 = new ArrayList<>();
        str4.add(3);
        str4.add(6);
        str4.add(1);
        str4.add(7);
        str4.add(4);
        str4.stream().forEach(element-> System.out.println(element * 2));




    }

}
