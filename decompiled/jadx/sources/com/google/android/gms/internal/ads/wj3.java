package com.google.android.gms.internal.ads;

import android.os.Build;
import android.os.IBinder;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class wj3 {

    /* JADX INFO: renamed from: a */
    public static final UUID f59131a;

    /* JADX INFO: renamed from: b */
    public static final UUID f59132b;

    /* JADX INFO: renamed from: c */
    public static final UUID f59133c;

    /* JADX INFO: renamed from: d */
    public static final UUID f59134d;

    /* JADX INFO: renamed from: e */
    public static final UUID f59135e;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            IBinder.getSuggestedMaxIpcSizeBytes();
        }
        f59131a = new UUID(0L, 0L);
        f59132b = new UUID(1186680826959645954L, -5988876978535335093L);
        f59133c = new UUID(-2129748144642739255L, 8654423357094679310L);
        f59134d = new UUID(-1301668207276963122L, -6645017420763422227L);
        f59135e = new UUID(-7348484286925749626L, -6083546864340672619L);
    }
}
