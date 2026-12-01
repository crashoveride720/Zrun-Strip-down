package com.baidu.p233vi;

import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes3.dex */
public class VNetworkInfo {
    public int state;
    public int type;
    public String typename;

    /* JADX INFO: renamed from: com.baidu.vi.VNetworkInfo$a */
    public static /* synthetic */ class C8156a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f39537a;

        static {
            int[] iArr = new int[NetworkInfo.State.values().length];
            f39537a = iArr;
            try {
                iArr[NetworkInfo.State.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39537a[NetworkInfo.State.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39537a[NetworkInfo.State.DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39537a[NetworkInfo.State.DISCONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39537a[NetworkInfo.State.SUSPENDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public VNetworkInfo(NetworkInfo networkInfo) {
        this.typename = networkInfo.getTypeName();
        this.type = networkInfo.getType();
        int i10 = C8156a.f39537a[networkInfo.getState().ordinal()];
        if (i10 == 1) {
            this.state = 2;
        } else if (i10 != 2) {
            this.state = 0;
        } else {
            this.state = 1;
        }
    }
}
