package com.google.android.gms.internal.ads;

import bo.C2019j;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16571p;
import p314eo.C13437h;
import p739xn.C20221e0;
import p739xn.C20233o;
import p766yo.C20842g;
import p766yo.EnumC20885p0;
import p766yo.InterfaceC20877n0;
import p766yo.InterfaceC20905u0;

/* JADX INFO: loaded from: classes4.dex */
public final class l54 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC20905u0 m52147a(InterfaceC20877n0 interfaceC20877n0, i54 i54Var, InterfaceC16571p interfaceC16571p) {
        interfaceC20877n0.getClass();
        i54Var.getClass();
        interfaceC16571p.getClass();
        return C20842g.m97836a(interfaceC20877n0, C2019j.f9277a, EnumC20885p0.UNDISPATCHED, new k54(i54Var, interfaceC16571p, null));
    }

    /* JADX INFO: renamed from: c */
    public static final Object m52149c(Mutex mutex, InterfaceC2014e interfaceC2014e) {
        if (C2523b.m10687d(j54.f50642b, mutex, interfaceC2014e) != C2524c.m10689f()) {
            C2523b.m10686c(interfaceC2014e).resumeWith(C20233o.m95611b(C20221e0.f100007a));
        }
        Object objM10689f = C2524c.m10689f();
        if (objM10689f == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM10689f == C2524c.m10689f() ? objM10689f : C20221e0.f100007a;
    }
}
