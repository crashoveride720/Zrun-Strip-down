package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class ft0 {

    /* JADX INFO: renamed from: a */
    public long f47734a;

    /* JADX INFO: renamed from: a */
    public final long m49446a(ByteBuffer byteBuffer) {
        C9531ul c9531ul;
        C9494tl c9494tl;
        long j10 = this.f47734a;
        if (j10 > 0) {
            return j10;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            Iterator it = new C9345pl(new et0(byteBufferDuplicate), jt0.f50979c).m47784g().iterator();
            while (true) {
                c9531ul = null;
                if (!it.hasNext()) {
                    c9494tl = null;
                    break;
                }
                InterfaceC9419rl interfaceC9419rl = (InterfaceC9419rl) it.next();
                if (interfaceC9419rl instanceof C9494tl) {
                    c9494tl = (C9494tl) interfaceC9419rl;
                    break;
                }
            }
            for (InterfaceC9419rl interfaceC9419rl2 : c9494tl.m47784g()) {
                if (interfaceC9419rl2 instanceof C9531ul) {
                    c9531ul = (C9531ul) interfaceC9419rl2;
                    break;
                }
            }
            long jM56620h = (c9531ul.m56620h() * 1000) / c9531ul.m56619g();
            this.f47734a = jM56620h;
            return jM56620h;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}
