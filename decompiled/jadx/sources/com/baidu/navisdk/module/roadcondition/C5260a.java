package com.baidu.navisdk.module.roadcondition;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.pronavi.model.C5248d;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.auth.FeatureCodes;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.module.roadcondition.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5260a implements InterfaceC5261b {

    /* JADX INFO: renamed from: f */
    public static boolean f25707f = false;

    /* JADX INFO: renamed from: a */
    private List<C4912r> f25708a;

    /* JADX INFO: renamed from: b */
    private List<C5248d> f25709b;

    /* JADX INFO: renamed from: c */
    private AbstractC7421f<String, String> f25710c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f25711d = false;

    /* JADX INFO: renamed from: e */
    private b f25712e = new c(null);

    /* JADX INFO: renamed from: com.baidu.navisdk.module.roadcondition.a$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ d f25713a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, d dVar) {
            super(str, str2);
            this.f25713a = dVar;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            C5260a.this.m25035b(this.f25713a);
            C5260a.this.f25711d = true;
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.roadcondition.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo25039a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.roadcondition.a$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo25040a();
    }

    /* JADX INFO: renamed from: a */
    private C5248d m25027a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        C5248d c5248d = new C5248d();
        c5248d.f25604l = bundle.getInt("startShapeIdx", 0);
        c5248d.f25605m = bundle.getInt("endShapeIdx", 0);
        c5248d.f25596d = bundle.getInt("startAddDist", 0);
        c5248d.f25597e = bundle.getInt("endAddDist", 0);
        c5248d.f25599g = bundle.getInt("travelTime", 0);
        c5248d.f25598f = bundle.getInt("showAddDist", 0);
        c5248d.f25600h = bundle.getInt("jamIdx", 0);
        c5248d.f25603k = bundle.getInt("priority", 0);
        c5248d.f25595c = bundle.getInt("iconType", 0);
        c5248d.f25594b = bundle.getInt("eventType", 0);
        c5248d.f25593a = bundle.getString("eventId", null);
        c5248d.f25606n = bundle.getBoolean("isAvoidJam", false);
        if (c5248d.m24844c()) {
            return c5248d;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private void m25034b() {
        int i10;
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38117c() && C5044f.f1.f24206a && f25707f) {
            List<C4912r> list = this.f25708a;
            if (list == null || list.isEmpty()) {
                i10 = 0;
            } else {
                List<C4912r> list2 = this.f25708a;
                i10 = list2.get(list2.size() - 1).f23441c;
            }
            List<C5248d> list3 = this.f25709b;
            if (list3 == null || list3.isEmpty()) {
                i11 = 100;
            } else {
                List<C5248d> list4 = this.f25709b;
                i11 = list4.get(list4.size() - 1).f25603k - 1;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNRoadConditionData", "addTestData totalDistance: " + i10 + ",minPriority: " + i11);
            }
            int i12 = i10 / 6;
            int i13 = i12 / 2;
            if (this.f25709b == null) {
                this.f25709b = new ArrayList();
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRoadConditionData", "addTestData: ");
            }
            C5248d c5248d = new C5248d();
            c5248d.f25594b = 102;
            c5248d.f25595c = 3;
            c5248d.f25598f = i13;
            c5248d.f25607o = m25036c(c5248d) + "测4";
            c5248d.f25608p = m25032b(c5248d);
            c5248d.f25593a = "12345678";
            c5248d.f25603k = i11;
            this.f25709b.add(c5248d);
            C5248d c5248d2 = new C5248d();
            c5248d2.f25594b = ARPMessageType.MSG_SWITCH_APP_TYPE;
            c5248d2.f25595c = 3;
            int i14 = i12 + i13;
            c5248d2.f25598f = i14;
            c5248d2.f25597e = i14;
            c5248d2.f25596d = i14;
            c5248d2.f25607o = m25036c(c5248d2) + "测";
            c5248d2.f25608p = m25032b(c5248d2);
            c5248d2.f25593a = "12345678";
            c5248d2.f25603k = i11 + (-1);
            this.f25709b.add(c5248d2);
            C5248d c5248d3 = new C5248d();
            c5248d3.f25595c = 1;
            int i15 = i12 * 2;
            c5248d3.f25596d = i15;
            c5248d3.f25597e = i15 + 5009;
            c5248d3.f25607o = m25036c(c5248d3) + "测0";
            c5248d3.f25608p = m25032b(c5248d3);
            c5248d3.f25603k = i11 + (-2);
            int i16 = c5248d3.f25596d;
            c5248d3.f25598f = i16 + ((c5248d3.f25597e - i16) / 2);
            c5248d3.f25601i = 4;
            c5248d3.f25600h = 3;
            c5248d3.f25602j = "12345qwer";
            c5248d3.f25594b = 3101;
            this.f25709b.add(c5248d3);
            C5248d c5248d4 = new C5248d();
            c5248d4.f25595c = 2;
            int i17 = i12 * 3;
            c5248d4.f25596d = i17;
            c5248d4.f25597e = i17 + FeatureCodes.TRACK_2D;
            c5248d4.f25607o = m25036c(c5248d4) + "测1";
            c5248d4.f25608p = m25032b(c5248d4);
            c5248d4.f25603k = i11 + (-3);
            int i18 = c5248d4.f25596d;
            c5248d4.f25598f = i18 + ((c5248d4.f25597e - i18) / 2);
            c5248d4.f25601i = 4;
            c5248d4.f25600h = 3;
            c5248d4.f25602j = "12345qwer";
            c5248d4.f25594b = 3101;
            this.f25709b.add(c5248d4);
            C5248d c5248d5 = new C5248d();
            c5248d5.f25594b = 104;
            c5248d5.f25595c = 3;
            int i19 = (i12 * 4) + i13;
            c5248d5.f25598f = i19;
            c5248d5.f25597e = i19;
            c5248d5.f25596d = i19;
            c5248d5.f25607o = m25036c(c5248d5) + "测2";
            c5248d5.f25608p = m25032b(c5248d5);
            c5248d5.f25593a = "12345678";
            c5248d5.f25603k = i11 + (-4);
            this.f25709b.add(c5248d5);
            C5248d c5248d6 = new C5248d();
            c5248d6.f25594b = 107;
            c5248d6.f25595c = 3;
            int i20 = (i12 * 5) + i13;
            c5248d6.f25598f = i20;
            c5248d6.f25597e = i20;
            c5248d6.f25596d = i20;
            c5248d6.f25607o = m25036c(c5248d6) + "测3";
            c5248d6.f25608p = m25032b(c5248d6);
            c5248d6.f25593a = "12345678";
            c5248d6.f25603k = i11 + (-5);
            this.f25709b.add(c5248d6);
        }
    }

    /* JADX INFO: renamed from: c */
    private String m25036c(C5248d c5248d) {
        if (c5248d == null) {
            return "";
        }
        if (c5248d.f25606n && BNSettingManager.isRoadConditionShowAvoid()) {
            return "避开";
        }
        if (c5248d.f25595c != 3) {
            return m25028a(c5248d);
        }
        int i10 = c5248d.f25594b;
        if (i10 == 107) {
            return "危险";
        }
        if (i10 == 110) {
            return "施工";
        }
        if (i10 == 401) {
            return "团雾";
        }
        if (i10 == 504) {
            return "泥石流";
        }
        if (i10 == 501) {
            return "山体崩塌";
        }
        if (i10 == 502) {
            return "山体滑坡";
        }
        switch (i10) {
            case 101:
                return m25028a(c5248d);
            case 102:
                return "事故";
            case 103:
                return "管制";
            case 104:
                return "封路";
            default:
                switch (i10) {
                    case 403:
                        return "结冰";
                    case 404:
                        return "积雪";
                    case 405:
                        return "积水";
                    default:
                        return EnumC7268i.COMMON_UI.m38114b() ? "未知" : "";
                }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.roadcondition.a$c */
    public static class c implements b {
        private c() {
        }

        @Override // com.baidu.navisdk.module.roadcondition.C5260a.b
        /* JADX INFO: renamed from: a */
        public boolean mo25039a() {
            return true;
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    @Override // com.baidu.navisdk.module.roadcondition.InterfaceC5261b
    /* JADX INFO: renamed from: a */
    public void mo25038a(d dVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionData", "asyncLoadRoadConditionData: ");
        }
        if (this.f25710c == null) {
            this.f25710c = new a("RoadCondition-load", null, dVar);
        } else {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRoadConditionData", "loadRoadConditionData: " + this.f25711d);
            }
            if (!this.f25711d) {
                C7418c.m39119a().mo18733a((AbstractCallableC7422g) this.f25710c, true);
            }
        }
        this.f25711d = false;
        C7418c.m39119a().mo39126c(this.f25710c, new C7420e(203, 0));
    }

    @Override // com.baidu.navisdk.module.roadcondition.InterfaceC5261b
    /* JADX INFO: renamed from: a */
    public synchronized List<C4912r> mo25037a() {
        return this.f25708a;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m25030a(List<C4912r> list, List<C5248d> list2, d dVar) {
        try {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRoadConditionData", "handlerLoadDone: ");
            }
            synchronized (this) {
                this.f25708a = list;
                this.f25709b = list2;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        m25034b();
        if (dVar != null) {
            dVar.mo25040a();
        }
    }

    /* JADX INFO: renamed from: a */
    private String m25028a(C5248d c5248d) {
        int i10 = c5248d.f25597e - c5248d.f25596d;
        if (i10 <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(i10, C7283p0.a.EN, sb2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    private C4912r m25033b(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("unEndShapeIdx") || !bundle.containsKey("enRoadCondition")) {
            return null;
        }
        int i10 = bundle.getInt("unEndShapeIdx", -1);
        int i11 = bundle.getInt("enRoadCondition");
        int i12 = bundle.getInt("unEndAddDist");
        int i13 = bundle.getInt("unEndTravelTime");
        if (i11 < 0 || i11 > 4) {
            i11 = 0;
        }
        C4912r c4912r = new C4912r();
        c4912r.f23439a = i10;
        c4912r.f23440b = i11;
        c4912r.f23441c = i12;
        c4912r.f23442d = i13;
        return c4912r;
    }

    /* JADX INFO: renamed from: b */
    private int m25032b(C5248d c5248d) {
        int i10 = c5248d.f25595c;
        if (i10 != 3) {
            if (i10 == 1) {
                return C4662R.drawable.nsdk_ugc_man;
            }
            return C4662R.drawable.nsdk_ugc_interaction_small_yongdu;
        }
        int i11 = c5248d.f25594b;
        if (i11 == 107) {
            return C4662R.drawable.nsdk_ugc_interaction_small_weixian;
        }
        if (i11 == 110) {
            return C4662R.drawable.nsdk_ugc_interaction_small_shigong;
        }
        if (i11 == 401) {
            return C4662R.drawable.nsdk_ugc_interaction_small_dawu;
        }
        if (i11 != 504 && i11 != 501 && i11 != 502) {
            switch (i11) {
                case 101:
                    return C4662R.drawable.nsdk_ugc_interaction_small_yongdu;
                case 102:
                    return C4662R.drawable.nsdk_ugc_interaction_small_shigu;
                case 103:
                    return C4662R.drawable.nsdk_ugc_interaction_small_guanzhi;
                case 104:
                    return C4662R.drawable.nsdk_ugc_interaction_small_fenglu;
                default:
                    switch (i11) {
                        case 403:
                            return C4662R.drawable.nsdk_ugc_jiebing;
                        case 404:
                            return C4662R.drawable.nsdk_ugc_jiebing;
                        case 405:
                            return C4662R.drawable.nsdk_ugc_interaction_small_jishui;
                        default:
                            return C4662R.drawable.nsdk_ugc_interaction_small_yongdu;
                    }
            }
        }
        return C4662R.drawable.nsdk_ugc_nishiliu;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25035b(d dVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionData", "getRoadConditionAndJamInfo: " + dVar);
        }
        Bundle bundle = new Bundle();
        boolean roadConditionAndJamInfo = BNRouteGuider.getInstance().getRoadConditionAndJamInfo(bundle);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionData", "getRoadConditionAndJamInfo1: " + roadConditionAndJamInfo + ", " + bundle);
        }
        ArrayList arrayList = null;
        if (roadConditionAndJamInfo && !bundle.isEmpty()) {
            Bundle[] bundleArr = (Bundle[]) bundle.getParcelableArray("road_condition_array");
            Bundle[] bundleArr2 = (Bundle[]) bundle.getParcelableArray("bar_icon_array");
            if (!C5044f.f1.f24206a) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("BNRoadConditionData", "getRoadConditionAndJamInfo 云端控制不展示拥堵标签");
                }
                bundleArr2 = null;
            }
            if (bundleArr != null && bundleArr.length != 0) {
                ArrayList arrayList2 = new ArrayList(bundleArr.length);
                int i10 = 0;
                for (Bundle bundle2 : bundleArr) {
                    C4912r c4912rM25033b = m25033b(bundle2);
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e("BNRoadConditionData", "getRoadCondition: " + c4912rM25033b);
                    }
                    if (c4912rM25033b != null && c4912rM25033b.f23441c > 0) {
                        arrayList2.add(c4912rM25033b);
                        i10 = c4912rM25033b.f23441c;
                    }
                }
                if (bundleArr2 != null && bundleArr2.length > 0) {
                    int i11 = bundle.getInt("jamVersion", -1);
                    String string = bundle.getString("routeMD5", null);
                    arrayList = new ArrayList(bundleArr2.length);
                    boolean zMo25039a = this.f25712e.mo25039a();
                    for (Bundle bundle3 : bundleArr2) {
                        C5248d c5248dM25027a = m25027a(bundle3);
                        EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                        if (enumC7268i3.m38120d()) {
                            enumC7268i3.m38122e("BNRoadConditionData", "getRoadConditionJam: " + c5248dM25027a);
                        }
                        if (c5248dM25027a != null && c5248dM25027a.m24844c() && c5248dM25027a.f25597e <= i10) {
                            if (!zMo25039a) {
                                if (enumC7268i3.m38120d()) {
                                    enumC7268i3.m38122e("BNRoadConditionData", "getRoadConditionAndJamInfo: not isSupportAvoid");
                                }
                                c5248dM25027a.f25606n = false;
                            }
                            c5248dM25027a.f25601i = i11;
                            c5248dM25027a.f25602j = string;
                            c5248dM25027a.f25607o = m25036c(c5248dM25027a);
                            c5248dM25027a.f25608p = m25032b(c5248dM25027a);
                            if (c5248dM25027a.f25595c != 3) {
                                c5248dM25027a.f25594b = 3101;
                            }
                            if (c5248dM25027a.f25598f <= 0) {
                                int i12 = c5248dM25027a.f25596d;
                                c5248dM25027a.f25598f = i12 + ((c5248dM25027a.f25597e - i12) / 2);
                            }
                            if (c5248dM25027a.f25596d <= 0 && c5248dM25027a.f25597e <= 0) {
                                int i13 = c5248dM25027a.f25598f;
                                c5248dM25027a.f25596d = i13;
                                c5248dM25027a.f25597e = i13;
                            }
                            arrayList.add(c5248dM25027a);
                        } else if (enumC7268i3.m38120d()) {
                            enumC7268i3.m38122e("BNRoadConditionData", "getRoadConditionJam: jammode 无效");
                        }
                    }
                }
                m25030a(arrayList2, arrayList, dVar);
                return;
            }
            m25030a(null, null, dVar);
            return;
        }
        m25030a(null, null, dVar);
    }
}
