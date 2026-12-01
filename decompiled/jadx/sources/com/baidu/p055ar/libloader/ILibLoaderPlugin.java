package com.baidu.p055ar.libloader;

import com.baidu.p055ar.callback.ICallback;

/* JADX INFO: loaded from: classes.dex */
public interface ILibLoaderPlugin {
    void onBeforeLoad(ICallback iCallback);

    boolean processLoadError(ICallback iCallback);
}
