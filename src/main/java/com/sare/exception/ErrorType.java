package com.sare.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import static org.springframework.http.HttpStatus.*;

@Getter
@AllArgsConstructor
public enum ErrorType {

    USER_NOTFOUND(2001, "Kullanıcı bulunamadı.", INTERNAL_SERVER_ERROR),
    URUN_NOTFOUND(2002, "Id si verilen ürün bulunamadı.", INTERNAL_SERVER_ERROR),
    SEPET_NOTFOUND(2003, "KullanıcıId si verilen sepet e ait kayıt bulunamadı.", INTERNAL_SERVER_ERROR),
    SEPET_URUN_NOTFOUND(2004, "Id si verilen ürün ilgili sepette bulunamadı.", INTERNAL_SERVER_ERROR),

    BADREQUEST(4002, "Girilen parametreler hatalıdır.",BAD_REQUEST),
    SIFREHATASI(4003, "Girilen şifreler uyuşmamaktadır.",BAD_REQUEST),
    EMAIL_SIFRE_HATASI(4004, "Kullanıcı adı ya da şifre hatalıdır.", BAD_REQUEST),
    EXISTED_KATEGORI(4005, "Bu kategori zaten kayıtlıdır.", BAD_REQUEST),

    INVALID_TOKEN(4999, "Geçersiz token bilgisi", FORBIDDEN),
    INTERNAL_SERVER(5000, "Sunucuda beklenmeyen bir hata",INTERNAL_SERVER_ERROR);

    int code;
    String message;
    HttpStatus httpStatus;

}
