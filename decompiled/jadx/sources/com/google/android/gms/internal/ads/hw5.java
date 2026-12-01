package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface hw5 {
    /* JADX INFO: renamed from: D */
    void mo49480D(int i10);

    /* JADX INFO: renamed from: J0 */
    void mo49481J0();

    /* JADX INFO: renamed from: K0 */
    void mo49482K0();

    /* JADX INFO: renamed from: N */
    ByteBuffer mo49483N(int i10);

    /* JADX INFO: renamed from: P0 */
    void mo49484P0();

    /* JADX INFO: renamed from: a */
    void mo49485a(Bundle bundle);

    /* JADX INFO: renamed from: b */
    void mo49486b(Surface surface);

    /* JADX INFO: renamed from: c */
    int mo49487c(MediaCodec.BufferInfo bufferInfo);

    /* JADX INFO: renamed from: d */
    ByteBuffer mo49488d(int i10);

    /* JADX INFO: renamed from: e */
    MediaFormat mo49489e();

    /* JADX INFO: renamed from: f */
    void mo49490f(int i10, int i11, si5 si5Var, long j10, int i12);

    /* JADX INFO: renamed from: g */
    void mo49491g(int i10, boolean z10);

    /* JADX INFO: renamed from: h */
    void mo49492h(int i10, long j10);

    /* JADX INFO: renamed from: i */
    int mo49493i();

    /* JADX INFO: renamed from: j */
    default boolean mo50468j(gw5 gw5Var) {
        return false;
    }

    /* JADX INFO: renamed from: k */
    void mo49494k(int i10, int i11, int i12, long j10, int i13);

    /* JADX INFO: renamed from: l */
    default void mo50469l(Runnable runnable) {
        runnable.run();
    }

    /* JADX INFO: renamed from: m */
    void mo49495m(List list);
}
