package com.example.basickotlin

import java.util.Scanner

fun main(){
//    val a=12;
//    val b =20;
//    val max:Int;
//    max = if(a > b) a else b;
//    println("$max");
    var a:Int
    var b:Int
    var c:Int
    var max:Int
    var scanner = Scanner(System.`in`)
    print("Input a: ")
    a = scanner.nextInt()
    print("Input b: ")
    b = scanner.nextInt()
    print("Input c: ")
    c = scanner.nextInt()
    if(a > b && a > c)
        max = a
    else if(b > c && b > a)
        max = b
    else
        max = c
    println("Max: $max")

}
