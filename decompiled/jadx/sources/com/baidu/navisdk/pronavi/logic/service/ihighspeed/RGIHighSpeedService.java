package com.baidu.navisdk.pronavi.logic.service.ihighspeed;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.module.ace.EnumC4950d;
import com.baidu.navisdk.pronavi.data.model.C5469l;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.platform.comapi.map.MapBundleKey;

/* JADX INFO: loaded from: classes2.dex */
public final class RGIHighSpeedService extends RGBaseLogicService {

    /* JADX INFO: renamed from: q */
    private final C5469l f27907q;

    /* JADX INFO: renamed from: r */
    private String f27908r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGIHighSpeedService(C5758a c5758a) {
        super(c5758a);
        c5758a.getClass();
        this.f27908r = "";
        this.f27907q = (C5469l) c5758a.m25951b(C5469l.class);
    }

    /* JADX INFO: renamed from: A */
    private final void m28457A() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onExitIHighSpeed, " + this.f27907q.m26510b().getValue());
        }
        C7411b.m39083r().m39086a("11.0.3.1483", "1", this.f27908r);
        C5469l.a value = this.f27907q.m26510b().getValue();
        C5469l.a aVar = C5469l.a.EXIT;
        if (value != aVar) {
            this.f27907q.m26510b().setValue(aVar);
        }
    }

    /* JADX INFO: renamed from: y */
    private final String m28458y() {
        Bundle bundle = new Bundle();
        boolean routeInfoInUniform = BNRouteGuider.getInstance().getRouteInfoInUniform(47, bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "getIHighSpeedId(), bundle = " + bundle + ", " + routeInfoInUniform);
        }
        String string = bundle.getString(MapBundleKey.MapObjKey.OBJ_BID, "");
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: z */
    private final void m28459z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onEnterIHighSpeed, " + this.f27907q.m26510b().getValue());
        }
        this.f27908r = m28458y();
        C7411b.m39083r().m39086a("11.0.3.1483", "0", this.f27908r);
        C5469l.a value = this.f27907q.m26510b().getValue();
        C5469l.a aVar = C5469l.a.ENTER;
        if (value != aVar) {
            this.f27907q.m26510b().setValue(aVar);
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        if (message.what == 4500 && message.arg2 == 2252) {
            if (message.arg1 == EnumC4950d.Area_Enter.ordinal()) {
                m28459z();
            } else if (message.arg1 == EnumC4950d.Area_Quit.ordinal()) {
                m28457A();
            }
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGIHighSpeedService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4500};
    }
}
