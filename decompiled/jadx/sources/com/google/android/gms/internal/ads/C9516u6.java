package com.google.android.gms.internal.ads;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.u6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9516u6 {

    /* JADX INFO: renamed from: c */
    public static final Pattern f57784c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a */
    public int f57785a = -1;

    /* JADX INFO: renamed from: b */
    public int f57786b = -1;

    /* JADX INFO: renamed from: a */
    public final boolean m56423a(C9524ue c9524ue) {
        m94 m94VarM56546e = c9524ue.m56546e(C9370q9.class, new i64() { // from class: com.google.android.gms.internal.ads.t6
            @Override // com.google.android.gms.internal.ads.i64
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ boolean mo48098a(Object obj) {
                return ((C9370q9) obj).f54871c.equals("iTunSMPB");
            }
        });
        int size = m94VarM56546e.size();
        int i10 = 0;
        while (i10 < size) {
            boolean zM56425c = m56425c(((C9370q9) m94VarM56546e.get(i10)).f54872d);
            i10++;
            if (zM56425c) {
                return true;
            }
        }
        m94 m94VarM56546e2 = c9524ue.m56546e(C9668y9.class, new i64() { // from class: com.google.android.gms.internal.ads.s6
            @Override // com.google.android.gms.internal.ads.i64
            /* JADX INFO: renamed from: a */
            public final /* synthetic */ boolean mo48098a(Object obj) {
                C9668y9 c9668y9 = (C9668y9) obj;
                return c9668y9.f60159b.equals("com.apple.iTunes") && c9668y9.f60160c.equals("iTunSMPB");
            }
        });
        int size2 = m94VarM56546e2.size();
        int i11 = 0;
        while (i11 < size2) {
            boolean zM56425c2 = m56425c(((C9668y9) m94VarM56546e2.get(i11)).f60161d);
            i11++;
            if (zM56425c2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m56424b() {
        return (this.f57785a == -1 || this.f57786b == -1) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m56425c(String str) {
        Matcher matcher = f57784c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            String str2 = m93.f52494a;
            int i10 = Integer.parseInt(strGroup, 16);
            int i11 = Integer.parseInt(matcher.group(2), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f57785a = i10;
            this.f57786b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
