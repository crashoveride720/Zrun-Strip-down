package gp;

import bo.InterfaceC2018i;
import no.InterfaceC16572q;
import p290dp.C13185e0;
import p739xn.C20221e0;
import p766yo.InterfaceC20867l;

/* JADX INFO: renamed from: gp.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14077c {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC16572q<Object, Object, Object, Object> f77674a = a.f77680a;

    /* JADX INFO: renamed from: b */
    public static final C13185e0 f77675b = new C13185e0("STATE_REG");

    /* JADX INFO: renamed from: c */
    public static final C13185e0 f77676c = new C13185e0("STATE_COMPLETED");

    /* JADX INFO: renamed from: d */
    public static final C13185e0 f77677d = new C13185e0("STATE_CANCELLED");

    /* JADX INFO: renamed from: e */
    public static final C13185e0 f77678e = new C13185e0("NO_RESULT");

    /* JADX INFO: renamed from: f */
    public static final C13185e0 f77679f = new C13185e0("PARAM_CLAUSE_0");

    /* JADX INFO: renamed from: gp.c$a */
    public static final class a implements InterfaceC16572q {

        /* JADX INFO: renamed from: a */
        public static final a f77680a = new a();

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC14078d m74053a(int i10) {
        if (i10 == 0) {
            return EnumC14078d.SUCCESSFUL;
        }
        if (i10 == 1) {
            return EnumC14078d.REREGISTER;
        }
        if (i10 == 2) {
            return EnumC14078d.CANCELLED;
        }
        if (i10 == 3) {
            return EnumC14078d.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m74060h(InterfaceC20867l<? super C20221e0> interfaceC20867l, InterfaceC16572q<? super Throwable, Object, ? super InterfaceC2018i, C20221e0> interfaceC16572q) {
        Object objMo75282i = interfaceC20867l.mo75282i(C20221e0.f100007a, null, interfaceC16572q);
        if (objMo75282i == null) {
            return false;
        }
        interfaceC20867l.mo75288u(objMo75282i);
        return true;
    }
}
