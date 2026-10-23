package com.iron.kotlin.demo

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import kotlin.random.Random

@SpringBootTest
class DemoApplicationTests {

	@Test
	fun contextLoads() {
	}

	@Test
	fun lotto() {
		repeat(5) {
			val winBall = (1..45).shuffled().take(6).sorted()
			println(winBall)
		}
	}

	@Test
	fun pension() {
		repeat(5) {
			val winNumber = List(6) { Random.nextInt(10) }
			println(winNumber)
		}
	}
}
