package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.h1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16284h1 implements InterfaceC14675b<Long> {

    /* JADX INFO: renamed from: a */
    public static final C16284h1 f85469a = new C16284h1();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85470b = new C16320o2("kotlin.Long", AbstractC15558e.g.f83394a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Long deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return Long.valueOf(interfaceC15834e.mo80901n());
    }

    /* JADX INFO: renamed from: c */
    public void m82285c(InterfaceC15835f interfaceC15835f, long j10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80931n(j10);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85470b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82285c(interfaceC15835f, ((Number) obj).longValue());
    }
}
