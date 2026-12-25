package com.zixi.records;

/**
 * record jdk14后的新特性，纪录类record= entity + lombok
 */
public record StudentRecord(String id, String name,String professional, String email) {}
