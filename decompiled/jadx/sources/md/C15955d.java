package md;

import p456ld.C15681b0;

/* JADX INFO: renamed from: md.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C15955d {

    /* JADX INFO: renamed from: a */
    public final int f84499a;

    /* JADX INFO: renamed from: b */
    public final int f84500b;

    /* JADX INFO: renamed from: c */
    public final String f84501c;

    public C15955d(int i10, int i11, String str) {
        this.f84499a = i10;
        this.f84500b = i11;
        this.f84501c = str;
    }

    /* JADX INFO: renamed from: a */
    public static C15955d m81469a(C15681b0 c15681b0) {
        String str;
        c15681b0.m80435Q(2);
        int iM80422D = c15681b0.m80422D();
        int i10 = iM80422D >> 1;
        int iM80422D2 = ((c15681b0.m80422D() >> 3) & 31) | ((iM80422D & 1) << 5);
        if (i10 == 4 || i10 == 5 || i10 == 7) {
            str = "dvhe";
        } else if (i10 == 8) {
            str = "hev1";
        } else {
            if (i10 != 9) {
                return null;
            }
            str = "avc3";
        }
        String str2 = iM80422D2 < 10 ? ".0" : ".";
        StringBuilder sb2 = new StringBuilder(str.length() + 24 + str2.length());
        sb2.append(str);
        sb2.append(".0");
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(iM80422D2);
        return new C15955d(i10, iM80422D2, sb2.toString());
    }
}
