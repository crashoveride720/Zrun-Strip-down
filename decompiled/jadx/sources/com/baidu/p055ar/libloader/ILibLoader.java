package com.baidu.p055ar.libloader;

import android.content.Context;
import com.baidu.p055ar.ARType;
import com.baidu.p055ar.DuMixErrorType;

/* JADX INFO: loaded from: classes.dex */
public interface ILibLoader {

    /* JADX INFO: renamed from: com.baidu.ar.libloader.ILibLoader$a */
    public interface InterfaceC3295a {
        /* JADX INFO: renamed from: a */
        void mo13281a(ARType aRType, String str, String str2);

        /* JADX INFO: renamed from: a */
        void mo13282a(DuMixErrorType duMixErrorType, String str);
    }

    /* JADX INFO: renamed from: com.baidu.ar.libloader.ILibLoader$b */
    public interface InterfaceC3296b {
        /* JADX INFO: renamed from: a */
        void mo13805a(DuMixErrorType duMixErrorType, Exception exc);

        void onSuccess();
    }

    /* JADX INFO: renamed from: com.baidu.ar.libloader.ILibLoader$c */
    public interface InterfaceC3297c {
        void onError();

        void onReady();
    }

    void load(Context context, InterfaceC3296b interfaceC3296b);

    void prepareCaseRes(ARType aRType, String str, String str2, InterfaceC3295a interfaceC3295a);

    void release();

    void require(String str);

    void setLibLoadPlugin(ILibLoaderPlugin iLibLoaderPlugin);

    void setLibReadyListener(String str, InterfaceC3297c interfaceC3297c);
}
