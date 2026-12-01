package com.baidu.nplatform.comapi.map.gesture.detector;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.nplatform.comapi.map.gesture.C7534a;
import com.baidu.nplatform.comapi.map.gesture.C7536c;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.detector.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7538b {

    /* JADX INFO: renamed from: a */
    public C7534a.a f36264a;

    /* JADX INFO: renamed from: b */
    public C7534a.a f36265b;

    /* JADX INFO: renamed from: c */
    public C7534a.a f36266c;

    /* JADX INFO: renamed from: d */
    public MotionEvent f36267d;

    /* JADX INFO: renamed from: f */
    private a f36269f;

    /* JADX INFO: renamed from: e */
    public C7536c f36268e = new C7536c();

    /* JADX INFO: renamed from: g */
    private boolean f36270g = false;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.detector.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo39977a(C7538b c7538b);

        /* JADX INFO: renamed from: b */
        boolean mo39978b(C7538b c7538b);

        /* JADX INFO: renamed from: c */
        boolean mo39979c(C7538b c7538b);
    }

    public C7538b(a aVar) {
        this.f36269f = aVar;
    }

    /* JADX INFO: renamed from: b */
    private void m39974b(MotionEvent motionEvent) {
        this.f36268e.m39965a(motionEvent);
        Pair<C7534a.d, C7534a.d> pairM39967c = this.f36268e.m39967c();
        if (motionEvent.getPointerCount() == 2) {
            if (Math.abs(((C7534a.d) pairM39967c.first).f36250a) > 0.0d || Math.abs(((C7534a.d) pairM39967c.first).f36251b) > 0.0d || Math.abs(((C7534a.d) pairM39967c.second).f36250a) > 0.0d || Math.abs(((C7534a.d) pairM39967c.second).f36251b) > 0.0d) {
                m39975c(motionEvent);
                this.f36269f.mo39978b(this);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m39975c(MotionEvent motionEvent) {
        C7534a.a aVarM39956a = C7534a.a.m39956a(motionEvent);
        C7534a.a aVar = this.f36266c;
        if (aVar == null) {
            aVar = aVarM39956a;
        }
        this.f36265b = aVar;
        this.f36266c = aVarM39956a;
        if (this.f36264a == null) {
            this.f36264a = aVarM39956a;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m39976a(MotionEvent motionEvent) {
        this.f36267d = motionEvent;
        int action = motionEvent.getAction();
        if (action == 2) {
            if (this.f36270g) {
                m39974b(motionEvent);
                return;
            } else {
                if (motionEvent.getPointerCount() == 2) {
                    m39972a();
                    return;
                }
                return;
            }
        }
        if (action != 5) {
            if (action != 6) {
                if (action != 261) {
                    if (action != 262) {
                        return;
                    }
                }
            }
            if (this.f36270g) {
                m39973b();
                return;
            }
            return;
        }
        if (this.f36270g) {
            return;
        }
        m39972a();
    }

    /* JADX INFO: renamed from: a */
    private void m39972a() {
        this.f36268e.m39966b();
        this.f36264a = null;
        this.f36265b = null;
        this.f36266c = null;
        this.f36270g = true;
        this.f36269f.mo39977a(this);
    }

    /* JADX INFO: renamed from: b */
    private void m39973b() {
        this.f36268e.m39964a();
        this.f36270g = false;
        this.f36269f.mo39979c(this);
    }
}
