package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.b4 */
/* JADX INFO: loaded from: classes4.dex */
public final class ChoreographerVsyncCallbackC8807b4 extends AbstractC9476t3 implements Choreographer$VsyncCallback {

    /* JADX INFO: renamed from: e */
    public final Handler f43347e;

    public /* synthetic */ ChoreographerVsyncCallbackC8807b4(Choreographer choreographer, DisplayManager displayManager, byte[] bArr) {
        super(choreographer, displayManager, null);
        this.f43347e = m93.m52683D(null);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9476t3
    /* JADX INFO: renamed from: a */
    public final void mo46814a() {
        super.mo46814a();
        Choreographer choreographer = this.f56767a;
        choreographer.removeVsyncCallback(this);
        choreographer.postVsyncCallback(this);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9476t3
    /* JADX INFO: renamed from: b */
    public final void mo46815b() {
        this.f56768b.unregisterDisplayListener(this);
        this.f43347e.removeCallbacksAndMessages(null);
        this.f56767a.removeVsyncCallback(this);
        this.f56769c = -9223372036854775807L;
        this.f56770d = -9223372036854775807L;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i10) {
        if (i10 == 0) {
            this.f43347e.removeCallbacksAndMessages(null);
            Choreographer choreographer = this.f56767a;
            choreographer.removeVsyncCallback(this);
            choreographer.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        this.f56769c = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            this.f56770d = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
        } else {
            this.f56770d = -9223372036854775807L;
        }
        Handler handler = this.f43347e;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.w3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                ChoreographerVsyncCallbackC8807b4 choreographerVsyncCallbackC8807b4 = this.f58894a;
                choreographerVsyncCallbackC8807b4.f56767a.postVsyncCallback(choreographerVsyncCallbackC8807b4);
            }
        }, 500L);
    }
}
