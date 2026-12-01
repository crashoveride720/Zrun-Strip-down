package cm;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20803r;

/* JADX INFO: renamed from: cm.v0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2298v0 {

    /* JADX INFO: renamed from: a */
    public final String f10343a;

    /* JADX INFO: renamed from: b */
    public final String f10344b;

    /* JADX INFO: renamed from: c */
    public final String f10345c;

    /* JADX INFO: renamed from: d */
    public final List<String> f10346d;

    /* JADX INFO: renamed from: e */
    public final boolean f10347e;

    public C2298v0(String str, String str2, String str3, List<String> list, boolean z10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.f10343a = str;
        this.f10344b = str2;
        this.f10345c = str3;
        this.f10346d = list;
        this.f10347e = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2298v0 m9600b(C2298v0 c2298v0, String str, String str2, String str3, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c2298v0.f10343a;
        }
        if ((i10 & 2) != 0) {
            str2 = c2298v0.f10344b;
        }
        if ((i10 & 4) != 0) {
            str3 = c2298v0.f10345c;
        }
        if ((i10 & 8) != 0) {
            list = c2298v0.f10346d;
        }
        if ((i10 & 16) != 0) {
            z10 = c2298v0.f10347e;
        }
        boolean z11 = z10;
        String str4 = str3;
        return c2298v0.m9601a(str, str2, str4, list, z11);
    }

    /* JADX INFO: renamed from: a */
    public final C2298v0 m9601a(String str, String str2, String str3, List<String> list, boolean z10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        return new C2298v0(str, str2, str3, list, z10);
    }

    /* JADX INFO: renamed from: c */
    public final String m9602c() {
        return this.f10345c;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9603d() {
        return this.f10347e;
    }

    /* JADX INFO: renamed from: e */
    public final String m9604e() {
        return this.f10343a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2298v0)) {
            return false;
        }
        C2298v0 c2298v0 = (C2298v0) obj;
        return C15526s.m79938b(this.f10343a, c2298v0.f10343a) && C15526s.m79938b(this.f10344b, c2298v0.f10344b) && C15526s.m79938b(this.f10345c, c2298v0.f10345c) && C15526s.m79938b(this.f10346d, c2298v0.f10346d) && this.f10347e == c2298v0.f10347e;
    }

    /* JADX INFO: renamed from: f */
    public final List<String> m9605f() {
        return this.f10346d;
    }

    /* JADX INFO: renamed from: g */
    public final String m9606g() {
        return this.f10344b;
    }

    public int hashCode() {
        return (((((((this.f10343a.hashCode() * 31) + this.f10344b.hashCode()) * 31) + this.f10345c.hashCode()) * 31) + this.f10346d.hashCode()) * 31) + Boolean.hashCode(this.f10347e);
    }

    public String toString() {
        return "PermissionItem(name=" + this.f10343a + ", title=" + this.f10344b + ", description=" + this.f10345c + ", permissions=" + this.f10346d + ", granted=" + this.f10347e + ")";
    }

    public /* synthetic */ C2298v0(String str, String str2, String str3, List list, boolean z10, int i10, C15509j c15509j) {
        this(str, str2, str3, (i10 & 8) != 0 ? C20803r.m97725l() : list, (i10 & 16) != 0 ? false : z10);
    }
}
