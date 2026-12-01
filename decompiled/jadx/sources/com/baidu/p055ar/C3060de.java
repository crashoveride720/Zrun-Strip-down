package com.baidu.p055ar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.de */
/* JADX INFO: loaded from: classes.dex */
public class C3060de {

    /* JADX INFO: renamed from: ak */
    private InterfaceC3061df f14614ak;

    /* JADX INFO: renamed from: ao */
    private List<InterfaceC3068dj> f14615ao;

    /* JADX INFO: renamed from: oB */
    private Looper f14616oB;

    /* JADX INFO: renamed from: oC */
    private Handler f14617oC;

    /* JADX INFO: renamed from: oE */
    private ArrayList<C3059dd> f14619oE = new ArrayList<>();

    /* JADX INFO: renamed from: oF */
    private HashMap<String, Boolean> f14620oF = new HashMap<>();

    /* JADX INFO: renamed from: oG */
    private HashMap<String, Boolean> f14621oG = new HashMap<>();

    /* JADX INFO: renamed from: oH */
    private long f14622oH = 0;

    /* JADX INFO: renamed from: oD */
    private int f14618oD = 180;

    /* JADX INFO: renamed from: com.baidu.ar.de$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1001:
                    C3060de.this.m13443e((C3069dk) message.obj);
                    break;
                case 1002:
                    C3060de.this.m13442e((AbstractC3058dc) message.obj);
                    break;
                case 1003:
                    C3060de.this.m13445f((C3069dk) message.obj);
                    break;
                case 1004:
                    C3060de.this.m13435U();
                    break;
            }
        }
    }

    public C3060de(Looper looper) {
        this.f14616oB = looper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public void m13435U() {
        m13441cQ();
        this.f14617oC.removeCallbacksAndMessages(null);
        this.f14617oC = null;
    }

    /* JADX INFO: renamed from: a */
    private void m13436a(C3059dd c3059dd) {
        ArrayList<C3059dd> arrayList;
        List<InterfaceC3068dj> list;
        if (c3059dd == null || (arrayList = this.f14619oE) == null || arrayList.size() == 0 || (list = this.f14615ao) == null || list.size() == 0 || this.f14614ak == null) {
            return;
        }
        Iterator<InterfaceC3068dj> it = this.f14615ao.iterator();
        while (it.hasNext()) {
            if (!c3059dd.m13432aa(it.next().getName())) {
                return;
            }
        }
        if (c3059dd.getTimestamp() != this.f14622oH) {
            this.f14614ak.mo13426a(c3059dd);
            this.f14622oH = c3059dd.getTimestamp();
            ArrayList<C3059dd> arrayList2 = this.f14619oE;
            arrayList2.subList(0, arrayList2.indexOf(c3059dd)).clear();
        }
    }

    /* JADX INFO: renamed from: cQ */
    private void m13441cQ() {
        List<InterfaceC3068dj> list = this.f14615ao;
        if (list != null) {
            list.clear();
        }
        ArrayList<C3059dd> arrayList = this.f14619oE;
        if (arrayList != null) {
            arrayList.clear();
        }
        HashMap<String, Boolean> map = this.f14620oF;
        if (map != null) {
            map.clear();
        }
        HashMap<String, Boolean> map2 = this.f14621oG;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m13443e(C3069dk c3069dk) {
        this.f14620oF.put(c3069dk.m13505cN(), Boolean.valueOf(c3069dk.isSuccess()));
        boolean z10 = true;
        boolean z11 = true;
        for (InterfaceC3068dj interfaceC3068dj : this.f14615ao) {
            if (this.f14620oF.get(interfaceC3068dj.getName()) == null) {
                z10 = false;
                break;
            } else if (!this.f14620oF.get(interfaceC3068dj.getName()).booleanValue()) {
                z11 = false;
            }
        }
        InterfaceC3061df interfaceC3061df = this.f14614ak;
        if (interfaceC3061df != null) {
            interfaceC3061df.mo13427a(c3069dk);
            if (z10) {
                this.f14614ak.mo13427a(new C3069dk("DetectorGroup", z11));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m13445f(C3069dk c3069dk) {
        this.f14621oG.put(c3069dk.m13505cN(), Boolean.valueOf(c3069dk.isSuccess()));
        boolean z10 = true;
        boolean z11 = true;
        for (InterfaceC3068dj interfaceC3068dj : this.f14615ao) {
            if (this.f14621oG.get(interfaceC3068dj.getName()) == null) {
                z10 = false;
                break;
            } else if (!this.f14621oG.get(interfaceC3068dj.getName()).booleanValue()) {
                z11 = false;
            }
        }
        InterfaceC3061df interfaceC3061df = this.f14614ak;
        if (interfaceC3061df != null) {
            interfaceC3061df.mo13428b(c3069dk);
            if (z10) {
                this.f14614ak.mo13428b(new C3069dk("DetectorGroup", z11));
                m13441cQ();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private C3059dd m13446g(AbstractC3058dc abstractC3058dc) {
        if (this.f14619oE.size() >= this.f14618oD) {
            C3264kf.m14458b("DetectResultSync", "add2NewDetectResultGroup detectResult list for sync is fulllll!!!");
            return null;
        }
        C3059dd c3059dd = new C3059dd();
        c3059dd.setTimestamp(abstractC3058dc.getTimestamp());
        c3059dd.m13433b(abstractC3058dc);
        this.f14619oE.add(c3059dd);
        return c3059dd;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m13449c(C3069dk c3069dk) {
        C3264kf.m14459c("DetectResultSync", "DetectorGroup onDetectorSetup result = " + c3069dk.m13505cN());
        Handler handler = this.f14617oC;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1001, c3069dk));
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m13450d(C3069dk c3069dk) {
        C3264kf.m14459c("DetectResultSync", "DetectorGroup onDetectorRelease result = " + c3069dk.m13505cN());
        Handler handler = this.f14617oC;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1003, c3069dk));
        }
    }

    public void release() {
        Handler handler = this.f14617oC;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1004));
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m13448c(AbstractC3058dc abstractC3058dc) {
        Handler handler = this.f14617oC;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1002, abstractC3058dc));
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized boolean m13451d(AbstractC3058dc abstractC3058dc) {
        return this.f14619oE.size() == 0 || this.f14619oE.get(0).getTimestamp() >= abstractC3058dc.getTimestamp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m13442e(AbstractC3058dc abstractC3058dc) {
        HashMap<String, Boolean> map;
        if (this.f14619oE == null || (map = this.f14620oF) == null || map.isEmpty()) {
            return;
        }
        C3059dd c3059ddM13444f = m13444f(abstractC3058dc);
        if (c3059ddM13444f == null) {
            c3059ddM13444f = m13446g(abstractC3058dc);
        }
        m13436a(c3059ddM13444f);
    }

    /* JADX INFO: renamed from: a */
    public void m13447a(List<InterfaceC3068dj> list, InterfaceC3061df interfaceC3061df) {
        this.f14615ao = list;
        this.f14614ak = interfaceC3061df;
        if (this.f14617oC != null || this.f14616oB == null) {
            return;
        }
        this.f14617oC = new a(this.f14616oB);
    }

    /* JADX INFO: renamed from: f */
    private C3059dd m13444f(AbstractC3058dc abstractC3058dc) {
        for (C3059dd c3059dd : this.f14619oE) {
            if (c3059dd.getTimestamp() == abstractC3058dc.getTimestamp()) {
                c3059dd.m13433b(abstractC3058dc);
                return c3059dd;
            }
        }
        return null;
    }
}
