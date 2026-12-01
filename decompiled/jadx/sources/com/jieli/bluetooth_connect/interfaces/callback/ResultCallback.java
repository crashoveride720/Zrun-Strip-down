package com.jieli.bluetooth_connect.interfaces.callback;

/* JADX INFO: loaded from: classes4.dex */
public interface ResultCallback<T> {
    void onFail(int i10, String str);

    void onSuccess(T t10);
}
