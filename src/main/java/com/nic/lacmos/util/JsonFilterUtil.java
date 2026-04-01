package com.nic.lacmos.util;

import java.util.Map;
import java.util.Set;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class JsonFilterUtil {

	private static final ObjectMapper mapper = new ObjectMapper();

    /**
     * Filters JSON based on allowed fields map.
     * 
     * @param input Original JSON
     * @param allowedFields Map where:
     *        Key   = Root Node name
     *        Value = Set of allowed fields inside that node
     */
    public static JsonNode filter(JsonNode input, Map<String, Set<String>> allowedFields) {

        ObjectNode result = mapper.createObjectNode();

        for (Map.Entry<String, Set<String>> entry : allowedFields.entrySet()) {

            String rootNodeName = entry.getKey();
            Set<String> fieldsToKeep = entry.getValue();

            JsonNode originalNode = input.get(rootNodeName);

            if (originalNode != null && originalNode.isObject()) {

                ObjectNode filteredNode = mapper.createObjectNode();

                for (String field : fieldsToKeep) {
                    if (originalNode.has(field)) {
                        filteredNode.set(field, originalNode.get(field));
                    }
                }

                result.set(rootNodeName, filteredNode);
            }
        }

        return result;
    }
}
