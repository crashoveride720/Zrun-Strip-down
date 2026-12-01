package com.baidu.nplatform.comapi.map.gesture.detector;

import android.view.MotionEvent;
import com.baidu.nplatform.comapi.map.gesture.C7534a;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.detector.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7537a {

    /* JADX INFO: renamed from: a */
    private long f36260a = 0;

    /* JADX INFO: renamed from: b */
    private boolean f36261b = false;

    /* JADX INFO: renamed from: c */
    private C7534a.a f36262c;

    /* JADX INFO: renamed from: d */
    private a f36263d;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.detector.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo39963a(C7537a c7537a);
    }

    public C7537a(a aVar) {
        this.f36263d = aVar;
    }

    /* JADX INFO: renamed from: b */
    private void m39969b(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2 || this.f36262c == null) {
            return;
        }
        C7534a.a aVarM39956a = C7534a.a.m39956a(motionEvent);
        boolean z10 = Math.abs(new C7534a.a(this.f36262c.f36243a, aVarM39956a.f36243a).m39958b()) < 20.0d && Math.abs(new C7534a.a(this.f36262c.f36244b, aVarM39956a.f36244b).m39958b()) < 20.0d;
        boolean z11 = System.currentTimeMillis() - this.f36260a < 200;
        if (z10 && z11 && this.f36261b) {
            this.f36263d.mo39963a(this);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m39970c(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        this.f36262c = C7534a.a.m39956a(motionEvent);
        this.f36261b = true;
    }

    /* JADX INFO: renamed from: a */
    public void m39971a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f36260a = System.currentTimeMillis();
            return;
        }
        if (action != 5) {
            if (action != 6) {
                if (action != 261) {
                    if (action != 262) {
                        return;
                    }
                }
            }
            m39969b(motionEvent);
            m39968a();
            return;
        }
        m39970c(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    private void m39968a() {
        this.f36261b = false;
        this.f36262c = null;
        this.f36260a = 0L;
    }
}
