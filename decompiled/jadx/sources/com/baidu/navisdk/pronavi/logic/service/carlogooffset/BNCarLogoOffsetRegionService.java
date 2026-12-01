package com.baidu.navisdk.pronavi.logic.service.carlogooffset;

import android.graphics.PointF;
import android.view.View;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class BNCarLogoOffsetRegionService<C extends C5758a> extends RGBaseLogicService<C> implements InterfaceC5805b {

    /* JADX INFO: renamed from: q */
    private final C5804a f27811q;

    /* JADX INFO: renamed from: r */
    private final Object f27812r;

    /* JADX INFO: renamed from: s */
    private WeakReference<InterfaceC4673a0> f27813s;

    /* JADX INFO: renamed from: t */
    private WeakReference<InterfaceC4673a0> f27814t;

    /* JADX INFO: renamed from: u */
    private int f27815u;

    /* JADX INFO: renamed from: v */
    private volatile boolean f27816v;

    /* JADX INFO: renamed from: w */
    private volatile boolean f27817w;

    /* JADX INFO: renamed from: x */
    private volatile boolean f27818x;

    /* JADX INFO: renamed from: y */
    private final AbstractRunnableC7425b f27819y;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.carlogooffset.BNCarLogoOffsetRegionService$a */
    public static final class C5803a extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ BNCarLogoOffsetRegionService<C> f27820a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C f27821b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5803a(BNCarLogoOffsetRegionService<C> bNCarLogoOffsetRegionService, C c10) {
            super("updateOffsetRegionRunnable");
            this.f27820a = bNCarLogoOffsetRegionService;
            this.f27821b = c10;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            InterfaceC4673a0 interfaceC4673a0;
            View[] viewArrMo21135k;
            InterfaceC4673a0 interfaceC4673a1;
            View[] viewArrMo21135k2;
            if (((BNCarLogoOffsetRegionService) this.f27820a).f27818x) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(AbstractCallableC7422g.TAG, "updateOffsetRegionRunnable: " + ((BNCarLogoOffsetRegionService) this.f27820a).f27818x);
                    return;
                }
                return;
            }
            C7424a.m39134a((AbstractRunnableC7425b) this, 1500L);
            if (!((BNCarLogoOffsetRegionService) this.f27820a).f27816v) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(AbstractCallableC7422g.TAG, "updateOffsetRegionRunnable:  not change");
                    return;
                }
                return;
            }
            ((BNCarLogoOffsetRegionService) this.f27820a).f27811q.m28325a(this.f27821b.m28081o(), this.f27821b.m28080n());
            PointF carLogoOffsetXY = BNMapController.getInstance().getCarLogoOffsetXY();
            ArrayList<WeakReference<View>> arrayList = new ArrayList<>(16);
            ArrayList<WeakReference<View>> arrayList2 = new ArrayList<>(16);
            Object obj = ((BNCarLogoOffsetRegionService) this.f27820a).f27812r;
            BNCarLogoOffsetRegionService<C> bNCarLogoOffsetRegionService = this.f27820a;
            synchronized (obj) {
                try {
                    ((BNCarLogoOffsetRegionService) bNCarLogoOffsetRegionService).f27816v = false;
                    WeakReference weakReference = ((BNCarLogoOffsetRegionService) bNCarLogoOffsetRegionService).f27813s;
                    if (weakReference != null && (interfaceC4673a1 = (InterfaceC4673a0) weakReference.get()) != null && (viewArrMo21135k2 = interfaceC4673a1.mo21135k()) != null) {
                        for (View view : viewArrMo21135k2) {
                            if (view != null) {
                                arrayList.add(new WeakReference<>(view));
                            }
                        }
                    }
                    WeakReference weakReference2 = ((BNCarLogoOffsetRegionService) bNCarLogoOffsetRegionService).f27814t;
                    if (weakReference2 != null && (interfaceC4673a0 = (InterfaceC4673a0) weakReference2.get()) != null && (viewArrMo21135k = interfaceC4673a0.mo21135k()) != null) {
                        for (View view2 : viewArrMo21135k) {
                            if (view2 != null) {
                                arrayList2.add(new WeakReference<>(view2));
                            }
                        }
                        C20221e0 c20221e0 = C20221e0.f100007a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C5804a c5804a = ((BNCarLogoOffsetRegionService) this.f27820a).f27811q;
            float f10 = LlmConfig.TEMPERATURE_MIN;
            float f11 = carLogoOffsetXY != null ? carLogoOffsetXY.x : 0.0f;
            if (carLogoOffsetXY != null) {
                f10 = carLogoOffsetXY.y;
            }
            c5804a.m28324a(f11, f10, ((BNCarLogoOffsetRegionService) this.f27820a).f27815u, arrayList, arrayList2);
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(AbstractCallableC7422g.TAG, "updateOffsetRegionRunnable: " + carLogoOffsetXY);
            }
            if (((BNCarLogoOffsetRegionService) this.f27820a).f27811q.m28326a(BNMapController.getInstance().getCarLogoOffsetRegion())) {
                return;
            }
            BNMapController.getInstance().setCarLogoOffsetRegion(((BNCarLogoOffsetRegionService) this.f27820a).f27811q.m28323a());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNCarLogoOffsetRegionService(C c10) {
        super(c10);
        c10.getClass();
        this.f27811q = new C5804a();
        this.f27812r = new Object();
        this.f27819y = new C5803a(this, c10);
    }

    @Override // com.baidu.navisdk.pronavi.logic.service.carlogooffset.InterfaceC5805b
    /* JADX INFO: renamed from: a */
    public void mo28316a(InterfaceC4673a0 interfaceC4673a0, InterfaceC4673a0 interfaceC4673a1, int i10) {
        WeakReference<InterfaceC4673a0> weakReference;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateOffsetRegion: " + i10);
        }
        this.f27815u = i10;
        if (!m21129l().m28076c(RGFSMTable.FsmState.SimpleGuide)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateOffsetRegion cur fsm: " + m21129l().m28077k() + ' ');
                return;
            }
            return;
        }
        synchronized (this.f27812r) {
            if (interfaceC4673a0 != null) {
                try {
                    weakReference = new WeakReference<>(interfaceC4673a0);
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                weakReference = null;
            }
            this.f27813s = weakReference;
            this.f27814t = interfaceC4673a1 != null ? new WeakReference<>(interfaceC4673a1) : null;
            this.f27816v = true;
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
        if (this.f27817w) {
            return;
        }
        this.f27817w = true;
        C7424a.m39134a(this.f27819y, 200L);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f27818x = false;
        this.f27811q.m28325a(m21129l().m28081o(), m21129l().m28080n());
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        C7424a.m39130a(this.f27819y);
        this.f27818x = true;
        this.f27817w = false;
        this.f27813s = null;
        this.f27814t = null;
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNCarLogoOffsetRegionService";
    }
}
