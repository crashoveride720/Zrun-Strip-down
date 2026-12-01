package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.jieli.jl_rcsp.constant.Command;
import com.umeng.analytics.pro.C11759a0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.xv */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC9653xv {

    /* JADX INFO: renamed from: a */
    public static final AbstractC9653xv f59903a = new C9463ss();

    static {
        String str = m93.f52494a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo47985a();

    /* JADX INFO: renamed from: b */
    public abstract C9615wu mo47403b(int i10, C9615wu c9615wu, long j10);

    /* JADX INFO: renamed from: c */
    public abstract int mo47986c();

    /* JADX INFO: renamed from: d */
    public abstract C9539ut mo47404d(int i10, C9539ut c9539ut, boolean z10);

    /* JADX INFO: renamed from: e */
    public abstract int mo47405e(Object obj);

    public final boolean equals(Object obj) {
        int iMo57192j;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC9653xv)) {
            return false;
        }
        AbstractC9653xv abstractC9653xv = (AbstractC9653xv) obj;
        if (abstractC9653xv.mo47985a() == mo47985a() && abstractC9653xv.mo47986c() == mo47986c()) {
            C9615wu c9615wu = new C9615wu();
            C9539ut c9539ut = new C9539ut();
            C9615wu c9615wu2 = new C9615wu();
            C9539ut c9539ut2 = new C9539ut();
            for (int i10 = 0; i10 < mo47985a(); i10++) {
                if (!mo47403b(i10, c9615wu, 0L).equals(abstractC9653xv.mo47403b(i10, c9615wu2, 0L))) {
                    return false;
                }
            }
            for (int i11 = 0; i11 < mo47986c(); i11++) {
                if (!mo47404d(i11, c9539ut, true).equals(abstractC9653xv.mo47404d(i11, c9539ut2, true))) {
                    return false;
                }
            }
            int iMo57193k = mo57193k(true);
            if (iMo57193k == abstractC9653xv.mo57193k(true) && (iMo57192j = mo57192j(true)) == abstractC9653xv.mo57192j(true)) {
                while (iMo57193k != iMo57192j) {
                    int iMo57190h = mo57190h(iMo57193k, 0, true);
                    if (iMo57190h != abstractC9653xv.mo57190h(iMo57193k, 0, true)) {
                        return false;
                    }
                    iMo57193k = iMo57190h;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public abstract Object mo47406f(int i10);

    /* JADX INFO: renamed from: g */
    public final boolean m57992g() {
        return mo47985a() == 0;
    }

    /* JADX INFO: renamed from: h */
    public int mo57190h(int i10, int i11, boolean z10) {
        if (i11 == 0) {
            if (i10 == mo57192j(z10)) {
                return -1;
            }
            return i10 + 1;
        }
        if (i11 == 1) {
            return i10;
        }
        if (i11 == 2) {
            return i10 == mo57192j(z10) ? mo57193k(z10) : i10 + 1;
        }
        C11759a0.m64510a();
        return 0;
    }

    public final int hashCode() {
        int i10;
        C9615wu c9615wu = new C9615wu();
        C9539ut c9539ut = new C9539ut();
        int iMo47985a = mo47985a() + Command.CMD_GET_DEVICE_CONFIG_INFO;
        int i11 = 0;
        while (true) {
            i10 = iMo47985a * 31;
            if (i11 >= mo47985a()) {
                break;
            }
            iMo47985a = i10 + mo47403b(i11, c9615wu, 0L).hashCode();
            i11++;
        }
        int iMo47986c = i10 + mo47986c();
        for (int i12 = 0; i12 < mo47986c(); i12++) {
            iMo47986c = (iMo47986c * 31) + mo47404d(i12, c9539ut, true).hashCode();
        }
        int iMo57193k = mo57193k(true);
        while (iMo57193k != -1) {
            iMo47986c = (iMo47986c * 31) + iMo57193k;
            iMo57193k = mo57190h(iMo57193k, 0, true);
        }
        return iMo47986c;
    }

    /* JADX INFO: renamed from: i */
    public int mo57191i(int i10, int i11, boolean z10) {
        if (i10 == mo57193k(false)) {
            return -1;
        }
        return i10 - 1;
    }

    /* JADX INFO: renamed from: j */
    public int mo57192j(boolean z10) {
        if (m57992g()) {
            return -1;
        }
        return mo47985a() - 1;
    }

    /* JADX INFO: renamed from: k */
    public int mo57193k(boolean z10) {
        return m57992g() ? -1 : 0;
    }

    /* JADX INFO: renamed from: l */
    public final int m57993l(int i10, C9539ut c9539ut, C9615wu c9615wu, int i11, boolean z10) {
        int i12 = mo47404d(i10, c9539ut, false).f58076c;
        if (mo47403b(i12, c9615wu, 0L).f59366n != i10) {
            return i10 + 1;
        }
        int iMo57190h = mo57190h(i12, i11, z10);
        if (iMo57190h == -1) {
            return -1;
        }
        return mo47403b(iMo57190h, c9615wu, 0L).f59365m;
    }

    /* JADX INFO: renamed from: m */
    public final Pair m57994m(C9615wu c9615wu, C9539ut c9539ut, int i10, long j10) {
        Pair pairM57995n = m57995n(c9615wu, c9539ut, i10, j10, 0L);
        pairM57995n.getClass();
        return pairM57995n;
    }

    /* JADX INFO: renamed from: n */
    public final Pair m57995n(C9615wu c9615wu, C9539ut c9539ut, int i10, long j10, long j11) {
        g64.m49641l(i10, mo47985a(), "index");
        mo47403b(i10, c9615wu, j11);
        if (j10 == -9223372036854775807L) {
            long j12 = c9615wu.f59363k;
            j10 = 0;
        }
        int i11 = c9615wu.f59365m;
        mo47404d(i11, c9539ut, false);
        while (i11 < c9615wu.f59366n) {
            long j13 = c9539ut.f58078e;
            if (j10 == 0) {
                break;
            }
            int i12 = i11 + 1;
            long j14 = mo47404d(i12, c9539ut, false).f58078e;
            if (j10 < 0) {
                break;
            }
            i11 = i12;
        }
        mo47404d(i11, c9539ut, true);
        long j15 = c9539ut.f58078e;
        long j16 = c9539ut.f58077d;
        if (j16 != -9223372036854775807L) {
            j10 = Math.min(j10, j16 - 1);
        }
        long jMax = Math.max(0L, j10);
        Object obj = c9539ut.f58075b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    /* JADX INFO: renamed from: o */
    public C9539ut mo57868o(Object obj, C9539ut c9539ut) {
        return mo47404d(mo47405e(obj), c9539ut, true);
    }
}
