package com.baidu.navisdk.pronavi.icar.p140ui.buttoncollect.dynamic;

import android.text.TextUtils;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.adapter.IBNRouteResultManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.icar.p140ui.buttoncollect.btnlogic.C5632a;
import com.baidu.navisdk.pronavi.logic.service.mutilmap.enums.EnumC5850a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6067c;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6070f;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6072h;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6073i;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.C6078l;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.C6079a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.C6081c;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.btnlogic.mab.C6082d;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.data.C6083a;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b;
import com.baidu.navisdk.pronavi.p154ui.buttoncollect.fixed.C6092b;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.C15526s;
import p739xn.C20237s;
import p765yn.C20796n;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.icar.ui.buttoncollect.dynamic.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5634a extends C6085b {
    /* JADX INFO: renamed from: a */
    private final void m27489a(EnumC5850a enumC5850a) {
        C5632a c5632a = (C5632a) m29635a("mapSwitch", C5632a.class);
        if (c5632a != null) {
            C20237s<Integer, CharSequence[], Integer> c20237sM29553a = C6067c.f28465b.m29553a(enumC5850a, enumC5850a);
            C6083a c6083aM29532a = c5632a.m29532a();
            if (c6083aM29532a != null) {
                c6083aM29532a.m29592b(c20237sM29553a.m95625d().intValue());
            }
            C6083a c6083aM29532a2 = c5632a.m29532a();
            if (c6083aM29532a2 != null) {
                c6083aM29532a2.m29597c(c20237sM29553a.m95626e()[0].toString());
            }
            C6083a c6083aM29532a3 = c5632a.m29532a();
            if (c6083aM29532a3 != null) {
                c6083aM29532a3.m29589a(C20796n.m97695k0(c20237sM29553a.m95626e()));
            }
            C6083a c6083aM29532a4 = c5632a.m29532a();
            if (c6083aM29532a4 != null) {
                c6083aM29532a4.m29601e(c20237sM29553a.m95627f().intValue());
            }
            C5978b c5978bM25963a = m25963a();
            if (c5978bM25963a == null || c5978bM25963a.mo26199o() != 2) {
                return;
            }
            m29651d(true);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b, com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5474o c5474o;
        C4750d<C5474o.b> c4750dM26559c;
        super.mo25966b();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || c5978bM25963a.m29092N() == null || (c5474o = (C5474o) c5978bM25963a.m25968b(C5474o.class)) == null || (c4750dM26559c = c5474o.m26559c()) == null) {
            return;
        }
        LifecycleOwner lifecycleOwnerM29092N = c5978bM25963a.m29092N();
        lifecycleOwnerM29092N.getClass();
        c4750dM26559c.observe(lifecycleOwnerM29092N, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.icar.ui.buttoncollect.dynamic.b
            @Override // androidx.lifecycle.InterfaceC1017b0
            public final void onChanged(Object obj) {
                C5634a.m27488a(this.f27289a, (C5474o.b) obj);
            }
        });
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b
    /* JADX INFO: renamed from: g */
    public int mo27492g() {
        return 3;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b
    /* JADX INFO: renamed from: h */
    public void mo27493h() {
        C6083a c6083a = new C6083a("tripShare");
        if (C15526s.m79938b(C5044f.m23195c().f24142n0.f24246a, "share")) {
            c6083a.m29594b(true);
        }
        String str = C5044f.m23195c().f24142n0.f24248c;
        String str2 = C5044f.m23195c().f24142n0.f24247b;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            c6083a.m29597c("行程分享");
            c6083a.m29592b(C4662R.drawable.nsdk_drawable_dynamic_trip_share);
        } else {
            str.getClass();
            c6083a.m29597c(str);
            str2.getClass();
            c6083a.m29588a(str2);
            c6083a.m29587a(C4662R.drawable.nsdk_drawable_dynamic_trip_share);
        }
        C6082d c6082d = new C6082d();
        c6082d.m29533a(c6083a);
        if (c6083a.m29599d()) {
            c6083a.m29598d(0);
            m29654f().add(c6082d);
        }
        C6083a c6083a2 = new C6083a("parkBtn");
        c6083a2.m29597c(IBNRouteResultManager.NearbySearchKeyword.Park);
        c6083a2.m29592b(C4662R.drawable.nsdk_drawable_common_ic_park);
        c6083a2.m29598d(1);
        C6070f c6070f = new C6070f();
        c6070f.m29533a(c6083a2);
        m29654f().add(c6070f);
        C6083a c6083a3 = new C6083a("saveParkBtn");
        c6083a3.m29597c("记录车位");
        c6083a3.m29592b(C4662R.drawable.nsdk_drawable_common_ic_save_park);
        c6083a3.m29598d(2);
        C6072h c6072h = new C6072h();
        c6072h.m29533a(c6083a3);
        m29654f().add(c6072h);
        C6083a c6083a4 = new C6083a("mapSwitch");
        EnumC5850a enumC5850a = EnumC5850a.SPLIT;
        C20237s<Integer, CharSequence[], Integer> c20237sM29553a = C6067c.f28465b.m29553a(enumC5850a, enumC5850a);
        c6083a4.m29597c(c20237sM29553a.m95626e()[0].toString());
        c6083a4.m29589a(C20796n.m97695k0(c20237sM29553a.m95626e()));
        c6083a4.m29592b(c20237sM29553a.m95625d().intValue());
        c6083a4.m29601e(c20237sM29553a.m95627f().intValue());
        c6083a4.m29598d(3);
        C5632a c5632a = new C5632a();
        c5632a.m29533a(c6083a4);
        m29654f().add(c5632a);
        C6083a c6083a5 = new C6083a("bridgeOnUnder");
        String string = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_on_bridge);
        string.getClass();
        c6083a5.m29597c(string);
        c6083a5.m29592b(C4662R.drawable.nsdk_drawable_switch_on_bridge);
        c6083a5.m29598d(4);
        C6079a c6079a = new C6079a();
        c6079a.m29533a(c6083a5);
        m29654f().add(c6079a);
        C6083a c6083a6 = new C6083a("mainAuxiliaryRoad");
        String string2 = JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_in_main_road);
        string2.getClass();
        c6083a6.m29597c(string2);
        c6083a6.m29592b(C4662R.drawable.nsdk_drawable_switch_main_road);
        c6083a6.m29598d(5);
        C6081c c6081c = new C6081c();
        c6081c.m29533a(c6083a6);
        m29654f().add(c6081c);
        if (!c6083a.m29599d()) {
            c6083a.m29598d(6);
            m29654f().add(c6082d);
        }
        C6083a c6083a7 = new C6083a("weatherBtn");
        c6083a7.m29597c("天气");
        c6083a7.m29592b(C4662R.drawable.nsdk_drawable_common_ic_weather);
        c6083a7.m29598d(7);
        C6078l c6078l = new C6078l();
        c6078l.m29533a(c6083a7);
        m29654f().add(c6078l);
        C6083a c6083a8 = new C6083a("scenicBroadcast");
        c6083a8.m29597c("景区介绍");
        c6083a8.m29592b(C4662R.drawable.nsdk_drawable_audio_play);
        c6083a8.m29598d(8);
        C6073i c6073i = new C6073i();
        c6073i.m29533a(c6083a8);
        m29654f().add(c6073i);
        m29659k();
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.buttoncollect.dynamic.C6085b
    /* JADX INFO: renamed from: b */
    public void mo27491b(int i10) {
        C6092b c6092b;
        super.mo27491b(i10);
        m29659k();
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a == null || (c6092b = (C6092b) c5978bM25963a.mo25969c(C6092b.class)) == null) {
            return;
        }
        c6092b.m29721a(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27488a(C5634a c5634a, C5474o.b bVar) {
        c5634a.getClass();
        c5634a.m27489a(bVar.m26572c());
    }
}
