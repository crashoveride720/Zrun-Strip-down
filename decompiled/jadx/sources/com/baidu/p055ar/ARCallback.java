package com.baidu.p055ar;

import com.baidu.p055ar.bean.ARResource;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public interface ARCallback {
    void onCaseChange(boolean z10);

    void onCaseCreated(ARResource aRResource);

    void onLuaMessage(HashMap<String, Object> map);

    void onPause(boolean z10);

    void onRelease(boolean z10);

    void onReset(boolean z10);

    void onResume(boolean z10);

    void onSetup(boolean z10);

    void onStateChange(int i10, Object obj);

    void onStateError(int i10, String str);
}
