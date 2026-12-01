package com.google.android.gms.internal.ads;

import ae.C0195o;
import java.util.ArrayList;
import p657ud.C19070s;
import p781zd.C21183m1;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gx */
/* JADX INFO: loaded from: classes4.dex */
public final class C9022gx {

    /* JADX INFO: renamed from: a */
    public final int f48833a;

    /* JADX INFO: renamed from: b */
    public final int f48834b;

    /* JADX INFO: renamed from: c */
    public final int f48835c;

    /* JADX INFO: renamed from: d */
    public final boolean f48836d;

    /* JADX INFO: renamed from: e */
    public final C9580vx f48837e;

    /* JADX INFO: renamed from: f */
    public final C8947ey f48838f;

    /* JADX INFO: renamed from: n */
    public int f48846n;

    /* JADX INFO: renamed from: g */
    public final Object f48839g = new Object();

    /* JADX INFO: renamed from: h */
    public final ArrayList f48840h = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final ArrayList f48841i = new ArrayList();

    /* JADX INFO: renamed from: j */
    public final ArrayList f48842j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public int f48843k = 0;

    /* JADX INFO: renamed from: l */
    public int f48844l = 0;

    /* JADX INFO: renamed from: m */
    public int f48845m = 0;

    /* JADX INFO: renamed from: o */
    public String f48847o = "";

    /* JADX INFO: renamed from: p */
    public String f48848p = "";

    /* JADX INFO: renamed from: q */
    public String f48849q = "";

    public C9022gx(int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        this.f48833a = i10;
        this.f48834b = i11;
        this.f48835c = i12;
        this.f48836d = z10;
        this.f48837e = new C9580vx(i13);
        this.f48838f = new C8947ey(i14, i15, i16);
    }

    /* JADX INFO: renamed from: n */
    public static final String m50064n(ArrayList arrayList, int i10) {
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            sb2.append((String) arrayList.get(i11));
            sb2.append(' ');
            i11++;
            if (sb2.length() > 100) {
                break;
            }
        }
        sb2.deleteCharAt(sb2.length() - 1);
        String string = sb2.toString();
        return string.length() < 100 ? string : string.substring(0, 100);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m50065a() {
        boolean z10;
        synchronized (this.f48839g) {
            z10 = this.f48845m == 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public final String m50066b() {
        return this.f48847o;
    }

    /* JADX INFO: renamed from: c */
    public final String m50067c() {
        return this.f48849q;
    }

    /* JADX INFO: renamed from: d */
    public final void m50068d() {
        synchronized (this.f48839g) {
            this.f48845m--;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m50069e() {
        synchronized (this.f48839g) {
            this.f48845m++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C9022gx)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        String str = ((C9022gx) obj).f48847o;
        return str != null && str.equals(this.f48847o);
    }

    /* JADX INFO: renamed from: f */
    public final void m50070f(String str, boolean z10, float f10, float f11, float f12, float f13) {
        m50077m(str, z10, f10, f11, f12, f13);
        synchronized (this.f48839g) {
            try {
                if (this.f48845m < 0) {
                    int i10 = C21183m1.f102850b;
                    C0195o.m902a("ActivityContent: negative number of WebViews.");
                }
                m50073i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m50071g(String str, boolean z10, float f10, float f11, float f12, float f13) {
        m50077m(str, z10, f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: h */
    public final void m50072h() {
        synchronized (this.f48839g) {
            try {
                int iM50074j = m50074j(this.f48843k, this.f48844l);
                if (iM50074j > this.f48846n) {
                    this.f48846n = iM50074j;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int hashCode() {
        return this.f48847o.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final void m50073i() {
        synchronized (this.f48839g) {
            try {
                int iM50074j = m50074j(this.f48843k, this.f48844l);
                if (iM50074j > this.f48846n) {
                    this.f48846n = iM50074j;
                    if (!C19070s.m92446l().m57519t().zzc()) {
                        C9580vx c9580vx = this.f48837e;
                        this.f48847o = c9580vx.m57184a(this.f48840h);
                        this.f48848p = c9580vx.m57184a(this.f48841i);
                    }
                    if (!C19070s.m92446l().m57519t().mo98930i()) {
                        this.f48849q = this.f48838f.m48960a(this.f48841i, this.f48842j);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m50074j(int i10, int i11) {
        return this.f48836d ? this.f48834b : (i10 * this.f48833a) + (i11 * this.f48834b);
    }

    /* JADX INFO: renamed from: k */
    public final void m50075k(int i10) {
        this.f48844l = i10;
    }

    /* JADX INFO: renamed from: l */
    public final int m50076l() {
        return this.f48843k;
    }

    /* JADX INFO: renamed from: m */
    public final void m50077m(String str, boolean z10, float f10, float f11, float f12, float f13) {
        if (str != null) {
            if (str.length() < this.f48835c) {
                return;
            }
            synchronized (this.f48839g) {
                try {
                    this.f48840h.add(str);
                    this.f48843k += str.length();
                    if (z10) {
                        ArrayList arrayList = this.f48841i;
                        arrayList.add(str);
                        this.f48842j.add(new C9431rx(f10, f11, f12, f13, arrayList.size() - 1));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = this.f48840h;
        int i10 = this.f48844l;
        int i11 = this.f48846n;
        int i12 = this.f48843k;
        String strM50064n = m50064n(arrayList, 100);
        String strM50064n2 = m50064n(this.f48841i, 100);
        String str = this.f48847o;
        String str2 = this.f48848p;
        String str3 = this.f48849q;
        int length = String.valueOf(i10).length();
        int length2 = String.valueOf(i11).length();
        int length3 = String.valueOf(i12).length();
        int length4 = String.valueOf(strM50064n).length();
        int length5 = String.valueOf(strM50064n2).length();
        int length6 = String.valueOf(str).length();
        StringBuilder sb2 = new StringBuilder(length + 32 + length2 + 14 + length3 + 8 + length4 + 14 + length5 + 12 + length6 + 20 + String.valueOf(str2).length() + 32 + String.valueOf(str3).length());
        sb2.append("ActivityContent fetchId: ");
        sb2.append(i10);
        sb2.append(" score:");
        sb2.append(i11);
        sb2.append(" total_length:");
        sb2.append(i12);
        sb2.append("\n text: ");
        sb2.append(strM50064n);
        sb2.append("\n viewableText");
        sb2.append(strM50064n2);
        sb2.append("\n signture: ");
        sb2.append(str);
        sb2.append("\n viewableSignture: ");
        sb2.append(str2);
        sb2.append("\n viewableSignatureForVertical: ");
        sb2.append(str3);
        return sb2.toString();
    }
}
