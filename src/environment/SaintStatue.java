package environment;

public class SaintStatue implements ReligiousSign {
    private final String material;

    public SaintStatue(String material) {
        this.material = material;
    }

    @Override
    public void shakeHead() {
        System.out.println("  *Статуя из " + material + " медленно качает головой*");
    }
}
