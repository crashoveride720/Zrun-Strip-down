package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15497d;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20239u;

/* JADX INFO: renamed from: mp.g3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16281g3 implements InterfaceC14675b<C20239u> {

    /* JADX INFO: renamed from: a */
    public static final C16281g3 f85464a = new C16281g3();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85465b = C16338s0.m82420a("kotlin.UByte", C15114a.m78175v(C15497d.f83324a));

    /* JADX INFO: renamed from: b */
    public byte m82277b(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return C20239u.m95630b(interfaceC15834e.mo80910x(getDescriptor()).mo80887G());
    }

    /* JADX INFO: renamed from: c */
    public void m82278c(InterfaceC15835f interfaceC15835f, byte b10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80937u(getDescriptor()).mo80924g(b10);
    }

    @Override // p399ip.InterfaceC14674a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC15834e interfaceC15834e) {
        return C20239u.m95629a(m82277b(interfaceC15834e));
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85465b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82278c(interfaceC15835f, ((C20239u) obj).m95634f());
    }
}
