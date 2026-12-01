package p413jc;

import java.nio.ByteBuffer;
import p456ld.C15678a;
import p456ld.C15710s;
import p640tb.C18822o1;
import p679vb.C19293e0;
import p701wb.C19692g;

/* JADX INFO: renamed from: jc.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C14823i {

    /* JADX INFO: renamed from: a */
    public long f80769a;

    /* JADX INFO: renamed from: b */
    public long f80770b;

    /* JADX INFO: renamed from: c */
    public boolean f80771c;

    /* JADX INFO: renamed from: a */
    public final long m76915a(long j10) {
        return this.f80769a + Math.max(0L, ((this.f80770b - 529) * 1000000) / j10);
    }

    /* JADX INFO: renamed from: b */
    public long m76916b(C18822o1 c18822o1) {
        return m76915a(c18822o1.f95628z);
    }

    /* JADX INFO: renamed from: c */
    public void m76917c() {
        this.f80769a = 0L;
        this.f80770b = 0L;
        this.f80771c = false;
    }

    /* JADX INFO: renamed from: d */
    public long m76918d(C18822o1 c18822o1, C19692g c19692g) {
        if (this.f80770b == 0) {
            this.f80769a = c19692g.f98373e;
        }
        if (this.f80771c) {
            return c19692g.f98373e;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C15678a.m80393e(c19692g.f98371c);
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 = (i10 << 8) | (byteBuffer.get(i11) & 255);
        }
        int iM93222m = C19293e0.m93222m(i10);
        if (iM93222m != -1) {
            long jM76915a = m76915a(c18822o1.f95628z);
            this.f80770b += (long) iM93222m;
            return jM76915a;
        }
        this.f80771c = true;
        this.f80770b = 0L;
        this.f80769a = c19692g.f98373e;
        C15710s.m80717i("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return c19692g.f98373e;
    }
}
