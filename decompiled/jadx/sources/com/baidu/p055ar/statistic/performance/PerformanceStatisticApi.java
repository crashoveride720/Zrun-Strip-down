package com.baidu.p055ar.statistic.performance;

import android.os.SystemClock;
import com.baidu.p055ar.C3233jb;
import com.baidu.p055ar.C3268kj;
import com.baidu.p055ar.InterfaceC3219io;
import com.baidu.p055ar.bean.ARConfig;
import com.baidu.p055ar.statistic.StatisticApi;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class PerformanceStatisticApi implements InterfaceC3219io {

    /* JADX INFO: renamed from: zE */
    private C3233jb.a f16130zE;

    /* JADX INFO: renamed from: zB */
    private int f16127zB = 0;

    /* JADX INFO: renamed from: zC */
    private boolean f16128zC = false;

    /* JADX INFO: renamed from: zD */
    private C3233jb f16129zD = new C3233jb();

    /* JADX INFO: renamed from: zF */
    private C3268kj.a f16131zF = new C3268kj.a();

    /* JADX INFO: renamed from: ge */
    private void m15154ge() {
        if (this.f16130zE == null) {
            C3233jb.a aVar = new C3233jb.a();
            this.f16130zE = aVar;
            int i10 = this.f16127zB + 1;
            this.f16127zB = i10;
            aVar.f15315zM = i10;
            this.f16129zD.f15314zL.add(aVar);
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3219io
    public void onFrameIn() {
        try {
            if (this.f16128zC) {
                m15154ge();
                this.f16130zE.f15316zN = SystemClock.elapsedRealtime();
            }
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.baidu.p055ar.InterfaceC3219io
    public void onFrameOut() {
        try {
            if (this.f16128zC) {
                m15154ge();
                this.f16130zE.f15317zO = SystemClock.elapsedRealtime();
                if (this.f16127zB >= 3) {
                    C3233jb c3233jb = this.f16129zD;
                    C3268kj.a aVar = this.f16131zF;
                    c3233jb.f15311zI = aVar.f15561zI;
                    c3233jb.f15310zH = aVar.f15560zH;
                    c3233jb.f15312zJ = aVar.f15562zJ;
                    c3233jb.f15313zK = aVar.f15563zK;
                    c3233jb.f15309zG = ARConfig.getARKey();
                    StatisticApi.onPerformance("performance_summary", this.f16129zD.m14234gf());
                    this.f16129zD.m14235gg();
                    this.f16127zB = 0;
                    this.f16128zC = false;
                }
                this.f16130zE = null;
            }
            if (!this.f16128zC && StatisticApi.isAllowPerformanceEvent("performance_summary") && new Random().nextInt(20) == 1) {
                this.f16128zC = true;
            }
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }

    public void recordAlgoTimeCost(String str, String str2, long j10, int i10) {
        try {
            if (this.f16128zC) {
                m15154ge();
                C3233jb.a.C21506a c21506a = new C3233jb.a.C21506a();
                c21506a.name = str;
                c21506a.f15319zQ = str2;
                c21506a.f15320zR = j10;
                c21506a.count = i10;
                this.f16130zE.f15318zP.add(c21506a);
            }
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }

    public void switchCase(String str) {
        try {
            this.f16129zD.f15309zG = str;
        } catch (RuntimeException e10) {
            e10.printStackTrace();
        }
    }
}
