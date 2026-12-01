package com.baidu.p057b.p060c.p062b;

import java.nio.ByteBuffer;
import p490n6.C16412h0;

/* JADX INFO: renamed from: com.baidu.b.c.b.a */
/* JADX INFO: loaded from: classes.dex */
final class C3555a {
    /* JADX INFO: renamed from: a */
    public static void m15399a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        if (i10 < 0 || byteBuffer2.remaining() < i10 || byteBuffer3.remaining() < i10 || byteBuffer.remaining() < i10) {
            C16412h0.m82600a("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
            return;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }
}
