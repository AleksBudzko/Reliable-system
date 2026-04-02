package com.reliable_system

import org.springframework.boot.fromApplication
import org.springframework.boot.with


fun main(args: Array<String>) {
    fromApplication<ReliableSystemApplication>().with(TestcontainersConfiguration::class).run(*args)
}
