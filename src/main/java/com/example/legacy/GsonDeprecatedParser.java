package com.example.legacy;
import com.google.gson.*;
public class GsonDeprecatedParser {
  public JsonObject parse(String s){
    JsonParser p = new JsonParser();
    JsonElement el = p.parse(s);
    char c = new JsonPrimitive("Z").getAsCharacter(); 
    return el.getAsJsonObject();
  }
}
