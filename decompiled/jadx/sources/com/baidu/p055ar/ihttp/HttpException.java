package com.baidu.p055ar.ihttp;

import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes.dex */
public class HttpException extends Exception {
    public static final int HTTP_ERROR = 4;
    public static final int INVOKE_ERROR = 3;
    public static final int LIB_ERROR = 2;
    public static final int NET_ERROR = 1;
    public static final int UNKNOWN_ERROR = -1;

    /* JADX INFO: renamed from: lV */
    private int f15228lV;

    public HttpException(IOException iOException) {
        super(iOException);
        m14138a(iOException);
    }

    /* JADX INFO: renamed from: a */
    private void m14138a(IOException iOException) {
        int i10;
        if ((iOException instanceof ConnectException) || (iOException instanceof SocketTimeoutException) || (iOException instanceof NoRouteToHostException) || (iOException instanceof UnknownHostException)) {
            i10 = 1;
        } else {
            i10 = iOException != null ? -1 : 2;
        }
        this.f15228lV = i10;
    }

    public int getCode() {
        return this.f15228lV;
    }

    public HttpException(int i10, String str) {
        super(str);
        this.f15228lV = i10;
    }

    public HttpException(int i10, Exception exc) {
        super(exc);
        this.f15228lV = i10;
    }
}
