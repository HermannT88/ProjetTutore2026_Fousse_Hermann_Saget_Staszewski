package HTTPServer;

public class Response {

    int code;
    String message;
    Boolean error;
    Object content;

    public Response(int code, String message, Boolean error, Object content) {
        this.code = code;
        this.message = message;
        this.error = error;
        this.content = content;
    }
}
