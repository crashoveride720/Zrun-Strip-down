package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Optional;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.mn */
/* JADX INFO: loaded from: classes4.dex */
public final class C9234mn {

    /* JADX INFO: renamed from: a */
    public final C8973fm f52755a;

    /* JADX INFO: renamed from: b */
    public final C9086in f52756b;

    /* JADX INFO: renamed from: c */
    public final C8936en f52757c;

    /* JADX INFO: renamed from: d */
    public final C9718zm f52758d;

    public C9234mn(C8973fm c8973fm, C9086in c9086in, C9718zm c9718zm) {
        int[] iArr = {343945053, 300943123, 276960570, 1098387973, 1376531620, 1545514151, 271059426, 857490000, 454333378};
        int i10 = iArr[0];
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = iArr[3];
        int i14 = iArr[4];
        int i15 = iArr[5];
        int i16 = iArr[6];
        int i17 = iArr[7];
        this.f52755a = c8973fm;
        this.f52756b = c9086in;
        this.f52758d = c9718zm;
        this.f52757c = new C8936en((i16 + ((((i11 & (~i10)) | i12) + ((i10 & i13) | i14)) - i15)) ^ (i17 % 454333378));
    }

    /* JADX INFO: renamed from: a */
    public final Optional m52979a() {
        EnumC9717zl enumC9717zl;
        try {
            ArrayDeque arrayDeque = this.f52757c.f47035a;
            if (arrayDeque.isEmpty()) {
                throw new C8900dn();
            }
            C8826bn c8826bn = (C8826bn) arrayDeque.pop();
            long j10 = c8826bn.f44596a;
            long j11 = c8826bn.f44597b;
            long j12 = c8826bn.f44598c;
            C9086in c9086in = this.f52756b;
            if (c9086in.f49975b < j11) {
                return Optional.of(EnumC9717zl.f61136H);
            }
            this.f52758d.m58725a(j10);
            if (j12 == 0) {
                while (c9086in.f49975b > j11) {
                    c9086in.m50768c();
                }
            }
            return Optional.empty();
        } catch (C8900dn unused) {
            enumC9717zl = EnumC9717zl.f61163x;
            return Optional.of(enumC9717zl);
        } catch (C8974fn unused2) {
            enumC9717zl = EnumC9717zl.f61136H;
            return Optional.of(enumC9717zl);
        } catch (C9644xm e10) {
            e = e10;
            throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
        } catch (C9681ym e11) {
            e = e11;
            throw new AssertionError(C9457sm.m55742a("CEiv6BFfPnitUE+D"), e);
        }
    }
}
