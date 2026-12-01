package com.efs.sdk.base.core.p244d;

import com.efs.sdk.base.core.controller.ControllerCenter;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.base.core.d.d */
/* JADX INFO: loaded from: classes3.dex */
public final class HandlerC8304d extends AbstractHandlerC8301a {

    /* JADX INFO: renamed from: d */
    private AtomicInteger f40198d = new AtomicInteger(0);

    /* JADX INFO: renamed from: e */
    private AtomicInteger f40199e = new AtomicInteger(0);

    /* JADX INFO: renamed from: b */
    public AtomicInteger f40196b = new AtomicInteger(0);

    /* JADX INFO: renamed from: f */
    private AtomicInteger f40200f = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    public AtomicInteger f40197c = new AtomicInteger(0);

    @Override // com.efs.sdk.base.core.p244d.AbstractHandlerC8301a
    /* JADX INFO: renamed from: a */
    public final void mo44008a() {
        if ((this.f40198d.get() == 0 && this.f40199e.get() == 0 && this.f40196b.get() == 0 && this.f40197c.get() == 0 && this.f40200f.get() == 0) || this.f40186a == null || !ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
            return;
        }
        ControllerCenter controllerCenter = this.f40186a;
        int i10 = this.f40198d.get();
        int i11 = this.f40199e.get();
        int i12 = this.f40196b.get();
        int i13 = this.f40197c.get();
        int i14 = this.f40200f.get();
        C8302b c8302b = new C8302b("efs_core", "lf_st", C8306f.a.f40205a.f40201a.f40195c);
        c8302b.put("create_cnt", Integer.valueOf(i10));
        c8302b.put("cache_cnt", Integer.valueOf(i11));
        c8302b.put("req_cnt", Integer.valueOf(i12));
        c8302b.put("err_cnt", Integer.valueOf(i13));
        c8302b.put("expire_cnt", Integer.valueOf(i14));
        this.f40198d.addAndGet(i10 * (-1));
        this.f40199e.addAndGet(i11 * (-1));
        this.f40196b.addAndGet(i12 * (-1));
        this.f40197c.addAndGet(i13 * (-1));
        this.f40200f.addAndGet(i14 * (-1));
        controllerCenter.send(c8302b);
    }

    /* JADX INFO: renamed from: b */
    public final void m44009b() {
        this.f40198d.incrementAndGet();
    }

    /* JADX INFO: renamed from: c */
    public final void m44010c() {
        this.f40199e.incrementAndGet();
    }

    /* JADX INFO: renamed from: d */
    public final void m44011d() {
        this.f40200f.incrementAndGet();
    }
}
