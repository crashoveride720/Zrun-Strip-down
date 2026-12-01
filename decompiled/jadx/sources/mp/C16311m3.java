package mp;

import jp.C15114a;
import kotlin.jvm.internal.C15529v;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;
import p739xn.C20243y;

/* JADX INFO: renamed from: mp.m3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16311m3 implements InterfaceC14675b<C20243y> {

    /* JADX INFO: renamed from: a */
    public static final C16311m3 f85521a = new C16311m3();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85522b = C16338s0.m82420a("kotlin.ULong", C15114a.m78143A(C15529v.f83350a));

    /* JADX INFO: renamed from: b */
    public long m82354b(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return C20243y.m95676b(interfaceC15834e.mo80910x(getDescriptor()).mo80901n());
    }

    /* JADX INFO: renamed from: c */
    public void m82355c(InterfaceC15835f interfaceC15835f, long j10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80937u(getDescriptor()).mo80931n(j10);
    }

    @Override // p399ip.InterfaceC14674a
    public /* bridge */ /* synthetic */ Object deserialize(InterfaceC15834e interfaceC15834e) {
        return C20243y.m95675a(m82354b(interfaceC15834e));
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85522b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82355c(interfaceC15835f, ((C20243y) obj).m95680f());
    }
}
