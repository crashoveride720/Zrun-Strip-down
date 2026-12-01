package com.baidu.navisdk.pronavi.logic.service.highway.roadname;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.p159ui.routeguide.utils.C7051c;
import com.baidu.navisdk.pronavi.data.C5445g;
import com.baidu.navisdk.pronavi.data.model.C5467j;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGHighRoadNameService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27859q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.highway.roadname.RGHighRoadNameService$a */
    public static final class C5822a extends AbstractC15528u implements InterfaceC16556a<C5467j> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C f27860a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5822a(C c10) {
            super(0);
            this.f27860a = c10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5467j invoke() {
            return (C5467j) this.f27860a.m25951b(C5467j.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGHighRoadNameService(C c10) {
        super(c10);
        c10.getClass();
        this.f27859q = C20228j.m95603a(new C5822a(c10));
    }

    /* JADX INFO: renamed from: y */
    private final C5467j m28382y() {
        return (C5467j) this.f27859q.getValue();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        if (message.what == 4537) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "MSG_NAVI_TYPE_SMART_HIGHWAY->arg1: " + message.arg1 + ", arg2:" + message.arg2 + "DebugGate.debugHighway = " + C7051c.f34346t);
            }
            if (message.arg1 != 1) {
                C5467j c5467jM28382y = m28382y();
                if (c5467jM28382y != null) {
                    c5467jM28382y.m26499a((C5445g) null);
                }
                C5467j c5467jM28382y2 = m28382y();
                if (c5467jM28382y2 != null) {
                    c5467jM28382y2.m26500a(C5467j.a.EXIT);
                    return;
                }
                return;
            }
            Bundle bundle = new Bundle();
            boolean zM20358e = BNRoutePlaner.getInstance().m20358e(bundle);
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "MSG_NAVI_TYPE_SMART_HIGHWAY->ret:" + zM20358e + ",bundle:" + bundle);
            }
            C5445g.a aVar = C5445g.f26530e;
            C5445g c5445gM26292a = aVar.m26292a(bundle);
            if (C7051c.f34346t) {
                c5445gM26292a = aVar.m26291a();
            }
            C5467j c5467jM28382y3 = m28382y();
            if (c5467jM28382y3 != null) {
                c5467jM28382y3.m26499a(c5445gM26292a);
            }
            C5467j c5467jM28382y4 = m28382y();
            if (c5467jM28382y4 != null) {
                c5467jM28382y4.m26500a(C5467j.a.ENTER);
            }
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGHighRoadNameService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4537};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
    }
}
