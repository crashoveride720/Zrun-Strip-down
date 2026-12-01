package p273d3;

import android.media.MediaCodec;
import android.os.Bundle;
import p692w2.C19649c;

/* JADX INFO: renamed from: d3.r0 */
/* JADX INFO: loaded from: classes.dex */
public class C12986r0 implements InterfaceC12985r {

    /* JADX INFO: renamed from: a */
    public final MediaCodec f73448a;

    public C12986r0(MediaCodec mediaCodec) {
        this.f73448a = mediaCodec;
    }

    @Override // p273d3.InterfaceC12985r
    /* JADX INFO: renamed from: a */
    public void mo69989a() {
    }

    @Override // p273d3.InterfaceC12985r
    /* JADX INFO: renamed from: c */
    public void mo69990c(int i10, int i11, int i12, long j10, int i13) {
        this.f73448a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // p273d3.InterfaceC12985r
    /* JADX INFO: renamed from: d */
    public void mo69991d(Bundle bundle) {
        this.f73448a.setParameters(bundle);
    }

    @Override // p273d3.InterfaceC12985r
    public void flush() {
    }

    @Override // p273d3.InterfaceC12985r
    /* JADX INFO: renamed from: h */
    public void mo69993h(int i10, int i11, C19649c c19649c, long j10, int i12) {
        this.f73448a.queueSecureInputBuffer(i10, i11, c19649c.m94050a(), j10, i12);
    }

    @Override // p273d3.InterfaceC12985r
    public void shutdown() {
    }

    @Override // p273d3.InterfaceC12985r
    public void start() {
    }
}
