package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.w0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16354w0 implements InterfaceC14675b<Integer> {

    /* JADX INFO: renamed from: a */
    public static final C16354w0 f85579a = new C16354w0();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85580b = new C16320o2("kotlin.Int", AbstractC15558e.f.f83393a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return Integer.valueOf(interfaceC15834e.mo80898k());
    }

    /* JADX INFO: renamed from: c */
    public void m82444c(InterfaceC15835f interfaceC15835f, int i10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80916D(i10);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85580b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82444c(interfaceC15835f, ((Number) obj).intValue());
    }
}
