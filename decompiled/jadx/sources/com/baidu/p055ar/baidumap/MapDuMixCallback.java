package com.baidu.p055ar.baidumap;

import com.baidu.p055ar.DuMixInput;
import com.baidu.p055ar.DuMixOutput;

/* JADX INFO: loaded from: classes.dex */
public interface MapDuMixCallback {
    void onError();

    void onRelease(boolean z10);

    void onSetup(boolean z10, DuMixInput duMixInput, DuMixOutput duMixOutput);
}
