package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.callback.ICallback;
import com.baidu.p055ar.callback.ICallbackWith;
import com.baidu.p055ar.ihttp.IProgressCallback;
import com.baidu.p055ar.remoteres.IDuMixResLoadTask;

/* JADX INFO: renamed from: com.baidu.ar.ic */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3205ic {
    boolean isSoDownloadSuccess();

    void prepareEglCore(ICallback iCallback, IProgressCallback iProgressCallback, ICallbackWith<IDuMixResLoadTask> iCallbackWith);

    void release();

    void setBusinessTag(String str);

    void setSoName(String str);

    void setup(Context context);
}
