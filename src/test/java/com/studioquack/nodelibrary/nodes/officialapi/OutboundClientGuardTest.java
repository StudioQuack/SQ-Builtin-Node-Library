package com.studioquack.nodelibrary.nodes.officialapi;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OutboundClientGuardTest {

    @Test
    void dataAndSocialClientsRefuseMetadataMeshAndLan() {
        DataNodeSupport.DataHttpException data = assertThrows(DataNodeSupport.DataHttpException.class,
                () -> DataNodeSupport.get("http://169.254.169.254/latest/", Map.of(), null, 2));
        assertTrue(data.getMessage() != null && !data.getMessage().isBlank());
        assertThrows(DataNodeSupport.DataHttpException.class,
                () -> DataNodeSupport.get("http://[::ffff:169.254.169.254]/", Map.of(), null, 2));
        assertThrows(DataNodeSupport.DataHttpException.class,
                () -> DataNodeSupport.get("http://100.64.0.1/", Map.of(), null, 2));
        assertThrows(DataNodeSupport.DataHttpException.class,
                () -> DataNodeSupport.get("http://[fd7a:115c:a1e0::1]/", Map.of(), null, 2));
        assertThrows(DataNodeSupport.DataHttpException.class,
                () -> DataNodeSupport.get("http://10.0.0.1/", Map.of(), null, 2));

        assertThrows(SocialHttp.ApiException.class,
                () -> SocialHttp.getJson("http://169.254.169.254/", null, null, 2));
        assertThrows(SocialHttp.ApiException.class,
                () -> SocialHttp.getJson("http://[::ffff:100.64.0.1]/", null, null, 2));
        assertThrows(SocialHttp.ApiException.class,
                () -> SocialHttp.getJson("http://192.168.1.1/", null, null, 2));
    }
}
