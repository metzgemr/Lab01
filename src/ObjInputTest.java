public class ObjInputTest
{
    public static void main(String[] args)
    {
        SafeInputObj in = new SafeInputObj();

        String name = in.getNonZeroLenString("Enter name");
        int age = in.getRangedInt("Enter age", 1, 120);
        boolean done = in.getYNConfirm("Are you done");

        System.out.println(name + " " + age + " Done=" + done);
    }
}
