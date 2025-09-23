package com.rushi.springboot_hospital_management_system.util;

import lombok.Data;

@Data
public class ResponseStructure<T> {
private String msg;
private int status;
private T data;

}
