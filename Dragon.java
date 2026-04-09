// Dragon mewarisi Monster menggunakan extends
public class Dragon extends Monster {

    // Atribut pribadi khusus Dragon
    private int fireDamage;

    // Konstruktor Dragon - panggil super() dulu, baru set fireDamage
    public Dragon(String name, int baseHp, int fireDamage) {
        super(name, baseHp); // Lapor ke Bapak (Monster) dulu
        this.fireDamage = fireDamage; // Set atribut sendiri
    }

    // Override monsterSound() agar Dragon punya suara sendiri
    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api!");
    }
}