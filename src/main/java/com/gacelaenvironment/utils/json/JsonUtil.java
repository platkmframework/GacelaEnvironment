/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gacelaenvironment.utils.json;

import java.io.FileWriter;
import java.io.Reader;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils; 

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader; 
/**
 *
 * @author eigta
 */
public class JsonUtil {
	/**
	 * 
	 */
	private static Gson  gson;
	 
	/**
	 * description: constructor
	 */
	private JsonUtil() {
		super();
	}

	/**
	 * description: init
	*/
	public static void init(String dateFormat, String dateTimeFormat, String timeFormat) {
		
		gson = new GsonBuilder().registerTypeAdapter(LocalDate.class,
                (JsonSerializer<LocalDate>) new JsonSerializer<LocalDate>() {

            @Override//from   w  w  w.ja  va 2 s. c o  m
            public JsonElement serialize(LocalDate t, java.lang.reflect.Type type,
                    JsonSerializationContext jsc) {
                if (t != null) {
                    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(dateFormat);
                    return new JsonPrimitive(t.format(dateTimeFormatter));
                } else {
                    return null;
                }
            }
        }).registerTypeAdapter(LocalDate.class,
                (JsonDeserializer<LocalDate>) new JsonDeserializer<LocalDate>() {

                    @Override
                    public LocalDate deserialize(JsonElement je, java.lang.reflect.Type type,
                            JsonDeserializationContext jdc) {
                    	if (StringUtils.isNotBlank(je.getAsJsonPrimitive().getAsString())) {
                            return LocalDate.parse(
                                    je.getAsJsonPrimitive().getAsString().substring(0, 10).trim(),
                                    DateTimeFormatter.ofPattern(dateFormat));
                        } else {
                            return null;
                        }
                    }
                })
				
        .registerTypeAdapter(LocalDateTime.class,
                (JsonSerializer<LocalDateTime>) new JsonSerializer<LocalDateTime>() {

                    @Override
                    public JsonElement serialize(LocalDateTime t, java.lang.reflect.Type type,
                            JsonSerializationContext jsc) {
                        if (t != null) {
                            DateTimeFormatter dateTimeFormatter = DateTimeFormatter
                                    .ofPattern(dateTimeFormat);
                            return new JsonPrimitive(t.format(dateTimeFormatter));
                        } else {
                            return null;
                        }
                    }
                })
        .registerTypeAdapter(LocalDateTime.class, (JsonDeserializer<LocalDateTime>) (JsonElement je,
                java.lang.reflect.Type type, JsonDeserializationContext jdc) -> {
            if (StringUtils.isNotBlank(je.getAsJsonPrimitive().getAsString())) {
                return LocalDateTime.parse(je.getAsJsonPrimitive().getAsString().trim(),
                        DateTimeFormatter.ofPattern(dateTimeFormat));
            } else {
                return null;
            }
        })
    
        .registerTypeAdapter(LocalTime.class,
                (JsonSerializer<LocalTime>) new JsonSerializer<LocalTime>() {

                    @Override
                    public JsonElement serialize(LocalTime t, java.lang.reflect.Type type,
                            JsonSerializationContext jsc) {
                        if (t != null) {
                            DateTimeFormatter dateTimeFormatter = DateTimeFormatter
                                    .ofPattern(timeFormat);
                            return new JsonPrimitive(t.format(dateTimeFormatter));
                        } else {
                            return null;
                        }
                    }
                })
        .registerTypeAdapter(LocalTime.class, (JsonDeserializer<LocalTime>) (JsonElement je,
                java.lang.reflect.Type type, JsonDeserializationContext jdc) -> {
            if (je.getAsJsonPrimitive().getAsString() != null) {
                return LocalTime.parse(je.getAsJsonPrimitive().getAsString().trim(),
                        DateTimeFormatter.ofPattern(timeFormat));
            } else {
                return null;
            }
        })
        .registerTypeAdapter(Timestamp.class,
                (JsonSerializer<Timestamp>) new JsonSerializer<Timestamp>() {

                    @Override
                    public JsonElement serialize(Timestamp t, java.lang.reflect.Type type,
                            JsonSerializationContext jsc) {
                        if (t != null) {
                            DateTimeFormatter dateTimeFormatter = DateTimeFormatter
                                    .ofPattern(dateTimeFormat);
                            return new JsonPrimitive(dateTimeFormatter.format(t.toLocalDateTime()));
                        } else {
                            return null;
                        }
                    }
                })
        .registerTypeAdapter(Timestamp.class, (JsonDeserializer<Timestamp>) (JsonElement je,
                java.lang.reflect.Type type, JsonDeserializationContext jdc) -> {
            if (je.getAsJsonPrimitive().getAsString() != null) {
            	DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(dateTimeFormat);
            	LocalDateTime localDateTime = LocalDateTime.from(dateTimeFormatter.parse(je.getAsJsonPrimitive().getAsString().trim()));
                return Timestamp.valueOf(localDateTime);
            } else {
                return null;
            }
        }).serializeNulls().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE)
        .create();
	}

	/**
	 * description: string to object
	 * @param <E>: object
	 * @param json: string
	 * @param class1: class
	 * @return object result
	 * @throws JsonException : error
	 */
    public static <E> E jsonToObject(String json, Class<E> class1) 
    { 
        return gson.fromJson(json, class1);
    }
    /**
     * description: create object from references
     * @param <E>: class result
     * @param json: JSON string
     * @param TypeReference: reference
     * @return object from JSON string
     * @throws JsonException : error
     */
    public static <E> E jsonToObjectTypeReference(String json, TypeToken<E> TypeReference)  
    { 
        return gson.fromJson(json, TypeReference);
    }
    
    public static <E> E jsonToObjectTypeReference(JsonReader jsonReader, TypeToken<E> TypeReference) 
    { 
        return gson.fromJson(jsonReader, TypeReference);
    }
    
	/**
	 * description: jston to object list
	 * @param <E>: class type
	 * @param json: string json
	 * @param class1: class type
	 * @return list result
	 * @throws JsonException - error
	 */
	public static <E> List<E> jsonToListObject(String json,  Class<E> class1) {
            return gson.fromJson(json, TypeToken.getParameterized(ArrayList.class, class1).getType());
	}	

	/**
	 * description: object to json
	 * @param result: objcet
	 * @return json string
	 * @throws JsonException : error
	 */
	public static String objectToJson(Object result) {
		 
            if(result == null || StringUtils.isEmpty(result.toString().trim())) return "";
            if(result instanceof String) return result.toString();

           return gson.toJson(result);
		 
	}
	
	/**
	 * description: object to json
	 * @param result: objcet 
	 * @return json string
	 * @throws JsonException : error
	 */
	public static String objectToJsonByType(Object result, Type type) {
            return gson.toJson(result, type);
		 
	}

	public static void toJson(Object object, FileWriter fileWriter) {
		gson.toJson(object, fileWriter);
	}
	
	public static <E> E fromJson(Reader reader, Class<E> classType) {
		return gson.fromJson(reader, classType);
	}
    
}
