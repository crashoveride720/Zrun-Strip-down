package com.baidu.p055ar;

import android.os.Looper;
import android.text.TextUtils;
import com.baidu.p055ar.arplay.core.renderer.OnNeedCacheFrameListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.baidu.ar.dh */
/* JADX INFO: loaded from: classes.dex */
public class C3063dh {

    /* JADX INFO: renamed from: G */
    private C2980bb f14632G;

    /* JADX INFO: renamed from: oO */
    private C3062dg f14634oO;

    /* JADX INFO: renamed from: oP */
    private InterfaceC3061df f14635oP;

    /* JADX INFO: renamed from: oT */
    private OnNeedCacheFrameListener f14639oT;

    /* JADX INFO: renamed from: oU */
    private boolean f14640oU;

    /* JADX INFO: renamed from: oQ */
    private ConcurrentHashMap<String, InterfaceC3061df> f14636oQ = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: oR */
    private List<InterfaceC3068dj> f14637oR = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: oS */
    private ConcurrentHashMap<String, InterfaceC3061df> f14638oS = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: oH */
    private long f14633oH = 0;

    public C3063dh(C2980bb c2980bb, Looper looper) {
        this.f14632G = c2980bb;
        OnNeedCacheFrameListener onNeedCacheFrameListener = new OnNeedCacheFrameListener() { // from class: com.baidu.ar.dh.1
            @Override // com.baidu.p055ar.arplay.core.renderer.OnNeedCacheFrameListener
            public boolean isNeedCacheFrame(long j10) {
                if (C3063dh.this.f14634oO == null) {
                    return false;
                }
                if (C3063dh.this.f14633oH != j10) {
                    C3063dh c3063dh = C3063dh.this;
                    c3063dh.f14640oU = c3063dh.f14634oO.m13466cR();
                }
                C3063dh.this.f14633oH = j10;
                return C3063dh.this.f14640oU;
            }
        };
        this.f14639oT = onNeedCacheFrameListener;
        this.f14632G.setCacheFrameListener(onNeedCacheFrameListener);
        this.f14634oO = new C3062dg(looper);
        InterfaceC3061df interfaceC3061df = new InterfaceC3061df() { // from class: com.baidu.ar.dh.2
            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13427a(C3069dk c3069dk) {
                C3264kf.m14459c("DetectorManager", "mSyncDetectorGroup onSetup result = " + c3069dk.isSuccess());
                C3063dh.this.m13476g(c3069dk);
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: b */
            public void mo13428b(C3069dk c3069dk) {
                C3264kf.m14459c("DetectorManager", "mSyncDetectorGroup onRelease result = " + c3069dk.isSuccess());
                C3063dh.this.m13477h(c3069dk);
            }

            @Override // com.baidu.p055ar.InterfaceC3061df
            /* JADX INFO: renamed from: a */
            public void mo13426a(AbstractC3058dc abstractC3058dc) {
                C3063dh.this.m13478i(abstractC3058dc);
                if (C3063dh.this.f14632G != null) {
                    C3063dh.this.f14632G.setSyncFrameTimestamp(abstractC3058dc.getTimestamp());
                }
            }
        };
        this.f14635oP = interfaceC3061df;
        this.f14634oO.mo13421a(interfaceC3061df);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public synchronized void m13476g(C3069dk c3069dk) {
        if (c3069dk != null) {
            if (c3069dk.m13505cN() != "DetectorGroup") {
                ConcurrentHashMap<String, InterfaceC3061df> concurrentHashMap = this.f14636oQ;
                if (concurrentHashMap != null && concurrentHashMap.get(c3069dk.m13505cN()) != null) {
                    this.f14636oQ.get(c3069dk.m13505cN()).mo13427a(c3069dk);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public synchronized void m13477h(C3069dk c3069dk) {
        if (c3069dk != null) {
            if (c3069dk.m13505cN() != "DetectorGroup") {
                ConcurrentHashMap<String, InterfaceC3061df> concurrentHashMap = this.f14636oQ;
                if (concurrentHashMap != null && concurrentHashMap.get(c3069dk.m13505cN()) != null) {
                    this.f14636oQ.get(c3069dk.m13505cN()).mo13428b(c3069dk);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public synchronized void m13478i(AbstractC3058dc abstractC3058dc) {
        ConcurrentHashMap<String, InterfaceC3061df> concurrentHashMap;
        if (abstractC3058dc != null) {
            if (abstractC3058dc instanceof C3059dd) {
                for (AbstractC3058dc abstractC3058dc2 : ((C3059dd) abstractC3058dc).m13434cP()) {
                    if (abstractC3058dc2 != null && !TextUtils.isEmpty(abstractC3058dc2.m13430cN()) && (concurrentHashMap = this.f14636oQ) != null && concurrentHashMap.get(abstractC3058dc2.m13430cN()) != null) {
                        this.f14636oQ.get(abstractC3058dc2.m13430cN()).mo13426a(abstractC3058dc2);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m13479a(AbstractC3064di abstractC3064di) {
        if (abstractC3064di != null) {
            try {
                if (!TextUtils.isEmpty(abstractC3064di.getName())) {
                    if (abstractC3064di.m13487cU() && this.f14637oR.contains(abstractC3064di)) {
                        if (this.f14634oO.isEmpty()) {
                            this.f14632G.enableSyncRender(true);
                        }
                        this.f14637oR.remove(abstractC3064di);
                        this.f14634oO.m13463b(abstractC3064di, this.f14638oS.get(abstractC3064di.getName()));
                        InterfaceC3061df interfaceC3061dfRemove = this.f14638oS.remove(abstractC3064di.getName());
                        if (interfaceC3061dfRemove != null) {
                            this.f14636oQ.put(abstractC3064di.getName(), interfaceC3061dfRemove);
                        }
                    } else if (!abstractC3064di.m13487cU() && this.f14634oO.m13464b(abstractC3064di)) {
                        this.f14634oO.m13465c(abstractC3064di);
                        this.f14637oR.add(abstractC3064di);
                        abstractC3064di.m13425d(this.f14636oQ.get(abstractC3064di.getName()));
                        InterfaceC3061df interfaceC3061dfRemove2 = this.f14636oQ.remove(abstractC3064di.getName());
                        if (interfaceC3061dfRemove2 != null) {
                            this.f14638oS.put(abstractC3064di.getName(), interfaceC3061dfRemove2);
                        }
                        if (this.f14634oO.isEmpty()) {
                            this.f14632G.enableSyncRender(false);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: cS */
    public synchronized void m13482cS() {
        try {
            List<InterfaceC3068dj> list = this.f14637oR;
            if (list != null) {
                Iterator<InterfaceC3068dj> it = list.iterator();
                while (it.hasNext()) {
                    it.next().release();
                }
                this.f14637oR.clear();
                this.f14637oR = null;
            }
            C3062dg c3062dg = this.f14634oO;
            if (c3062dg != null) {
                c3062dg.release();
                C2980bb c2980bb = this.f14632G;
                if (c2980bb != null) {
                    c2980bb.enableSyncRender(false);
                }
                this.f14634oO = null;
            }
            ConcurrentHashMap<String, InterfaceC3061df> concurrentHashMap = this.f14636oQ;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
                this.f14636oQ = null;
            }
            ConcurrentHashMap<String, InterfaceC3061df> concurrentHashMap2 = this.f14638oS;
            if (concurrentHashMap2 != null) {
                concurrentHashMap2.clear();
                this.f14638oS = null;
            }
            this.f14635oP = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void release() {
        m13482cS();
        this.f14632G = null;
        this.f14639oT = null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m13480a(InterfaceC3068dj interfaceC3068dj) {
        try {
            if (interfaceC3068dj == null) {
                C3264kf.m14458b("DetectorManager", "handleRemoveDetector detector is NULLLLL!!!");
                return;
            }
            List<InterfaceC3068dj> list = this.f14637oR;
            if (list == null || !list.contains(interfaceC3068dj)) {
                C3062dg c3062dg = this.f14634oO;
                if (c3062dg != null && c3062dg.m13464b(interfaceC3068dj)) {
                    this.f14634oO.m13461a(interfaceC3068dj);
                    if (this.f14634oO.isEmpty()) {
                        this.f14632G.enableSyncRender(false);
                    }
                }
            } else {
                interfaceC3068dj.release();
                this.f14637oR.remove(interfaceC3068dj);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m13481a(InterfaceC3068dj interfaceC3068dj, InterfaceC3061df interfaceC3061df) {
        ConcurrentHashMap<String, InterfaceC3061df> concurrentHashMap;
        if (interfaceC3068dj == null) {
            return;
        }
        try {
            if ((interfaceC3068dj instanceof AbstractC3064di) && ((AbstractC3064di) interfaceC3068dj).m13487cU()) {
                if (this.f14634oO.isEmpty()) {
                    this.f14632G.enableSyncRender(true);
                }
                if (!this.f14634oO.m13464b(interfaceC3068dj)) {
                    this.f14634oO.m13462a(interfaceC3068dj, interfaceC3061df);
                    concurrentHashMap = this.f14636oQ;
                    concurrentHashMap.put(interfaceC3068dj.getName(), interfaceC3061df);
                }
            } else {
                List<InterfaceC3068dj> list = this.f14637oR;
                if (list != null && !list.contains(interfaceC3068dj)) {
                    interfaceC3068dj.mo13421a(interfaceC3061df);
                    this.f14637oR.add(interfaceC3068dj);
                    concurrentHashMap = this.f14638oS;
                    concurrentHashMap.put(interfaceC3068dj.getName(), interfaceC3061df);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
