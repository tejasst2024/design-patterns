package com.tejas.design_patterns;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.jayway.jsonpath.Configuration;
import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.Option;
import com.jayway.jsonpath.ReadContext;
import com.jayway.jsonpath.spi.json.JacksonJsonNodeJsonProvider;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Test {

    public static void main(String[] args) throws JsonProcessingException {
        Configuration conf = Configuration.builder().jsonProvider(new JacksonJsonNodeJsonProvider())
                .options(Option.ALWAYS_RETURN_LIST, Option.SUPPRESS_EXCEPTIONS).build();
        String json = "{\n" +
                "    \"customerProfile\": {\n" +
                "        \"allPhoneLastUpdates\": [\"2024-07-08T18:42:09.411Z\",\"2024-06-08T18:42:09.411Z\",\"2024-03-08T18:42:09.411Z\"]\n" +
                "    }\n" +
                "}";
        JsonNode jsonNode = new ObjectMapper().readTree(json);
        System.out.println(Optional.ofNullable(jsonNode.get("randomValue")).map((val) -> val.get("test")).orElseGet(() -> null));
        ReadContext readContext = JsonPath.using(conf).parse(jsonNode);
        readContext.read("$.customerProfile.allPhoneLastUpdates.min()");

        List<Integer> integers = Arrays.asList(new Integer[2]);
        System.out.println(integers.size() > 1 ? integers.get(1) : null);
    }
}
