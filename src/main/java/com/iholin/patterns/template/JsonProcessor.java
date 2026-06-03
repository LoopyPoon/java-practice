package com.iholin.patterns.template;

public class JsonProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Read JSON");
    }

    @Override
    protected void processData() {
        System.out.println("Deserializable objects");
    }
}
