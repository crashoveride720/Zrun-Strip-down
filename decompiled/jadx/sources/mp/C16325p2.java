package mp;

import java.util.Map;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kotlin.reflect.InterfaceC15538d;
import kp.AbstractC15558e;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p490n6.C16412h0;
import p687vo.C19633v;

/* JADX INFO: renamed from: mp.p2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16325p2 {

    /* JADX INFO: renamed from: a */
    public static final Map<InterfaceC15538d<?>, InterfaceC14675b<?>> f85534a = C16255b2.m82212i();

    /* JADX INFO: renamed from: a */
    public static final InterfaceC15559f m82387a(String str, AbstractC15558e abstractC15558e) {
        str.getClass();
        abstractC15558e.getClass();
        m82389c(str);
        return new C16320o2(str, abstractC15558e);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC14675b<T> m82388b(InterfaceC15538d<T> interfaceC15538d) {
        interfaceC15538d.getClass();
        return (InterfaceC14675b) f85534a.get(interfaceC15538d);
    }

    /* JADX INFO: renamed from: c */
    public static final void m82389c(String str) {
        str.getClass();
        for (InterfaceC14675b<?> interfaceC14675b : f85534a.values()) {
            if (C15526s.m79938b(str, interfaceC14675b.getDescriptor().mo79990i())) {
                C16412h0.m82600a(C19633v.m94005n("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name " + str + " there already exists " + C15512k0.m79893b(interfaceC14675b.getClass()).mo79884h() + ".\n                Please refer to SerialDescriptor documentation for additional information.\n            "));
                return;
            }
        }
    }
}
