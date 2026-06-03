package com.iholin.patterns.template;

public class CsvProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Read CSV");
    }

    @Override
    protected void processData() {
        System.out.println("Parsing by commas");
    }
}
