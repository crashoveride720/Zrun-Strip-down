package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.extensions.impl.PreviewImageProcessorImpl;
import androidx.camera.extensions.impl.ProcessResultImpl;
import java.util.List;
import p270d0.C12936a;
import p547p0.AbstractC17377c;
import p547p0.AbstractC17379e;
import p547p0.C17376b;
import p742y.C20303h1;

/* JADX INFO: loaded from: classes.dex */
class PreviewProcessor {
    private static final String TAG = "PreviewProcessor";
    private final PreviewImageProcessorImpl mPreviewImageProcessor;
    private final C0681c mCaptureResultImageMatcher = new C0681c();
    private final Object mLock = new Object();
    private boolean mIsClosed = false;
    private boolean mIsPaused = false;

    public interface OnCaptureResultCallback {
        void onCaptureResult(long j10, List<Pair<CaptureResult.Key, Object>> list);
    }

    public PreviewProcessor(PreviewImageProcessorImpl previewImageProcessorImpl, Surface surface, Size size) {
        this.mPreviewImageProcessor = previewImageProcessorImpl;
        previewImageProcessorImpl.onResolutionUpdate(size);
        previewImageProcessorImpl.onOutputSurface(surface, 1);
        previewImageProcessorImpl.onImageFormatUpdate(35);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(final OnCaptureResultCallback onCaptureResultCallback, InterfaceC0682d interfaceC0682d, TotalCaptureResult totalCaptureResult, int i10) {
        synchronized (this.mLock) {
            try {
                if (this.mIsClosed || this.mIsPaused) {
                    interfaceC0682d.m3164b();
                    C20303h1.m95784a(TAG, "Ignore image in closed or paused state");
                    return;
                }
                try {
                    AbstractC17379e abstractC17379e = AbstractC17379e.f88768d;
                    if (C17376b.m84966c(abstractC17379e) && AbstractC17377c.m84971d(abstractC17379e)) {
                        this.mPreviewImageProcessor.process(interfaceC0682d.get(), totalCaptureResult, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.PreviewProcessor.1
                            public void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list) {
                                onCaptureResultCallback.onCaptureResult(j10, list);
                            }

                            public void onCaptureProcessProgressed(int i11) {
                            }
                        }, C12936a.m69826c());
                    } else {
                        this.mPreviewImageProcessor.process(interfaceC0682d.get(), totalCaptureResult);
                    }
                    interfaceC0682d.m3164b();
                } catch (Throwable th2) {
                    interfaceC0682d.m3164b();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void close() {
        synchronized (this.mLock) {
            this.mIsClosed = true;
            this.mCaptureResultImageMatcher.m3153d();
            this.mCaptureResultImageMatcher.m3154e();
        }
    }

    public void notifyCaptureResult(TotalCaptureResult totalCaptureResult) {
        this.mCaptureResultImageMatcher.m3151b(totalCaptureResult);
    }

    public void notifyImage(InterfaceC0682d interfaceC0682d) {
        this.mCaptureResultImageMatcher.m3156g(interfaceC0682d);
    }

    public void pause() {
        synchronized (this.mLock) {
            this.mIsPaused = true;
        }
    }

    public void resume() {
        synchronized (this.mLock) {
            this.mIsPaused = false;
        }
    }

    public void start(final OnCaptureResultCallback onCaptureResultCallback) {
        this.mCaptureResultImageMatcher.m3161l(new C0681c.a() { // from class: androidx.camera.extensions.internal.sessionprocessor.f
            @Override // androidx.camera.extensions.internal.sessionprocessor.C0681c.a
            /* JADX INFO: renamed from: a */
            public final void mo3162a(InterfaceC0682d interfaceC0682d, TotalCaptureResult totalCaptureResult, int i10) {
                this.f2933a.lambda$start$0(onCaptureResultCallback, interfaceC0682d, totalCaptureResult, i10);
            }
        });
    }
}
