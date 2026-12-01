package com.google.android.gms.internal.ads;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class cj5 {

    /* JADX INFO: renamed from: a */
    public int f45372a;

    /* JADX INFO: renamed from: b */
    public int f45373b;

    /* JADX INFO: renamed from: c */
    public int f45374c;

    /* JADX INFO: renamed from: d */
    public int f45375d;

    /* JADX INFO: renamed from: e */
    public int f45376e;

    /* JADX INFO: renamed from: f */
    public int f45377f;

    /* JADX INFO: renamed from: g */
    public int f45378g;

    /* JADX INFO: renamed from: h */
    public int f45379h;

    /* JADX INFO: renamed from: i */
    public int f45380i;

    /* JADX INFO: renamed from: j */
    public int f45381j;

    /* JADX INFO: renamed from: k */
    public long f45382k;

    /* JADX INFO: renamed from: l */
    public int f45383l;

    /* JADX INFO: renamed from: a */
    public final synchronized void m47814a() {
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.f45372a), Integer.valueOf(this.f45373b), Integer.valueOf(this.f45374c), Integer.valueOf(this.f45375d), Integer.valueOf(this.f45376e), Integer.valueOf(this.f45377f), Integer.valueOf(this.f45378g), Integer.valueOf(this.f45379h), Integer.valueOf(this.f45380i), Integer.valueOf(this.f45381j), Long.valueOf(this.f45382k), Integer.valueOf(this.f45383l)};
        String str = m93.f52494a;
        return String.format(Locale.US, "DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", objArr);
    }
}
