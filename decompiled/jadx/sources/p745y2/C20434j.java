package p745y2;

import p631t2.C18643w0;

/* JADX INFO: renamed from: y2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C20434j {

    /* JADX INFO: renamed from: a */
    public int f100689a;

    /* JADX INFO: renamed from: b */
    public int f100690b;

    /* JADX INFO: renamed from: c */
    public int f100691c;

    /* JADX INFO: renamed from: d */
    public int f100692d;

    /* JADX INFO: renamed from: e */
    public int f100693e;

    /* JADX INFO: renamed from: f */
    public int f100694f;

    /* JADX INFO: renamed from: g */
    public int f100695g;

    /* JADX INFO: renamed from: h */
    public int f100696h;

    /* JADX INFO: renamed from: i */
    public int f100697i;

    /* JADX INFO: renamed from: j */
    public int f100698j;

    /* JADX INFO: renamed from: k */
    public long f100699k;

    /* JADX INFO: renamed from: l */
    public int f100700l;

    /* JADX INFO: renamed from: a */
    public void m96449a(long j10) {
        m96450b(j10, 1);
    }

    /* JADX INFO: renamed from: b */
    public final void m96450b(long j10, int i10) {
        this.f100699k += j10;
        this.f100700l += i10;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m96451c() {
    }

    public String toString() {
        return C18643w0.m90358E("DecoderCounters {\n decoderInits=%s,\n decoderReleases=%s\n queuedInputBuffers=%s\n skippedInputBuffers=%s\n renderedOutputBuffers=%s\n skippedOutputBuffers=%s\n droppedBuffers=%s\n droppedInputBuffers=%s\n maxConsecutiveDroppedBuffers=%s\n droppedToKeyframeEvents=%s\n totalVideoFrameProcessingOffsetUs=%s\n videoFrameProcessingOffsetCount=%s\n}", Integer.valueOf(this.f100689a), Integer.valueOf(this.f100690b), Integer.valueOf(this.f100691c), Integer.valueOf(this.f100692d), Integer.valueOf(this.f100693e), Integer.valueOf(this.f100694f), Integer.valueOf(this.f100695g), Integer.valueOf(this.f100696h), Integer.valueOf(this.f100697i), Integer.valueOf(this.f100698j), Long.valueOf(this.f100699k), Integer.valueOf(this.f100700l));
    }
}
