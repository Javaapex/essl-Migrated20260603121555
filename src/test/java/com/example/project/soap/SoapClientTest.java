```java
package com.example.project.soap;

import com.example.project.soap.SoapClient;
import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.MessageFactory;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private SOAPConnection soapConnection;

    @Mock
    private MessageFactory messageFactory;

    @InjectMocks
    private SoapClient soapClient;

    @BeforeEach
    public void setup() {
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
        when(messageFactory.newInstance()).thenReturn(messageFactory);
    }

    @Test
    public void testCallSoapValidDates() throws Exception {
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        SOAPMessage response = soapClient.callSoap(fromDate, toDate);
        assertNotNull(response);
        verify(soapConnection).call(any(SOAPMessage.class), SOAP_URL);
    }

    @Test
    public void testCallSoapNullFromDate() {
        String fromDate = null;
        String toDate = "2022-01-31";

        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoapNullToDate() {
        String fromDate = "2022-01-01";
        String toDate = null;

        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        SOAPMessage message = soapClient.buildRequest(fromDate, toDate);
        assertNotNull(message);
        assertEquals("GetTransactionsLog", message.getSOAPBody().getChildElements().next().getLocalName());
    }

    @Test
    public void testBuildRequestNullFromDate() {
        String fromDate = null;
        String toDate = "2022-01-31";

        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }

    @Test
    public void testBuildRequestNullToDate() {
        String fromDate = "2022-01-01";
        String toDate = null;

        assertThrows(Exception.class, () -> soapClient.buildRequest(fromDate, toDate));
    }
}
```