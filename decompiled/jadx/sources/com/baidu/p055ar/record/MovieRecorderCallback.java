package com.baidu.p055ar.record;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public interface MovieRecorderCallback {
    void onRecorderComplete(boolean z10, String str);

    void onRecorderError(int i10);

    void onRecorderInit(Surface surface);

    void onRecorderProcess(int i10);

    void onRecorderStart(boolean z10);
}
