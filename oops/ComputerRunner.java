class ComputerRunner {
    public static void main(String[] args) {
        Computer comp1 = new Computer();
        comp1.display();

        Computer comp2 = new Computer("Hp", "Silver", "Hp", 13, 8);
        comp2.display();

        Computer comp3 = new Computer(comp2);
        comp3.display();
        
    }
}
