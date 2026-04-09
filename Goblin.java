// Goblin mewarisi Monster menggunakan extends
public class Goblin extends Monster {

    // Tidak perlu atribut tambahan

    // Konstruktor Goblin - wajib memanggil super() di baris pertama
    public Goblin(String name, int baseHp) {
        super(name, baseHp); // Memanggil konstruktor milik Monster (Bapak)
    }

    // Override monsterSound() agar Goblin punya suara sendiri
    @Override
    public void monsterSound() {
        System.out.println("Kikikik! Goblin mengendap-endap!");
    }
}
