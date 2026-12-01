package com.baidu.p055ar.ihttp;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public interface IHttpResponse {
    int getCode();

    String getContent();

    int getContentLength();

    String getHeader(String str);

    String getMessage();

    InputStream getStream();

    boolean isSuccess();
}
