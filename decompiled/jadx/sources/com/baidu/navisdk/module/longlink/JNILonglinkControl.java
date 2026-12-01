package com.baidu.navisdk.module.longlink;

import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class JNILonglinkControl {
    private C5108b mResponseDispatcher;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.longlink.JNILonglinkControl$b */
    public static class C5105b {

        /* JADX INFO: renamed from: a */
        private static JNILonglinkControl f24623a = new JNILonglinkControl();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.longlink.JNILonglinkControl$c */
    public static class C5106c {

        /* JADX INFO: renamed from: a */
        public final int f24624a;

        /* JADX INFO: renamed from: b */
        public final String f24625b;

        public C5106c(int i10, String str) {
            this.f24624a = i10;
            this.f24625b = str;
        }

        public boolean equals(Object obj) {
            if (obj != null && (obj instanceof C5106c)) {
                C5106c c5106c = (C5106c) obj;
                if (c5106c.f24624a == this.f24624a && c5106c.f24625b.equals(this.f24625b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f24624a + this.f24625b.hashCode();
        }
    }

    private JNILonglinkControl() {
        this.mResponseDispatcher = new C5108b();
    }

    public static JNILonglinkControl getInstance() {
        return C5105b.f24623a;
    }

    private native boolean register(int i10);

    private native boolean unRegister(int i10);

    public native boolean cancel(int i10);

    public void dispatchResponse(boolean z10, int i10, int i11, boolean z11, String str) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("JNILonglinkControl", "JNILonglinkControl.dispatchResponse, content=" + str);
        }
        this.mResponseDispatcher.m23470a(z10, i10, i11, z11, str);
    }

    public native void initLonglinkServer();

    public native boolean queryCanStopLongServer();

    public boolean registerLongLink(C5106c c5106c, InterfaceC5107a interfaceC5107a) {
        boolean zRegister = this.mResponseDispatcher.m23471a(c5106c.f24624a) ? register(c5106c.f24624a) : true;
        this.mResponseDispatcher.m23469a(c5106c, interfaceC5107a);
        return zRegister;
    }

    public native boolean sendData(int i10, int i11, String str, boolean z10, boolean z11);

    public native void unInitLonglinkServer();

    public boolean unRegisterLongLink(C5106c c5106c) {
        if (!this.mResponseDispatcher.m23472a(c5106c)) {
            return false;
        }
        this.mResponseDispatcher.m23473b(c5106c);
        if (this.mResponseDispatcher.m23471a(c5106c.f24624a)) {
            return unRegister(c5106c.f24624a);
        }
        return false;
    }
}
