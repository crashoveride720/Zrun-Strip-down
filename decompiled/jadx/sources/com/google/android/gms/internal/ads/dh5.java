package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface dh5 extends Closeable {
    /* JADX INFO: renamed from: a */
    ByteBuffer mo48226a(long j10, long j11) throws IOException;

    /* JADX INFO: renamed from: f */
    void mo48227f(long j10) throws IOException;

    /* JADX INFO: renamed from: p */
    long mo48228p() throws IOException;

    /* JADX INFO: renamed from: q1 */
    int mo48229q1(ByteBuffer byteBuffer) throws IOException;

    long zzc() throws IOException;
}
