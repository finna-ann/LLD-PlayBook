package Creational.Builder.Assignment.que8;

import java.util.HashMap;
import java.util.Map;

class HTTP{
    private final String url;
    private final String method;
    private final Map<String,String> headers;
    private final String body;
    private final int timeout;

    HTTP(HTTPBuilder builder){
        this.url=builder.url;
        this.method=builder.method;
        this.headers=builder.headers;
        this.body=builder.body;
        this.timeout=builder.timeout;
    }
    public String toString() {
        return """
                ===================================
                  URL        : %s
                  Method     : %s
                  Headers    : %s
                  Body       : %s
                  Timeout    : %s
                ===================================""".formatted(
                url, method, headers!=null?headers:"None", body!=null?body:"None", timeout
        );
    }
}

class HTTPBuilder{
    String url;
    String method;
    Map<String,String> headers = new HashMap<>();
    String body;
    int timeout=30;

    public HTTPBuilder setUrl(String url){this.url=url;return this;}
    public HTTPBuilder setMethod(String method){this.method=method;return this;}
    public HTTPBuilder setHeaders(String key, String val){this.headers.put(key, val);return this;}
    public HTTPBuilder setBody(String body){this.body=body;return this;}
    public HTTPBuilder setTimeout(int timeout){this.timeout=timeout;return this;}

    public HTTP build(){
        if(url==null){throw new IllegalStateException("url is required");}
        if(method==null){throw new IllegalStateException("method is required");}
        return new HTTP(this);
    }

}

public class HTTPBuilderSystem {
    public static void main(String[] args) {
        HTTP p1 = new HTTPBuilder().setUrl("https://example.com/").setMethod("get").build();
        System.out.println(p1);

        HTTP p2 = new HTTPBuilder()
                .setUrl("https://example.com/")
                .setMethod("post")
                .setHeaders("Content-Type", "application/json")
                .setHeaders("Authorization", "Bearer token123")
                .setBody("{\"user\": \"silver-ann\", \"password\": \"silver123\"}")
                .setTimeout(60)
                .build();

        System.out.println(p2);
    }
}
