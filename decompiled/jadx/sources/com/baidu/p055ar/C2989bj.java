package com.baidu.p055ar;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.arplay.core.pixel.PixelReadListener;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelRotation;
import com.baidu.p055ar.arplay.core.pixel.PixelType;
import com.baidu.p055ar.arplay.core.renderer.IARPRenderer;
import com.baidu.p055ar.lua.LuaMsgListener;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.bj */
/* JADX INFO: loaded from: classes.dex */
class C2989bj {

    /* JADX INFO: renamed from: bs */
    private Handler f14306bs;

    /* JADX INFO: renamed from: kn */
    private List<String> f14307kn;

    /* JADX INFO: renamed from: ko */
    private LuaMsgListener f14308ko;

    /* JADX INFO: renamed from: kp */
    private C3142fu f14309kp;

    /* JADX INFO: renamed from: kq */
    private IARPRenderer f14310kq;

    /* JADX INFO: renamed from: kr */
    private PixelReadParams f14311kr;

    /* JADX INFO: renamed from: ks */
    private PixelReadListener f14312ks;

    public C2989bj(Looper looper, C3142fu c3142fu, IARPRenderer iARPRenderer) {
        if (looper == null || c3142fu == null || iARPRenderer == null) {
            C3264kf.m14458b("FrameCapture", "create FrameCapture error!!! As params NULLLLL!!!");
        }
        this.f14306bs = new Handler(looper);
        this.f14309kp = c3142fu;
        this.f14310kq = iARPRenderer;
    }

    /* JADX INFO: renamed from: a */
    private void m13166a(C3142fu c3142fu) {
        this.f14307kn = Arrays.asList("event_name");
        LuaMsgListener luaMsgListener = new LuaMsgListener() { // from class: com.baidu.ar.bj.3
            @Override // com.baidu.p055ar.lua.LuaMsgListener
            public List<String> getMsgKeyListened() {
                return C2989bj.this.f14307kn;
            }

            @Override // com.baidu.p055ar.lua.LuaMsgListener
            public void onLuaMessage(HashMap<String, Object> map) {
                PixelReadParams pixelReadParams;
                PixelRotation pixelRotation;
                if (C2989bj.this.f14310kq == null || C2989bj.this.f14311kr == null || C2989bj.this.f14312ks == null) {
                    return;
                }
                String str = (String) map.get("event_name");
                C3264kf.m14459c("FrameCapture", "createLuaCaptureListener eventName = " + str);
                if (!"capture_frame".equals(str)) {
                    if ("clear_capture".equals(str)) {
                        C2989bj.this.f14310kq.clearCaptureData();
                        return;
                    }
                    return;
                }
                C2989bj.this.f14311kr.setPreFilterID((String) map.get("filter_id"));
                if (C2989bj.this.f14311kr.getPreFilterID().equals(PixelReadParams.DEFAULT_FILTER_ID) || TextUtils.isEmpty(C2989bj.this.f14311kr.getPreFilterID())) {
                    boolean zIsFrontCamera = C2989bj.this.f14310kq.isFrontCamera();
                    C2989bj c2989bj = C2989bj.this;
                    if (zIsFrontCamera) {
                        pixelReadParams = c2989bj.f14311kr;
                        pixelRotation = PixelRotation.RotateRightFlipHorizontal;
                    } else {
                        pixelReadParams = c2989bj.f14311kr;
                        pixelRotation = PixelRotation.RotateRight;
                    }
                    pixelReadParams.setPixelRotate(pixelRotation);
                }
                C2989bj.this.f14310kq.createPixelReaderByPreFilterID(C2989bj.this.f14311kr, C2989bj.this.f14312ks);
            }
        };
        this.f14308ko = luaMsgListener;
        c3142fu.addLuaMsgListener(luaMsgListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bO */
    public void m13168bO() {
        Handler handler = this.f14306bs;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.baidu.ar.bj.2
                @Override // java.lang.Runnable
                public void run() {
                    C2989bj.this.m13173bM();
                }
            });
        }
    }

    /* JADX INFO: renamed from: j */
    private void m13172j(int i10, int i11) {
        PixelReadParams pixelReadParams = new PixelReadParams(PixelType.RGBA);
        this.f14311kr = pixelReadParams;
        pixelReadParams.setOutputWidth(i10);
        this.f14311kr.setOutputHeight(i11);
        this.f14311kr.setFrameType(PixelReadParams.FrameType.SINGLE_FRAME);
        this.f14312ks = new PixelReadListener() { // from class: com.baidu.ar.bj.1
            @Override // com.baidu.p055ar.arplay.core.pixel.PixelReadListener
            public boolean onPixelRead(FramePixels framePixels) {
                if (framePixels == null || C2989bj.this.f14310kq == null) {
                    return false;
                }
                C3264kf.m14459c("FrameCapture", "onPixelRead textureID = " + framePixels.getTextureID());
                C2989bj.this.f14310kq.setCaptureData(framePixels.getTextureID());
                C2989bj.this.m13168bO();
                return true;
            }
        };
    }

    /* JADX INFO: renamed from: bM */
    public void m13173bM() {
        PixelReadParams pixelReadParams;
        PixelReadListener pixelReadListener;
        IARPRenderer iARPRenderer = this.f14310kq;
        if (iARPRenderer == null || (pixelReadParams = this.f14311kr) == null || (pixelReadListener = this.f14312ks) == null) {
            return;
        }
        iARPRenderer.destroyPixelReaderByPreFilterID(pixelReadParams, pixelReadListener);
    }

    /* JADX INFO: renamed from: bN */
    public void m13174bN() {
        IARPRenderer iARPRenderer = this.f14310kq;
        if (iARPRenderer != null) {
            iARPRenderer.clearCaptureData();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m13175i(int i10, int i11) {
        m13172j(i10, i11);
        m13166a(this.f14309kp);
    }

    public void release() {
        LuaMsgListener luaMsgListener;
        Handler handler = this.f14306bs;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f14306bs = null;
        }
        C3142fu c3142fu = this.f14309kp;
        if (c3142fu != null && (luaMsgListener = this.f14308ko) != null) {
            c3142fu.removeLuaMsgListener(luaMsgListener);
        }
        this.f14309kp = null;
        this.f14308ko = null;
        this.f14307kn = null;
        this.f14311kr = null;
        this.f14312ks = null;
        this.f14310kq = null;
    }
}
