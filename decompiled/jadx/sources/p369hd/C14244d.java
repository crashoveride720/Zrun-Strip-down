package p369hd;

import android.text.TextUtils;
import com.artillery.ctc.uitls.MemoryConstants;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p416jg.C14880c;
import p614rp.C18248r0;

/* JADX INFO: renamed from: hd.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C14244d {

    /* JADX INFO: renamed from: f */
    public int f78715f;

    /* JADX INFO: renamed from: h */
    public int f78717h;

    /* JADX INFO: renamed from: o */
    public float f78724o;

    /* JADX INFO: renamed from: a */
    public String f78710a = "";

    /* JADX INFO: renamed from: b */
    public String f78711b = "";

    /* JADX INFO: renamed from: c */
    public Set<String> f78712c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d */
    public String f78713d = "";

    /* JADX INFO: renamed from: e */
    public String f78714e = null;

    /* JADX INFO: renamed from: g */
    public boolean f78716g = false;

    /* JADX INFO: renamed from: i */
    public boolean f78718i = false;

    /* JADX INFO: renamed from: j */
    public int f78719j = -1;

    /* JADX INFO: renamed from: k */
    public int f78720k = -1;

    /* JADX INFO: renamed from: l */
    public int f78721l = -1;

    /* JADX INFO: renamed from: m */
    public int f78722m = -1;

    /* JADX INFO: renamed from: n */
    public int f78723n = -1;

    /* JADX INFO: renamed from: p */
    public int f78725p = -1;

    /* JADX INFO: renamed from: q */
    public boolean f78726q = false;

    /* JADX INFO: renamed from: B */
    public static int m74898B(int i10, String str, String str2, int i11) {
        if (str.isEmpty() || i10 == -1) {
            return i10;
        }
        if (str.equals(str2)) {
            return i10 + i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: A */
    public C14244d m74899A(boolean z10) {
        this.f78720k = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public int m74900a() {
        if (this.f78718i) {
            return this.f78717h;
        }
        C18248r0.m88772a("Background color not defined.");
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public boolean m74901b() {
        return this.f78726q;
    }

    /* JADX INFO: renamed from: c */
    public int m74902c() {
        if (this.f78716g) {
            return this.f78715f;
        }
        C18248r0.m88772a("Font color not defined");
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public String m74903d() {
        return this.f78714e;
    }

    /* JADX INFO: renamed from: e */
    public float m74904e() {
        return this.f78724o;
    }

    /* JADX INFO: renamed from: f */
    public int m74905f() {
        return this.f78723n;
    }

    /* JADX INFO: renamed from: g */
    public int m74906g() {
        return this.f78725p;
    }

    /* JADX INFO: renamed from: h */
    public int m74907h(String str, String str2, Set<String> set, String str3) {
        if (this.f78710a.isEmpty() && this.f78711b.isEmpty() && this.f78712c.isEmpty() && this.f78713d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM74898B = m74898B(m74898B(m74898B(0, this.f78710a, str, MemoryConstants.f12967GB), this.f78711b, str2, 2), this.f78713d, str3, 4);
        if (iM74898B == -1 || !set.containsAll(this.f78712c)) {
            return 0;
        }
        return iM74898B + (this.f78712c.size() * 4);
    }

    /* JADX INFO: renamed from: i */
    public int m74908i() {
        int i10 = this.f78721l;
        if (i10 == -1 && this.f78722m == -1) {
            return -1;
        }
        return (i10 == 1 ? 1 : 0) | (this.f78722m == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: j */
    public boolean m74909j() {
        return this.f78718i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m74910k() {
        return this.f78716g;
    }

    /* JADX INFO: renamed from: l */
    public boolean m74911l() {
        return this.f78719j == 1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m74912m() {
        return this.f78720k == 1;
    }

    /* JADX INFO: renamed from: n */
    public C14244d m74913n(int i10) {
        this.f78717h = i10;
        this.f78718i = true;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C14244d m74914o(boolean z10) {
        this.f78721l = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C14244d m74915p(boolean z10) {
        this.f78726q = z10;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C14244d m74916q(int i10) {
        this.f78715f = i10;
        this.f78716g = true;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C14244d m74917r(String str) {
        this.f78714e = str == null ? null : C14880c.m77251e(str);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public C14244d m74918s(float f10) {
        this.f78724o = f10;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C14244d m74919t(int i10) {
        this.f78723n = i10;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public C14244d m74920u(boolean z10) {
        this.f78722m = z10 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public C14244d m74921v(int i10) {
        this.f78725p = i10;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public void m74922w(String[] strArr) {
        this.f78712c = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: x */
    public void m74923x(String str) {
        this.f78710a = str;
    }

    /* JADX INFO: renamed from: y */
    public void m74924y(String str) {
        this.f78711b = str;
    }

    /* JADX INFO: renamed from: z */
    public void m74925z(String str) {
        this.f78713d = str;
    }
}
