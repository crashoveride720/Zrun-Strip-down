package com.baidu.nplatform.comapi.map.gesture.opt;

import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import com.baidu.nplatform.comapi.map.gesture.C7534a;
import com.baidu.nplatform.comapi.map.gesture.detector.C7538b;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.gesture.opt.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7541c extends AbstractC7539a {

    /* JADX INFO: renamed from: b */
    private int f36278b;

    public C7541c(ViewOnKeyListenerC7547l viewOnKeyListenerC7547l) {
        super(viewOnKeyListenerC7547l);
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.opt.AbstractC7539a
    /* JADX INFO: renamed from: a */
    public void mo39980a(C7538b c7538b) {
        int i10 = this.f36271a.getMapStatus().f36058c;
        int i11 = this.f36278b;
        if (i10 > i11) {
            LogUtil.m37974e("MapGesture", "OverLookOpt: finish event UP");
            C4591b.m20535f().m20553d("sst");
        } else if (i10 < i11) {
            LogUtil.m37974e("MapGesture", "OverLookOpt: finish event DOWN");
            C4591b.m20535f().m20553d("sxt");
        }
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.opt.AbstractC7539a
    /* JADX INFO: renamed from: b */
    public void mo39981b(C7538b c7538b) {
        this.f36278b = this.f36271a.getMapStatus().f36058c;
    }

    @Override // com.baidu.nplatform.comapi.map.gesture.opt.AbstractC7539a
    /* JADX INFO: renamed from: c */
    public void mo39982c(C7538b c7538b) {
        C7534a.a aVar = c7538b.f36265b;
        C7534a.a aVar2 = c7538b.f36266c;
        C7504b mapStatus = this.f36271a.getMapStatus();
        double d10 = aVar2.f36243a.f36246b - aVar.f36243a.f36246b;
        double d11 = aVar2.f36244b.f36246b - aVar.f36244b.f36246b;
        double d12 = d10 * d11;
        if (d12 > 0.0d) {
            m39986a(d10, mapStatus);
        } else if (d12 == 0.0d) {
            if (d10 != 0.0d) {
                m39986a(d10, mapStatus);
            } else if (d11 != 0.0d) {
                m39986a(d11, mapStatus);
            }
        } else if (Math.abs(d10) > Math.abs(d11)) {
            m39986a(d10, mapStatus);
        } else {
            m39986a(d11, mapStatus);
        }
        int i10 = mapStatus.f36058c;
        if (i10 > 0) {
            mapStatus.f36058c = 0;
        } else if (i10 < -45) {
            mapStatus.f36058c = -45;
        }
        this.f36271a.m40045a(mapStatus, ViewOnKeyListenerC7547l.b.eAnimationNone);
    }

    /* JADX INFO: renamed from: a */
    private void m39986a(double d10, C7504b c7504b) {
        if (d10 > 0.0d) {
            c7504b.f36058c -= 4;
        } else {
            c7504b.f36058c = (int) (((double) c7504b.f36058c) + 2.0d);
        }
    }
}
