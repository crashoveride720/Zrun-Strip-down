package com.baidu.p055ar;

import android.os.Looper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.baidu.ar.cd */
/* JADX INFO: loaded from: classes.dex */
public class C3025cd {

    /* JADX INFO: renamed from: mb */
    HandlerC3026ce f14482mb;

    /* JADX INFO: renamed from: mc */
    private Looper f14483mc;

    /* JADX INFO: renamed from: lY */
    private final Map<Class<?>, CopyOnWriteArrayList<C3031cj>> f14479lY = new HashMap();

    /* JADX INFO: renamed from: lX */
    private final Map<Object, List<Class<?>>> f14478lX = new HashMap();

    /* JADX INFO: renamed from: lZ */
    C3030ci f14480lZ = new C3030ci();

    /* JADX INFO: renamed from: ma */
    HandlerC3026ce f14481ma = new HandlerC3026ce(this, Looper.getMainLooper(), 10);

    /* JADX INFO: renamed from: a */
    public void m13326a(C3031cj c3031cj, Object obj) {
        try {
            c3031cj.f14505my.f14495mo.invoke(c3031cj.f14504mx, obj);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m13327b(Looper looper) {
        HandlerC3026ce handlerC3026ce = this.f14482mb;
        if (handlerC3026ce != null) {
            handlerC3026ce.release();
        }
        this.f14483mc = looper;
        this.f14482mb = new HandlerC3026ce(this, looper, 10);
    }

    /* JADX INFO: renamed from: a */
    public void m13325a(C3027cf c3027cf) {
        Object obj = c3027cf.f14490mj;
        C3031cj c3031cj = c3027cf.f14491mk;
        C3027cf.m13328b(c3027cf);
        if (c3031cj.f14506mz) {
            m13326a(c3031cj, obj);
        }
    }
}
