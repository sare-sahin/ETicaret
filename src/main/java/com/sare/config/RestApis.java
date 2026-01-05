package com.sare.config;

public class RestApis {

        private static final String VERSION = "/v1";
        private static final String DEV = "/dev";
        private static final String BASE_URL = DEV + VERSION;

        public static final String KATEGORI = BASE_URL + "/kategori";
        public static final String KULLANICI = BASE_URL + "/kullanici";
        public static final String SEPET = BASE_URL + "/sepet";
        public static final String URUN = BASE_URL + "/urun";

}
