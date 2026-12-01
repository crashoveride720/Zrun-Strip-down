package com.baidu.navisdk.pronavi.logic.service.multiroute;

import android.os.Bundle;
import android.os.Message;
import com.baidu.navisdk.apicenter.C4323a;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.pronavi.data.C5442d;
import com.baidu.navisdk.pronavi.data.model.multiroute.C5471a;
import com.baidu.navisdk.pronavi.data.model.multiroute.C5472b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: loaded from: classes2.dex */
public final class RGMultiRouteService<C extends C5758a> extends RGBaseLogicService<C> {

    /* JADX INFO: renamed from: q */
    private final InterfaceC20227i f27920q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC20227i f27921r;

    /* JADX INFO: renamed from: s */
    private final AbstractRunnableC7425b f27922s;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.multiroute.RGMultiRouteService$a */
    public static final class C5839a extends AbstractC15528u implements InterfaceC16556a<C5471a> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C f27923a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5839a(C c10) {
            super(0);
            this.f27923a = c10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5471a invoke() {
            return (C5471a) this.f27923a.m25951b(C5471a.class);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.multiroute.RGMultiRouteService$b */
    public static final class C5840b extends AbstractC15528u implements InterfaceC16556a<C5472b> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C f27924a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5840b(C c10) {
            super(0);
            this.f27924a = c10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C5472b invoke() {
            return (C5472b) this.f27924a.m25951b(C5472b.class);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.multiroute.RGMultiRouteService$c */
    public static final class C5841c extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ RGMultiRouteService<C> f27925a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5841c(RGMultiRouteService<C> rGMultiRouteService, String str) {
            super(str);
            this.f27925a = rGMultiRouteService;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            this.f27925a.m28482y().m26529b(0);
            Bundle bundle = new Bundle();
            JNIGuidanceControl.getInstance().getRouteInfoInUniform(49, 0, bundle);
            this.f27925a.m28478a(bundle);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGMultiRouteService(C c10) {
        super(c10);
        c10.getClass();
        this.f27920q = C20228j.m95603a(new C5839a(c10));
        this.f27921r = C20228j.m95603a(new C5840b(c10));
        this.f27922s = new C5841c(this, "BNWorkerCenterrequestStateInfo");
    }

    /* JADX INFO: renamed from: A */
    private final void m28473A() {
        m28482y().m26529b(0);
        m28482y().m26527a(false);
        m28482y().m26526a("全览");
        m28482y().m26525a(0);
    }

    /* JADX INFO: renamed from: B */
    private final void m28474B() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateStateData");
        }
        C7424a.m39133a(this.f27922s, 10001, 5000L);
    }

    /* JADX INFO: renamed from: C */
    private final void m28475C() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateStateDataWithoutDelay");
        }
        C7424a.m39130a(this.f27922s);
        m28482y().m26529b(0);
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getRouteInfoInUniform(49, 0, bundle);
        m28478a(bundle);
    }

    /* JADX INFO: renamed from: D */
    private final void m28476D() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "updateTabData");
        }
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getRemainRouteInfo(bundle);
        m28480b(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m28478a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "prasePreferRouteInfo bundel = " + bundle);
        }
        m28482y().m26527a(bundle.getBoolean("has_prefer_route", false));
        int i10 = bundle.getInt("prefer_route_count", 0);
        if (i10 > 0) {
            C5471a c5471aM28482y = m28482y();
            String string = bundle.getString("prefer_text_info", "更优路线");
            c5471aM28482y.m26526a(string.length() != 0 ? string : "更优路线");
        } else {
            C5471a c5471aM28482y2 = m28482y();
            String string2 = bundle.getString("normal_text_info", "当前最优");
            c5471aM28482y2.m26526a(string2.length() != 0 ? string2 : "当前最优");
        }
        m28482y().m26525a(i10);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f22318g, "prasePreferRouteInfo stateModel = " + m28482y());
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m28480b(Bundle bundle) {
        int i10;
        RGMultiRouteService<C> rGMultiRouteService = this;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGMultiRouteService.f22318g, "praseRemainRouteInfo bundel = " + bundle);
        }
        ArrayList<C5442d> arrayList = new ArrayList<>();
        C5442d c5442d = new C5442d();
        c5442d.m26258a(bundle.getInt("remainDis", 0));
        String strM28481c = rGMultiRouteService.m28481c(bundle.getInt("remainTime", 0));
        if (strM28481c == null) {
            strM28481c = "";
        }
        c5442d.m26262b(strM28481c);
        c5442d.m26261b(bundle.getInt("cur_traffic_lights", 0));
        c5442d.m26259a("当前路线");
        c5442d.m26264c(bundle.getInt("cur_remain_toll", 0));
        String string = bundle.getString("cur_route_md5", "");
        string.getClass();
        c5442d.m26265c(string);
        String string2 = bundle.getString("cur_route_mrsl", "");
        string2.getClass();
        c5442d.m26267d(string2);
        if (c5442d.m26269f() != null && c5442d.m26269f().length() > 0) {
            arrayList.add(c5442d);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(rGMultiRouteService.f22318g, "praseRemainRouteInfo curRouteTabData = " + c5442d);
        }
        int[] intArray = bundle.getIntArray("auxiliary_remaining_distance");
        String[] stringArray = bundle.getStringArray("auxiliary_label");
        int[] intArray2 = bundle.getIntArray("auxiliary_traffic_lights");
        String[] stringArray2 = bundle.getStringArray("auxiliary_tab_label");
        int[] intArray3 = bundle.getIntArray("auxiliary_remain_toll_info");
        String[] stringArray3 = bundle.getStringArray("auxiliary_md5");
        String[] stringArray4 = bundle.getStringArray("auxiliary_mrsl");
        if (enumC7268i.m38120d()) {
            String str = rGMultiRouteService.f22318g;
            i10 = 0;
            StringBuilder sb2 = new StringBuilder("praseRemainRouteInfo auxLabelList = ");
            String[] stringArray5 = bundle.getStringArray("auxiliary_label");
            sb2.append(stringArray5 != null ? stringArray5[0] : null);
            enumC7268i.m38122e(str, sb2.toString());
        } else {
            i10 = 0;
        }
        if (stringArray3 != null) {
            int length = stringArray3.length;
            int i11 = i10;
            while (i11 < length) {
                C5442d c5442d2 = new C5442d();
                if ((intArray != null ? intArray[i11] : i10) > 0) {
                    String str2 = stringArray != null ? stringArray[i11] : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    if ((str2.length() == 0 ? 1 : i10) == 0) {
                        String str3 = stringArray4 != null ? stringArray4[i11] : null;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if ((str3.length() != 0 ? i10 : 1) == 0) {
                            c5442d2.m26258a(intArray != null ? intArray[i11] : i10);
                            String str4 = stringArray != null ? stringArray[i11] : null;
                            if (str4 == null) {
                                str4 = "";
                            }
                            c5442d2.m26262b(str4);
                            c5442d2.m26261b(intArray2 != null ? intArray2[i11] : i10);
                            String str5 = stringArray2 != null ? stringArray2[i11] : null;
                            if (str5 == null) {
                                str5 = "";
                            }
                            c5442d2.m26259a(str5);
                            c5442d2.m26264c(intArray3 != null ? intArray3[i11] : i10);
                            String str6 = stringArray3[i11];
                            if (str6 == null) {
                                str6 = "";
                            }
                            c5442d2.m26265c(str6);
                            String str7 = stringArray4 != null ? stringArray4[i11] : null;
                            if (str7 == null) {
                                str7 = "";
                            }
                            c5442d2.m26267d(str7);
                            arrayList.add(c5442d2);
                            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                            if (enumC7268i2.m38120d()) {
                                enumC7268i2.m38122e(rGMultiRouteService.f22318g, "praseRemainRouteInfo auxRouteTabData " + i11 + " = " + c5442d2);
                            }
                        }
                    }
                }
                i11++;
                rGMultiRouteService = this;
            }
        }
        m28483z().m26536a(arrayList);
    }

    /* JADX INFO: renamed from: c */
    private final String m28481c(int i10) {
        return JNIGuidanceControl.getInstance().getETAInCarPage(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final C5471a m28482y() {
        return (C5471a) this.f27920q.getValue();
    }

    /* JADX INFO: renamed from: z */
    private final C5472b m28483z() {
        return (C5472b) this.f27921r.getValue();
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: d */
    public void mo28067d(Message message) {
        message.getClass();
        super.mo28067d(message);
        int i10 = message.what;
        if (i10 == 4107) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f22318g, "handel MSG_NAVI_REMAIN_INFO_UPDATE");
            }
            m28476D();
            return;
        }
        if (i10 == 4172) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(this.f22318g, "handel MSG_NAVI_CHECK_OTHER_ROUTE");
            }
            m28473A();
            m28476D();
            return;
        }
        if (i10 == 4174) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(this.f22318g, "handel MSG_NAVI_UpdateRoadCondition");
            }
            if (message.arg1 == 1) {
                m28476D();
                return;
            }
            return;
        }
        if (i10 == 4404) {
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e(this.f22318g, "handel MSG_NAVI_TYPE_DrivingRoute_HasHide arg2 = " + message.arg2);
            }
            m28476D();
            if (message.arg2 != 0) {
                m28475C();
                return;
            }
            return;
        }
        if (i10 == 4432) {
            EnumC7268i enumC7268i5 = EnumC7268i.PRO_NAV;
            if (enumC7268i5.m38120d()) {
                enumC7268i5.m38122e(this.f22318g, "handel MSG_NAVI_Type_DrivingRouteChange");
            }
            m28473A();
            m28476D();
            return;
        }
        if (i10 != 4527) {
            return;
        }
        EnumC7268i enumC7268i6 = EnumC7268i.PRO_NAV;
        if (enumC7268i6.m38120d()) {
            enumC7268i6.m38122e(this.f22318g, "handel NL_UI_MESSAGE_TYPE_PREFER_ROUTE_LOADING");
        }
        C7411b.m39083r().m39089b("11.0.16.1630");
        m28482y().m26529b(1);
        m28482y().m26526a("探测路线");
        m28474B();
    }

    @Override // com.baidu.navisdk.framework.func.Func
    /* JADX INFO: renamed from: m */
    public String mo19430m() {
        return "RGMultiRouteService";
    }

    @Override // com.baidu.navisdk.pronavi.logic.base.RGBaseLogicService
    /* JADX INFO: renamed from: t */
    public int[] mo28068t() {
        return new int[]{4527, 4432, 4404, 4172, 4107, 4174};
    }

    @Override // com.baidu.navisdk.framework.func.Func, com.baidu.navisdk.apicenter.InterfaceC4325c
    /* JADX INFO: renamed from: a */
    public C4330h mo19154a(C4323a c4323a) {
        c4323a.getClass();
        if (c4323a.m19143f() != 69633) {
            return null;
        }
        m28473A();
        return null;
    }
}
