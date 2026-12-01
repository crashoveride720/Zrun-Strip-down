package com.baidu.p055ar;

/* JADX INFO: loaded from: classes.dex */
public interface DuMixCallback {
    void onCaseCreate(boolean z10, String str, String str2);

    void onCaseDestroy();

    void onError(DuMixErrorType duMixErrorType, String str, String str2);

    void onRelease();

    void onSetup(boolean z10, DuMixInput duMixInput, DuMixOutput duMixOutput);
}
