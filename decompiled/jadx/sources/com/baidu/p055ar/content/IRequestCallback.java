package com.baidu.p055ar.content;

/* JADX INFO: loaded from: classes.dex */
public interface IRequestCallback<T> {
    void onFail(int i10, String str);

    void onResponse(T t10);
}
