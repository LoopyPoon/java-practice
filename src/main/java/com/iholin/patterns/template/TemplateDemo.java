package com.iholin.patterns.template;

public class TemplateDemo {
    public static void main(String[] args) {

        DataProcessor csv = new CsvProcessor();
        csv.process();

        DataProcessor json = new JsonProcessor();
        json.process();
    }
}
