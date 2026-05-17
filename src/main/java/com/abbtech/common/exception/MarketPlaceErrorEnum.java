package com.abbtech.common.exception;

import com.abbtech.common.exception.BaseErrorService;

/**
 * Enum representing a set of sample error types.
 * Each error includes a specific error code, message, and corresponding HTTP status code.
 * Implements the {@link BaseErrorService} interface.
 */
public enum MarketPlaceErrorEnum implements BaseErrorService {

   /**
    * Error representing item not found.
    */
   ITEM_NOT_FOUND("ITEM_NOT_FOUND-ERROR-0001", "ITEM_NOT_FOUND", 400),

   /**
    * Product price is not allowed.
    */
   PRODUCT_PRICE_NOT_ALLOWED("PRODUCT_PRICE_NOT_ALLOWED-ERROR-0002", "PRODUCT_PRICE_NOT_ALLOWED", 400),

   /**
    * Brand not found.
    */
   BRAND_NOT_FOUND("BRAND_NOT_FOUND-ERROR-0003", "BRAND_NOT_FOUND", 400),

   /**
    * Category not found.
    */
   CATEGORY_NOT_FOUND("CATEGORY_NOT_FOUND-ERROR-0004", "CATEGORY_NOT_FOUND", 400),

   USER_NOT_FOUND("USER_NOT_FOUND-ERROR-0005", "USER_NOT_FOUND", 400),

   BASKET_NOT_FOUND("BASKET_NOT_FOUND-ERROR-0006", "BASKET_NOT_FOUND", 400),

   BASKET_EMPTY("BASKET_EMPTY-ERROR-0007", "BASKET_EMPTY", 400),

   ORDER_NOT_FOUND("ORDER_NOT_FOUND-ERROR-0008", "ORDER_NOT_FOUND", 400),

   PAYMENT_NOT_FOUND("PAYMENT_NOT_FOUND-ERROR-0009", "PAYMENT_NOT_FOUND", 400),

   NOTIFICATION_NOT_FOUND("NOTIFICATION_NOT_FOUND-ERROR-0010", "NOTIFICATION_NOT_FOUND", 400);

   /**
    * Error message.
    */
   final String message;

   /**
    * HTTP status code corresponding to the error.
    */
   final int httpStatus;

   /**
    * Unique error code.
    */
   final String errorCode;

   MarketPlaceErrorEnum(String errorCode, String message, int httpStatus) {
      this.errorCode = errorCode;
      this.message = message;
      this.httpStatus = httpStatus;
   }

   @Override
   public String getMessage() {
      return message;
   }

   @Override
   public int getHttpStatus() {
      return httpStatus;
   }

   @Override
   public String getErrorCode() {
      return errorCode;
   }
}
