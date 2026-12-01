package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.artillery.ctc.uitls.MemoryConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p614rp.C18248r0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.nf */
/* JADX INFO: loaded from: classes4.dex */
public final class C9264nf {

    /* JADX INFO: renamed from: f */
    public int f53300f;

    /* JADX INFO: renamed from: h */
    public int f53302h;

    /* JADX INFO: renamed from: n */
    public float f53308n;

    /* JADX INFO: renamed from: a */
    public String f53295a = "";

    /* JADX INFO: renamed from: b */
    public String f53296b = "";

    /* JADX INFO: renamed from: c */
    public Set f53297c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d */
    public String f53298d = "";

    /* JADX INFO: renamed from: e */
    public String f53299e = null;

    /* JADX INFO: renamed from: g */
    public boolean f53301g = false;

    /* JADX INFO: renamed from: i */
    public boolean f53303i = false;

    /* JADX INFO: renamed from: j */
    public int f53304j = -1;

    /* JADX INFO: renamed from: k */
    public int f53305k = -1;

    /* JADX INFO: renamed from: l */
    public int f53306l = -1;

    /* JADX INFO: renamed from: m */
    public int f53307m = -1;

    /* JADX INFO: renamed from: o */
    public int f53309o = -1;

    /* JADX INFO: renamed from: p */
    public boolean f53310p = false;

    /* JADX INFO: renamed from: a */
    public static int m53426a(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m53427A() {
        return this.f53310p;
    }

    /* JADX INFO: renamed from: b */
    public final void m53428b(String str) {
        this.f53295a = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m53429c(String str) {
        this.f53296b = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m53430d(String[] strArr) {
        this.f53297c = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: e */
    public final void m53431e(String str) {
        this.f53298d = str;
    }

    /* JADX INFO: renamed from: f */
    public final int m53432f(String str, String str2, Set set, String str3) {
        if (this.f53295a.isEmpty() && this.f53296b.isEmpty() && this.f53297c.isEmpty() && this.f53298d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM53426a = m53426a(m53426a(m53426a(0, this.f53295a, str, MemoryConstants.f12967GB), this.f53296b, str2, 2), this.f53298d, str3, 4);
        if (iM53426a == -1 || !set.containsAll(this.f53297c)) {
            return 0;
        }
        return iM53426a + (this.f53297c.size() * 4);
    }

    /* JADX INFO: renamed from: g */
    public final int m53433g() {
        int i10 = this.f53305k;
        if (i10 == -1 && this.f53306l == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f53306l == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m53434h() {
        return this.f53304j == 1;
    }

    /* JADX INFO: renamed from: i */
    public final C9264nf m53435i(boolean z10) {
        this.f53304j = 1;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final C9264nf m53436j(boolean z10) {
        this.f53305k = 1;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final C9264nf m53437k(boolean z10) {
        this.f53306l = 1;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final String m53438l() {
        return this.f53299e;
    }

    /* JADX INFO: renamed from: m */
    public final C9264nf m53439m(String str) {
        this.f53299e = o54.m53735a(str);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final int m53440n() {
        if (this.f53301g) {
            return this.f53300f;
        }
        C18248r0.m88772a("Font color not defined");
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public final C9264nf m53441o(int i10) {
        this.f53300f = i10;
        this.f53301g = true;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m53442p() {
        return this.f53301g;
    }

    /* JADX INFO: renamed from: q */
    public final int m53443q() {
        if (this.f53303i) {
            return this.f53302h;
        }
        C18248r0.m88772a("Background color not defined.");
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public final C9264nf m53444r(int i10) {
        this.f53302h = i10;
        this.f53303i = true;
        return this;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m53445s() {
        return this.f53303i;
    }

    /* JADX INFO: renamed from: t */
    public final C9264nf m53446t(float f10) {
        this.f53308n = f10;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public final C9264nf m53447u(int i10) {
        this.f53307m = i10;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public final int m53448v() {
        return this.f53307m;
    }

    /* JADX INFO: renamed from: w */
    public final float m53449w() {
        return this.f53308n;
    }

    /* JADX INFO: renamed from: x */
    public final C9264nf m53450x(int i10) {
        this.f53309o = i10;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public final int m53451y() {
        return this.f53309o;
    }

    /* JADX INFO: renamed from: z */
    public final C9264nf m53452z(boolean z10) {
        this.f53310p = z10;
        return this;
    }
}
