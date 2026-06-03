package com.iholin.patterns.builder;

public class BuilderDemo {
    public static void main(String[] args) {
        User user = new User.Builder("Ivan", "Ivanov")
                .age(25)
                .email("ivan@mail.ru")
                .city("Moscow")
                .build();

        System.out.println(user);
    }
}
