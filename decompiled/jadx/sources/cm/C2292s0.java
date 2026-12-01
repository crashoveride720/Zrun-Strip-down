package cm;

import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: cm.s0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2292s0 {

    /* JADX INFO: renamed from: a */
    public final EnumC2294t0 f10287a;

    /* JADX INFO: renamed from: b */
    public final String f10288b;

    /* JADX INFO: renamed from: c */
    public final int f10289c;

    /* JADX INFO: renamed from: d */
    public boolean f10290d;

    public C2292s0(EnumC2294t0 enumC2294t0, String str, int i10, boolean z10) {
        enumC2294t0.getClass();
        str.getClass();
        this.f10287a = enumC2294t0;
        this.f10288b = str;
        this.f10289c = i10;
        this.f10290d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final int m9569a() {
        return this.f10289c;
    }

    /* JADX INFO: renamed from: b */
    public final String m9570b() {
        return this.f10288b;
    }

    /* JADX INFO: renamed from: c */
    public final EnumC2294t0 m9571c() {
        return this.f10287a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9572d() {
        return this.f10290d;
    }

    /* JADX INFO: renamed from: e */
    public final void m9573e(boolean z10) {
        this.f10290d = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2292s0)) {
            return false;
        }
        C2292s0 c2292s0 = (C2292s0) obj;
        return this.f10287a == c2292s0.f10287a && C15526s.m79938b(this.f10288b, c2292s0.f10288b) && this.f10289c == c2292s0.f10289c && this.f10290d == c2292s0.f10290d;
    }

    public int hashCode() {
        return (((((this.f10287a.hashCode() * 31) + this.f10288b.hashCode()) * 31) + Integer.hashCode(this.f10289c)) * 31) + Boolean.hashCode(this.f10290d);
    }

    public String toString() {
        return "NotificationModel(type=" + this.f10287a + ", name=" + this.f10288b + ", icon=" + this.f10289c + ", isOpen=" + this.f10290d + ")";
    }
}
