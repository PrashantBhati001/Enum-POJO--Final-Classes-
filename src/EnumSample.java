public enum EnumSample {

    MONDAY(1,"1st day"),
    TUESDAY(2,"2nd day"),
    WEDNESDAY(3,"3rd day"),
    THURSDAY(4,"4th day"),
    FRIDAY(5,"5th day"),
    SATURDAY(6,"6th day"),
    SUNDAY(7,"7th day");

    int val;
    String comment;

    EnumSample(int val,String comment)
    {
        this.val=val;
        this.comment=comment;
    }

    public int getVal()
    {
        return val;
    }

    public String getComment()
    {
        return comment;
    }

    public static EnumSample getEnumSample(int val)
    {
        for(EnumSample sample :EnumSample.values())
        {
            if(sample.getVal()==val)
            {
                return sample;
            }
        }

        return null;
    }

}
