package com.baidu.p055ar;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.baidu.p055ar.arrender.FrameRenderListener;
import com.baidu.p055ar.arrender.IGLRenderer;
import com.baidu.p055ar.arrender.Texture;
import com.baidu.p055ar.marker.IMarker;
import com.baidu.p055ar.marker.MarkerFrameInfo;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.a */
/* JADX INFO: loaded from: classes.dex */
class C2922a implements SurfaceTexture.OnFrameAvailableListener, FrameRenderListener, AbstractC3321mc.a {

    /* JADX INFO: renamed from: a */
    private HandlerThread f13880a;

    /* JADX INFO: renamed from: b */
    private IGLRenderer f13881b;

    /* JADX INFO: renamed from: c */
    private IMarker f13882c;

    /* JADX INFO: renamed from: d */
    private GLSurfaceView f13883d;

    /* JADX INFO: renamed from: e */
    private OnFrmeTrackingStateCallback f13884e;

    /* JADX INFO: renamed from: f */
    private AbstractC3321mc f13885f;
    private Context mContext;
    private Handler mHandler;

    @Override // com.baidu.p055ar.AbstractC3321mc.a
    /* JADX INFO: renamed from: a */
    public void mo12810a(int i10, float[] fArr, float f10, float[] fArr2, float[] fArr3) {
        if (this.f13882c == null) {
            return;
        }
        MarkerFrameInfo markerFrameInfo = new MarkerFrameInfo();
        markerFrameInfo.setFps(30);
        markerFrameInfo.setPoseMat(fArr2);
        markerFrameInfo.setOrignalTransform(fArr3);
        markerFrameInfo.setTrackingState(i10);
        markerFrameInfo.setIntrinsics(fArr);
        markerFrameInfo.setScaleY(f10);
        markerFrameInfo.setDistort(new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN});
        markerFrameInfo.setMagnet(new double[]{-1.0d, -1.0d, -1.0d});
        this.f13882c.setAvailableFrame(markerFrameInfo);
        OnFrmeTrackingStateCallback onFrmeTrackingStateCallback = this.f13884e;
        if (onFrmeTrackingStateCallback != null) {
            onFrmeTrackingStateCallback.onTrackingState(i10);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        GLSurfaceView gLSurfaceView = this.f13883d;
        if (gLSurfaceView != null) {
            gLSurfaceView.requestRender();
        }
    }

    @Override // com.baidu.p055ar.arrender.FrameRenderListener
    public void onRenderFinished(long j10) {
        Log.d("AREngineManager", "onRenderFinished timestamp = " + j10);
    }

    @Override // com.baidu.p055ar.arrender.FrameRenderListener
    public void onRenderStarted(long j10) {
        Log.d("AREngineManager", "onRenderStarted timestamp = " + j10);
        AbstractC3321mc abstractC3321mc = this.f13885f;
        if (abstractC3321mc != null) {
            abstractC3321mc.mo14689ik();
        }
    }

    public void pause() {
        Log.d("AREngineManager", "pause()!!!");
        AbstractC3321mc abstractC3321mc = this.f13885f;
        if (abstractC3321mc != null) {
            abstractC3321mc.pause();
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public void release() {
        Log.d("AREngineManager", "release()!!!");
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        HandlerThread handlerThread = this.f13880a;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f13880a = null;
        }
        AbstractC3321mc abstractC3321mc = this.f13885f;
        if (abstractC3321mc != null) {
            abstractC3321mc.release();
        }
        this.f13881b = null;
        this.f13883d = null;
    }

    public void resume() {
        Log.d("AREngineManager", "resume()!!!");
        AbstractC3321mc abstractC3321mc = this.f13885f;
        if (abstractC3321mc != null) {
            abstractC3321mc.mo14688ij();
        }
        if (this.mHandler != null) {
            Message message = new Message();
            message.what = 1001;
            this.mHandler.sendMessage(message);
        }
    }

    public void setTrackingStateCallback(OnFrmeTrackingStateCallback onFrmeTrackingStateCallback) {
        this.f13884e = onFrmeTrackingStateCallback;
    }

    /* JADX INFO: renamed from: a */
    public void m12811a(Context context, int i10, int i11, NavigationType navigationType, boolean z10) {
        AbstractC3321mc c3322md;
        this.mContext = context;
        C3264kf.m14459c("AREngineManager", "setup width * height = " + i10 + " * " + i11);
        if (navigationType == NavigationType.AREngine) {
            c3322md = new C3323me((Activity) context);
        } else if (navigationType != NavigationType.ARCore) {
            return;
        } else {
            c3322md = new C3322md((Activity) context);
        }
        this.f13885f = c3322md;
        this.f13885f.m14686a(this);
        this.f13885f.mo14687ah(z10);
        HandlerThread handlerThread = new HandlerThread("AREngineManager");
        this.f13880a = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.f13880a.getLooper()) { // from class: com.baidu.ar.a.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what != 1001) {
                    return;
                }
                if (C2922a.this.mHandler != null) {
                    C2922a.this.mHandler.removeMessages(1001);
                    Message message2 = new Message();
                    message2.what = 1001;
                    C2922a.this.mHandler.sendMessageDelayed(message2, 33L);
                }
                if (C2922a.this.f13881b != null) {
                    C2922a.this.f13881b.render();
                }
                if (C2922a.this.f13883d != null) {
                    C2922a.this.f13883d.requestRender();
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public void m12812a(GLSurfaceView gLSurfaceView) {
        this.f13883d = gLSurfaceView;
    }

    /* JADX INFO: renamed from: a */
    public void m12813a(IGLRenderer iGLRenderer) {
        this.f13881b = iGLRenderer;
    }

    /* JADX INFO: renamed from: a */
    public void m12814a(Texture texture) {
        Log.d("AREngineManager", "setCameraTexture() texture.getId() = " + texture.getId());
        AbstractC3321mc abstractC3321mc = this.f13885f;
        if (abstractC3321mc != null) {
            abstractC3321mc.mo14691b(texture);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m12815a(IMarker iMarker) {
        this.f13882c = iMarker;
    }
}
