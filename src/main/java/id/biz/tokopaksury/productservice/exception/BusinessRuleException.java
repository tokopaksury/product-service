package id.biz.tokopaksury.productservice.exception;

public class BusinessRuleException extends RuntimeException {   // jadi 422
    public BusinessRuleException(String message) { super(message); }
}
