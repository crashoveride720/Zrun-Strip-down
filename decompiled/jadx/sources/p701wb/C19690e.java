package p701wb;

import p456ld.C15703m0;

/* JADX INFO: renamed from: wb.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C19690e {

    /* JADX INFO: renamed from: a */
    public int f98358a;

    /* JADX INFO: renamed from: b */
    public int f98359b;

    /* JADX INFO: renamed from: c */
    public int f98360c;

    /* JADX INFO: renamed from: d */
    public int f98361d;

    /* JADX INFO: renamed from: e */
    public int f98362e;

    /* JADX INFO: renamed from: f */
    public int f98363f;

    /* JADX INFO: renamed from: g */
    public int f98364g;

    /* JADX INFO: renamed from: h */
    public int f98365h;

    /* JADX INFO: renamed from: i */
    public int f98366i;

    /* JADX INFO: renamed from: j */
    public int f98367j;

    /* JADX INFO: renamed from: k */
    public long f98368k;

    /* JADX INFO: renamed from: l */
    public int f98369l;

    /* JADX INFO: renamed from: a */
    public void m94185a(long j10) {
        m94186b(j10, 1);
    }

    /* JADX INFO: renamed from: b */
    public final void m94186b(long j10, int i10) {
        this.f98368k += j10;
        this.f98369l += i10;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m94187c() {
    }

    public String toString() {
        return C15703m0.m80666z("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f98358a), Integer.valueOf(this.f98359b), Integer.valueOf(this.f98360c), Integer.valueOf(this.f98361d), Integer.valueOf(this.f98362e), Integer.valueOf(this.f98363f), Integer.valueOf(this.f98364g), Integer.valueOf(this.f98365h), Integer.valueOf(this.f98366i), Integer.valueOf(this.f98367j), Long.valueOf(this.f98368k), Integer.valueOf(this.f98369l));
    }
}
