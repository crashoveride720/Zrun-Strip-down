package com.baidu.navisdk.p159ui.routeguide.asr.instruction;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.asr.AbstractC4334a;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.asr.C4977g;
import com.baidu.navisdk.module.asr.instructions.C4980b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.holder.C6848a;
import com.baidu.navisdk.p159ui.routeguide.mapmode.C6851a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.pronavi.data.model.C5466i;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7365g;
import com.baidu.navisdk.util.logic.C7369k;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6747f {

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$a */
    public class a extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.1.6");
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(14, 1, bundle);
            return C4980b.m22799b(bundle.getString("speedLimitInfo"));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$b */
    public class b extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.4");
            boolean z10 = C6929b0.m36405D().m36423c() == 0;
            if (TextUtils.equals(c4866b.f23006p0, "entry") && z10) {
                return C4980b.m22799b("抱歉，未找到前方高速信息");
            }
            if (TextUtils.equals(c4866b.f23006p0, "exit") && !z10) {
                return C4980b.m22799b("抱歉，未找到前方高速信息");
            }
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("XDVoiceRGQueryInstructions", "highway(), isInHighRoad = " + z10);
            }
            if (z10) {
                C5466i c5466iM37233a = C6784b.m34169g0().m34235l().m37233a();
                C5249e c5249eM26493m = c5466iM37233a != null ? c5466iM37233a.m26493m() : null;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("XDVoiceRGQueryInstructions", "highway(), exitBean = " + c5249eM26493m);
                }
                if (c5249eM26493m != null && c5249eM26493m.m24880j() != null) {
                    String strM38223b = C7283p0.m38223b(c5249eM26493m.m24883m());
                    c5249eM26493m.m24880j();
                    return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nsdk_highway_node, strM38223b, "离开"));
                }
                C5249e c5249eM33940a = C6744c.m33940a(1);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("XDVoiceRGQueryInstructions", "highway(), stationBean = " + c5249eM33940a);
                }
                if (c5249eM33940a != null) {
                    return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nsdk_highway_node2, C7283p0.m38223b(c5249eM33940a.m24883m()), c5249eM33940a.m24880j()));
                }
            } else {
                C5249e c5249eM33939a = C6744c.m33939a();
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("XDVoiceRGQueryInstructions", "highway(), entryBean = " + c5249eM33939a);
                }
                if (c5249eM33939a != null) {
                    return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nsdk_highway_node, C7283p0.m38223b(c5249eM33939a.m24883m()), "进入"));
                }
                C5249e c5249eM33940a2 = C6744c.m33940a(1);
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("XDVoiceRGQueryInstructions", "highway(), stationBean = " + c5249eM33940a2);
                }
                if (c5249eM33940a2 != null) {
                    return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nsdk_highway_node2, C7283p0.m38223b(c5249eM33940a2.m24883m()), c5249eM33940a2.m24880j()));
                }
            }
            return C4980b.m22799b("抱歉，未找到前方高速信息");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$c */
    public class c extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.3");
            return C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.nsdk_end_node, ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g().getName()));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$d */
    public class d extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.2");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("离目的地还有");
            return C4980b.m22799b(C6744c.m33941a(sb2).toString());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$e */
    public class e extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.3");
            StringBuilder sb2 = new StringBuilder();
            String strM33942b = C6744c.m33942b();
            if (strM33942b != null) {
                sb2.append("离目的地剩余");
                sb2.append(strM33942b);
            }
            return C4980b.m22799b(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$f */
    public class f extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.f");
            StringBuilder sb2 = new StringBuilder();
            String strM33942b = C6744c.m33942b();
            if (strM33942b != null) {
                sb2.append("离目的地剩余");
                sb2.append(strM33942b);
            }
            sb2.append("大约需要");
            return C4980b.m22799b(C6744c.m33941a(sb2).toString());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$g */
    public class g extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            String string;
            C4980b.m22796a("3.c.j.1");
            if (C6851a.m35113X1().m35366y0()) {
                string = C6929b0.m36405D().m36432f();
            } else if (C6851a.m35113X1().m35184N0()) {
                string = C6848a.m35100d().m35103b();
            } else {
                string = JarUtils.getResources().getString(C4662R.string.asr_rg_answer_forward, C6929b0.m36405D().m36412a(C6929b0.m36405D().m36435g().getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, 0)), C6929b0.m36405D().m36443l());
            }
            return C4980b.m22799b(string);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$h */
    public class h extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.8.3");
            if (!TextUtils.isEmpty(c4866b.f22999m)) {
                return C4980b.m22799b(c4866b.f22999m);
            }
            C6741d.m33915k().m33933i();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$i */
    public class i extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.9");
            return C4977g.m22784a() ? C4980b.m22799b(JarUtils.getResources().getString(C4662R.string.asr_rg_pref_traffic_info_not_use)) : C4980b.m22799b(BNRouteGuider.getInstance().getCurRoadConditionText());
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$j */
    public class j extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.7.6");
            String string = JarUtils.getResources().getString(C4662R.string.asr_rg_has_no_service);
            C5249e c5249eMo21255a = C6784b.m34169g0().m34239p().mo21255a();
            if (c5249eMo21255a != null && c5249eMo21255a.m24883m() > 0) {
                string = JarUtils.getResources().getString(C4662R.string.asr_rg_next_service, c5249eMo21255a.m24880j(), c5249eMo21255a.m24885o() + c5249eMo21255a.m24884n());
            }
            return C4980b.m22799b(string);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$k */
    public class k extends AbstractC4334a {

        /* JADX INFO: renamed from: a */
        private final Handler f31939a = new a(this, Looper.getMainLooper());

        /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$k$a */
        public class a extends Handler {
            public a(k kVar, Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1003) {
                    C6741d.m33915k().m33933i();
                    return;
                }
                if (message.arg1 != 0) {
                    C6741d.m33915k().m33933i();
                    return;
                }
                C4918x c4918xM22471b = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22471b();
                if (c4918xM22471b == null || TextUtils.isEmpty(c4918xM22471b.f23487g)) {
                    C6741d.m33915k().m33933i();
                    return;
                }
                C4338e.m19198E().m19236b(C4980b.m22799b("当前位于" + c4918xM22471b.f23487g));
            }
        }

        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            GeoPoint geoPointM22382c;
            C4980b.m22796a("3.c.j.8.2");
            C4906l c4906lM38691a = C7369k.m38753r().m38691a();
            if (c4906lM38691a == null || !c4906lM38691a.m22381b()) {
                c4906lM38691a = C7365g.m38703j().m38704a();
            }
            if (c4906lM38691a == null || (geoPointM22382c = c4906lM38691a.m22382c()) == null) {
                return null;
            }
            C5412c.m26021a(geoPointM22382c, (C4665a.m20958c().m20959a() == null || C7257c0.m38017d(C4665a.m20958c().m20959a())) ? 1 : 0, 3000, this.f31939a);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.asr.instruction.f$l */
    public class l extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.j.7.7");
            Bundle bundle = new Bundle();
            BNRouteGuider.getInstance().getRouteInfoInUniform(14, bundle);
            int i10 = bundle.getInt("trafficLight", 0);
            return C4980b.m22799b(i10 != 0 ? JarUtils.getResources().getString(C4662R.string.asr_rg_traffic_light_count, Integer.valueOf(i10)) : JarUtils.getResources().getString(C4662R.string.asr_rg_has_no_traffic_light));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33962a() {
        new d().m19189a("remaining_time");
        new e().m19189a("remaining_distance");
        new f().m19189a("remaining_distance_and_time");
        new g().m19189a("ask_forward");
        new h().m19189a("open_help");
        new i().m19189a("traffic_info");
        new j().m19189a("next_srv_area");
        new k().m19189a("my_position");
        new l().m19189a("traffic_signal_num");
        new a().m19189a("speed_limit");
        new b().m19189a("highway_node");
        new c().m19189a("endnode_name");
    }
}
