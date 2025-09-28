package com.example.designpatterns.structural.adapter;

/*
 Simulated legacy payment gateway that accepts an XML payload.
 In a real integration this might be an external JAR or third-party SDK.
*/
public class LegacyPaymentGateway {
    public String makePaymentXml(String xmlPayload) throws Exception {
        if (xmlPayload == null || xmlPayload.isBlank()) throw new IllegalArgumentException("xml required");
        // simulate processing
        if (Math.random() < 0.2) {
            // simulate transient failure
            throw new Exception("Legacy gateway timeout");
        }
        // success response
        return "<response><status>OK</status><tx>12345</tx></response>";
    }
}
