package com.baidu.navisdk.p159ui.routeguide.heatmonitor;

import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.multinavi.InterfaceC4730b;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.vdr.C5367a;
import com.baidu.navisdk.module.vmsr.C5381c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.control.C6821q;
import com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.module.diyspeak.C6961e;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.map.ViewOnKeyListenerC7547l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i */
/* JADX INFO: loaded from: classes3.dex */
public class C6844i implements InterfaceC6846b {

    /* JADX INFO: renamed from: a */
    private final C6847j f32509a;

    /* JADX INFO: renamed from: b */
    private final C5978b f32510b;

    /* JADX INFO: renamed from: c */
    private final List<InterfaceC6846b> f32511c;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$j */
    public class j implements InterfaceC6846b {
        private j(C6844i c6844i) {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
        }
    }

    public C6844i(C6847j c6847j, C5978b c5978b) {
        ArrayList arrayList = new ArrayList();
        this.f32511c = arrayList;
        arrayList.add(new n());
        arrayList.add(new m());
        arrayList.add(new b());
        arrayList.add(new l());
        arrayList.add(new i());
        arrayList.add(new g());
        arrayList.add(new h());
        arrayList.add(new k());
        arrayList.add(new j());
        arrayList.add(new c());
        arrayList.add(new f());
        arrayList.add(new e());
        arrayList.add(new d());
        this.f32509a = c6847j;
        this.f32510b = c5978b;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
    /* JADX INFO: renamed from: a */
    public void mo35090a(C6842g c6842g) {
        if (c6842g == null) {
            return;
        }
        Iterator<InterfaceC6846b> it = this.f32511c.iterator();
        while (it.hasNext()) {
            it.next().mo35090a(c6842g);
        }
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
    /* JADX INFO: renamed from: a */
    public void mo35089a() {
        Iterator<InterfaceC6846b> it = this.f32511c.iterator();
        while (it.hasNext()) {
            it.next().mo35089a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$f */
    public class f implements InterfaceC6846b {
        private f() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35080g() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "expand_hide_type", c6842g.m35080g() + "", C6844i.this.f32509a.m35095a() + "");
                BNRouteGuider.getInstance().setExpandHideType(c6842g.m35080g());
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            BNRouteGuider.getInstance().setExpandHideType(0);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$i */
    public class i implements InterfaceC6846b {
        private i() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35083j() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "link_road", c6842g.m35083j() + "", C6844i.this.f32509a.m35095a() + "");
                JNIGuidanceControl.getInstance().setGetPointsFrequency(c6842g.m35083j());
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            JNIGuidanceControl.getInstance().setGetPointsFrequency(1000);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$m */
    public class m implements InterfaceC6846b {
        private m() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35085l()) {
                C7411b.m39083r().m39087a("3.18.1.1", "disable_vdr", c6842g.m35085l() + "", C6844i.this.f32509a.m35095a() + "");
                C5367a.m25758d(0);
                C5367a.m25758d(3);
                C5367a.m25749a(false);
                C5367a.m25757d();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            C5367a.m25749a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$c */
    public class c implements InterfaceC6846b {
        private c() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35074a() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "avoid_expand", c6842g.m35074a() + "", C6844i.this.f32509a.m35095a() + "");
                C6821q.m34723c().m34729a(c6842g.m35074a() != 1);
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            C6821q.m34723c().m34729a(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$g */
    public class g implements InterfaceC6846b {
        private g() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35084k() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "fps", c6842g.m35084k() + "", C6844i.this.f32509a.m35095a() + "");
                ViewOnKeyListenerC7547l mapController = BNMapController.getInstance().getMapController();
                if (mapController != null) {
                    mapController.m40117g(c6842g.m35084k());
                }
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            ViewOnKeyListenerC7547l mapController = BNMapController.getInstance().getMapController();
            if (mapController != null) {
                mapController.m40117g(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$k */
    public class k implements InterfaceC6846b {
        private k() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35076c() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "disable_animation", c6842g.m35076c() + "", C6844i.this.f32509a.m35095a() + "");
            }
            if (c6842g.m35076c() == 1) {
                BNMapController.getInstance().setDynamicEffects(false);
            } else if (c6842g.m35076c() == 0) {
                BNMapController.getInstance().setDynamicEffects(true);
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            BNMapController.getInstance().setDynamicEffects(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$l */
    public class l implements InterfaceC6846b {
        private l() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35078e() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "disable_poi", c6842g.m35078e() + "", C6844i.this.f32509a.m35095a() + "");
            }
            if (c6842g.m35078e() == 1) {
                BNMapController.getInstance().setMapPoiScene(false);
            } else if (c6842g.m35078e() == 0) {
                BNMapController.getInstance().setMapPoiScene(true);
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            BNMapController.getInstance().setMapPoiScene(true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$h */
    public class h implements InterfaceC6846b {
        private h() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            InterfaceC4730b interfaceC4730bM37246c;
            if (c6842g.m35084k() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "hd_fps", c6842g.m35084k() + "", C6844i.this.f32509a.m35095a() + "");
                C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
                if (c7008cM34236m == null || (interfaceC4730bM37246c = c7008cM34236m.m37246c(false)) == null) {
                    return;
                }
                interfaceC4730bM37246c.m21339b(c6842g.m35081h());
                interfaceC4730bM37246c.m21338a(c6842g.m35082i());
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            ViewOnKeyListenerC7547l mapController = BNMapController.getInstance().getMapController();
            if (mapController != null) {
                mapController.m40117g(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$e */
    public class e implements InterfaceC6846b, C4751a.a {
        private e() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35079f() == -1 || BNCommSettingManager.getInstance().getVoiceMode() != 0) {
                return;
            }
            C6961e c6961e = C6961e.f33903f;
            if (c6961e.m36927a(true) == 0) {
                C7411b.m39083r().m39087a("3.18.1.1", "diy_model", c6842g.m35079f() + "", C6844i.this.f32509a.m35095a() + "");
                c6961e.m36929a(6, c6842g.m35079f());
                C4751a.m21395a().m21400a(this, C4488b.class, new Class[0]);
            }
        }

        @Override // com.baidu.navisdk.framework.message.C4751a.a
        public void onEvent(Object obj) {
            if (obj instanceof C4488b) {
                String strM19813a = ((C4488b) obj).m19813a();
                if (TextUtils.equals(strM19813a, "asr_e_c_voice_diy_mode_simple") || TextUtils.equals(strM19813a, "asr_e_c_voice_diy_mode_detail") || TextUtils.equals(strM19813a, "asr_e_c_voice_diy_mode_custom") || TextUtils.equals(strM19813a, "asr_e_c_voice_diy_mode_standard") || TextUtils.equals(strM19813a, "asr_e_c_voice_mode_justwarning") || TextUtils.equals(strM19813a, "asr_e_c_voice_mode_justwarning_inset") || TextUtils.equals(strM19813a, "asr_e_c_voice_mode_play") || TextUtils.equals(strM19813a, "asr_e_c_voice_mode_play_inset") || TextUtils.equals(strM19813a, "asr_e_c_voice_mode_quiet") || TextUtils.equals(strM19813a, "asr_e_c_voice_mode_quiet_inset")) {
                    C4751a.m21395a().m21399a((C4751a.a) this);
                }
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            C4751a.m21395a().m21399a((C4751a.a) this);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$n */
    public class n implements InterfaceC6846b {
        private n() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35077d() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "disable_detector", c6842g.m35077d() + "", C6844i.this.f32509a.m35095a() + "");
            }
            if (C4820j.m21710e()) {
                if (c6842g.m35077d() == 1) {
                    C5381c.m25823f().mo25813a();
                } else if (c6842g.m35077d() == 0) {
                    C5381c.m25823f().mo25814a(C4665a.m20958c().m20959a());
                }
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$b */
    public class b implements InterfaceC6846b {
        private b() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35075b() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "disable_asr", c6842g.m35075b() + "", C6844i.this.f32509a.m35095a() + "");
            }
            if (c6842g.m35075b() == 1) {
                C6741d.m33915k().m33923b(9, false);
                C6851a.m35113X1().m35200S1();
            } else if (c6842g.m35075b() == 0) {
                C6741d.m33915k().m33923b(9, true);
                C6851a.m35113X1().m35200S1();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.heatmonitor.i$d */
    public class d implements InterfaceC6846b {
        private d() {
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35090a(C6842g c6842g) {
            if (c6842g.m35076c() != -1) {
                C7411b.m39083r().m39087a("3.18.1.1", "disable_animation", c6842g.m35076c() + "3", C6844i.this.f32509a.m35095a() + "");
            }
            if (C6844i.this.f32510b != null) {
                C6844i.this.f32510b.m20786j().m19141e("RGUI").m19123a(1001).m19124a(Boolean.valueOf(c6842g.m35076c() == 1)).m19126a();
            }
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.heatmonitor.p165i.InterfaceC6846b
        /* JADX INFO: renamed from: a */
        public void mo35089a() {
            if (C6844i.this.f32510b != null) {
                C6844i.this.f32510b.m20786j().m19141e("RGUI").m19123a(1001).m19124a(Boolean.FALSE).m19126a();
            }
        }
    }
}
