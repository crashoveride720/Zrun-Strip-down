package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;
import android.view.Display;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.u3 */
/* JADX INFO: loaded from: classes4.dex */
public final class ChoreographerFrameCallbackC9513u3 extends AbstractC9476t3 implements Choreographer.FrameCallback {
    public /* synthetic */ ChoreographerFrameCallbackC9513u3(Choreographer choreographer, DisplayManager displayManager, byte[] bArr) {
        super(choreographer, displayManager, null);
    }

    /* JADX INFO: renamed from: c */
    public static long m56411c(DisplayManager displayManager) {
        Display display = displayManager.getDisplay(0);
        if (display != null) {
            return (long) (1.0E9d / ((double) display.getRefreshRate()));
        }
        t82.m56035c("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        return -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9476t3
    /* JADX INFO: renamed from: a */
    public final void mo46814a() {
        super.mo46814a();
        Choreographer choreographer = this.f56767a;
        choreographer.removeFrameCallback(this);
        choreographer.postFrameCallback(this);
        this.f56770d = m56411c(this.f56768b);
    }

    @Override // com.google.android.gms.internal.ads.AbstractC9476t3
    /* JADX INFO: renamed from: b */
    public final void mo46815b() {
        this.f56768b.unregisterDisplayListener(this);
        this.f56767a.removeFrameCallback(this);
        this.f56769c = -9223372036854775807L;
        this.f56770d = -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        this.f56769c = j10;
        Choreographer choreographer = this.f56767a;
        choreographer.removeFrameCallback(this);
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i10) {
        if (i10 == 0) {
            Choreographer choreographer = this.f56767a;
            choreographer.removeFrameCallback(this);
            choreographer.postFrameCallback(this);
            this.f56770d = m56411c(this.f56768b);
        }
    }
}
