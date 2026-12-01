package com.baidu.mapapi.http.wrapper;

/* JADX INFO: loaded from: classes2.dex */
public class Response<T> {
    private T data;

    /* JADX INFO: renamed from: e */
    private Throwable f18069e;

    public Response(T t10, Throwable th2) {
        this.data = t10;
        this.f18069e = th2;
    }

    public T getData() {
        return this.data;
    }

    public Throwable getE() {
        return this.f18069e;
    }

    public void setData(T t10) {
        this.data = t10;
    }

    public void setE(Throwable th2) {
        this.f18069e = th2;
    }

    public Response() {
    }
}
