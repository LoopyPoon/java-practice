package com.iholin.patterns.facade;

public class ComputerFacade {
    private CPU cpu = new CPU();
    private Memory memory = new Memory();
    private HardDrive hardDrive = new HardDrive();

    public void start() {
        System.out.println("=== Starting the computer ===");
        cpu.freeze();
        hardDrive.read();
        memory.load();
        cpu.execute();
        System.out.println("=== Ready ===");
    }

}
