package com.baidu.navisdk.imageloader.interfaces;

/* JADX INFO: loaded from: classes2.dex */
public interface ImageLoaderRequestListener<T> {
    void onFail(Throwable th2, Object obj);

    void onSuccess(T t10, Object obj);
}
