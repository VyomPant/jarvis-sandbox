package com.example.hello;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class HelloControllerTest {
    @Test
    void greetsByName() {
        assertThat(new HelloController().hello("Jarvis")).isEqualTo("Hello, Jarvis!");
    }
}
