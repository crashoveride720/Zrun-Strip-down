package com.baidu.p055ar;

import android.text.TextUtils;
import com.baidu.p055ar.algo.ARVPASJniClient;
import com.baidu.p055ar.algo.FrameType;
import com.baidu.p055ar.algo.JNICCallJava;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.callback.ICallbackWith;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.baidu.ar.ly */
/* JADX INFO: loaded from: classes.dex */
public class C3313ly implements InterfaceC3312lx, InterfaceC3517z {

    /* JADX INFO: renamed from: DC */
    private C3128fh f15665DC;

    /* JADX INFO: renamed from: Fa */
    private C3515x f15667Fa;

    /* JADX INFO: renamed from: Fb */
    private ARVPASJniClient f15668Fb;

    /* JADX INFO: renamed from: Fc */
    private String f15669Fc;

    /* JADX INFO: renamed from: Fd */
    private boolean f15670Fd;

    /* JADX INFO: renamed from: Fe */
    private a f15671Fe;
    private int height;
    private double[] mGPSInfo;
    private int width;

    /* JADX INFO: renamed from: EG */
    private float[] f15666EG = new float[12];

    /* JADX INFO: renamed from: nF */
    private float[] f15672nF = {1200.0f, LlmConfig.TEMPERATURE_MIN, 640.0f, LlmConfig.TEMPERATURE_MIN, 1200.0f, 360.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};

    /* JADX INFO: renamed from: com.baidu.ar.ly$a */
    public interface a {
        /* JADX INFO: renamed from: p */
        void mo14651p(byte[] bArr);
    }

    public C3313ly(int i10, int i11, InterfaceC3491v interfaceC3491v) {
        this.f15667Fa = C3515x.m15236d(i10, i11);
        this.width = i10;
        this.height = i11;
        JNICCallJava.setGravityCallBack(interfaceC3491v);
        JNICCallJava.setAlgoGeneraProtobufCallBack(new InterfaceC3487u() { // from class: com.baidu.ar.ly.1
            @Override // com.baidu.p055ar.InterfaceC3487u
            /* JADX INFO: renamed from: a */
            public void mo14672a(byte[] bArr) {
                if (C3313ly.this.f15671Fe != null) {
                    C3313ly.this.f15671Fe.mo14651p(bArr);
                }
            }
        });
        JNICCallJava.setVPASsParamsTransCallback(this);
    }

    @Override // com.baidu.p055ar.InterfaceC3312lx
    /* JADX INFO: renamed from: a */
    public void mo14662a(FramePixels framePixels, ICallbackWith<C3316ma> iCallbackWith) {
        boolean z10;
        if (this.f15668Fb == null || this.f15665DC == null || TextUtils.isEmpty(this.f15669Fc) || !this.f15670Fd) {
            return;
        }
        ByteBuffer pixelsAddress = framePixels.getPixelsAddress();
        byte[] bArr = new byte[pixelsAddress.remaining()];
        pixelsAddress.get(bArr);
        if (this.f15668Fb.trackFrame(bArr, this.f15665DC.getMatrix(), System.currentTimeMillis(), FrameType.TYPE_YUV) == -1) {
            return;
        }
        int trackerPose = this.f15668Fb.getTrackerPose(this.f15666EG);
        C3516y c3516y = new C3516y();
        C3320mb c3320mb = new C3320mb(framePixels.getTimestamp());
        if (trackerPose == 0) {
            c3516y.setPose(this.f15666EG);
            z10 = true;
        } else {
            z10 = false;
        }
        c3320mb.m14683D(z10);
        c3320mb.m14684a(c3516y);
        iCallbackWith.run(new C3316ma(c3320mb));
    }

    public boolean addTrackingVPS(String str) {
        try {
            ARVPASJniClient aRVPASJniClient = this.f15668Fb;
            if (aRVPASJniClient == null) {
                return false;
            }
            return aRVPASJniClient.addTrackingVPS(str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3517z
    /* JADX INFO: renamed from: ay */
    public String mo14667ay() {
        return this.f15669Fc;
    }

    @Override // com.baidu.p055ar.InterfaceC3517z
    /* JADX INFO: renamed from: az */
    public double[] mo14668az() {
        double[] dArr = this.mGPSInfo;
        return dArr != null ? dArr : new double[]{40.019802d, 116.318888d};
    }

    /* JADX INFO: renamed from: hV */
    public void m14669hV() {
        this.f15670Fd = true;
    }

    /* JADX INFO: renamed from: if */
    public void m14670if() {
        this.f15670Fd = false;
    }

    @Override // com.baidu.p055ar.InterfaceC3312lx
    public void init() {
        this.f15668Fb = new ARVPASJniClient();
    }

    /* JADX INFO: renamed from: r */
    public void m14671r(byte[] bArr) {
        ARVPASJniClient aRVPASJniClient = this.f15668Fb;
        if (aRVPASJniClient != null) {
            aRVPASJniClient.reciveProtobufBuffer(bArr);
        }
    }

    public void releaseVPS() {
        JNICCallJava.removeAllCallback();
        m14665a((a) null);
        m14666a((InterfaceC3514w) null);
        ARVPASJniClient aRVPASJniClient = this.f15668Fb;
        if (aRVPASJniClient != null) {
            aRVPASJniClient.releaseVPS();
        }
    }

    public void resetVPSAlgo() {
        ARVPASJniClient aRVPASJniClient = this.f15668Fb;
        if (aRVPASJniClient == null) {
            return;
        }
        aRVPASJniClient.resetVPSAlgo();
    }

    public void setSession(String str) {
        this.f15669Fc = str;
    }

    public void setUserID(String str) {
        JNICCallJava.setUserID(str);
    }

    public boolean start() {
        ARVPASJniClient aRVPASJniClient = this.f15668Fb;
        if (aRVPASJniClient == null) {
            return false;
        }
        return aRVPASJniClient.start(this.width, this.height, this.f15672nF, this.f15667Fa.m15238ax());
    }

    /* JADX INFO: renamed from: a */
    public void m14664a(C3128fh c3128fh) {
        this.f15665DC = c3128fh;
    }

    /* JADX INFO: renamed from: a */
    public void m14665a(a aVar) {
        this.f15671Fe = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m14666a(InterfaceC3514w interfaceC3514w) {
        JNICCallJava.setsITransModelPointCallback(interfaceC3514w);
    }
}
