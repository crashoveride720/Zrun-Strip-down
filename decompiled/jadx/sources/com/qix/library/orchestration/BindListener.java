package com.qix.library.orchestration;

import com.qix.library.bean.BindResponse;

/* JADX INFO: loaded from: classes3.dex */
public interface BindListener {
    void onBindConfirmed(BindResponse bindResponse);

    void onBindProgress(int i10, int i11);

    void onBindSuccess(BindResponse bindResponse);

    void onBindTimeout();

    void onUnbindRequested();
}
