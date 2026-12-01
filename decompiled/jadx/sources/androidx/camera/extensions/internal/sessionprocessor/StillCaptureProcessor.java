package androidx.camera.extensions.internal.sessionprocessor;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.camera.extensions.impl.CaptureProcessorImpl;
import androidx.camera.extensions.impl.ProcessResultImpl;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p022b0.AbstractC1341a2;
import p270d0.C12936a;
import p547p0.AbstractC17377c;
import p547p0.AbstractC17379e;
import p547p0.C17376b;
import p591r0.C17963b;
import p630t1.C18595i;
import p742y.C20303h1;

/* JADX INFO: loaded from: classes.dex */
class StillCaptureProcessor {
    private static final String TAG = "StillCaptureProcessor";
    private static final long UNSPECIFIED_TIMESTAMP = -1;
    C17963b mCaptureOutputSurface;
    final CaptureProcessorImpl mCaptureProcessorImpl;
    private boolean mIsPostviewConfigured;
    final C0681c mCaptureResultImageMatcher = new C0681c();
    final Object mLock = new Object();
    HashMap<Integer, Pair<InterfaceC0682d, TotalCaptureResult>> mCaptureResults = new HashMap<>();
    OnCaptureResultCallback mOnCaptureResultCallback = null;
    TotalCaptureResult mSourceCaptureResult = null;
    boolean mIsClosed = false;
    long mTimeStampForOutputImage = -1;

    public interface OnCaptureResultCallback {
        void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list);

        void onCaptureProcessProgressed(int i10);

        void onError(Exception exc);

        void onProcessCompleted();
    }

    public StillCaptureProcessor(CaptureProcessorImpl captureProcessorImpl, Surface surface, Size size, AbstractC1341a2 abstractC1341a2, boolean z10) {
        this.mCaptureProcessorImpl = captureProcessorImpl;
        C17963b c17963b = new C17963b(surface, size, z10);
        this.mCaptureOutputSurface = c17963b;
        captureProcessorImpl.onOutputSurface(c17963b.m87572c(), 35);
        captureProcessorImpl.onImageFormatUpdate(35);
        this.mIsPostviewConfigured = abstractC1341a2 != null;
        if (abstractC1341a2 != null) {
            AbstractC17379e abstractC17379e = AbstractC17379e.f88769e;
            if (C17376b.m84966c(abstractC17379e) && AbstractC17377c.m84971d(abstractC17379e)) {
                C18595i.m90001a(abstractC1341a2.mo7180b() == 35);
                captureProcessorImpl.onResolutionUpdate(size, abstractC1341a2.mo7181c());
                captureProcessorImpl.onPostviewOutputSurface(abstractC1341a2.mo7182d());
                return;
            }
        }
        captureProcessorImpl.onResolutionUpdate(size);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m3146a(StillCaptureProcessor stillCaptureProcessor, List list, OnCaptureResultCallback onCaptureResultCallback, boolean z10, InterfaceC0682d interfaceC0682d, TotalCaptureResult totalCaptureResult, int i10) {
        synchronized (stillCaptureProcessor.mLock) {
            try {
                if (stillCaptureProcessor.mIsClosed) {
                    interfaceC0682d.m3164b();
                    C20303h1.m95784a(TAG, "Ignore image in closed state");
                    return;
                }
                C20303h1.m95784a(TAG, "onImageReferenceIncoming  captureStageId=" + i10);
                stillCaptureProcessor.mCaptureResults.put(Integer.valueOf(i10), new Pair<>(interfaceC0682d, totalCaptureResult));
                C20303h1.m95784a(TAG, "mCaptureResult has capture stage Id: " + stillCaptureProcessor.mCaptureResults.keySet());
                if (stillCaptureProcessor.mCaptureResults.keySet().containsAll(list)) {
                    stillCaptureProcessor.process(stillCaptureProcessor.mCaptureResults, onCaptureResultCallback, z10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$process$1(boolean z10, HashMap map, final OnCaptureResultCallback onCaptureResultCallback) {
        synchronized (this.mLock) {
            try {
                try {
                    try {
                        if (this.mIsClosed) {
                            C20303h1.m95784a(TAG, "Ignore process() in closed state.");
                            C20303h1.m95784a(TAG, "CaptureProcessorImpl.process() finish");
                            OnCaptureResultCallback onCaptureResultCallback2 = this.mOnCaptureResultCallback;
                            if (onCaptureResultCallback2 != null) {
                                onCaptureResultCallback2.onProcessCompleted();
                                this.mOnCaptureResultCallback = null;
                            }
                            clearCaptureResults();
                            return;
                        }
                        C20303h1.m95784a(TAG, "CaptureProcessorImpl.process() begin");
                        AbstractC17379e abstractC17379e = AbstractC17379e.f88769e;
                        if (AbstractC17377c.m84971d(abstractC17379e) && C17376b.m84966c(abstractC17379e) && z10 && this.mIsPostviewConfigured) {
                            this.mCaptureProcessorImpl.processWithPostview(map, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.StillCaptureProcessor.1
                                public void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list) {
                                    onCaptureResultCallback.onCaptureCompleted(j10, list);
                                }

                                public void onCaptureProcessProgressed(int i10) {
                                    onCaptureResultCallback.onCaptureProcessProgressed(i10);
                                }
                            }, C12936a.m69824a());
                        } else {
                            AbstractC17379e abstractC17379e2 = AbstractC17379e.f88768d;
                            if (AbstractC17377c.m84971d(abstractC17379e2) && C17376b.m84966c(abstractC17379e2)) {
                                this.mCaptureProcessorImpl.process(map, new ProcessResultImpl() { // from class: androidx.camera.extensions.internal.sessionprocessor.StillCaptureProcessor.2
                                    public void onCaptureCompleted(long j10, List<Pair<CaptureResult.Key, Object>> list) {
                                        onCaptureResultCallback.onCaptureCompleted(j10, list);
                                    }

                                    public void onCaptureProcessProgressed(int i10) {
                                        onCaptureResultCallback.onCaptureProcessProgressed(i10);
                                    }
                                }, C12936a.m69824a());
                            } else {
                                this.mCaptureProcessorImpl.process(map);
                            }
                        }
                        C20303h1.m95784a(TAG, "CaptureProcessorImpl.process() finish");
                        OnCaptureResultCallback onCaptureResultCallback3 = this.mOnCaptureResultCallback;
                        if (onCaptureResultCallback3 != null) {
                            onCaptureResultCallback3.onProcessCompleted();
                            this.mOnCaptureResultCallback = null;
                        }
                        clearCaptureResults();
                    } catch (Exception e10) {
                        C20303h1.m95787d(TAG, "mCaptureProcessorImpl.process exception ", e10);
                        this.mOnCaptureResultCallback = null;
                        if (onCaptureResultCallback != null) {
                            onCaptureResultCallback.onError(e10);
                        }
                        C20303h1.m95784a(TAG, "CaptureProcessorImpl.process() finish");
                        OnCaptureResultCallback onCaptureResultCallback4 = this.mOnCaptureResultCallback;
                        if (onCaptureResultCallback4 != null) {
                            onCaptureResultCallback4.onProcessCompleted();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } catch (Throwable th3) {
                C20303h1.m95784a(TAG, "CaptureProcessorImpl.process() finish");
                OnCaptureResultCallback onCaptureResultCallback5 = this.mOnCaptureResultCallback;
                if (onCaptureResultCallback5 != null) {
                    onCaptureResultCallback5.onProcessCompleted();
                    this.mOnCaptureResultCallback = null;
                }
                clearCaptureResults();
                throw th3;
            }
        }
    }

    public void clearCaptureResults() {
        synchronized (this.mLock) {
            try {
                Iterator<Pair<InterfaceC0682d, TotalCaptureResult>> it = this.mCaptureResults.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC0682d) it.next().first).m3164b();
                }
                this.mCaptureResults.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void close() {
        synchronized (this.mLock) {
            C20303h1.m95784a(TAG, "Close the StillCaptureProcessor");
            this.mIsClosed = true;
            clearCaptureResults();
            this.mCaptureResultImageMatcher.m3154e();
            this.mCaptureResultImageMatcher.m3153d();
            this.mCaptureOutputSurface.m87571b();
        }
    }

    public void notifyCaptureResult(TotalCaptureResult totalCaptureResult, int i10) {
        Long l10;
        this.mCaptureResultImageMatcher.m3152c(totalCaptureResult, i10);
        if (this.mTimeStampForOutputImage == -1 && (l10 = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP)) != null) {
            long jLongValue = l10.longValue();
            this.mTimeStampForOutputImage = jLongValue;
            this.mCaptureOutputSurface.m87573d(jLongValue);
        }
        synchronized (this.mLock) {
            try {
                if (this.mSourceCaptureResult == null) {
                    this.mSourceCaptureResult = totalCaptureResult;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void notifyImage(InterfaceC0682d interfaceC0682d) {
        this.mCaptureResultImageMatcher.m3156g(interfaceC0682d);
    }

    public void process(Map<Integer, Pair<InterfaceC0682d, TotalCaptureResult>> map, final OnCaptureResultCallback onCaptureResultCallback, final boolean z10) {
        final HashMap map2 = new HashMap();
        synchronized (this.mLock) {
            try {
                for (Integer num : map.keySet()) {
                    Pair<InterfaceC0682d, TotalCaptureResult> pair = map.get(num);
                    map2.put(num, new Pair(((InterfaceC0682d) pair.first).get(), (TotalCaptureResult) pair.second));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C12936a.m69826c().execute(new Runnable() { // from class: androidx.camera.extensions.internal.sessionprocessor.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f2935a.lambda$process$1(z10, map2, onCaptureResultCallback);
            }
        });
    }

    public void startCapture(final boolean z10, final List<Integer> list, final OnCaptureResultCallback onCaptureResultCallback) {
        C20303h1.m95784a(TAG, "Start the capture: enablePostview=" + z10);
        this.mTimeStampForOutputImage = -1L;
        synchronized (this.mLock) {
            C18595i.m90010j(!this.mIsClosed, "StillCaptureProcessor is closed. Can't invoke startCapture()");
            this.mOnCaptureResultCallback = onCaptureResultCallback;
            clearCaptureResults();
        }
        this.mCaptureResultImageMatcher.m3153d();
        this.mCaptureResultImageMatcher.m3161l(new C0681c.a() { // from class: androidx.camera.extensions.internal.sessionprocessor.i
            @Override // androidx.camera.extensions.internal.sessionprocessor.C0681c.a
            /* JADX INFO: renamed from: a */
            public final void mo3162a(InterfaceC0682d interfaceC0682d, TotalCaptureResult totalCaptureResult, int i10) {
                StillCaptureProcessor.m3146a(this.f2939a, list, onCaptureResultCallback, z10, interfaceC0682d, totalCaptureResult, i10);
            }
        });
    }
}
