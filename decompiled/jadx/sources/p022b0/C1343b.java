package p022b0;

import android.util.Range;
import android.util.Size;
import com.baidu.p057b.C3582i;
import java.util.List;
import p742y.C20286d0;

/* JADX INFO: renamed from: b0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1343b extends AbstractC1338a {

    /* JADX INFO: renamed from: a */
    public final AbstractC1426u2 f6245a;

    /* JADX INFO: renamed from: b */
    public final int f6246b;

    /* JADX INFO: renamed from: c */
    public final Size f6247c;

    /* JADX INFO: renamed from: d */
    public final C20286d0 f6248d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC1362e3.b> f6249e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1420t0 f6250f;

    /* JADX INFO: renamed from: g */
    public final Range<Integer> f6251g;

    public C1343b(AbstractC1426u2 abstractC1426u2, int i10, Size size, C20286d0 c20286d0, List<InterfaceC1362e3.b> list, InterfaceC1420t0 interfaceC1420t0, Range<Integer> range) {
        if (abstractC1426u2 == null) {
            C3582i.m15514a("Null surfaceConfig");
            throw null;
        }
        this.f6245a = abstractC1426u2;
        this.f6246b = i10;
        if (size == null) {
            C3582i.m15514a("Null size");
            throw null;
        }
        this.f6247c = size;
        if (c20286d0 == null) {
            C3582i.m15514a("Null dynamicRange");
            throw null;
        }
        this.f6248d = c20286d0;
        if (list == null) {
            C3582i.m15514a("Null captureTypes");
            throw null;
        }
        this.f6249e = list;
        this.f6250f = interfaceC1420t0;
        this.f6251g = range;
    }

    @Override // p022b0.AbstractC1338a
    /* JADX INFO: renamed from: b */
    public List<InterfaceC1362e3.b> mo7169b() {
        return this.f6249e;
    }

    @Override // p022b0.AbstractC1338a
    /* JADX INFO: renamed from: c */
    public C20286d0 mo7170c() {
        return this.f6248d;
    }

    @Override // p022b0.AbstractC1338a
    /* JADX INFO: renamed from: d */
    public int mo7171d() {
        return this.f6246b;
    }

    @Override // p022b0.AbstractC1338a
    /* JADX INFO: renamed from: e */
    public InterfaceC1420t0 mo7172e() {
        return this.f6250f;
    }

    public boolean equals(Object obj) {
        InterfaceC1420t0 interfaceC1420t0;
        Range<Integer> range;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1338a) {
            AbstractC1338a abstractC1338a = (AbstractC1338a) obj;
            if (this.f6245a.equals(abstractC1338a.mo7174g()) && this.f6246b == abstractC1338a.mo7171d() && this.f6247c.equals(abstractC1338a.mo7173f()) && this.f6248d.equals(abstractC1338a.mo7170c()) && this.f6249e.equals(abstractC1338a.mo7169b()) && ((interfaceC1420t0 = this.f6250f) != null ? interfaceC1420t0.equals(abstractC1338a.mo7172e()) : abstractC1338a.mo7172e() == null) && ((range = this.f6251g) != null ? range.equals(abstractC1338a.mo7175h()) : abstractC1338a.mo7175h() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p022b0.AbstractC1338a
    /* JADX INFO: renamed from: f */
    public Size mo7173f() {
        return this.f6247c;
    }

    @Override // p022b0.AbstractC1338a
    /* JADX INFO: renamed from: g */
    public AbstractC1426u2 mo7174g() {
        return this.f6245a;
    }

    @Override // p022b0.AbstractC1338a
    /* JADX INFO: renamed from: h */
    public Range<Integer> mo7175h() {
        return this.f6251g;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f6245a.hashCode() ^ 1000003) * 1000003) ^ this.f6246b) * 1000003) ^ this.f6247c.hashCode()) * 1000003) ^ this.f6248d.hashCode()) * 1000003) ^ this.f6249e.hashCode()) * 1000003;
        InterfaceC1420t0 interfaceC1420t0 = this.f6250f;
        int iHashCode2 = (iHashCode ^ (interfaceC1420t0 == null ? 0 : interfaceC1420t0.hashCode())) * 1000003;
        Range<Integer> range = this.f6251g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.f6245a + ", imageFormat=" + this.f6246b + ", size=" + this.f6247c + ", dynamicRange=" + this.f6248d + ", captureTypes=" + this.f6249e + ", implementationOptions=" + this.f6250f + ", targetFrameRate=" + this.f6251g + "}";
    }
}
