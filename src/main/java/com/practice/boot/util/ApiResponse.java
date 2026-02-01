package com.practice.boot.util;

import lombok.Data;

import java.util.Date;

@Data
public class ApiResponse<T> {
   private boolean success;
   private String message;
   private T data;

   private Date timeStamp;

   public static <T>ApiResponse<T> success(T data, String message){

      ApiResponse<T> apiResponse= new ApiResponse<>();
      apiResponse.success = true;
      apiResponse.data=data;
      apiResponse.message=message;
      apiResponse.timeStamp=new Date();
      return apiResponse;
   }

   public static <T>ApiResponse<T> failure(T data,String message){
      ApiResponse<T> apiResponse = new ApiResponse<>();
      apiResponse.data=data;
      apiResponse.message=message;
      apiResponse.timeStamp=new Date();
      return apiResponse;
   }
}
