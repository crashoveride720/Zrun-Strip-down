package p647u2;

import p631t2.C18615i0;

/* JADX INFO: renamed from: u2.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18943a {

    /* JADX INFO: renamed from: a */
    public final int f96204a;

    /* JADX INFO: renamed from: b */
    public final int f96205b;

    /* JADX INFO: renamed from: c */
    public final String f96206c;

    public C18943a(int i10, int i11, String str) {
        this.f96204a = i10;
        this.f96205b = i11;
        this.f96206c = str;
    }

    /* JADX INFO: renamed from: a */
    public static C18943a m92048a(C18615i0 c18615i0) {
        String str;
        c18615i0.m90114b0(2);
        int iM90096L = c18615i0.m90096L();
        int i10 = iM90096L >> 1;
        int iM90096L2 = ((c18615i0.m90096L() >> 3) & 31) | ((iM90096L & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7 || i10 == 8) {
            str = "dvhe";
        } else if (i10 == 9) {
            str = "dvav";
        } else {
            if (i10 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(i10 < 10 ? ".0" : ".");
        sb2.append(i10);
        sb2.append(iM90096L2 < 10 ? ".0" : ".");
        sb2.append(iM90096L2);
        return new C18943a(i10, iM90096L2, sb2.toString());
    }
}
