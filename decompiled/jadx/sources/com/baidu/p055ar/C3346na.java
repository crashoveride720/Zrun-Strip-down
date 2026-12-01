package com.baidu.p055ar;

import com.baidu.p055ar.marker.model.LocationMarkerData;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.na */
/* JADX INFO: loaded from: classes.dex */
public class C3346na extends C3327mi implements InterfaceC3347nb {

    /* JADX INFO: renamed from: Fs */
    public boolean f15779Fs;

    /* JADX INFO: renamed from: Fu */
    public boolean f15780Fu;

    /* JADX INFO: renamed from: Fw */
    public float f15781Fw;

    /* JADX INFO: renamed from: GV */
    private int f15782GV;

    /* JADX INFO: renamed from: GW */
    private int f15783GW;

    /* JADX INFO: renamed from: GX */
    public List<C3344mz> f15784GX;

    /* JADX INFO: renamed from: GY */
    public double f15785GY;

    /* JADX INFO: renamed from: GZ */
    public boolean f15786GZ;

    public C3346na(String str, int i10) {
        super(str, i10);
        this.f15782GV = 16;
        this.f15783GW = 12;
    }

    @Override // com.baidu.p055ar.InterfaceC3347nb
    /* JADX INFO: renamed from: B */
    public void mo14757B(float[] fArr) {
        this.f15724FB = fArr;
        this.f15728Fx = true;
        InterfaceC3336mr interfaceC3336mr = this.f15726FD;
        if (interfaceC3336mr != null) {
            interfaceC3336mr.mo14729a(this);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3347nb
    /* JADX INFO: renamed from: C */
    public void mo14758C(float[] fArr) {
        this.f15732FF = fArr;
        this.f15786GZ = true;
    }

    @Override // com.baidu.p055ar.InterfaceC3347nb
    /* JADX INFO: renamed from: a */
    public void mo14761a(boolean z10, String str, List<LocationMarkerData> list) {
        this.f15779Fs = z10;
        if (z10) {
            this.f15784GX = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                LocationMarkerData locationMarkerData = list.get(i10);
                C3344mz c3344mz = new C3344mz();
                c3344mz.floorId = locationMarkerData.floorId;
                c3344mz.mapTag = locationMarkerData.mapTag;
                c3344mz.buildingId = locationMarkerData.buildingId;
                C3328mj c3328mj = new C3328mj();
                double[] dArr = locationMarkerData.locationPoints;
                c3328mj.f15733FG = (float) dArr[0];
                c3328mj.f15734FH = (float) dArr[1];
                this.f15784GX.add(c3344mz);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m14762b(InterfaceC3336mr interfaceC3336mr) {
        this.f15726FD = interfaceC3336mr;
    }

    @Override // com.baidu.p055ar.InterfaceC3347nb
    /* JADX INFO: renamed from: a */
    public void mo14760a(String str, C3328mj c3328mj) {
    }

    @Override // com.baidu.p055ar.InterfaceC3347nb
    /* JADX INFO: renamed from: a */
    public void mo14759a(String str, double d10) {
        this.f15785GY = d10;
        this.f15781Fw = LlmConfig.TEMPERATURE_MIN;
        this.f15780Fu = true;
    }
}
