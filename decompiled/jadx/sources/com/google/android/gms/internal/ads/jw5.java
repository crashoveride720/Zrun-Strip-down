package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes4.dex */
public class jw5 extends ui5 {

    /* JADX INFO: renamed from: a */
    public final int f51011a;

    public jw5(Throwable th2, lw5 lw5Var) {
        super("Decoder failed: ".concat(String.valueOf(lw5Var == null ? null : lw5Var.f52309a)), th2);
        boolean z10 = th2 instanceof MediaCodec.CodecException;
        if (z10) {
            ((MediaCodec.CodecException) th2).getDiagnosticInfo();
        }
        this.f51011a = z10 ? ((MediaCodec.CodecException) th2).getErrorCode() : 0;
    }
}
