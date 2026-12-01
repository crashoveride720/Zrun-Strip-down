package com.baidu.navisdk.pronavi.logic.service.parkrec;

import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a;
import com.baidu.navisdk.comapi.routeplan.p126v2.C4587d;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.framework.func.Func;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.asr.C4977g;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6806g;
import com.baidu.navisdk.p159ui.routeguide.control.C6815k;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6813d;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6922w;
import com.baidu.navisdk.p159ui.routeguide.model.C6951v;
import com.baidu.navisdk.pronavi.data.model.C5476q;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7270j;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.C7325a;
import com.baidu.navisdk.util.http.C7326b;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p057b.C3582i;
import com.umeng.analytics.pro.C11869f;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSmartSpaceParkService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final C5476q f27968q;

    /* JADX INFO: renamed from: r */
    private boolean f27969r;

    /* JADX INFO: renamed from: s */
    private C6951v f27970s;

    /* JADX INFO: renamed from: t */
    private String f27971t;

    /* JADX INFO: renamed from: u */
    private int f27972u;

    /* JADX INFO: renamed from: v */
    private boolean f27973v;

    /* JADX INFO: renamed from: w */
    private int f27974w;

    /* JADX INFO: renamed from: x */
    private int f27975x;

    /* JADX INFO: renamed from: y */
    private final C5862f f27976y;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGSmartSpaceParkService$a */
    public static final class C5857a extends AbstractC4584a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGSmartSpaceParkService<C> f27977a;

        public C5857a(RGSmartSpaceParkService<C> rGSmartSpaceParkService) {
            this.f27977a = rGSmartSpaceParkService;
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public String getName() {
            return "RGSmartSpaceParkService";
        }

        @Override // com.baidu.navisdk.comapi.routeplan.p126v2.AbstractC4584a
        public void onRoutePlan(int i10, int i11, C4587d c4587d, Bundle bundle) {
            if (i10 == 2 || i10 == 65) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    String str = ((Func) this.f27977a).f22318g;
                    StringBuilder sb2 = new StringBuilder("onRoutePlan resultType = ");
                    sb2.append(i10);
                    sb2.append(", mCurRemainStallModel = ");
                    C6951v c6951v = ((RGSmartSpaceParkService) this.f27977a).f27970s;
                    sb2.append(c6951v != null ? c6951v.toString() : null);
                    enumC7268i.m38122e(str, sb2.toString());
                }
                this.f27977a.m28554y();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGSmartSpaceParkService$b */
    public static final class C5858b extends AbstractRunnableC7425b {
        public C5858b() {
            super("hideRemainStallCard");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6815k.m34664g().m34669b(ARPMessageType.MSG_TYPE_MUSIC_RESET);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGSmartSpaceParkService$c */
    public static final class C5859c extends AbstractRunnableC7425b {
        public C5859c() {
            super("hideRemainStallCard2");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6815k.m34664g().m34669b(ARPMessageType.MSG_TYPE_MUSIC_RESET);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGSmartSpaceParkService$d */
    public static final class C5860d extends AbstractRunnableC7425b {
        public C5860d() {
            super("hideRemainStallCard3");
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            C6815k.m34664g().m34669b(ARPMessageType.MSG_TYPE_MUSIC_RESET);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGSmartSpaceParkService$f */
    public static final class C5862f extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGSmartSpaceParkService<C> f27980a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5862f(RGSmartSpaceParkService<C> rGSmartSpaceParkService, String str) {
            super(str);
            this.f27980a = rGSmartSpaceParkService;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            boolean zM38147a = C7270j.m38147a(((RGSmartSpaceParkService) this.f27980a).f27972u);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27980a).f22318g, "requestRemainStallRunnable --> currentState = " + this.f27980a.getLifecycle().mo5294b() + ", isLoop = " + ((RGSmartSpaceParkService) this.f27980a).f27973v + ", endNodeUid = " + ((RGSmartSpaceParkService) this.f27980a).f27971t + ", isICarPark = " + zM38147a);
            }
            if (!this.f27980a.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.CREATED) || !((RGSmartSpaceParkService) this.f27980a).f27973v || TextUtils.isEmpty(((RGSmartSpaceParkService) this.f27980a).f27971t) || !zM38147a) {
                C7424a.m39130a(this);
                return;
            }
            RGSmartSpaceParkService<C> rGSmartSpaceParkService = this.f27980a;
            String str = ((RGSmartSpaceParkService) rGSmartSpaceParkService).f27971t;
            str.getClass();
            rGSmartSpaceParkService.m28548d(str);
            C7424a.m39133a(this, 10001, ((RGSmartSpaceParkService) this.f27980a).f27975x);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSmartSpaceParkService(C c10) {
        super(c10);
        c10.getClass();
        this.f27968q = (C5476q) c10.m25951b(C5476q.class);
        this.f27974w = BNDynamicOverlay.Key.ACE_RECOMMEND_STALL_BUBBLE;
        this.f27975x = 180000;
        this.f27976y = new C5862f(this, "BNWorkerCenter::requestRemainStallRunnable");
    }

    /* JADX INFO: renamed from: A */
    private final void m28534A() {
        this.f27968q.m26580f().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.parkrec.c
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGSmartSpaceParkService.m28539a(this.f27986a, (Boolean) obj);
            }
        });
        C6813d.m34556K().m34627g().observe(this, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.logic.service.parkrec.d
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                RGSmartSpaceParkService.m28544b(this.f27987a, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: B */
    private final void m28535B() {
        String string;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            String str = this.f22318g;
            StringBuilder sb2 = new StringBuilder("showRemainStallCard mCurRemainStallModel = ");
            C6951v c6951v = this.f27970s;
            sb2.append(c6951v != null ? c6951v.toString() : null);
            enumC7268i.m38122e(str, sb2.toString());
        }
        C6951v c6951v2 = this.f27970s;
        if (c6951v2 != null && !c6951v2.m36828f()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "showRemainStallCard->当前终点不支持停车位导航");
                return;
            }
            return;
        }
        C6951v c6951v3 = this.f27970s;
        if ((c6951v3 != null ? c6951v3.m36824b() : null) != null) {
            C6951v c6951v4 = this.f27970s;
            List<C6951v.a> listM36824b = c6951v4 != null ? c6951v4.m36824b() : null;
            listM36824b.getClass();
            if (listM36824b.isEmpty()) {
                return;
            }
            boolean zM34488e = C6806g.f32247a.m34488e();
            C6951v c6951v5 = this.f27970s;
            if (zM34488e) {
                StringBuilder sb3 = new StringBuilder("已为您查询到剩余空闲超级充电桩");
                c6951v5.getClass();
                sb3.append(c6951v5.m36827e());
                sb3.append((char) 20010);
                string = sb3.toString();
            } else {
                StringBuilder sb4 = new StringBuilder("已为您查询，终点空车位剩余");
                c6951v5.getClass();
                sb4.append(c6951v5.m36827e());
                sb4.append((char) 20010);
                string = sb4.toString();
            }
            TTSPlayerControl.playTTS(string, 1);
            C6922w c6922w = new C6922w();
            c6922w.m36334a(this.f27970s);
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v != null) {
                c5978bM34245v.m29104a(false);
            }
            C6815k.m34664g().m34667a(c6922w);
        }
    }

    /* JADX INFO: renamed from: C */
    private final void m28536C() {
        this.f27973v = false;
        C7424a.m39130a(this.f27976y);
    }

    /* JADX INFO: renamed from: D */
    private final void m28537D() {
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return;
        }
        RoutePlanNode routePlanNodeM22508g = ((C4927f) abstractC4922aM22466a).m22508g();
        if (routePlanNodeM22508g != null) {
            this.f27971t = routePlanNodeM22508g.getUID();
            this.f27972u = routePlanNodeM22508g.mParkType;
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "updateEndNodeInfo endNodeUid = " + this.f27971t + ", mParkType = " + this.f27972u);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28542a(String str, boolean z10) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(str);
            if (jSONObject2.getInt("errno") != 0 || (jSONObject = jSONObject2.getJSONObject("data")) == null) {
                return;
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("parking_info");
            if (jSONObject3 == null) {
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(this.f22318g, "handleRemainStallResponse-> parkingInfo is null");
                }
                m28555z();
                return;
            }
            C6951v c6951v = new C6951v();
            c6951v.m36822a(jSONObject3, z10);
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "handleRemainStallResponse-> RemainStall = " + c6951v);
            }
            this.f27970s = c6951v;
            if (!c6951v.m36828f()) {
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(this.f22318g, "handleRemainStallResponse-> 当前终点不支持智能停车位导航");
                }
                m28536C();
                return;
            }
            c6951v.m36823a(true);
            if (c6951v.m36825c() != C6951v.f33818l.m36838a()) {
                this.f27968q.m26578d().postValue(c6951v);
                return;
            }
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "hide by DYNAMIC_CLOSED");
            }
            m28555z();
        } catch (Exception e10) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38117c()) {
                e10.printStackTrace();
                enumC7268i3.m38116c(this.f22318g, "handleRemainStallResponse-> exception! e = " + e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m28544b(RGSmartSpaceParkService rGSmartSpaceParkService, Boolean bool) {
        rGSmartSpaceParkService.getClass();
        if (C15526s.m79938b(bool, Boolean.TRUE)) {
            rGSmartSpaceParkService.m28536C();
            C7424a.m39137c(new C5860d());
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m28546c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onEtaInfoUpdate hasRequestRemainStallData = " + this.f27969r + ", remainTime = " + i10);
        }
        boolean zM34175E = C6784b.m34169g0().m34175E();
        boolean zM22784a = C4977g.m22784a();
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onEtaInfoUpdate isFromCarLink = " + zM34175E + ", isOffLineMode = " + zM22784a);
        }
        if (zM34175E || zM22784a || this.f27969r || i10 > this.f27974w) {
            return;
        }
        this.f27969r = true;
        m28537D();
        boolean zM38147a = C7270j.m38147a(this.f27972u);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "onEtaInfoUpdate isICarPark = " + zM38147a);
        }
        if (TextUtils.isEmpty(this.f27971t) || !zM38147a) {
            return;
        }
        this.f27973v = true;
        C7424a.m39130a(this.f27976y);
        C7424a.m39131a((AbstractRunnableC7425b) this.f27976y, 10001);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m28548d(String str) {
        HashMap<String, String> mapM38524a = C7325a.m38524a();
        mapM38524a.getClass();
        Bundle bundle = new Bundle();
        BNRoutePlaner.getInstance().m20357d(bundle);
        String string = bundle.getString(C11869f.f67403aC);
        if (!TextUtils.isEmpty(string)) {
            string.getClass();
            mapM38524a.put("sessionid", string);
        }
        boolean zM34488e = C6806g.f32247a.m34488e();
        String str2 = zM34488e ? "navi_newenergy" : "navi_epilogue";
        mapM38524a.put("uid", str);
        mapM38524a.put("source", str2);
        String strM21059g = C4666b.m21059g();
        if (!TextUtils.isEmpty(strM21059g)) {
            strM21059g.getClass();
            mapM38524a.put("bduss", strM21059g);
        }
        String strM38534b = C7326b.m38528d().m38534b("BNNavigationInformationBoard");
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "requestRemainStall->url:" + strM38534b);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "requestRemainStall->params:" + mapM38524a);
        }
        C7328b.m38537a().mo18692a(strM38534b, mapM38524a, new C5861e(this, zM34488e), null);
    }

    /* JADX INFO: renamed from: e */
    private final void m28550e(Message message) {
        Integer numValueOf = message != null ? Integer.valueOf(message.what) : null;
        if (numValueOf != null && numValueOf.intValue() == 4107) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleEngineMsg --> MSG_NAVI_REMAIN_INFO_UPDATE  arg1 = " + message.arg1 + ", arg2 = " + message + ".arg2");
            }
            m28546c(message.arg2);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 4432) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "handleEngineMsg --> MSG_NAVI_Type_DrivingRouteChange arg1 = " + message.arg1 + ", arg2 = " + message + ".arg2");
            }
            m28554y();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 4172) {
            int i10 = message.arg1;
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(this.f22318g, "handleEngineMsg --> MSG_NAVI_CHECK_OTHER_ROUTE!  subType = " + i10 + ", arg2 = " + message + ".arg2");
            }
            if (i10 == 0) {
                if (message.arg2 == 1) {
                    m28554y();
                }
            } else if (i10 == 6 || i10 == 11) {
                m28554y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    /* JADX INFO: renamed from: y */
    public final void m28554y() {
        boolean z10;
        C6951v c6951v = this.f27970s;
        if (c6951v != null) {
            z10 = c6951v.m36828f();
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "handleRouteChange isSupportSmartParkingNavi = " + z10);
        }
        m28537D();
        if (C7270j.m38149b(this.f27972u)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handleRouteChange 当前终点为智能停车位");
            }
        } else {
            this.f27969r = false;
            m28536C();
            if (z10) {
                m28555z();
                C7424a.m39137c(new C5858b());
            }
        }
    }

    /* JADX INFO: renamed from: z */
    private final void m28555z() {
        m28536C();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g + ':', "hideParkingTipPanel");
        }
        this.f27968q.m26578d().postValue(null);
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGSmartSpaceParkService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4107, 4172, 4432};
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: v */
    public AbstractC4584a mo27654v() {
        return new C5857a(this);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.RGSmartSpaceParkService$e */
    public static final class C5861e extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGSmartSpaceParkService<C> f27978a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f27979b;

        public C5861e(RGSmartSpaceParkService<C> rGSmartSpaceParkService, boolean z10) {
            this.f27978a = rGSmartSpaceParkService;
            this.f27979b = z10;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                String str2 = ((Func) this.f27978a).f22318g;
                StringBuilder sb2 = new StringBuilder("requestRemainStall->onFailure, statusCode=");
                sb2.append(i10);
                sb2.append(", responseString=");
                sb2.append(str);
                sb2.append(", \n");
                sb2.append(th2 != null ? th2.toString() : null);
                enumC7268i.m38122e(str2, sb2.toString());
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(((Func) this.f27978a).f22318g, "requestRemainStall-> onSuccess! responseString = " + str + ", isTesla = " + this.f27979b);
            }
            this.f27978a.m28542a(str, this.f27979b);
        }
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
        m28550e(message);
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: d */
    public void mo19426d() {
        super.mo19426d();
        this.f27974w = C5044f.m23195c().f24109U.f24215a;
        this.f27975x = C5044f.m23195c().f24109U.f24216b * 1000;
        m28534A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m28539a(RGSmartSpaceParkService rGSmartSpaceParkService, Boolean bool) {
        rGSmartSpaceParkService.getClass();
        bool.getClass();
        if (bool.booleanValue()) {
            rGSmartSpaceParkService.m28535B();
        } else {
            C7424a.m39137c(new C5859c());
        }
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService, com.baidu.navisdk.pageframe.logic.BNLogicService, com.baidu.navisdk.logicframe.LogicService, com.baidu.navisdk.framework.func.BaseFunc
    /* JADX INFO: renamed from: e */
    public void mo19427e() {
        super.mo19427e();
        this.f27969r = false;
        this.f27971t = null;
        this.f27970s = null;
        this.f27972u = 0;
        m28536C();
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() == 10001) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (!enumC7268i.m38120d()) {
                return null;
            }
            enumC7268i.m38122e(this.f22318g, "execute SHOW_BOTTOM_REMAIN_STALL_CARD");
            return null;
        }
        return super.mo19154a(c4323a);
    }
}
