package demo;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Json {
    public static String write(Object value) throws Exception {
        return new ObjectMapper().writeValueAsString(value);
    }
}
