package com.baidu.p055ar.remoteres;

/* JADX INFO: loaded from: classes.dex */
public interface IDuMixResLoadTask {
    boolean canRetry();

    String getError();

    void retry();
}
