package p395ih;

import java.util.Objects;
import p373hh.C14368b;
import p373hh.C14369c;

/* JADX INFO: renamed from: ih.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C14627b {

    /* JADX INFO: renamed from: a */
    public final C14368b f80072a;

    /* JADX INFO: renamed from: b */
    public final C14368b f80073b;

    /* JADX INFO: renamed from: c */
    public final C14369c f80074c;

    public C14627b(C14368b c14368b, C14368b c14368b2, C14369c c14369c) {
        this.f80072a = c14368b;
        this.f80073b = c14368b2;
        this.f80074c = c14369c;
    }

    /* JADX INFO: renamed from: a */
    public C14369c m76149a() {
        return this.f80074c;
    }

    /* JADX INFO: renamed from: b */
    public C14368b m76150b() {
        return this.f80072a;
    }

    /* JADX INFO: renamed from: c */
    public C14368b m76151c() {
        return this.f80073b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m76152d() {
        return this.f80073b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C14627b)) {
            return false;
        }
        C14627b c14627b = (C14627b) obj;
        return Objects.equals(this.f80072a, c14627b.f80072a) && Objects.equals(this.f80073b, c14627b.f80073b) && Objects.equals(this.f80074c, c14627b.f80074c);
    }

    public int hashCode() {
        return (Objects.hashCode(this.f80072a) ^ Objects.hashCode(this.f80073b)) ^ Objects.hashCode(this.f80074c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.f80072a);
        sb2.append(" , ");
        sb2.append(this.f80073b);
        sb2.append(" : ");
        C14369c c14369c = this.f80074c;
        sb2.append(c14369c == null ? "null" : Integer.valueOf(c14369c.m75139c()));
        sb2.append(" ]");
        return sb2.toString();
    }
}
