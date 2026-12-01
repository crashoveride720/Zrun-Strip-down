package cm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.k0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2270k0 {

    /* JADX INFO: renamed from: a */
    public final String f10186a;

    /* JADX INFO: renamed from: b */
    public boolean f10187b;

    /* JADX INFO: renamed from: c */
    public final boolean f10188c;

    /* JADX INFO: renamed from: d */
    public final String f10189d;

    /* JADX INFO: renamed from: e */
    public final String f10190e;

    public C2270k0(String str, boolean z10, boolean z11, String str2, String str3) {
        str.getClass();
        this.f10186a = str;
        this.f10187b = z10;
        this.f10188c = z11;
        this.f10189d = str2;
        this.f10190e = str3;
    }

    /* JADX INFO: renamed from: a */
    public final String m9482a() {
        return this.f10189d;
    }

    /* JADX INFO: renamed from: b */
    public final String m9483b() {
        return this.f10190e;
    }

    /* JADX INFO: renamed from: c */
    public final String m9484c() {
        return this.f10186a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9485d() {
        return this.f10188c;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m9486e() {
        return this.f10187b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2270k0)) {
            return false;
        }
        C2270k0 c2270k0 = (C2270k0) obj;
        return C15526s.m79938b(this.f10186a, c2270k0.f10186a) && this.f10187b == c2270k0.f10187b && this.f10188c == c2270k0.f10188c && C15526s.m79938b(this.f10189d, c2270k0.f10189d) && C15526s.m79938b(this.f10190e, c2270k0.f10190e);
    }

    /* JADX INFO: renamed from: f */
    public final void m9487f(boolean z10) {
        this.f10187b = z10;
    }

    public int hashCode() {
        int iHashCode = ((((this.f10186a.hashCode() * 31) + Boolean.hashCode(this.f10187b)) * 31) + Boolean.hashCode(this.f10188c)) * 31;
        String str = this.f10189d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f10190e;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "LanguageModel(name=" + this.f10186a + ", isSelected=" + this.f10187b + ", isDisabled=" + this.f10188c + ", disabledReason=" + this.f10189d + ", languageCode=" + this.f10190e + ")";
    }
}
