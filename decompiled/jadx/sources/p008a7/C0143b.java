package p008a7;

import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import okhttp3.Call;
import okhttp3.Response;
import p314eo.C13437h;
import p766yo.C20876n;

/* JADX INFO: renamed from: a7.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0143b {
    /* JADX INFO: renamed from: a */
    public static final Object m722a(Call call, InterfaceC2014e<? super Response> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        C0144c c0144c = new C0144c(call, c20876n);
        call.enqueue(c0144c);
        c20876n.mo75287q(c0144c);
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }
}
