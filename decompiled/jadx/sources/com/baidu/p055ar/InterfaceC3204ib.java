package com.baidu.p055ar;

import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.remoteres.IDuMixResLoadTask;

/* JADX INFO: renamed from: com.baidu.ar.ib */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3204ib {
    void downloadARRes(ARType aRType, ICallback iCallback);

    void setErrorCallback(ICallbackWith<IDuMixResLoadTask> iCallbackWith);
}
