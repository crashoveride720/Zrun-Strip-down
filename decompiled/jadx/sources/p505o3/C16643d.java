package p505o3;

import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: o3.d */
/* JADX INFO: loaded from: classes.dex */
public final class C16643d implements InterfaceC16640a {

    /* JADX INFO: renamed from: a */
    public final int f86514a;

    /* JADX INFO: renamed from: b */
    public final int f86515b;

    /* JADX INFO: renamed from: c */
    public final int f86516c;

    /* JADX INFO: renamed from: d */
    public final int f86517d;

    /* JADX INFO: renamed from: e */
    public final int f86518e;

    /* JADX INFO: renamed from: f */
    public final int f86519f;

    /* JADX INFO: renamed from: g */
    public final int f86520g;

    public C16643d(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f86514a = i10;
        this.f86515b = i11;
        this.f86516c = i12;
        this.f86517d = i13;
        this.f86518e = i14;
        this.f86519f = i15;
        this.f86520g = i16;
    }

    /* JADX INFO: renamed from: c */
    public static C16643d m83428c(C18615i0 c18615i0) {
        int iM90136y = c18615i0.m90136y();
        c18615i0.m90114b0(12);
        int iM90136y2 = c18615i0.m90136y();
        int iM90136y3 = c18615i0.m90136y();
        int iM90136y4 = c18615i0.m90136y();
        c18615i0.m90114b0(4);
        int iM90136y5 = c18615i0.m90136y();
        int iM90136y6 = c18615i0.m90136y();
        c18615i0.m90114b0(4);
        return new C16643d(iM90136y, iM90136y2, iM90136y3, iM90136y4, iM90136y5, iM90136y6, c18615i0.m90136y());
    }

    /* JADX INFO: renamed from: a */
    public long m83429a() {
        return C18643w0.m90393V0(this.f86518e, ((long) this.f86516c) * 1000000, this.f86517d);
    }

    /* JADX INFO: renamed from: b */
    public int m83430b() {
        int i10 = this.f86514a;
        if (i10 == 1935960438) {
            return 2;
        }
        if (i10 == 1935963489) {
            return 1;
        }
        if (i10 == 1937012852) {
            return 3;
        }
        C18642w.m90344i("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.f86514a));
        return -1;
    }

    @Override // p505o3.InterfaceC16640a
    public int getType() {
        return 1752331379;
    }
}
