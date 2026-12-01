package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes4.dex */
public final class pw5 extends Exception {

    /* JADX INFO: renamed from: a */
    public final String f54675a;

    /* JADX INFO: renamed from: b */
    public final boolean f54676b;

    /* JADX INFO: renamed from: c */
    public final lw5 f54677c;

    /* JADX INFO: renamed from: d */
    public final String f54678d;

    public pw5(lv5 lv5Var, Throwable th2, boolean z10, int i10) {
        String string = lv5Var.toString();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 25 + string.length());
        sb2.append("Decoder init failed: [");
        sb2.append(i10);
        sb2.append("], ");
        sb2.append(string);
        String string2 = sb2.toString();
        String str = lv5Var.f52281p;
        int iAbs = Math.abs(i10);
        StringBuilder sb3 = new StringBuilder(String.valueOf(iAbs).length() + 60);
        sb3.append("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_");
        sb3.append(iAbs);
        this(string2, th2, str, false, null, sb3.toString(), null);
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ pw5 m54458a(pw5 pw5Var) {
        return new pw5(getMessage(), getCause(), this.f54675a, false, this.f54677c, this.f54678d, pw5Var);
    }

    public pw5(lv5 lv5Var, Throwable th2, boolean z10, lw5 lw5Var) {
        String str = lw5Var.f52309a;
        int length = str.length();
        String string = lv5Var.toString();
        StringBuilder sb2 = new StringBuilder(length + 23 + string.length());
        sb2.append("Decoder init failed: ");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(string);
        this(sb2.toString(), th2, lv5Var.f52281p, false, lw5Var, th2 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th2).getDiagnosticInfo() : null, null);
    }

    public pw5(String str, Throwable th2, String str2, boolean z10, lw5 lw5Var, String str3, pw5 pw5Var) {
        super(str, th2);
        this.f54675a = str2;
        this.f54676b = false;
        this.f54677c = lw5Var;
        this.f54678d = str3;
    }
}
