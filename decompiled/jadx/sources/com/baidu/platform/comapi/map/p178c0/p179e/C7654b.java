package com.baidu.platform.comapi.map.p178c0.p179e;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.p178c0.C7649a;
import com.baidu.platform.comapi.map.p178c0.C7652d;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.e.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7654b {

    /* JADX INFO: renamed from: a */
    public C7649a.a f37047a;

    /* JADX INFO: renamed from: b */
    public C7649a.a f37048b;

    /* JADX INFO: renamed from: c */
    public C7649a.a f37049c;

    /* JADX INFO: renamed from: d */
    public MotionEvent f37050d;

    /* JADX INFO: renamed from: f */
    private a f37052f;

    /* JADX INFO: renamed from: e */
    public C7652d f37051e = new C7652d();

    /* JADX INFO: renamed from: g */
    private boolean f37053g = false;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.e.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean mo40818a(C7654b c7654b);

        /* JADX INFO: renamed from: a */
        boolean mo40819a(C7654b c7654b, MotionEvent motionEvent);

        /* JADX INFO: renamed from: b */
        boolean mo40820b(C7654b c7654b);
    }

    public C7654b(a aVar) {
        this.f37052f = aVar;
    }

    /* JADX INFO: renamed from: a */
    private void m40814a(MotionEvent motionEvent) {
        this.f37051e.m40806a(motionEvent);
        Pair<C7649a.d, C7649a.d> pairM40808c = this.f37051e.m40808c();
        if (motionEvent.getPointerCount() == 2) {
            if (Math.abs(((C7649a.d) pairM40808c.first).f37018a) > 0.0d || Math.abs(((C7649a.d) pairM40808c.first).f37019b) > 0.0d || Math.abs(((C7649a.d) pairM40808c.second).f37018a) > 0.0d || Math.abs(((C7649a.d) pairM40808c.second).f37019b) > 0.0d) {
                m40816c(motionEvent);
                this.f37052f.mo40819a(this, motionEvent);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m40816c(MotionEvent motionEvent) {
        C7649a.a aVarM40785a = C7649a.a.m40785a(motionEvent);
        C7649a.a aVar = this.f37049c;
        if (aVar == null) {
            aVar = aVarM40785a;
        }
        this.f37048b = aVar;
        this.f37049c = aVarM40785a;
        if (this.f37047a == null) {
            this.f37047a = aVarM40785a;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40817b(MotionEvent motionEvent) {
        this.f37050d = motionEvent;
        int action = motionEvent.getAction();
        if (action == 2) {
            if (this.f37053g) {
                m40814a(motionEvent);
                return;
            } else {
                if (motionEvent.getPointerCount() == 2) {
                    m40813a();
                    return;
                }
                return;
            }
        }
        if (action != 6) {
            if (action == 261) {
                if (this.f37053g) {
                    return;
                }
                m40813a();
                return;
            } else if (action != 262) {
                return;
            }
        }
        if (this.f37053g) {
            m40815b();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m40815b() {
        this.f37051e.m40805a();
        this.f37053g = false;
        this.f37052f.mo40818a(this);
    }

    /* JADX INFO: renamed from: a */
    private void m40813a() {
        this.f37051e.m40807b();
        this.f37047a = null;
        this.f37048b = null;
        this.f37049c = null;
        this.f37053g = true;
        this.f37052f.mo40820b(this);
    }
}
