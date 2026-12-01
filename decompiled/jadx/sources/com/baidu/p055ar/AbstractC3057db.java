package com.baidu.p055ar;

import com.baidu.p055ar.databasic.AlgoHandleAdapter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.baidu.ar.db */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3057db implements InterfaceC3068dj {

    /* JADX INFO: renamed from: ot */
    private CopyOnWriteArrayList<InterfaceC3061df> f14605ot = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: ou */
    protected InterfaceC3061df f14606ou;

    /* JADX INFO: renamed from: ov */
    private InterfaceC3061df f14607ov;

    /* JADX INFO: renamed from: ow */
    private C3069dk f14608ow;

    @Override // com.baidu.p055ar.InterfaceC3068dj
    /* JADX INFO: renamed from: a */
    public void mo13421a(InterfaceC3061df interfaceC3061df) {
        this.f14607ov = interfaceC3061df;
        this.f14606ou = new InterfaceC3061df() { // from class: com.baidu.ar.db.1
            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13426a(AbstractC3058dc abstractC3058dc) {
                if (AbstractC3057db.this.f14605ot != null && AbstractC3057db.this.f14605ot.size() > 0) {
                    for (InterfaceC3061df interfaceC3061df2 : AbstractC3057db.this.f14605ot) {
                        if (abstractC3058dc.m13431cO() > 0) {
                            AlgoHandleAdapter.increaseHandleReference(abstractC3058dc.m13431cO());
                        }
                        interfaceC3061df2.mo13426a(abstractC3058dc);
                    }
                }
                if (AbstractC3057db.this.f14607ov != null) {
                    AbstractC3057db.this.f14607ov.mo13426a(abstractC3058dc);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: b */
            public void mo13428b(C3069dk c3069dk) {
                if (AbstractC3057db.this.f14607ov != null) {
                    AbstractC3057db.this.f14607ov.mo13428b(c3069dk);
                }
                if (AbstractC3057db.this.f14605ot == null || AbstractC3057db.this.f14605ot.size() <= 0) {
                    return;
                }
                Iterator it = AbstractC3057db.this.f14605ot.iterator();
                while (it.hasNext()) {
                    ((InterfaceC3061df) it.next()).mo13428b(c3069dk);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13427a(C3069dk c3069dk) {
                AbstractC3057db.this.f14608ow = c3069dk;
                if (AbstractC3057db.this.f14607ov != null) {
                    AbstractC3057db.this.f14607ov.mo13427a(c3069dk);
                }
                if (AbstractC3057db.this.f14605ot == null || AbstractC3057db.this.f14605ot.size() <= 0) {
                    return;
                }
                Iterator it = AbstractC3057db.this.f14605ot.iterator();
                while (it.hasNext()) {
                    ((InterfaceC3061df) it.next()).mo13427a(c3069dk);
                }
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public void m13422b(InterfaceC3061df interfaceC3061df) {
        CopyOnWriteArrayList<InterfaceC3061df> copyOnWriteArrayList = this.f14605ot;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.add(interfaceC3061df);
            C3069dk c3069dk = this.f14608ow;
            if (c3069dk != null) {
                interfaceC3061df.mo13427a(c3069dk);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m13423c(InterfaceC3061df interfaceC3061df) {
        CopyOnWriteArrayList<InterfaceC3061df> copyOnWriteArrayList = this.f14605ot;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.remove(interfaceC3061df);
        }
    }

    /* JADX INFO: renamed from: cM */
    public boolean m13424cM() {
        CopyOnWriteArrayList<InterfaceC3061df> copyOnWriteArrayList = this.f14605ot;
        return copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0;
    }

    /* JADX INFO: renamed from: d */
    public void m13425d(InterfaceC3061df interfaceC3061df) {
        this.f14607ov = interfaceC3061df;
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public void release() {
        CopyOnWriteArrayList<InterfaceC3061df> copyOnWriteArrayList = this.f14605ot;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
            this.f14605ot = null;
        }
    }
}
