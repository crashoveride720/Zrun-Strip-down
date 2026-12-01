package com.baidu.navisdk.pronavi.logic.service.intervalspeed;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.pronavi.data.model.C5470m;
import com.baidu.navisdk.pronavi.data.model.C5480u;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class BNIntervalSpeedService extends RGBaseLogicService {

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27909q;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.intervalspeed.BNIntervalSpeedService$a */
    public static final class C5834a extends AbstractC4584a {
        public C5834a() {
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "BNIntervalSpeedService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(getName(), "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
            }
            if (i10 == 2) {
                BNIntervalSpeedService.this.m28461y().m26516b();
            } else {
                if (i10 != 18) {
                    return;
                }
                BNIntervalSpeedService.this.m28461y().m26516b();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.intervalspeed.BNIntervalSpeedService$b */
    public static final class C5835b extends AbstractC15528u implements InterfaceC16556a<C5470m> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5758a f27911a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5835b(C5758a c5758a) {
            super(0);
            this.f27911a = c5758a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5470m invoke() {
            return (C5470m) this.f27911a.m25951b(C5470m.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNIntervalSpeedService(C5758a c5758a) {
        super(c5758a);
        c5758a.getClass();
        this.f27909q = C20228j.m95603a(new C5835b(c5758a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final C5470m m28461y() {
        return (C5470m) this.f27909q.getValue();
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        return super.mo19154a(c4323a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 == 4172) {
            int i11 = message.arg1;
            if (i11 == 0) {
                if (message.arg2 == 1) {
                    m28461y().m26516b();
                    return;
                }
                return;
            } else {
                if (i11 == 6 || i11 == 11) {
                    m28461y().m26516b();
                    return;
                }
                return;
            }
        }
        if (i10 == 4432) {
            m28461y().m26516b();
            return;
        }
        switch (i10) {
            case 4383:
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_SHOW");
                }
                m28461y().m26515a(message.arg1, message.arg2, ((C5480u) ((C5758a) m21129l()).m25951b(C5480u.class)).m26655c());
                break;
            case 4384:
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_UPDATE");
                }
                m28461y().m26514a(message.arg1, message.arg2);
                break;
            case 4385:
                EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(this.f22318g, "handleRouteGuideMsg: MSG_NAVI_TYPE_INTERVAL_CAMERA_OUT_MAP_HIDE");
                }
                m28461y().m26519e();
                break;
        }
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNIntervalSpeedService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4172, 4432, 4383, 4384, 4385};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5834a();
    }
}
