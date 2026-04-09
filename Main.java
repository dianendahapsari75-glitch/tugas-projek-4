public class Main {
    public static void main(String[] args) {

        // Instansiasi 1 objek Goblin - memanggil constructor Goblin
        
        Goblin goblin = new Goblin("roildeafj", 100);

        // Instansiasi 1 objek Dragon (Naga)
        // Parameter: (nama, baseHp, fireDamage)
        Dragon naga = new Dragon("Katrix", 500, 150);

        // Memanggil monsterSound() untuk kedua objek
        goblin.monsterSound();
        naga.monsterSound();
    }
}