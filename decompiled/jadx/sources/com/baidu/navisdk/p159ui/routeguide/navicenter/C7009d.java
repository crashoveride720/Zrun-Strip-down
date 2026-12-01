package com.baidu.navisdk.p159ui.routeguide.navicenter;

import android.text.TextUtils;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.international.C5101a;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6861d0;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7299x0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d */
/* JADX INFO: loaded from: classes3.dex */
public class C7009d {

    /* JADX INFO: renamed from: a */
    private HashMap<Object, q> f34114a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private HashMap<String, Object> f34115b;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$a */
    public class a implements q {
        public a(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C6929b0.m36405D().m36456y());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$b */
    public class b implements q {
        public b(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            return Boolean.valueOf(c5978bM34245v != null && c5978bM34245v.m29114e0());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$c */
    public class c implements q {
        public c(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C7369k.m38753r().mo38645g());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$d */
    public class d implements q {
        public d(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C6741d.m33915k().m33929e());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$e */
    public class e implements q {
        public e(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C5101a.m23460a() != 0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$f */
    public class f implements q {
        public f(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(BNRoutePlaner.getInstance().m20332B());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$g */
    public class g implements q {
        public g(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C5044f.m23195c().f24119c.f24265M);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$h */
    public class h extends r {
        public h(C7009d c7009d, String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.r
        /* JADX INFO: renamed from: b */
        public boolean mo37262b(Object obj) {
            String str = (String) obj;
            return (RGFSMTable.FsmState.HUD.equalsIgnoreCase(str) || RGFSMTable.FsmState.HUDMirror.equalsIgnoreCase(str) || RGFSMTable.FsmState.Voice.equalsIgnoreCase(str)) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$i */
    public class i implements q {
        public i(C7009d c7009d) {
        }

        /* JADX INFO: renamed from: b */
        private boolean m37263b() {
            C4330h c4330hM19126a;
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            if (c5978bM34245v == null || (c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGUgcGroupComponent").m19123a(10001).m19126a()) == null) {
                return false;
            }
            return c4330hM19126a.m19162a("resultA", false);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C6861d0.m35544q() || C6851a.m35113X1().m35181M0() || m37263b());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$j */
    public class j implements q {
        public j(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C7299x0.m38324a(C4665a.m20958c().m20959a()) == 3);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$k */
    public class k implements q {
        public k(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C5231f.m24805o().mo24792k());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$l */
    public class l implements q {
        public l(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$m */
    public class m implements q {
        public m(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return RouteGuideFSM.getInstance().getCurrentState();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$n */
    public class n implements q {
        public n(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C5232a.f25532j == 2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$o */
    public class o implements q {
        public o(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C6851a.m35113X1().m35187O0());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$p */
    public class p implements q {
        public p(C7009d c7009d) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.q
        /* JADX INFO: renamed from: a */
        public Object mo37261a() {
            return Boolean.valueOf(C6784b.m34169g0().m34180J());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$q */
    public interface q {
        /* JADX INFO: renamed from: a */
        Object mo37261a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$r */
    public static abstract class r implements u {

        /* JADX INFO: renamed from: a */
        private String f34116a;

        public r(String str) {
            this.f34116a = str;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.u
        /* JADX INFO: renamed from: a */
        public final boolean mo37264a(Object obj) {
            boolean zMo37262b = mo37262b(obj);
            LogUtil.m37974e("RGStateWatcher", "expectInner,stateName:" + this.f34116a + ",ret:" + zMo37262b + ",arg:" + obj);
            return zMo37262b;
        }

        /* JADX INFO: renamed from: b */
        public abstract boolean mo37262b(Object obj);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$s */
    public static class s extends r {
        public s(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.r
        /* JADX INFO: renamed from: b */
        public boolean mo37262b(Object obj) {
            LogUtil.m37974e("RGStateWatcher", "BooleanFalseExpect,expect,arg:" + obj);
            return !((Boolean) obj).booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$t */
    public static class t extends r {
        public t(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.navicenter.C7009d.r
        /* JADX INFO: renamed from: b */
        public boolean mo37262b(Object obj) {
            return ((Boolean) obj).booleanValue();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$u */
    public interface u {
        /* JADX INFO: renamed from: a */
        boolean mo37264a(Object obj);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.navicenter.d$v */
    public static class v {

        /* JADX INFO: renamed from: a */
        public static final C7009d f34117a = new C7009d();
    }

    public C7009d() {
        HashMap<String, Object> map = new HashMap<>();
        this.f34115b = map;
        map.put("ugc_1", new s("ugc_1"));
        this.f34115b.put("save_power_3", new s("save_power_3"));
        this.f34115b.put("wifi_5", new s("wifi_5"));
        this.f34115b.put("pro_navi_page_4", new t("pro_navi_page_4"));
        this.f34115b.put("anolog_navi_7", new s("anolog_navi_7"));
        this.f34115b.put("pro_more_setting_6", new s("anolog_navi_7"));
        this.f34115b.put("yaw_ing_9", new s("yaw_ing_9"));
        this.f34115b.put("share_travel_10", new s("share_travel_10"));
        this.f34115b.put("gps_enabled_11", new t("gps_enabled_11"));
        this.f34115b.put("Int_l_navi_14", new s("Int_l_navi_14"));
        this.f34115b.put("offline_navi_13", new s("offline_navi_13"));
        this.f34115b.put("vdr_wifi_switch_cloud_15", new t("vdr_wifi_switch_cloud_15"));
        this.f34115b.put("FSM_2", new h(this, "FSM_2"));
        this.f34114a.put("ugc_1", new i(this));
        this.f34114a.put("wifi_5", new j(this));
        this.f34114a.put("save_power_3", new k(this));
        this.f34114a.put("pro_more_setting_6", new l(this));
        this.f34114a.put("FSM_2", new m(this));
        this.f34114a.put("anolog_navi_7", new n(this));
        this.f34114a.put("vdr_guide_8", new o(this));
        this.f34114a.put("pro_navi_page_4", new p(this));
        this.f34114a.put("yaw_ing_9", new a(this));
        this.f34114a.put("share_travel_10", new b(this));
        this.f34114a.put("gps_enabled_11", new c(this));
        this.f34114a.put("xd_showing_12", new d(this));
        this.f34114a.put("Int_l_navi_14", new e(this));
        this.f34114a.put("offline_navi_13", new f(this));
        this.f34114a.put("vdr_wifi_switch_cloud_15", new g(this));
    }

    /* JADX INFO: renamed from: b */
    public static C7009d m37259b() {
        return v.f34117a;
    }

    /* JADX INFO: renamed from: a */
    public int m37260a() {
        Iterator<Map.Entry<String, Object>> it = this.f34115b.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                LogUtil.m37974e("RGStateWatcher", "checkWifiSwitchStateSettingDialogConfig,true");
                C7411b.m39083r().m39087a("3.x.a", "1", "1", null);
                return 0;
            }
            Map.Entry<String, Object> next = it.next();
            String key = next.getKey();
            Object value = next.getValue();
            q qVar = this.f34114a.get(key);
            StringBuilder sb2 = new StringBuilder("key:");
            sb2.append((Object) key);
            sb2.append(",value:");
            sb2.append(value);
            sb2.append(",action is null:");
            sb2.append(qVar == null);
            LogUtil.m37974e("RGStateWatcher", sb2.toString());
            if (qVar != null && !((u) value).mo37264a(qVar.mo37261a())) {
                LogUtil.m37974e("RGStateWatcher", "checkWifiSwitchStateSettingDialogConfig,false");
                C7411b c7411bM39083r = C7411b.m39083r();
                StringBuilder sb3 = new StringBuilder("");
                String str = key;
                sb3.append(m37258a(str));
                c7411bM39083r.m39087a("3.x.a", "1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, sb3.toString());
                return m37258a(str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private int m37258a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.contains(JNISearchConst.LAYER_ID_DIVIDER)) {
                String[] strArrSplit = str.split(JNISearchConst.LAYER_ID_DIVIDER);
                if (strArrSplit.length > 0) {
                    return Integer.parseInt(strArrSplit[strArrSplit.length - 1]);
                }
                return -1;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGStateWatcher", "getStateIntFlag,state:" + str);
            }
            return -1;
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("RGStateWatcher", "getStateIntFlag,e:" + e10);
            }
        }
    }
}
