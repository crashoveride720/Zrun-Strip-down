package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class cr4 {

    /* JADX INFO: renamed from: a */
    public static final a65 f45469a = a65.m46047a(new byte[0]);

    /* JADX INFO: renamed from: a */
    public static final a65 m47903a(int i10) {
        return a65.m46047a(ByteBuffer.allocate(5).put((byte) 0).putInt(i10).array());
    }

    /* JADX INFO: renamed from: b */
    public static final a65 m47904b(int i10) {
        return a65.m46047a(ByteBuffer.allocate(5).put((byte) 1).putInt(i10).array());
    }
}
