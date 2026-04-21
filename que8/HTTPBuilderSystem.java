package Creational.Builder.Assignment.que8;

class HTTP{
    private final String url;
    private final String method;
    private final String headers;
    private final String body;
    private int timeout= 30;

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
    String headers;
    String body;
    int timeout=30;

    public HTTPBuilder setUrl(String url){this.url=url;return this;}
    public HTTPBuilder setMethod(String method){this.method=method;return this;}
    public HTTPBuilder setHeaders(String headers){this.headers=headers;return this;}
    public HTTPBuilder setBody(String body){this.body=body;return this;}
    public HTTPBuilder setTimeout(int timeout){this.timeout=timeout;return this;}

    public HTTP build(){
        if(url==null){throw new IllegalArgumentException("url is required");}
        if(method==null){throw new IllegalArgumentException("method is required");}
        return new HTTP(this);
    }

}

public class HTTPBuilderSystem {
    public static void main(String[] args) {
        HTTP p1 = new HTTPBuilder().setUrl("Abc").setMethod("post").build();
        System.out.println(p1);
    }
}
