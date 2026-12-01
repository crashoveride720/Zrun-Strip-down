package com.baidu.p055ar;

import android.content.Context;
import com.baidu.p055ar.arplay.core.pixel.FramePixels;
import com.baidu.p055ar.arplay.core.pixel.PixelReadParams;
import com.baidu.p055ar.arplay.core.pixel.PixelType;
import com.baidu.p055ar.camera.CameraManager;

/* JADX INFO: renamed from: com.baidu.ar.ng */
/* JADX INFO: loaded from: classes.dex */
public class C3352ng extends AbstractC3064di {

    /* JADX INFO: renamed from: Hl */
    private int f15797Hl = 1280;

    /* JADX INFO: renamed from: Hm */
    private int f15798Hm = CameraManager.DEFAULTHEIGHT;

    /* JADX INFO: renamed from: Hn */
    private InterfaceC3334mp f15799Hn;

    /* JADX INFO: renamed from: Ho */
    private long f15800Ho;

    public C3352ng(Context context, int i10, int i11) {
        PixelReadParams pixelReadParams = new PixelReadParams(PixelType.NV21);
        this.f14645oW = pixelReadParams;
        pixelReadParams.setOutputWidth(i10);
        this.f14645oW.setOutputHeight(i11);
        if (this.f15799Hn == null) {
            Object objM14520cq = C3276kr.m14520cq("com.baidu.ar.maprecord.NavigationRecoderController");
            if (objM14520cq instanceof InterfaceC3334mp) {
                InterfaceC3334mp interfaceC3334mp = (InterfaceC3334mp) objM14520cq;
                this.f15799Hn = interfaceC3334mp;
                interfaceC3334mp.m14719a(context, i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public void m14775D(float[] fArr) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.m14726x(fArr);
        }
    }

    /* JADX INFO: renamed from: E */
    public void m14776E(float[] fArr) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.m14727y(fArr);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: a */
    public boolean mo13337a(FramePixels framePixels) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp == null) {
            return false;
        }
        this.f15800Ho++;
        interfaceC3334mp.m14725s(framePixels.getPixelData());
        return false;
    }

    /* JADX INFO: renamed from: cA */
    public void m14777cA(String str) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.m14723cy(str);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cB */
    public void mo13338cB() {
    }

    @Override // com.baidu.p055ar.AbstractC3064di
    /* JADX INFO: renamed from: cC */
    public void mo13339cC() {
    }

    /* JADX INFO: renamed from: d */
    public void m14778d(float[] fArr, int i10) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.m14722c(fArr, i10);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3068dj
    public String getName() {
        return "NavigationRecoderDetector";
    }

    public void pause() {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.stopRecord();
            this.f15799Hn = null;
        }
    }

    public void updateHeading(float f10, float f11) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.m14721b(f10, f11);
        }
    }

    public void updateLocation(float[] fArr, int i10, boolean z10) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.m14720a(fArr, i10, z10);
        }
    }

    public void updateMeters(float f10) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.m14724h(f10);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m14779z(float[] fArr) {
        InterfaceC3334mp interfaceC3334mp = this.f15799Hn;
        if (interfaceC3334mp != null) {
            interfaceC3334mp.m14728z(fArr);
        }
    }
}
