package com.example;

import com.microsoft.azure.functions.HttpRequestMessage;
import com.microsoft.azure.functions.HttpResponseMessage;
import com.microsoft.azure.functions.HttpStatus;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.RETURNS_SELF;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

@QuarkusTest
class HelloFunctionTest {

    @Inject
    HelloFunction function;

    @Test
    @SuppressWarnings("unchecked")
    void returnsHelloWorldJson() {
        HttpRequestMessage<Optional<String>> request = mock(HttpRequestMessage.class);
        HttpResponseMessage.Builder builder = mock(HttpResponseMessage.Builder.class, RETURNS_SELF);
        HttpResponseMessage response = mock(HttpResponseMessage.class);
        doReturn(builder).when(request).createResponseBuilder(HttpStatus.OK);
        doReturn(response).when(builder).build();

        assertSame(response, function.run(request));

        verify(builder).header("Content-Type", "application/json");
        verify(builder).body("{\"message\":\"Hello, World!\"}");
    }
}
