package com.baidu.navisdk.p159ui.routeguide.navicenter.impl;

import android.os.Message;
import com.baidu.navisdk.comapi.routeguide.InterfaceC4564c;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.module.C4929a;
import com.baidu.navisdk.module.pronavi.model.C5254j;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.impl.f */
/* JADX INFO: loaded from: classes3.dex */
public class C7016f implements InterfaceC4564c {

    /* JADX INFO: renamed from: a */
    private Long f34124a = -1L;

    /* JADX INFO: renamed from: b */
    private boolean f34125b = true;

    /* JADX INFO: renamed from: c */
    private BNavigatorLogic f34126c;

    public C7016f(BNavigatorLogic bNavigatorLogic) {
        this.f34126c = bNavigatorLogic;
    }

    @Override // com.baidu.navisdk.comapi.routeguide.InterfaceC4564c
    /* JADX INFO: renamed from: a */
    public void mo20192a(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.GPS;
        if (enumC7268i.m38114b()) {
            TipTool.onCreateToastDialog(C6784b.m34169g0().m34220c(), "来自引擎：卫星 changed, arg1=" + message.arg1);
            SDKDebugFileUtil.get(SDKDebugFileUtil.SYSLOC_FILENAME).add("From enginee: onGpsStatusChange msg.arg1=" + message.arg1);
        }
        if (enumC7268i.m38111a()) {
            enumC7268i.m38104a("From enginee: onGpsStatusChange msg.arg1= " + message.arg1);
        }
        int i10 = message.arg1;
        if (i10 == 0) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34126c.m37207v().m37228i(), false);
            C7418c.m39119a().mo39124a(this.f34126c.m37207v().m37228i(), new C7420e(2, 0), 60000L);
        } else if (i10 == 1) {
            C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f34126c.m37207v().m37228i(), false);
        }
        if (C6929b0.m36405D().m36447p()) {
            if (message.arg1 == 0) {
                if (RouteGuideParams.getRouteGuideMode() != 2) {
                    ProNaviStatItem.m38884L().m38921o();
                }
                ProNaviStatItem.m38884L().m38898G();
            } else {
                ProNaviStatItem.m38884L().m38924r();
            }
        }
        m37285a(message.arg1 == 0);
        int i11 = message.arg1;
        if (i11 == 0 || i11 == 1) {
            C6929b0.m36405D().m36440i(message.arg1 == 1);
            if (C6828x.m34987a().m35145A0()) {
                C6828x.m34987a().m35332o1();
                C6828x.m34987a().m35370z1();
            }
            C6828x.m34987a().m35146A1();
            C4929a.m22560i().m22573a(message.arg1 == 1);
            if (C6929b0.m36405D().m36447p()) {
                C5254j.m24998g().f25684g = true;
            } else {
                C5254j.m24998g().f25684g = false;
            }
            C6851a.m35113X1().m35188O1();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37285a(boolean z10) {
        if (this.f34124a.longValue() <= 0) {
            this.f34124a = Long.valueOf(System.currentTimeMillis());
            this.f34125b = z10;
            return;
        }
        boolean z11 = this.f34125b;
        if (z11 == z10) {
            return;
        }
        if (z11) {
            int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.f34124a.longValue()) / 1000);
            if (iCurrentTimeMillis <= 0) {
                iCurrentTimeMillis = 1;
            }
            if (RouteGuideParams.getRouteGuideMode() == 2) {
                C7411b.m39083r().m39087a("8.3.2", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, iCurrentTimeMillis + "", "");
            } else {
                C7411b.m39083r().m39087a("8.3.2", "1", iCurrentTimeMillis + "", "");
            }
            LogUtil.m37974e("gpsStatusChangeStatics lost times:", iCurrentTimeMillis + "");
        } else {
            this.f34124a = Long.valueOf(System.currentTimeMillis());
        }
        this.f34125b = z10;
    }
}
