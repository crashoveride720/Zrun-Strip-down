package p508o6;

import p614rp.AbstractC18249s;
import p614rp.C18238m0;
import p614rp.InterfaceC18235l;

/* JADX INFO: renamed from: o6.u */
/* JADX INFO: loaded from: classes.dex */
public final class C16687u {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC16686t m83534a(InterfaceC18235l interfaceC18235l, AbstractC18249s abstractC18249s, InterfaceC16686t.a aVar) {
        return new C16689w(interfaceC18235l, abstractC18249s, aVar);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC16686t m83535b(C18238m0 c18238m0, AbstractC18249s abstractC18249s, String str, AutoCloseable autoCloseable, InterfaceC16686t.a aVar) {
        return new C16685s(c18238m0, abstractC18249s, str, autoCloseable, aVar);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC16686t m83536c(InterfaceC18235l interfaceC18235l, AbstractC18249s abstractC18249s, InterfaceC16686t.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = null;
        }
        return m83534a(interfaceC18235l, abstractC18249s, aVar);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC16686t m83537d(C18238m0 c18238m0, AbstractC18249s abstractC18249s, String str, AutoCloseable autoCloseable, InterfaceC16686t.a aVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        if ((i10 & 8) != 0) {
            autoCloseable = null;
        }
        if ((i10 & 16) != 0) {
            aVar = null;
        }
        return m83535b(c18238m0, abstractC18249s, str, autoCloseable, aVar);
    }
}
