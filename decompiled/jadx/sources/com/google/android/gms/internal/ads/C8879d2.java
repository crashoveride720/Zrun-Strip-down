package com.google.android.gms.internal.ads;

import com.qix.library.sdk.BTConstants;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.d2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8879d2 {
    /* JADX INFO: renamed from: a */
    public static void m48012a(ByteBuffer byteBuffer) {
        m48014c(byteBuffer, false);
    }

    /* JADX INFO: renamed from: b */
    public static void m48013b(ByteBuffer byteBuffer) {
        m48014c(byteBuffer, true);
    }

    /* JADX INFO: renamed from: c */
    public static void m48014c(ByteBuffer byteBuffer, boolean z10) {
        for (k94 k94Var : mb4.m52763a(byteBuffer.asReadOnlyBuffer())) {
            if (k94Var.f51251a == 5) {
                try {
                    i74 i74VarM50640a = i74.m50640a(k94Var);
                    if (i74VarM50640a.f49779a == 4) {
                        if (z10) {
                            ByteBuffer byteBuffer2 = i74VarM50640a.f49780b;
                            byte[] bArr = bs1.f44668a;
                            if (!bs1.m47258i(byteBuffer2, byteBuffer2.position(), byteBuffer2.limit())) {
                            }
                        }
                        byteBuffer.put(k94Var.f51252b.position(), BTConstants.NOTIFY_TYPE_OTHER);
                    }
                } catch (BufferUnderflowException unused) {
                }
            }
        }
    }
}
