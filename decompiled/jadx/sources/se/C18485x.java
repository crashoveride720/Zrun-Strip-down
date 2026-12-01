package se;

import android.os.StrictMode;

/* JADX INFO: renamed from: se.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C18485x {
    /* JADX INFO: renamed from: a */
    public static StrictMode.VmPolicy m89671a() {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (C18476o.m89662g()) {
            StrictMode.setVmPolicy(C18484w.m89670a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }
}
