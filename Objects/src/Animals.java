public class Animals extends LivingThings{

    @Override
    public void breathe() {
        System.out.println("Animals breathe.");
    }

    @Override
    public void grow() {
        System.out.println("Animals grow.");
    }

    @Override
    public void speak() {
        System.out.println("Animals speak.");
    }
}
