package com.baidu.navisdk.pronavi.logic.service.parkrec;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.jni.nativeif.JNIIdssControl;
import com.baidu.navisdk.jni.nativeif.JNIIdssInterface;
import com.baidu.navisdk.model.datastruct.C4873b;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.datastruct.destrec.C4888d;
import com.baidu.navisdk.model.datastruct.destrec.C4892h;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.park.C5203a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6805f;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p057b.C3582i;
import java.util.ArrayList;
import java.util.List;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes2.dex */
public final class RGParkRecService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: A */
    private final C5852a f27952A;

    /* JADX INFO: renamed from: q */
    private final C5476q f27953q;

    /* JADX INFO: renamed from: r */
    private final C5864b<C> f27954r;

    /* JADX INFO: renamed from: s */
    private boolean f27955s;

    /* JADX INFO: renamed from: t */
    private boolean f27956t;

    /* JADX INFO: renamed from: u */
    private boolean f27957u;

    /* JADX INFO: renamed from: v */
    private boolean f27958v;

    /* JADX INFO: renamed from: w */
    private boolean f27959w;

    /* JADX INFO: renamed from: x */
    private final C5855d f27960x;

    /* JADX INFO: renamed from: y */
    private final C5856e f27961y;

    /* JADX INFO: renamed from: z */
    private final C5854c f27962z;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGParkRecService$a */
    public static final class C5852a implements RGRoutePlanFunc.InterfaceC5783a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGParkRecService<C> f27963a;

        public C5852a(RGParkRecService<C> rGParkRecService) {
            this.f27963a = rGParkRecService;
        }

        @Override // com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc.InterfaceC5783a
        /* JADX INFO: renamed from: a */
        public void mo28262a() {
            C4888d c4888dM28557a;
            ((RGParkRecService) this.f27963a).f27955s = false;
            C1014a0<C5863a> c1014a0M26581g = ((RGParkRecService) this.f27963a).f27953q.m26581g();
            boolean z10 = ((RGParkRecService) this.f27963a).f27956t;
            boolean z11 = ((RGParkRecService) this.f27963a).f27957u;
            C5863a value = ((RGParkRecService) this.f27963a).f27953q.m26581g().getValue();
            if (value == null || (c4888dM28557a = value.m28557a()) == null) {
                c4888dM28557a = null;
            } else {
                RGParkRecService<C> rGParkRecService = this.f27963a;
                c4888dM28557a.m22277a((!c4888dM28557a.m22286i() || ((RGParkRecService) rGParkRecService).f27959w || ((RGParkRecService) rGParkRecService).f27956t) ? false : true);
                C20221e0 c20221e0 = C20221e0.f100007a;
            }
            c1014a0M26581g.postValue(new C5863a(false, z10, z11, c4888dM28557a));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGParkRecService$b */
    public static final class C5853b extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGParkRecService<C> f27964a;

        public C5853b(RGParkRecService<C> rGParkRecService) {
            this.f27964a = rGParkRecService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "RGParkRecService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 2 || i10 == 65) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f27964a).f22318g, "onRoutePlan " + i10 + ", " + i11 + ", " + bundle);
                }
                C7424a.m39130a(((RGParkRecService) this.f27964a).f27961y);
                ((RGParkRecService) this.f27964a).f27953q.m26579e().postValue(null);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGParkRecService$c */
    public static final class C5854c implements JNIIdssInterface.IdssResponseCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGParkRecService<C> f27965a;

        public C5854c(RGParkRecService<C> rGParkRecService) {
            this.f27965a = rGParkRecService;
        }

        @Override // com.baidu.navisdk.jni.nativeif.JNIIdssInterface.IdssResponseCallback
        public void onFail(int i10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27965a).f22318g, "requestPark --> fail! type = " + i10);
            }
        }

        @Override // com.baidu.navisdk.jni.nativeif.JNIIdssInterface.IdssResponseCallback
        public void onSuccess(int i10, byte[] bArr) {
            String strM22307f;
            RGRoutePlanFunc rGRoutePlanFunc;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                String str = ((Func) this.f27965a).f22318g;
                StringBuilder sb2 = new StringBuilder("requestPark --> success! type = ");
                sb2.append(i10);
                sb2.append(", pb size = ");
                sb2.append(bArr != null ? Integer.valueOf(bArr.length) : null);
                enumC7268i.m38122e(str, sb2.toString());
            }
            if (i10 != 3) {
                return;
            }
            C4888d c4888dM28561a = ((RGParkRecService) this.f27965a).f27954r.m28561a(bArr);
            if (enumC7268i.m38120d()) {
                String str2 = ((Func) this.f27965a).f22318g;
                StringBuilder sb3 = new StringBuilder("requestPark --> startParkRec = ");
                sb3.append(((RGParkRecService) this.f27965a).f27955s);
                sb3.append(", startParkSpaceRecOrNav = ");
                sb3.append(((RGParkRecService) this.f27965a).f27956t);
                sb3.append(", startParkSpaceNav = ");
                sb3.append(((RGParkRecService) this.f27965a).f27957u);
                sb3.append(", showStrongRecPanel = ");
                sb3.append(((RGParkRecService) this.f27965a).f27959w);
                sb3.append(", isStrongRec = ");
                sb3.append(c4888dM28561a != null ? Boolean.valueOf(c4888dM28561a.m22286i()) : null);
                sb3.append(", recParkingText = ");
                sb3.append(c4888dM28561a != null ? c4888dM28561a.m22283f() : null);
                sb3.append(", broadcastContent = ");
                sb3.append(c4888dM28561a != null ? c4888dM28561a.m22281d() : null);
                sb3.append(", tranShipLineMapGData = ");
                sb3.append(c4888dM28561a != null ? c4888dM28561a.m22285h() : null);
                sb3.append(", tranShipBubbleMapGData = ");
                sb3.append(c4888dM28561a != null ? c4888dM28561a.m22284g() : null);
                enumC7268i.m38122e(str2, sb3.toString());
                enumC7268i.m38106a(((Func) this.f27965a).f22318g, "requestPark", "allPoiList", c4888dM28561a != null ? c4888dM28561a.m22278b() : null);
                enumC7268i.m38106a(((Func) this.f27965a).f22318g, "requestPark", "allMapGDataList", c4888dM28561a != null ? c4888dM28561a.m22274a() : null);
                enumC7268i.m38106a(((Func) this.f27965a).f22318g, "requestPark", "boardList", c4888dM28561a != null ? c4888dM28561a.m22280c() : null);
            }
            boolean z10 = c4888dM28561a != null && c4888dM28561a.m22286i();
            boolean z11 = (!z10 || ((RGParkRecService) this.f27965a).f27959w || ((RGParkRecService) this.f27965a).f27956t) ? false : true;
            if (z11) {
                ((RGParkRecService) this.f27965a).f27959w = true;
            }
            if (c4888dM28561a != null) {
                c4888dM28561a.m22277a(z11);
            }
            C5863a c5863a = new C5863a(((RGParkRecService) this.f27965a).f27955s, ((RGParkRecService) this.f27965a).f27956t, ((RGParkRecService) this.f27965a).f27957u, c4888dM28561a);
            ((RGParkRecService) this.f27965a).f27953q.m26581g().postValue(c5863a);
            C4892h c4892hM28558b = c5863a.m28558b();
            if (c4892hM28558b != null) {
                RGParkRecService<C> rGParkRecService = this.f27965a;
                boolean zM34438b = C6805f.f32242a.m34438b();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) rGParkRecService).f22318g, "requestPark --> hasEnterIntelligentDest = " + zM34438b);
                }
                if (((RGParkRecService) rGParkRecService).f27956t && !zM34438b) {
                    rGParkRecService.m28517a(c4892hM28558b);
                }
                AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
                if (abstractC4922aM22466a == null) {
                    C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
                    return;
                }
                RoutePlanNode routePlanNodeM22508g = ((C4927f) abstractC4922aM22466a).m22508g();
                if (z10 || (strM22307f = c4892hM28558b.m22307f()) == null || strM22307f.length() == 0 || TextUtils.equals(routePlanNodeM22508g.getUID(), c4892hM28558b.m22307f())) {
                    return;
                }
                RoutePlanNode routePlanNode = new RoutePlanNode();
                routePlanNode.setName(c4892hM28558b.m22302c());
                routePlanNode.setUID(c4892hM28558b.m22307f());
                routePlanNode.setGeoPoint(c4892hM28558b.m22300b());
                routePlanNode.mBuildingID = c4892hM28558b.m22296a();
                routePlanNode.setFrom(1);
                routePlanNode.setNodeType(1);
                Bundle bundle = new Bundle();
                String strM22304d = c4892hM28558b.m22304d();
                if (strM22304d != null && strM22304d.length() != 0) {
                    bundle.putString("park_uid", c4892hM28558b.m22304d());
                }
                bundle.putBoolean("hide_park_btn", false);
                BNRoutePlaner.getInstance().m20503h(0);
                C6929b0.f33537E = 16;
                RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
                if (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) {
                    return;
                }
                rGRoutePlanFunc.m28235a(routePlanNode, 2, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGParkRecService$d */
    public static final class C5855d extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGParkRecService<C> f27966a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5855d(RGParkRecService<C> rGParkRecService, String str) {
            super(str);
            this.f27966a = rGParkRecService;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            if (this.f27966a.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED)) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(((Func) this.f27966a).f22318g, "requestParkRunnable --> startParkRec = " + ((RGParkRecService) this.f27966a).f27955s + ", startParkSpaceRecOrNav = " + ((RGParkRecService) this.f27966a).f27956t);
                }
                if (((RGParkRecService) this.f27966a).f27955s || ((RGParkRecService) this.f27966a).f27956t) {
                    RGRoutePlanFunc<C> rGRoutePlanFunc = (RGRoutePlanFunc) this.f27966a.m21978c("RGRoutePlanFunc");
                    if (rGRoutePlanFunc != null) {
                        ((RGParkRecService) this.f27966a).f27954r.m28562a(rGRoutePlanFunc);
                    }
                    C7424a.m39133a((AbstractRunnableC7425b) this, 10002, 60000L);
                    return;
                }
            }
            C7424a.m39130a(this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGParkRecService$e */
    public static final class C5856e extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGParkRecService<C> f27967a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5856e(RGParkRecService<C> rGParkRecService, String str) {
            super(str);
            this.f27967a = rGParkRecService;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27967a).f22318g, "requestSaveParkDataRunnable --> startParkSpaceRecOrNav = " + ((RGParkRecService) this.f27967a).f27956t);
            }
            if (!this.f27967a.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED) || !((RGParkRecService) this.f27967a).f27956t) {
                C7424a.m39130a(this);
                return;
            }
            C5203a c5203aM24616c = C5203a.m24616c(C4666b.m21091v());
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27967a).f22318g, "requestSaveParkDataRunnable --> routeSaveParkData = " + c5203aM24616c);
            }
            if (c5203aM24616c.m24633n()) {
                ((RGParkRecService) this.f27967a).f27953q.m26579e().postValue(c5203aM24616c);
                if (!((RGParkRecService) this.f27967a).f27958v) {
                    BNMapController.getInstance().setACEParkViewMode(2);
                    ((RGParkRecService) this.f27967a).f27958v = true;
                }
                C6805f c6805f = C6805f.f32242a;
                c6805f.m34435a(true);
                c6805f.m34434a(c5203aM24616c);
            }
            C7424a.m39133a((AbstractRunnableC7425b) this, 10002, 5000L);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGParkRecService(C c10) {
        super(c10);
        c10.getClass();
        C5476q c5476q = (C5476q) c10.m25951b(C5476q.class);
        this.f27953q = c5476q;
        this.f27954r = new C5864b<>(c10, c5476q);
        this.f27960x = new C5855d(this, "BNWorkerCenter::RequestParkRunnable");
        this.f27961y = new C5856e(this, "BNWorkerCenter::RequestSaveParkDataRunnable");
        this.f27962z = new C5854c(this);
        this.f27952A = new C5852a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28517a(C4892h c4892h) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "showRecommendPoi --> recommendStallNode = " + c4892h);
        }
        if (c4892h == null || TextUtils.isEmpty(c4892h.m22302c()) || c4892h.m22306e() == null) {
            return;
        }
        BNMapController.getInstance().clearLayer(8);
        BNMapController.getInstance().showLayer(8, false);
        BNMapController.getInstance().setEndNodeNameVisible(false);
        BNDynamicOverlay dynamicOverlay = BNMapController.getDynamicOverlay();
        dynamicOverlay.clear(BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE);
        C4873b c4873b = new C4873b();
        c4873b.m22042b(1621);
        c4873b.m22040a(c4892h.m22302c());
        c4873b.m22037a(c4892h.m22306e());
        ArrayList arrayList = new ArrayList();
        arrayList.add(c4873b);
        dynamicOverlay.setDataSet(BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE, (List<C4873b>) arrayList);
        dynamicOverlay.showAll(BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE);
    }

    /* JADX INFO: renamed from: e */
    private final void m28526e(Message message) {
        C4888d c4888dM28557a;
        C4888d c4888d = null;
        Integer numValueOf = message != null ? Integer.valueOf(message.what) : null;
        if (numValueOf != null && numValueOf.intValue() == 4503) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleEngineMsg --> NL_UI_MESSAGE_TYPE_INTELLIGENT_PARK!  arg1 = " + message.arg1 + ", arg2 = " + message.arg2);
            }
            if (message.arg1 == 0) {
                this.f27955s = true;
                C7424a.m39130a(this.f27960x);
                C7424a.m39131a((AbstractRunnableC7425b) this.f27960x, 10002);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 4504) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "handleEngineMsg --> NL_UI_MESSAGE_TYPE_CAR_PARK_GUIDE! arg1 = " + message.arg1 + ", arg2 = " + message.arg2);
            }
            int i10 = message.arg1;
            this.f27956t = i10 != 0;
            this.f27957u = i10 == 2;
            this.f27953q.m26576b().postValue(Boolean.valueOf(this.f27956t));
            if (this.f27956t) {
                C6805f.f32242a.m34441e();
                C7424a.m39130a(this.f27960x);
                C7424a.m39130a(this.f27961y);
                C7424a.m39131a((AbstractRunnableC7425b) this.f27960x, 10002);
                C7424a.m39131a((AbstractRunnableC7425b) this.f27961y, 10002);
                return;
            }
            C1014a0<C5863a> c1014a0M26581g = this.f27953q.m26581g();
            boolean z10 = this.f27955s;
            boolean z11 = this.f27957u;
            C5863a value = this.f27953q.m26581g().getValue();
            if (value != null && (c4888dM28557a = value.m28557a()) != null) {
                c4888dM28557a.m22277a((!c4888dM28557a.m22286i() || this.f27959w || this.f27956t) ? false : true);
                C20221e0 c20221e0 = C20221e0.f100007a;
                c4888d = c4888dM28557a;
            }
            c1014a0M26581g.postValue(new C5863a(z10, false, z11, c4888d));
            m28532y();
            C6805f.f32242a.m34443g();
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m28532y() {
        m28533z();
        this.f27958v = false;
    }

    /* JADX INFO: renamed from: z */
    private final void m28533z() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "hideRecommendPoi---");
        }
        BNMapController.getDynamicOverlay().hideAll(BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE);
        BNMapController.getInstance().setEndNodeNameVisible(true);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("handleRouteGuideMsg: onMessage ");
            sb2.append(message.what - 4096);
            sb2.append(", ");
            sb2.append(message.arg1);
            sb2.append(", ");
            sb2.append(message.arg2);
            enumC7268i.m38122e(str, sb2.toString());
        }
        m28526e(message);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "BNParkRecService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4503, 4504};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5853b(this);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        JNIIdssControl.getInstance().registerCallback(3, this.f27962z);
        RGRoutePlanFunc rGRoutePlanFunc = (RGRoutePlanFunc) m21978c("RGRoutePlanFunc");
        if (rGRoutePlanFunc != null) {
            rGRoutePlanFunc.m28228a(this.f27952A);
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        JNIIdssControl.getInstance().unRegisterCallback(3);
        RGRoutePlanFunc rGRoutePlanFunc = (RGRoutePlanFunc) m21978c("RGRoutePlanFunc");
        if (rGRoutePlanFunc != null) {
            rGRoutePlanFunc.m28250b(this.f27952A);
        }
        this.f27956t = false;
        this.f27955s = false;
        C7424a.m39130a(this.f27960x);
        C7424a.m39130a(this.f27961y);
        m28532y();
    }
}
