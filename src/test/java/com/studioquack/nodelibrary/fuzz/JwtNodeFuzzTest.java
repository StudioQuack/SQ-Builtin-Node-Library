package com.studioquack.nodelibrary.fuzz;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;
import com.code_intelligence.jazzer.junit.FuzzTest;
import com.studioquack.nodelibrary.nodes.codec.JwtNode;
import studioquack.StudioQuackError;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Malformed JWT tokens and configs fail closed. */
class JwtNodeFuzzTest {

    private final JwtNode node = new JwtNode();

    @FuzzTest(maxDuration = "2s")
    void fuzzMalformedJwt(FuzzedDataProvider data) {
        String operation = switch (data.consumeInt(0, 3)) {
            case 1 -> "verify";
            case 2 -> "decode";
            case 3 -> data.consumeString(24);
            default -> "sign";
        };
        String token = data.consumeBoolean()
                ? data.consumeString(700)
                : data.consumeString(180) + "." + data.consumeString(180) + "." + data.consumeString(180);
        Map<String, Object> cfg = new LinkedHashMap<>();
        cfg.put("operation", operation);
        cfg.put("alg", data.consumeString(40));
        cfg.put("secret", data.consumeString(80));
        cfg.put("private_key", data.consumeString(300));
        cfg.put("public_key", data.consumeString(300));
        cfg.put("clock_skew_seconds", Integer.toString(data.consumeInt(0, 120)));
        Map<String, Object> input = new LinkedHashMap<>();
        input.put("token", token);
        input.put("operation", data.consumeString(24));
        if (data.consumeBoolean()) {
            input.put("claims", data.consumeString(160));
        } else {
            Map<String, Object> claims = new LinkedHashMap<>();
            claims.put("sub", data.consumeString(48));
            input.put("claims", claims);
        }
        try {
            node.handle(request(cfg, input), null);
        } catch (StudioQuackError rejected) {
            return;
        }
    }

    private static Map<String, Object> request(Map<String, Object> cfg, Map<String, Object> input) {
        List<Map<String, Object>> params = new ArrayList<>();
        cfg.forEach((key, value) -> {
            Map<String, Object> param = new LinkedHashMap<>();
            param.put("shortCode", key);
            param.put("value", value);
            params.add(param);
        });
        Map<String, Object> nodeData = new LinkedHashMap<>();
        nodeData.put("configurationParameters", params);
        Map<String, Object> currentNode = new LinkedHashMap<>();
        currentNode.put("data", nodeData);
        Map<String, Object> executionContext = new LinkedHashMap<>();
        executionContext.put("currentNode", currentNode);
        Map<String, Object> request = new LinkedHashMap<>();
        request.put("executionContext", executionContext);
        request.put("inputVariables", Map.of("input", input));
        return request;
    }
}
