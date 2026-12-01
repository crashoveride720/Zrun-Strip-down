package com.google.android.gms.internal.ads;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;

/* JADX INFO: loaded from: classes4.dex */
public final class ew5 {

    /* JADX INFO: renamed from: a */
    public final lw5 f47199a;

    /* JADX INFO: renamed from: b */
    public final MediaFormat f47200b;

    /* JADX INFO: renamed from: c */
    public final lv5 f47201c;

    /* JADX INFO: renamed from: d */
    public final Surface f47202d;

    /* JADX INFO: renamed from: e */
    public final MediaCrypto f47203e = null;

    /* JADX INFO: renamed from: f */
    public final dw5 f47204f;

    public ew5(lw5 lw5Var, MediaFormat mediaFormat, lv5 lv5Var, Surface surface, MediaCrypto mediaCrypto, dw5 dw5Var) {
        this.f47199a = lw5Var;
        this.f47200b = mediaFormat;
        this.f47201c = lv5Var;
        this.f47202d = surface;
        this.f47204f = dw5Var;
    }

    /* JADX INFO: renamed from: a */
    public static ew5 m48947a(lw5 lw5Var, MediaFormat mediaFormat, lv5 lv5Var, MediaCrypto mediaCrypto, dw5 dw5Var) {
        return new ew5(lw5Var, mediaFormat, lv5Var, null, null, dw5Var);
    }

    /* JADX INFO: renamed from: b */
    public static ew5 m48948b(lw5 lw5Var, MediaFormat mediaFormat, lv5 lv5Var, Surface surface, MediaCrypto mediaCrypto) {
        return new ew5(lw5Var, mediaFormat, lv5Var, surface, null, null);
    }
}
