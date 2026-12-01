package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.e2 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8915e2 {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f46690a = ByteBuffer.allocateDirect(500);

    /* JADX INFO: renamed from: b */
    public ma4 f46691b;

    /* JADX INFO: renamed from: a */
    public final int m48489a(ByteBuffer byteBuffer, boolean z10) {
        ma4 ma4Var;
        h64 h64VarM50183b;
        ByteBuffer byteBuffer2 = this.f46690a;
        if (byteBuffer2.hasRemaining()) {
            m48492d(mb4.m52763a(byteBuffer2));
            m48493e();
        }
        List listM52763a = mb4.m52763a(byteBuffer);
        m48492d(listM52763a);
        int size = listM52763a.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            k94 k94Var = (k94) listM52763a.get(size);
            int i11 = k94Var.f51251a;
            if (i11 != 2 && i11 != 15) {
                if (i11 == 3) {
                    if (!z10) {
                        break;
                    }
                    i11 = 3;
                    if (i11 != 6) {
                        break;
                    }
                    break;
                }
                if ((i11 != 6 && i11 != 3) || (ma4Var = this.f46691b) == null || (h64VarM50183b = h64.m50183b(ma4Var, k94Var)) == null || h64VarM50183b.m50184a()) {
                    break;
                }
            }
            if (((k94) listM52763a.get(size)).f51251a == 6 || ((k94) listM52763a.get(size)).f51251a == 3) {
                i10++;
            }
            size--;
        }
        if (i10 > 1 || size + 1 >= 8) {
            return byteBuffer.limit();
        }
        return size >= 0 ? ((k94) listM52763a.get(size)).f51252b.limit() : byteBuffer.position();
    }

    /* JADX INFO: renamed from: b */
    public final void m48490b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, iPosition + 500));
        ByteBuffer byteBuffer2 = this.f46690a;
        byteBuffer2.clear();
        byteBuffer2.put(byteBuffer);
        byteBuffer2.flip();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: c */
    public final void m48491c() {
        this.f46691b = null;
        m48493e();
    }

    /* JADX INFO: renamed from: d */
    public final void m48492d(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (((k94) list.get(i10)).f51251a == 1) {
                this.f46691b = ma4.m52753a((k94) list.get(i10));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m48493e() {
        ByteBuffer byteBuffer = this.f46690a;
        byteBuffer.position(byteBuffer.limit());
    }
}
