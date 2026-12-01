package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class e94 {
    /* JADX INFO: renamed from: a */
    public static int m48638a(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: b */
    public static int m48639b(Object obj) {
        return m48638a(obj == null ? 0 : obj.hashCode());
    }
}
