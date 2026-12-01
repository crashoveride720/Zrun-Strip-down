package com.google.android.gms.internal.ads;

import bo.InterfaceC2014e;
import co.C2524c;
import kotlinx.coroutines.sync.Mutex;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20881o0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes4.dex */
public final class k54 extends AbstractC13442m implements InterfaceC16571p {

    /* JADX INFO: renamed from: h */
    public Object f51174h;

    /* JADX INFO: renamed from: i */
    public int f51175i;

    /* JADX INFO: renamed from: j */
    public /* synthetic */ Object f51176j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ i54 f51177k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC16571p f51178l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k54(i54 i54Var, InterfaceC16571p interfaceC16571p, InterfaceC2014e interfaceC2014e) {
        super(2, interfaceC2014e);
        this.f51177k = i54Var;
        this.f51178l = interfaceC16571p;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e create(Object obj, InterfaceC2014e interfaceC2014e) {
        k54 k54Var = new k54(this.f51177k, this.f51178l, interfaceC2014e);
        k54Var.f51176j = obj;
        return k54Var;
    }

    @Override // no.InterfaceC16571p
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((k54) create((InterfaceC20877n0) obj, (InterfaceC2014e) obj2)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC16571p interfaceC16571p;
        Mutex mutexM50610a;
        Mutex mutex;
        Throwable th2;
        Object objM10689f = C2524c.m10689f();
        int i10 = this.f51175i;
        try {
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C20881o0.m98022f((InterfaceC20877n0) this.f51176j);
                i54 i54Var = this.f51177k;
                interfaceC16571p = this.f51178l;
                mutexM50610a = i54Var.m50610a();
                this.f51176j = mutexM50610a;
                this.f51174h = interfaceC16571p;
                this.f51175i = 1;
                if (l54.m52149c(mutexM50610a, this) != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 != 1) {
                mutex = (Mutex) this.f51176j;
                try {
                    C20234p.m95621b(obj);
                    Mutex.unlock$default(mutex, null, 1, null);
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    Mutex.unlock$default(mutex, null, 1, null);
                    throw th2;
                }
            }
            interfaceC16571p = (InterfaceC16571p) this.f51174h;
            Mutex mutex2 = (Mutex) this.f51176j;
            C20234p.m95621b(obj);
            mutexM50610a = mutex2;
            this.f51176j = mutexM50610a;
            this.f51174h = null;
            this.f51175i = 2;
            Object objM98021e = C20881o0.m98021e(interfaceC16571p, this);
            if (objM98021e != objM10689f) {
                mutex = mutexM50610a;
                obj = objM98021e;
                Mutex.unlock$default(mutex, null, 1, null);
                return obj;
            }
            return objM10689f;
        } catch (Throwable th4) {
            mutex = mutexM50610a;
            th2 = th4;
            Mutex.unlock$default(mutex, null, 1, null);
            throw th2;
        }
    }
}
