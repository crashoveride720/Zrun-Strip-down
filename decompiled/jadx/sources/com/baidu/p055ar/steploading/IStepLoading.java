package com.baidu.p055ar.steploading;

import com.baidu.p055ar.callback.ICallbackWith;

/* JADX INFO: loaded from: classes.dex */
public interface IStepLoading {
    void cancel();

    void retry();

    void setLoadErrorListener(ICallbackWith<IStepLoading> iCallbackWith);
}
