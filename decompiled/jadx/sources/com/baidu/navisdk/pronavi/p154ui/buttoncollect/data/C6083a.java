package com.baidu.navisdk.pronavi.p154ui.buttoncollect.data;

import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.buttoncollect.data.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6083a {

    /* JADX INFO: renamed from: a */
    private String f28490a;

    /* JADX INFO: renamed from: b */
    private String f28491b;

    /* JADX INFO: renamed from: c */
    private List<? extends CharSequence> f28492c;

    /* JADX INFO: renamed from: d */
    private int f28493d;

    /* JADX INFO: renamed from: e */
    private String f28494e;

    /* JADX INFO: renamed from: f */
    private int f28495f;

    /* JADX INFO: renamed from: g */
    private int f28496g;

    /* JADX INFO: renamed from: h */
    private int f28497h;

    /* JADX INFO: renamed from: i */
    private boolean f28498i;

    /* JADX INFO: renamed from: j */
    private int f28499j;

    /* JADX INFO: renamed from: k */
    private boolean f28500k;

    /* JADX INFO: renamed from: l */
    private int f28501l;

    /* JADX INFO: renamed from: m */
    private int f28502m;

    public C6083a(String str) {
        str.getClass();
        this.f28490a = str;
        this.f28491b = "";
        this.f28492c = new ArrayList();
        this.f28494e = "";
        this.f28496g = C4662R.color.nsdk_cl_text_h;
        this.f28497h = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.nsdk_rg_control_panel_btn_text_size_new);
        this.f28498i = true;
    }

    /* JADX INFO: renamed from: a */
    public final int m29586a() {
        int i10 = this.f28501l;
        return i10 != 0 ? i10 : C4662R.drawable.transparent;
    }

    /* JADX INFO: renamed from: b */
    public final void m29593b(String str) {
        str.getClass();
        this.f28490a = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m29597c(String str) {
        str.getClass();
        this.f28491b = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m29598d(int i10) {
        this.f28499j = i10;
    }

    /* JADX INFO: renamed from: e */
    public final int m29600e() {
        return this.f28493d;
    }

    public boolean equals(Object obj) {
        if (!C15526s.m79938b(C6083a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.pronavi.ui.buttoncollect.data.RGBtnData");
            return false;
        }
        C6083a c6083a = (C6083a) obj;
        if (C15526s.m79938b(this.f28490a, c6083a.f28490a) && C15526s.m79938b(this.f28491b, c6083a.f28491b) && this.f28493d == c6083a.f28493d && this.f28496g == c6083a.f28496g && this.f28497h == c6083a.f28497h && this.f28498i == c6083a.f28498i && this.f28499j == c6083a.f28499j && this.f28502m == c6083a.f28502m && C15526s.m79938b(this.f28494e, c6083a.f28494e) && this.f28495f == c6083a.f28495f) {
            return this.f28492c.equals(c6083a.f28492c);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m29602f() {
        return this.f28502m;
    }

    /* JADX INFO: renamed from: g */
    public final String m29603g() {
        return this.f28494e;
    }

    /* JADX INFO: renamed from: h */
    public final int m29604h() {
        return this.f28499j;
    }

    public int hashCode() {
        return (((((((((((((((((((this.f28490a.hashCode() * 31) + this.f28491b.hashCode()) * 31) + this.f28492c.hashCode()) * 31) + this.f28493d) * 31) + this.f28496g) * 31) + this.f28497h) * 31) + Boolean.hashCode(this.f28498i)) * 31) + this.f28499j) * 31) + this.f28502m) * 31) + this.f28494e.hashCode()) * 31) + Integer.hashCode(this.f28495f);
    }

    /* JADX INFO: renamed from: i */
    public final String m29605i() {
        return this.f28490a;
    }

    /* JADX INFO: renamed from: j */
    public final String m29606j() {
        return this.f28491b;
    }

    /* JADX INFO: renamed from: k */
    public final int m29607k() {
        return this.f28496g;
    }

    public String toString() {
        return "RGBtnData(tag='" + this.f28490a + "', title='" + this.f28491b + "', contents=" + this.f28492c + ", iconId=" + this.f28493d + ", titleColor=" + this.f28496g + ", titleSize=" + this.f28497h + ", enable=" + this.f28498i + ", iconTintColor=" + this.f28502m + ", iconUrl=" + this.f28494e + ", defaultResId=" + this.f28495f + ')';
    }

    /* JADX INFO: renamed from: d */
    public final boolean m29599d() {
        return this.f28500k;
    }

    /* JADX INFO: renamed from: e */
    public final void m29601e(int i10) {
        this.f28496g = i10;
    }

    /* JADX INFO: renamed from: b */
    public final List<CharSequence> m29591b() {
        return this.f28492c;
    }

    /* JADX INFO: renamed from: c */
    public final int m29595c() {
        return this.f28495f;
    }

    /* JADX INFO: renamed from: b */
    public final void m29592b(int i10) {
        this.f28493d = i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m29596c(int i10) {
        this.f28502m = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m29588a(String str) {
        str.getClass();
        this.f28494e = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m29594b(boolean z10) {
        this.f28500k = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m29587a(int i10) {
        this.f28495f = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m29590a(boolean z10) {
        this.f28498i = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m29589a(List<? extends CharSequence> list) {
        list.getClass();
        this.f28492c = list;
    }
}
