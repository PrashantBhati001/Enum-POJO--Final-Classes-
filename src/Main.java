//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //values()
        //ordinal()
        //valueOf()
        //name()

        for(EnumClass sample:EnumClass.values())
        {
            System.out.println(sample.ordinal());
        }

        EnumClass ec=EnumClass.valueOf("SUNDAY");
        System.out.println(ec.name());


        EnumSample s=EnumSample.getEnumSample(6);
        System.out.println(s.getComment());

        EnumSample1 s1=EnumSample1.FRIDAY;
        s1.getSum();

        EnumSample1 s2=EnumSample1.MONDAY;
        s2.getSum();

    }
}