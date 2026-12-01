package com.baidu.navisdk.pronavi.data.p138vm.devicestate;

import com.baidu.navisdk.embed.C4662R;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5507g {

    /* JADX INFO: renamed from: a */
    private boolean f26908a;

    /* JADX INFO: renamed from: b */
    private String f26909b;

    /* JADX INFO: renamed from: c */
    private int f26910c;

    /* JADX INFO: renamed from: d */
    private int f26911d;

    /* JADX INFO: renamed from: e */
    private String f26912e;

    public /* synthetic */ C5507g(boolean z10, String str, int i10, int i11, String str2, int i12, C15509j c15509j) {
        this(z10, str, i10, (i12 & 8) != 0 ? C4662R.drawable.bnav_drawable_rg_vdr_signal : i11, (i12 & 16) != 0 ? null : str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m26856a(String str) {
        str.getClass();
        this.f26909b = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m26859b(int i10) {
        this.f26910c = i10;
    }

    /* JADX INFO: renamed from: c */
    public final int m26861c() {
        return this.f26910c;
    }

    /* JADX INFO: renamed from: d */
    public final String m26862d() {
        return this.f26912e;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m26863e() {
        return this.f26908a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5507g)) {
            return false;
        }
        C5507g c5507g = (C5507g) obj;
        return this.f26908a == c5507g.f26908a && C15526s.m79938b(this.f26909b, c5507g.f26909b) && this.f26910c == c5507g.f26910c && this.f26911d == c5507g.f26911d && C15526s.m79938b(this.f26912e, c5507g.f26912e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z10 = this.f26908a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int iHashCode = ((((((r10 * 31) + this.f26909b.hashCode()) * 31) + Integer.hashCode(this.f26910c)) * 31) + Integer.hashCode(this.f26911d)) * 31;
        String str = this.f26912e;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RGVDRViewData(isShow=" + this.f26908a + ", vdrContent=" + this.f26909b + ", vdrState=" + this.f26910c + ", vdrIcon=" + this.f26911d + ", vdrUrl=" + this.f26912e + ')';
    }

    /* JADX INFO: renamed from: b */
    public final int m26858b() {
        return this.f26911d;
    }

    /* JADX INFO: renamed from: b */
    public final void m26860b(String str) {
        this.f26912e = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m26854a() {
        return this.f26909b;
    }

    /* JADX INFO: renamed from: a */
    public final void m26857a(boolean z10) {
        this.f26908a = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m26855a(int i10) {
        this.f26911d = i10;
    }

    public C5507g(boolean z10, String str, int i10, int i11, String str2) {
        str.getClass();
        this.f26908a = z10;
        this.f26909b = str;
        this.f26910c = i10;
        this.f26911d = i11;
        this.f26912e = str2;
    }
}
