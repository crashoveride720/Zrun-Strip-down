package com.baidu.p055ar;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.baidu.ar.nm */
/* JADX INFO: loaded from: classes.dex */
public class C3358nm {

    /* JADX INFO: renamed from: HD */
    private int f15825HD;

    /* JADX INFO: renamed from: HE */
    private a f15826HE;

    /* JADX INFO: renamed from: HF */
    private Handler f15827HF;

    /* JADX INFO: renamed from: HG */
    private b f15828HG;

    /* JADX INFO: renamed from: com.baidu.ar.nm$a */
    public interface a {
        void onTick();
    }

    /* JADX INFO: renamed from: com.baidu.ar.nm$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: HE */
        private a f15829HE;

        /* JADX INFO: renamed from: HH */
        private int f15830HH;
        private Handler mHandler;

        public b(Handler handler, int i10, a aVar) {
            this.f15830HH = i10;
            this.mHandler = handler;
            this.f15829HE = aVar;
        }

        public void release() {
            this.mHandler.removeCallbacksAndMessages(null);
            this.mHandler = null;
            this.f15829HE = null;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mHandler != null) {
                if (this.f15829HE != null && C3358nm.this.f15825HD > 0) {
                    this.f15829HE.onTick();
                }
                this.mHandler.postDelayed(this, this.f15830HH);
            }
        }
    }

    public C3358nm(int i10) {
        this.f15825HD = i10;
    }

    /* JADX INFO: renamed from: iR */
    public void m14805iR() {
        Handler handler = this.f15827HF;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f15827HF.removeCallbacks(this.f15828HG);
            b bVar = this.f15828HG;
            if (bVar != null) {
                bVar.release();
                this.f15828HG = null;
            }
            this.f15827HF = null;
            this.f15825HD = 0;
            this.f15826HE = null;
        }
    }

    public void startTimer() {
        Handler handler = new Handler(Looper.myLooper());
        this.f15827HF = handler;
        b bVar = new b(handler, this.f15825HD, this.f15826HE);
        this.f15828HG = bVar;
        this.f15827HF.post(bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m14804a(a aVar) {
        this.f15826HE = aVar;
    }
}
