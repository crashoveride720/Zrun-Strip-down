package np;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import p490n6.C16412h0;
import p528op.C17031n0;

/* JADX INFO: renamed from: np.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C16614y extends AbstractC16596i0 {

    /* JADX INFO: renamed from: a */
    public final boolean f86357a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15559f f86358b;

    /* JADX INFO: renamed from: c */
    public final String f86359c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16614y(Object obj, boolean z10, InterfaceC15559f interfaceC15559f) {
        super(null);
        obj.getClass();
        this.f86357a = z10;
        this.f86358b = interfaceC15559f;
        this.f86359c = obj.toString();
        if (interfaceC15559f == null || interfaceC15559f.isInline()) {
            return;
        }
        C16412h0.m82600a("Failed requirement.");
        throw null;
    }

    @Override // np.AbstractC16596i0
    /* JADX INFO: renamed from: e */
    public String mo83174e() {
        return this.f86359c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C16614y.class != obj.getClass()) {
            return false;
        }
        C16614y c16614y = (C16614y) obj;
        return mo83175i() == c16614y.mo83175i() && C15526s.m79938b(mo83174e(), c16614y.mo83174e());
    }

    public int hashCode() {
        return (Boolean.hashCode(mo83175i()) * 31) + mo83174e().hashCode();
    }

    @Override // np.AbstractC16596i0
    /* JADX INFO: renamed from: i */
    public boolean mo83175i() {
        return this.f86357a;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC15559f m83266j() {
        return this.f86358b;
    }

    @Override // np.AbstractC16596i0
    public String toString() {
        if (!mo83175i()) {
            return mo83174e();
        }
        StringBuilder sb2 = new StringBuilder();
        C17031n0.m84606c(sb2, mo83174e());
        return sb2.toString();
    }

    public /* synthetic */ C16614y(Object obj, boolean z10, InterfaceC15559f interfaceC15559f, int i10, C15509j c15509j) {
        this(obj, z10, (i10 & 4) != 0 ? null : interfaceC15559f);
    }
}
