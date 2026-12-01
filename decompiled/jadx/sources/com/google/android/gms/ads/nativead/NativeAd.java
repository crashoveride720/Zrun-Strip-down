package com.google.android.gms.ads.nativead;

import android.os.Bundle;
import java.util.Map;
import p515od.C16766s;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NativeAd {

    /* JADX INFO: renamed from: com.google.android.gms.ads.nativead.NativeAd$a */
    public static abstract class AbstractC8606a {
    }

    /* JADX INFO: renamed from: com.google.android.gms.ads.nativead.NativeAd$b */
    public static abstract class AbstractC8607b {

        /* JADX INFO: renamed from: a */
        public Map f42176a;
    }

    /* JADX INFO: renamed from: com.google.android.gms.ads.nativead.NativeAd$c */
    public interface InterfaceC8608c {
        /* JADX INFO: renamed from: a */
        void mo45575a(NativeAd nativeAd);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo45571a();

    /* JADX INFO: renamed from: b */
    public abstract String mo45572b();

    /* JADX INFO: renamed from: c */
    public abstract C16766s mo45573c();

    /* JADX INFO: renamed from: d */
    public abstract Object mo45574d();

    public abstract void recordEvent(Bundle bundle);
}
