package p590r;

import android.util.Size;
import com.baidu.p057b.C3582i;
import java.util.List;
import p022b0.AbstractC1418s2;
import p022b0.C1398n2;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;

/* JADX INFO: renamed from: r.d */
/* JADX INFO: loaded from: classes.dex */
public final class C17818d extends C17885n0.k {

    /* JADX INFO: renamed from: a */
    public final String f91680a;

    /* JADX INFO: renamed from: b */
    public final Class<?> f91681b;

    /* JADX INFO: renamed from: c */
    public final C1398n2 f91682c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1357d3<?> f91683d;

    /* JADX INFO: renamed from: e */
    public final Size f91684e;

    /* JADX INFO: renamed from: f */
    public final AbstractC1418s2 f91685f;

    /* JADX INFO: renamed from: g */
    public final List<InterfaceC1362e3.b> f91686g;

    public C17818d(String str, Class<?> cls, C1398n2 c1398n2, InterfaceC1357d3<?> interfaceC1357d3, Size size, AbstractC1418s2 abstractC1418s2, List<InterfaceC1362e3.b> list) {
        if (str == null) {
            C3582i.m15514a("Null useCaseId");
            throw null;
        }
        this.f91680a = str;
        if (cls == null) {
            C3582i.m15514a("Null useCaseType");
            throw null;
        }
        this.f91681b = cls;
        if (c1398n2 == null) {
            C3582i.m15514a("Null sessionConfig");
            throw null;
        }
        this.f91682c = c1398n2;
        if (interfaceC1357d3 == null) {
            C3582i.m15514a("Null useCaseConfig");
            throw null;
        }
        this.f91683d = interfaceC1357d3;
        this.f91684e = size;
        this.f91685f = abstractC1418s2;
        this.f91686g = list;
    }

    @Override // p590r.C17885n0.k
    /* JADX INFO: renamed from: c */
    public List<InterfaceC1362e3.b> mo87127c() {
        return this.f91686g;
    }

    @Override // p590r.C17885n0.k
    /* JADX INFO: renamed from: d */
    public C1398n2 mo87128d() {
        return this.f91682c;
    }

    @Override // p590r.C17885n0.k
    /* JADX INFO: renamed from: e */
    public AbstractC1418s2 mo87129e() {
        return this.f91685f;
    }

    public boolean equals(Object obj) {
        Size size;
        AbstractC1418s2 abstractC1418s2;
        List<InterfaceC1362e3.b> list;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C17885n0.k) {
            C17885n0.k kVar = (C17885n0.k) obj;
            if (this.f91680a.equals(kVar.mo87132h()) && this.f91681b.equals(kVar.mo87133i()) && this.f91682c.equals(kVar.mo87128d()) && this.f91683d.equals(kVar.mo87131g()) && ((size = this.f91684e) != null ? size.equals(kVar.mo87130f()) : kVar.mo87130f() == null) && ((abstractC1418s2 = this.f91685f) != null ? abstractC1418s2.equals(kVar.mo87129e()) : kVar.mo87129e() == null) && ((list = this.f91686g) != null ? list.equals(kVar.mo87127c()) : kVar.mo87127c() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p590r.C17885n0.k
    /* JADX INFO: renamed from: f */
    public Size mo87130f() {
        return this.f91684e;
    }

    @Override // p590r.C17885n0.k
    /* JADX INFO: renamed from: g */
    public InterfaceC1357d3<?> mo87131g() {
        return this.f91683d;
    }

    @Override // p590r.C17885n0.k
    /* JADX INFO: renamed from: h */
    public String mo87132h() {
        return this.f91680a;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f91680a.hashCode() ^ 1000003) * 1000003) ^ this.f91681b.hashCode()) * 1000003) ^ this.f91682c.hashCode()) * 1000003) ^ this.f91683d.hashCode()) * 1000003;
        Size size = this.f91684e;
        int iHashCode2 = (iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003;
        AbstractC1418s2 abstractC1418s2 = this.f91685f;
        int iHashCode3 = (iHashCode2 ^ (abstractC1418s2 == null ? 0 : abstractC1418s2.hashCode())) * 1000003;
        List<InterfaceC1362e3.b> list = this.f91686g;
        return iHashCode3 ^ (list != null ? list.hashCode() : 0);
    }

    @Override // p590r.C17885n0.k
    /* JADX INFO: renamed from: i */
    public Class<?> mo87133i() {
        return this.f91681b;
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f91680a + ", useCaseType=" + this.f91681b + ", sessionConfig=" + this.f91682c + ", useCaseConfig=" + this.f91683d + ", surfaceResolution=" + this.f91684e + ", streamSpec=" + this.f91685f + ", captureTypes=" + this.f91686g + "}";
    }
}
