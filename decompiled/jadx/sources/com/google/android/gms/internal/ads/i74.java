package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class i74 {

    /* JADX INFO: renamed from: a */
    public final int f49779a;

    /* JADX INFO: renamed from: b */
    public final ByteBuffer f49780b;

    public i74(int i10, ByteBuffer byteBuffer) {
        this.f49779a = i10;
        this.f49780b = byteBuffer;
    }

    /* JADX INFO: renamed from: a */
    public static i74 m50640a(k94 k94Var) {
        g64.m49630a(k94Var.f51251a == 5);
        ByteBuffer byteBufferAsReadOnlyBuffer = k94Var.f51252b.asReadOnlyBuffer();
        return new i74(mb4.m52766d(byteBufferAsReadOnlyBuffer), byteBufferAsReadOnlyBuffer);
    }
}
