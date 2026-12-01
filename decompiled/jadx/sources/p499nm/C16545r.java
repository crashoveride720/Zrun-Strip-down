package p499nm;

import android.content.Context;
import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import ml.InterfaceC16124m1;
import nl.C16510i;
import p034bl.C1635d;
import p035bp.InterfaceC2026d;
import p739xn.C20221e0;

/* JADX INFO: renamed from: nm.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C16545r extends C1635d {

    /* JADX INFO: renamed from: b */
    public final Context f86232b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC16124m1 f86233c;

    public C16545r(Context context, InterfaceC16124m1 interfaceC16124m1) {
        context.getClass();
        interfaceC16124m1.getClass();
        this.f86232b = context;
        this.f86233c = interfaceC16124m1;
    }

    /* JADX INFO: renamed from: b */
    public final Object m83127b(C16510i c16510i, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo81937c = this.f86233c.mo81937c(c16510i, interfaceC2014e);
        return objMo81937c == C2524c.m10689f() ? objMo81937c : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC2026d<List<C16510i>> m83128c() {
        return this.f86233c.mo81936b();
    }

    /* JADX INFO: renamed from: d */
    public final Object m83129d(InterfaceC2014e<? super List<C16510i>> interfaceC2014e) {
        return this.f86233c.mo81938d(interfaceC2014e);
    }
}
