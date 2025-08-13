package com.example.legacy;
import com.google.common.base.Optional; 
public class GuavaOptionalUser {
  public Optional<String> id(String maybe){
    return (maybe == null || maybe.isEmpty()) ? Optional.absent() : Optional.of(maybe);
  }
}
