package p620s4;

import android.text.TextUtils;
import com.artillery.ctc.uitls.MemoryConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p416jg.C14880c;
import p614rp.C18248r0;

/* JADX INFO: renamed from: s4.c */
/* JADX INFO: loaded from: classes.dex */
public final class C18356c {

    /* JADX INFO: renamed from: f */
    public int f93714f;

    /* JADX INFO: renamed from: h */
    public int f93716h;

    /* JADX INFO: renamed from: o */
    public float f93723o;

    /* JADX INFO: renamed from: a */
    public String f93709a = "";

    /* JADX INFO: renamed from: b */
    public String f93710b = "";

    /* JADX INFO: renamed from: c */
    public Set<String> f93711c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d */
    public String f93712d = "";

    /* JADX INFO: renamed from: e */
    public String f93713e = null;

    /* JADX INFO: renamed from: g */
    public boolean f93715g = false;

    /* JADX INFO: renamed from: i */
    public boolean f93717i = false;

    /* JADX INFO: renamed from: j */
    public int f93718j = -1;

    /* JADX INFO: renamed from: k */
    public int f93719k = -1;

    /* JADX INFO: renamed from: l */
    public int f93720l = -1;

    /* JADX INFO: renamed from: m */
    public int f93721m = -1;

    /* JADX INFO: renamed from: n */
    public int f93722n = -1;

    /* JADX INFO: renamed from: p */
    public int f93724p = -1;

    /* JADX INFO: renamed from: q */
    public boolean f93725q = false;

    /* JADX INFO: renamed from: B */
    public static int m89076B(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: A */
    public C18356c m89077A(boolean z10) {
        this.f93719k = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public int m89078a() {
        if (this.f93717i) {
            return this.f93716h;
        }
        C18248r0.m88772a("Background color not defined.");
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m89079b() {
        return this.f93725q;
    }

    /* JADX INFO: renamed from: c */
    public int m89080c() {
        if (this.f93715g) {
            return this.f93714f;
        }
        C18248r0.m88772a("Font color not defined");
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public String m89081d() {
        return this.f93713e;
    }

    /* JADX INFO: renamed from: e */
    public float m89082e() {
        return this.f93723o;
    }

    /* JADX INFO: renamed from: f */
    public int m89083f() {
        return this.f93722n;
    }

    /* JADX INFO: renamed from: g */
    public int m89084g() {
        return this.f93724p;
    }

    /* JADX INFO: renamed from: h */
    public int m89085h(String str, String str2, Set<String> set, String str3) {
        if (this.f93709a.isEmpty() && this.f93710b.isEmpty() && this.f93711c.isEmpty() && this.f93712d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM89076B = m89076B(m89076B(m89076B(0, this.f93709a, str, MemoryConstants.f12967GB), this.f93710b, str2, 2), this.f93712d, str3, 4);
        if (iM89076B == -1 || !set.containsAll(this.f93711c)) {
            return 0;
        }
        return iM89076B + (this.f93711c.size() * 4);
    }

    /* JADX INFO: renamed from: i */
    public int m89086i() {
        int i10 = this.f93720l;
        if (i10 == -1 && this.f93721m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f93721m == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: j */
    public boolean m89087j() {
        return this.f93717i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m89088k() {
        return this.f93715g;
    }

    /* JADX INFO: renamed from: l */
    public boolean m89089l() {
        return this.f93718j == 1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m89090m() {
        return this.f93719k == 1;
    }

    /* JADX INFO: renamed from: n */
    public C18356c m89091n(int i10) {
        this.f93716h = i10;
        this.f93717i = true;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C18356c m89092o(boolean z10) {
        this.f93720l = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C18356c m89093p(boolean z10) {
        this.f93725q = z10;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C18356c m89094q(int i10) {
        this.f93714f = i10;
        this.f93715g = true;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C18356c m89095r(String str) {
        this.f93713e = str == null ? null : C14880c.m77251e(str);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public C18356c m89096s(float f10) {
        this.f93723o = f10;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C18356c m89097t(int i10) {
        this.f93722n = i10;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public C18356c m89098u(boolean z10) {
        this.f93721m = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public C18356c m89099v(int i10) {
        this.f93724p = i10;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public void m89100w(String[] strArr) {
        this.f93711c = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: x */
    public void m89101x(String str) {
        this.f93709a = str;
    }

    /* JADX INFO: renamed from: y */
    public void m89102y(String str) {
        this.f93710b = str;
    }

    /* JADX INFO: renamed from: z */
    public void m89103z(String str) {
        this.f93712d = str;
    }
}
