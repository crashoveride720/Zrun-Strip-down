package com.baidu.mapapi;

import android.app.Application;
import android.content.Context;
import com.baidu.p233vi.VIContext;

/* JADX INFO: loaded from: classes2.dex */
public class JNIInitializer {

    /* JADX INFO: renamed from: a */
    private static Context f17917a;

    public static Context getCachedContext() {
        return f17917a;
    }

    public static void setContext(Application application) {
        if (application == null) {
            C3761b.m16506a();
            return;
        }
        if (f17917a == null) {
            f17917a = application;
        }
        VIContext.init(application);
    }
}
