package com.baidu.p055ar;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.baidu.ar.qc */
/* JADX INFO: loaded from: classes.dex */
public class C3457qc implements InterfaceC3443pp {

    /* JADX INFO: renamed from: Kx */
    boolean f16002Kx = false;

    /* JADX INFO: renamed from: Ky */
    final Map<String, C3456qb> f16003Ky = new HashMap();

    /* JADX INFO: renamed from: Kz */
    final LinkedBlockingQueue<C3450pw> f16004Kz = new LinkedBlockingQueue<>();

    @Override // com.baidu.p055ar.InterfaceC3443pp
    /* JADX INFO: renamed from: cO */
    public synchronized InterfaceC3444pq mo15021cO(String str) {
        C3456qb c3456qb;
        c3456qb = this.f16003Ky.get(str);
        if (c3456qb == null) {
            c3456qb = new C3456qb(str, this.f16004Kz, this.f16002Kx);
            this.f16003Ky.put(str, c3456qb);
        }
        return c3456qb;
    }

    public void clear() {
        this.f16003Ky.clear();
        this.f16004Kz.clear();
    }

    /* JADX INFO: renamed from: kh */
    public List<C3456qb> m15068kh() {
        return new ArrayList(this.f16003Ky.values());
    }

    /* JADX INFO: renamed from: ki */
    public LinkedBlockingQueue<C3450pw> m15069ki() {
        return this.f16004Kz;
    }

    /* JADX INFO: renamed from: kj */
    public void m15070kj() {
        this.f16002Kx = true;
    }
}
