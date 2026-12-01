package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import android.view.Choreographer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.c */
/* JADX INFO: loaded from: classes3.dex */
public class ChoreographerFrameCallbackC6838c implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: c */
    private a f32467c;

    /* JADX INFO: renamed from: a */
    private long f32465a = 0;

    /* JADX INFO: renamed from: b */
    private int f32466b = 0;

    /* JADX INFO: renamed from: d */
    private boolean f32468d = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo35035a(int i10);
    }

    /* JADX INFO: renamed from: a */
    public void m35032a() {
        this.f32468d = true;
        Choreographer.getInstance().postFrameCallback(this);
    }

    /* JADX INFO: renamed from: b */
    public void m35034b() {
        this.f32468d = false;
        Choreographer.getInstance().removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        if (this.f32465a == 0) {
            this.f32465a = j10;
        }
        if (j10 - this.f32465a > 1000000000) {
            a aVar = this.f32467c;
            if (aVar != null) {
                aVar.mo35035a(this.f32466b);
            }
            this.f32465a = j10;
            this.f32466b = 1;
        }
        this.f32466b++;
        if (this.f32468d) {
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35033a(a aVar) {
        this.f32467c = aVar;
    }
}
