package com.baidu.navisdk.p169vi;

import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes3.dex */
public class VNetworkInfo {
    private static final int STATE_CONNECTED = 2;
    private static final int STATE_CONNECTING = 1;
    private static final int STATE_DISCONNECTED = 0;
    public int state;
    public int type;
    public String typename;

    /* JADX INFO: renamed from: com.baidu.navisdk.vi.VNetworkInfo$a */
    public static /* synthetic */ class C7437a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f35624a;

        static {
            int[] iArr = new int[NetworkInfo.State.values().length];
            f35624a = iArr;
            try {
                iArr[NetworkInfo.State.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35624a[NetworkInfo.State.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35624a[NetworkInfo.State.DISCONNECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35624a[NetworkInfo.State.DISCONNECTING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35624a[NetworkInfo.State.SUSPENDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public VNetworkInfo(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            this.state = 0;
            return;
        }
        this.typename = networkInfo.getTypeName();
        this.type = networkInfo.getType();
        int i10 = C7437a.f35624a[networkInfo.getState().ordinal()];
        if (i10 == 1) {
            this.state = 2;
        } else if (i10 != 2) {
            this.state = 0;
        } else {
            this.state = 1;
        }
    }
}
