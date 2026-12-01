package p035bp;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p739xn.C20221e0;

/* JADX INFO: renamed from: bp.g */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C2032g {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: bp.g$a */
    public static final class a<T> implements InterfaceC2026d<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f9326a;

        public a(Object obj) {
            this.f9326a = obj;
        }

        @Override // p035bp.InterfaceC2026d
        /* JADX INFO: renamed from: a */
        public Object mo1397a(InterfaceC2028e<? super T> interfaceC2028e, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            Object objEmit = interfaceC2028e.emit((Object) this.f9326a, interfaceC2014e);
            return objEmit == C2524c.m10689f() ? objEmit : C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC2026d<T> m8721a(InterfaceC16571p<? super InterfaceC2028e<? super T>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        return new C2061z(interfaceC16571p);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> InterfaceC2026d<T> m8722b(T t10) {
        return new a(t10);
    }
}
