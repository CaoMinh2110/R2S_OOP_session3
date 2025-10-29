package session5;

public enum ErrorMessage {
    INVALID_NUM("This field required a positive number!"),
    ID_DUPLICATED("ID duplicated! Please try again!"),
    PRODUCT_LIMIT_EXCEEDED("You can ony store 10 product!"),
    PRODUCT_NOT_FOUND("Product not found!"),

    ;

    private final String message;

    ErrorMessage(String message) {
        this.message = "\nError: " + message;
    }

    public String getMessage() {
        return message;
    }
}
