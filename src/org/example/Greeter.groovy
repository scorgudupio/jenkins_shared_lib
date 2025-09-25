package org.example

class Greeter implements Serializable {
    String name
    Greeter(String name) { this.name = name }

    String greet() {
        return "你好, ${name}!"
    }
}
