package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.a0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C8765a0 extends AbstractC8876d0 implements Comparable {

    /* JADX INFO: renamed from: e */
    public final int f42439e;

    /* JADX INFO: renamed from: f */
    public final boolean f42440f;

    /* JADX INFO: renamed from: g */
    public final boolean f42441g;

    /* JADX INFO: renamed from: h */
    public final boolean f42442h;

    /* JADX INFO: renamed from: i */
    public final int f42443i;

    /* JADX INFO: renamed from: j */
    public final int f42444j;

    /* JADX INFO: renamed from: k */
    public final int f42445k;

    /* JADX INFO: renamed from: l */
    public final int f42446l;

    /* JADX INFO: renamed from: m */
    public final int f42447m;

    /* JADX INFO: renamed from: n */
    public final boolean f42448n;

    public C8765a0(int i10, C9691yw c9691yw, int i11, C9658y c9658y, int i12, String str, String str2) {
        int iM52090s;
        super(i10, c9691yw, i11);
        int i13 = 0;
        this.f42440f = kn5.m51867r(i12, false);
        int i14 = this.f45636d.f52270e;
        int i15 = c9658y.f51828C;
        this.f42441g = 1 == (i14 & 1);
        this.f42442h = (i14 & 2) != 0;
        m94 m94VarM52736s = str2 != null ? m94.m52736s(str2) : c9658y.f51859y.isEmpty() ? m94.m52736s("") : c9658y.f51859y;
        int i16 = 0;
        while (true) {
            if (i16 >= m94VarM52736s.size()) {
                iM52090s = 0;
                i16 = Integer.MAX_VALUE;
                break;
            } else {
                iM52090s = C9173l0.m52090s(this.f45636d, (String) m94VarM52736s.get(i16), false);
                if (iM52090s > 0) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.f42443i = i16;
        this.f42444j = iM52090s;
        int iM52091v = C9173l0.m52091v(this.f45636d.f52271f, str2 != null ? 1088 : 0);
        this.f42445k = iM52091v;
        lv5 lv5Var = this.f45636d;
        this.f42448n = (1088 & lv5Var.f52271f) != 0;
        int iM52092w = C9173l0.m52092w(lv5Var, c9658y.f51860z);
        this.f42446l = iM52092w;
        int iM52090s2 = C9173l0.m52090s(this.f45636d, str, C9173l0.m52089r(str) == null);
        this.f42447m = iM52090s2;
        boolean z10 = iM52090s > 0 || (c9658y.f51859y.isEmpty() && iM52091v > 0) || ((c9658y.f51859y.isEmpty() && iM52092w != Integer.MAX_VALUE) || this.f42441g || (this.f42442h && iM52090s2 > 0));
        if (kn5.m51867r(i12, c9658y.f60016U) && z10) {
            i13 = 1;
        }
        this.f42439e = i13;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8876d0
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo45881a(AbstractC8876d0 abstractC8876d0) {
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C8765a0 c8765a0) {
        y84 y84VarMo57282a = y84.m58160f().mo57285d(this.f42440f, c8765a0.f42440f).mo57282a(Integer.valueOf(this.f42443i), Integer.valueOf(c8765a0.f42443i), hb4.m50298b().mo49166a());
        int i10 = this.f42444j;
        y84 y84VarMo57283b = y84VarMo57282a.mo57283b(i10, c8765a0.f42444j);
        int i11 = this.f42445k;
        y84 y84VarMo57283b2 = y84VarMo57283b.mo57283b(i11, c8765a0.f42445k).mo57282a(Integer.valueOf(this.f42446l), Integer.valueOf(c8765a0.f42446l), hb4.m50298b().mo49166a()).mo57285d(this.f42441g, c8765a0.f42441g).mo57282a(Boolean.valueOf(this.f42442h), Boolean.valueOf(c8765a0.f42442h), i10 == 0 ? hb4.m50298b() : hb4.m50298b().mo49166a()).mo57283b(this.f42447m, c8765a0.f42447m);
        if (i11 == 0) {
            y84VarMo57283b2 = y84VarMo57283b2.mo57284c(this.f42448n, c8765a0.f42448n);
        }
        return y84VarMo57283b2.mo57286e();
    }

    @Override // com.google.android.gms.internal.ads.AbstractC8876d0
    /* JADX INFO: renamed from: k */
    public final int mo45883k() {
        return this.f42439e;
    }
}
