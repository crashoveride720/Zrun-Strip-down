package mp;

import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C16332r implements InterfaceC14675b<Character> {

    /* JADX INFO: renamed from: a */
    public static final C16332r f85545a = new C16332r();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f f85546b = new C16320o2("kotlin.Char", AbstractC15558e.c.f83390a);

    @Override // p399ip.InterfaceC14674a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Character deserialize(InterfaceC15834e interfaceC15834e) {
        interfaceC15834e.getClass();
        return Character.valueOf(interfaceC15834e.mo80909w());
    }

    /* JADX INFO: renamed from: c */
    public void m82414c(InterfaceC15835f interfaceC15835f, char c10) {
        interfaceC15835f.getClass();
        interfaceC15835f.mo80941y(c10);
    }

    @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return f85546b;
    }

    @Override // p399ip.InterfaceC14685l
    public /* bridge */ /* synthetic */ void serialize(InterfaceC15835f interfaceC15835f, Object obj) {
        m82414c(interfaceC15835f, ((Character) obj).charValue());
    }
}
