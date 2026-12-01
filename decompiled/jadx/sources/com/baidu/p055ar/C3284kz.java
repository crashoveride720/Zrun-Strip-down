package com.baidu.p055ar;

import com.baidu.p055ar.slam.TrackModel;
import com.baidu.p055ar.statistic.StatisticApi;
import com.baidu.p055ar.statistic.StatisticConstants;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.ar.kz */
/* JADX INFO: loaded from: classes.dex */
public class C3284kz {

    /* JADX INFO: renamed from: DF */
    private InterfaceC3301lm f15578DF;

    /* JADX INFO: renamed from: DG */
    private InterfaceC3300ll f15579DG;

    /* JADX INFO: renamed from: DH */
    private C3291lf f15580DH;

    /* JADX INFO: renamed from: DJ */
    private volatile boolean f15582DJ;

    /* JADX INFO: renamed from: DI */
    private volatile boolean f15581DI = false;

    /* JADX INFO: renamed from: DK */
    private volatile boolean f15583DK = false;

    public C3284kz(InterfaceC3301lm interfaceC3301lm, C3287lb c3287lb, InterfaceC3288lc interfaceC3288lc, C3291lf c3291lf) {
        this.f15582DJ = true;
        this.f15578DF = interfaceC3301lm;
        this.f15580DH = c3291lf;
        if (c3287lb != null) {
            this.f15582DJ = c3287lb.m14582hL();
        }
        this.f15579DG = m14559a(c3287lb, interfaceC3288lc);
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC3300ll m14559a(C3287lb c3287lb, InterfaceC3288lc interfaceC3288lc) {
        if (c3287lb == null) {
            InterfaceC3301lm interfaceC3301lm = this.f15578DF;
            C3291lf c3291lf = this.f15580DH;
            return new C3298lj(interfaceC3301lm, c3291lf.f15600DY, c3291lf.f15601DZ);
        }
        if (c3287lb.m14578hH() == 1) {
            InterfaceC3301lm interfaceC3301lm2 = this.f15578DF;
            C3291lf c3291lf2 = this.f15580DH;
            C3303lo c3303lo = new C3303lo(interfaceC3301lm2, c3287lb, c3291lf2.f15600DY, c3291lf2.f15601DZ);
            c3303lo.m14612a(interfaceC3288lc);
            return c3303lo;
        }
        if (c3287lb.m14578hH() != 0) {
            return null;
        }
        InterfaceC3301lm interfaceC3301lm3 = this.f15578DF;
        C3291lf c3291lf3 = this.f15580DH;
        return new C3302ln(interfaceC3301lm3, c3287lb, c3291lf3.f15600DY, c3291lf3.f15601DZ);
    }

    /* JADX INFO: renamed from: af */
    public void m14563af(boolean z10) {
        this.f15583DK = z10;
    }

    /* JADX INFO: renamed from: c */
    public void m14564c(float f10, float f11, float f12) {
        C3299lk c3299lk = new C3299lk();
        c3299lk.f15618x = f10;
        c3299lk.f15619y = f11;
        c3299lk.f15616Eh = f12;
        c3299lk.type = 2;
        m14562a(c3299lk);
    }

    public void release() {
        InterfaceC3301lm interfaceC3301lm = this.f15578DF;
        if (interfaceC3301lm != null) {
            interfaceC3301lm.release();
            this.f15578DF = null;
        }
        this.f15579DG = null;
    }

    public void start() {
        this.f15582DJ = true;
    }

    /* JADX INFO: renamed from: a */
    public void m14561a(C3293lh c3293lh, float[] fArr) {
        float[] fArrM14560a;
        if (!this.f15582DJ || this.f15583DK) {
            return;
        }
        C3294li c3294liM14596hN = c3293lh.m14596hN();
        if (this.f15581DI) {
            if (c3294liM14596hN == null || (fArrM14560a = m14560a(c3294liM14596hN)) == null || fArrM14560a.length <= 0) {
                return;
            }
            this.f15578DF.mo14610j(fArrM14560a);
            return;
        }
        InterfaceC3300ll interfaceC3300ll = this.f15579DG;
        if (interfaceC3300ll != null) {
            this.f15581DI = interfaceC3300ll.mo14601i(fArr);
            if (this.f15581DI) {
                this.f15578DF.mo14609hS();
                StatisticApi.onEvent(StatisticConstants.SLAM_TRACK_ON);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m14562a(C3299lk c3299lk) {
        this.f15578DF.mo14603a(c3299lk);
    }

    /* JADX INFO: renamed from: a */
    private float[] m14560a(C3294li c3294li) {
        ArrayList<TrackModel> arrayListM14600hO = c3294li.m14600hO();
        return (arrayListM14600hO == null || arrayListM14600hO.isEmpty()) ? new float[0] : arrayListM14600hO.get(0).getPose();
    }
}
