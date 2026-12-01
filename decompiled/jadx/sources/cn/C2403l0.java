package cn;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cn.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2403l0 {

    /* JADX INFO: renamed from: a */
    public final C2427o0.i f11082a;

    /* JADX INFO: renamed from: b */
    public final String f11083b;

    /* JADX INFO: renamed from: c */
    public boolean f11084c;

    public C2403l0(C2427o0.i iVar, String str, boolean z10) {
        iVar.getClass();
        str.getClass();
        this.f11082a = iVar;
        this.f11083b = str;
        this.f11084c = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m10118a() {
        return this.f11083b;
    }

    /* JADX INFO: renamed from: b */
    public final C2427o0.i m10119b() {
        return this.f11082a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10120c() {
        return this.f11084c;
    }

    /* JADX INFO: renamed from: d */
    public final void m10121d(boolean z10) {
        this.f11084c = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2403l0)) {
            return false;
        }
        C2403l0 c2403l0 = (C2403l0) obj;
        return this.f11082a == c2403l0.f11082a && C15526s.m79938b(this.f11083b, c2403l0.f11083b) && this.f11084c == c2403l0.f11084c;
    }

    public int hashCode() {
        return (((this.f11082a.hashCode() * 31) + this.f11083b.hashCode()) * 31) + Boolean.hashCode(this.f11084c);
    }

    public String toString() {
        return "BadgeTab(type=" + this.f11082a + ", title=" + this.f11083b + ", isSelected=" + this.f11084c + ")";
    }

    public /* synthetic */ C2403l0(C2427o0.i iVar, String str, boolean z10, int i10, C15509j c15509j) {
        this(iVar, str, (i10 & 4) != 0 ? false : z10);
    }
}
