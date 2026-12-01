package com.efs.sdk.memleaksdk.monitor.internal;

import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16567l;
import p666uo.C19138v;
import p666uo.InterfaceC19125i;
import p765yn.C20771a0;
import to.C18912h;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cs */
/* JADX INFO: loaded from: classes3.dex */
public final class C8421cs {

    /* JADX INFO: renamed from: a */
    final int f41048a;

    /* JADX INFO: renamed from: b */
    final int f41049b;

    /* JADX INFO: renamed from: c */
    public final int f41050c;

    /* JADX INFO: renamed from: d */
    final boolean f41051d;

    /* JADX INFO: renamed from: e */
    final int f41052e;

    /* JADX INFO: renamed from: f */
    final byte[] f41053f;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.cs$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l<Integer, C8431db<? extends C8406cd>> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final C8431db<C8406cd> m44532a(int i10) {
            C8421cs c8421cs = C8421cs.this;
            int i11 = (c8421cs.f41049b * i10) + c8421cs.f41048a;
            long jM44531b = c8421cs.m44531b(i10);
            C8421cs c8421cs2 = C8421cs.this;
            return C8434de.m44613a(jM44531b, new C8406cd(c8421cs2.f41053f, i11, c8421cs2.f41052e, c8421cs2.f41051d));
        }

        @Override // no.InterfaceC16567l
        public /* synthetic */ C8431db<? extends C8406cd> invoke(Integer num) {
            return m44532a(num.intValue());
        }
    }

    public C8421cs(boolean z10, int i10, byte[] bArr) {
        bArr.getClass();
        this.f41051d = z10;
        this.f41052e = i10;
        this.f41053f = bArr;
        int i11 = z10 ? 8 : 4;
        this.f41048a = i11;
        int i12 = i11 + i10;
        this.f41049b = i12;
        this.f41050c = bArr.length / i12;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i<C8431db<C8406cd>> m44529a() {
        return C19138v.m92599G(C20771a0.m97524P(C18912h.m91904p(0, this.f41050c)), new a());
    }

    /* JADX INFO: renamed from: b */
    public final int m44530b(long j10) {
        int i10 = this.f41050c - 1;
        int i11 = 0;
        while (i11 <= i10) {
            int i12 = (i11 + i10) >>> 1;
            long jM44531b = m44531b(i12);
            if (jM44531b < j10) {
                i11 = i12 + 1;
            } else {
                if (jM44531b <= j10) {
                    return i12;
                }
                i10 = i12 - 1;
            }
        }
        return ~i11;
    }

    /* JADX INFO: renamed from: a */
    public final C8406cd m44527a(int i10) {
        return new C8406cd(this.f41053f, (i10 * this.f41049b) + this.f41048a, this.f41052e, this.f41051d);
    }

    /* JADX INFO: renamed from: a */
    public final C8406cd m44528a(long j10) {
        int iM44530b = m44530b(j10);
        if (iM44530b < 0) {
            return null;
        }
        return m44527a(iM44530b);
    }

    /* JADX INFO: renamed from: b */
    public final long m44531b(int i10) {
        int i11 = i10 * this.f41049b;
        boolean z10 = this.f41051d;
        byte[] bArr = this.f41053f;
        if (z10) {
            return C8407ce.m44440c(bArr, i11);
        }
        return C8407ce.m44439b(bArr, i11);
    }
}
