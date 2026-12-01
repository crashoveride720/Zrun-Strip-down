package p267cp;

import bo.InterfaceC2014e;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16572q;
import p035bp.InterfaceC2028e;
import p739xn.C20221e0;

/* JADX INFO: renamed from: cp.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C12903w {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC16572q<InterfaceC2028e<Object>, Object, InterfaceC2014e<? super C20221e0>, Object> f73145a;

    /* JADX INFO: renamed from: cp.w$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16572q<InterfaceC2028e<? super Object>, Object, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: b */
        public static final a f73146b = new a();

        public a() {
            super(3, InterfaceC2028e.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<Object> interfaceC2028e, Object obj, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return interfaceC2028e.emit(obj, interfaceC2014e);
        }
    }

    static {
        a aVar = a.f73146b;
        aVar.getClass();
        f73145a = (InterfaceC16572q) C15520o0.m79916e(aVar, 3);
    }
}
