public enum EnumSample1 {

    MONDAY{
        @Override
        public void getSum()
        {
            System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@");
        }
    },
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public void getSum(){
        System.out.println("##############################");
    }
}
