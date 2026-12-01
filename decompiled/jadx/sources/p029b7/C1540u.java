package p029b7;

import kotlin.jvm.internal.C15526s;
import p490n6.InterfaceC16420n;
import p508o6.EnumC16662f;
import p696w6.InterfaceC19670d;

/* JADX INFO: renamed from: b7.u */
/* JADX INFO: loaded from: classes.dex */
public final class C1540u implements InterfaceC1531l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16420n f7127a;

    /* JADX INFO: renamed from: b */
    public final C1525f f7128b;

    /* JADX INFO: renamed from: c */
    public final EnumC16662f f7129c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC19670d.b f7130d;

    /* JADX INFO: renamed from: e */
    public final String f7131e;

    /* JADX INFO: renamed from: f */
    public final boolean f7132f;

    /* JADX INFO: renamed from: g */
    public final boolean f7133g;

    public C1540u(InterfaceC16420n interfaceC16420n, C1525f c1525f, EnumC16662f enumC16662f, InterfaceC19670d.b bVar, String str, boolean z10, boolean z11) {
        this.f7127a = interfaceC16420n;
        this.f7128b = c1525f;
        this.f7129c = enumC16662f;
        this.f7130d = bVar;
        this.f7131e = str;
        this.f7132f = z10;
        this.f7133g = z11;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC16662f m8133a() {
        return this.f7129c;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m8134b() {
        return this.f7133g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1540u)) {
            return false;
        }
        C1540u c1540u = (C1540u) obj;
        return C15526s.m79938b(this.f7127a, c1540u.f7127a) && C15526s.m79938b(this.f7128b, c1540u.f7128b) && this.f7129c == c1540u.f7129c && C15526s.m79938b(this.f7130d, c1540u.f7130d) && C15526s.m79938b(this.f7131e, c1540u.f7131e) && this.f7132f == c1540u.f7132f && this.f7133g == c1540u.f7133g;
    }

    @Override // p029b7.InterfaceC1531l
    public InterfaceC16420n getImage() {
        return this.f7127a;
    }

    @Override // p029b7.InterfaceC1531l
    public C1525f getRequest() {
        return this.f7128b;
    }

    public int hashCode() {
        int iHashCode = ((((this.f7127a.hashCode() * 31) + this.f7128b.hashCode()) * 31) + this.f7129c.hashCode()) * 31;
        InterfaceC19670d.b bVar = this.f7130d;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str = this.f7131e;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.f7132f)) * 31) + Boolean.hashCode(this.f7133g);
    }

    public String toString() {
        return "SuccessResult(image=" + this.f7127a + ", request=" + this.f7128b + ", dataSource=" + this.f7129c + ", memoryCacheKey=" + this.f7130d + ", diskCacheKey=" + this.f7131e + ", isSampled=" + this.f7132f + ", isPlaceholderCached=" + this.f7133g + ')';
    }
}
