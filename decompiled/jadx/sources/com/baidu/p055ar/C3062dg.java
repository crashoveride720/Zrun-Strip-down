package com.baidu.p055ar;

import android.os.Looper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.baidu.ar.dg */
/* JADX INFO: loaded from: classes.dex */
public class C3062dg implements InterfaceC3068dj {

    /* JADX INFO: renamed from: ao */
    private List<InterfaceC3068dj> f14624ao = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: oJ */
    private List<InterfaceC3068dj> f14625oJ = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: oK */
    private C3060de f14626oK;

    /* JADX INFO: renamed from: ou */
    private InterfaceC3061df f14627ou;

    public C3062dg(Looper looper) {
        this.f14626oK = new C3060de(looper);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m13460h(AbstractC3058dc abstractC3058dc) {
        C3060de c3060de = this.f14626oK;
        return c3060de != null && c3060de.m13451d(abstractC3058dc);
    }

    /* JADX INFO: renamed from: a */
    public void m13461a(InterfaceC3068dj interfaceC3068dj) {
        List<InterfaceC3068dj> list = this.f14625oJ;
        if (list == null || !list.contains(interfaceC3068dj)) {
            List<InterfaceC3068dj> list2 = this.f14624ao;
            if (list2 == null || !list2.contains(interfaceC3068dj)) {
                return;
            } else {
                this.f14624ao.remove(interfaceC3068dj);
            }
        } else {
            this.f14625oJ.remove(interfaceC3068dj);
            C3264kf.m14459c("DetectorGroup", "removeDetector detector = " + interfaceC3068dj.getName());
        }
        interfaceC3068dj.release();
    }

    /* JADX INFO: renamed from: b */
    public boolean m13464b(InterfaceC3068dj interfaceC3068dj) {
        if (interfaceC3068dj == null) {
            return false;
        }
        List<InterfaceC3068dj> list = this.f14624ao;
        if (list != null && list.contains(interfaceC3068dj)) {
            return true;
        }
        List<InterfaceC3068dj> list2 = this.f14625oJ;
        return list2 != null && list2.contains(interfaceC3068dj);
    }

    /* JADX INFO: renamed from: c */
    public void m13465c(InterfaceC3068dj interfaceC3068dj) {
        if (interfaceC3068dj != null) {
            List<InterfaceC3068dj> list = this.f14625oJ;
            if (list != null) {
                list.remove(interfaceC3068dj);
            }
            List<InterfaceC3068dj> list2 = this.f14624ao;
            if (list2 != null) {
                list2.remove(interfaceC3068dj);
            }
            C3060de c3060de = this.f14626oK;
            if (c3060de != null) {
                c3060de.m13450d(new C3069dk(interfaceC3068dj.getName(), true));
            }
        }
    }

    /* JADX INFO: renamed from: cR */
    public boolean m13466cR() {
        boolean z10;
        List<InterfaceC3068dj> list = this.f14624ao;
        if (list == null || list.size() <= 0) {
            z10 = true;
        } else {
            for (InterfaceC3068dj interfaceC3068dj : this.f14624ao) {
                if (interfaceC3068dj == null || !(interfaceC3068dj instanceof AbstractC3064di) || !((AbstractC3064di) interfaceC3068dj).m13485cR()) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        AbstractC3064di.m13483t(z10);
        return z10;
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public String getName() {
        return "DetectorGroup";
    }

    public boolean isEmpty() {
        List<InterfaceC3068dj> list = this.f14624ao;
        if (list != null && list.size() > 0) {
            return false;
        }
        List<InterfaceC3068dj> list2 = this.f14625oJ;
        return list2 == null || list2.size() <= 0;
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public synchronized void release() {
        try {
            List<InterfaceC3068dj> list = this.f14624ao;
            if (list != null) {
                Iterator<InterfaceC3068dj> it = list.iterator();
                while (it.hasNext()) {
                    it.next().release();
                }
                this.f14624ao.clear();
                this.f14624ao = null;
            }
            C3060de c3060de = this.f14626oK;
            if (c3060de != null) {
                c3060de.release();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13463b(InterfaceC3068dj interfaceC3068dj, InterfaceC3061df interfaceC3061df) {
        if (interfaceC3068dj != null) {
            this.f14625oJ.add(interfaceC3068dj);
            m13453a(interfaceC3068dj, interfaceC3061df, true);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    /* JADX INFO: renamed from: a */
    public void mo13421a(InterfaceC3061df interfaceC3061df) {
        this.f14627ou = interfaceC3061df;
        this.f14626oK.m13447a(this.f14624ao, new InterfaceC3061df() { // from class: com.baidu.ar.dg.1
            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13426a(AbstractC3058dc abstractC3058dc) {
                if (C3062dg.this.f14627ou != null) {
                    C3062dg.this.f14627ou.mo13426a(abstractC3058dc);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: b */
            public void mo13428b(C3069dk c3069dk) {
                if (C3062dg.this.f14627ou != null) {
                    C3062dg.this.f14627ou.mo13428b(c3069dk);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13427a(C3069dk c3069dk) {
                if (C3062dg.this.f14627ou != null) {
                    C3062dg.this.f14627ou.mo13427a(c3069dk);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void m13462a(InterfaceC3068dj interfaceC3068dj, InterfaceC3061df interfaceC3061df) {
        if (interfaceC3068dj != null) {
            this.f14625oJ.add(interfaceC3068dj);
            C3264kf.m14459c("DetectorGroup", "addDetector detector = " + interfaceC3068dj.getName());
            m13453a(interfaceC3068dj, interfaceC3061df, false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13453a(InterfaceC3068dj interfaceC3068dj, final InterfaceC3061df interfaceC3061df, final boolean z10) {
        C3264kf.m14459c("DetectorGroup", "setupDetctor detector.getName() = " + interfaceC3068dj.getName());
        InterfaceC3061df interfaceC3061df2 = new InterfaceC3061df() { // from class: com.baidu.ar.dg.2
            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13427a(C3069dk c3069dk) {
                C3264kf.m14459c("DetectorGroup", "setupDetctor result = " + c3069dk.m13505cN() + " * " + c3069dk.isSuccess());
                if (C3062dg.this.f14625oJ != null && C3062dg.this.f14625oJ.size() > 0 && !c3069dk.isSuccess()) {
                    InterfaceC3068dj interfaceC3068dj2 = null;
                    for (InterfaceC3068dj interfaceC3068dj3 : C3062dg.this.f14625oJ) {
                        if (c3069dk.m13505cN() != null && c3069dk.m13505cN().equals(interfaceC3068dj3.getName())) {
                            interfaceC3068dj2 = interfaceC3068dj3;
                        }
                    }
                    if (interfaceC3068dj2 != null) {
                        C3062dg.this.f14625oJ.remove(interfaceC3068dj2);
                        C3264kf.m14459c("DetectorGroup", "onSetup detector2Remove = " + interfaceC3068dj2.getName());
                    }
                }
                if (C3062dg.this.f14626oK != null) {
                    C3062dg.this.f14626oK.m13449c(c3069dk);
                }
                InterfaceC3061df interfaceC3061df3 = interfaceC3061df;
                if (interfaceC3061df3 == null || !z10) {
                    return;
                }
                interfaceC3061df3.mo13427a(c3069dk);
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: b */
            public void mo13428b(C3069dk c3069dk) {
                if (C3062dg.this.f14626oK != null) {
                    C3062dg.this.f14626oK.m13450d(c3069dk);
                }
                InterfaceC3061df interfaceC3061df3 = interfaceC3061df;
                if (interfaceC3061df3 != null) {
                    interfaceC3061df3.mo13428b(c3069dk);
                }
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13426a(AbstractC3058dc abstractC3058dc) {
                if (abstractC3058dc != null) {
                    if (C3062dg.this.f14625oJ != null && C3062dg.this.f14625oJ.size() > 0) {
                        InterfaceC3068dj interfaceC3068dj2 = null;
                        for (InterfaceC3068dj interfaceC3068dj3 : C3062dg.this.f14625oJ) {
                            if (C3062dg.this.m13454a(abstractC3058dc, interfaceC3068dj3) && C3062dg.this.m13460h(abstractC3058dc)) {
                                interfaceC3068dj2 = interfaceC3068dj3;
                            }
                        }
                        if (interfaceC3068dj2 != null && C3062dg.this.f14624ao != null) {
                            C3062dg.this.f14624ao.add(interfaceC3068dj2);
                            C3062dg.this.f14625oJ.remove(interfaceC3068dj2);
                            C3264kf.m14459c("DetectorGroup", "onDetected detector2Add = " + interfaceC3068dj2.getName());
                        }
                    }
                    if (C3062dg.this.f14626oK != null) {
                        C3062dg.this.f14626oK.m13448c(abstractC3058dc);
                        return;
                    }
                    return;
                }
                C3264kf.m14458b("DetectorGroup", "onDetected detectResult is NULLLLLL!!!");
            }
        };
        if (!z10) {
            interfaceC3068dj.mo13421a(interfaceC3061df2);
        } else if (interfaceC3068dj instanceof AbstractC3064di) {
            ((AbstractC3064di) interfaceC3068dj).m13425d(interfaceC3061df2);
            interfaceC3061df2.mo13427a(new C3069dk(interfaceC3068dj.getName(), true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m13454a(AbstractC3058dc abstractC3058dc, InterfaceC3068dj interfaceC3068dj) {
        return abstractC3058dc.m13430cN() != null && abstractC3058dc.m13430cN().equals(interfaceC3068dj.getName());
    }
}
