package com.baidu.navisdk.adapter;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public interface IBNCruiserManager {

    public interface ICruiserListener {
        void onCruiserStart();
    }

    boolean isCruiserStarted();

    void startCruiser(Context context, ICruiserListener iCruiserListener);

    void stopCruise();
}
