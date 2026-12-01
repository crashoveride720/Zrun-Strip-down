package com.baidu.navisdk.pronavi.data.p138vm.devicestate;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.module.cloudconfig.config.C5035a;
import com.baidu.navisdk.module.cloudconfig.config.jarvis.C5041c;
import com.baidu.navisdk.p159ui.routeguide.control.indoorpark.C6810a;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5462e;
import com.baidu.navisdk.pronavi.data.model.C5482w;
import com.baidu.navisdk.pronavi.data.model.C5484y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5503c extends C5429d {

    /* JADX INFO: renamed from: h */
    private boolean f26889h;

    /* JADX INFO: renamed from: i */
    private boolean f26890i;

    /* JADX INFO: renamed from: j */
    private boolean f26891j;

    /* JADX INFO: renamed from: k */
    private boolean f26892k;

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f26883b = C20228j.m95603a(d.f26896a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f26884c = C20228j.m95603a(f.f26898a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f26885d = C20228j.m95603a(c.f26895a);

    /* JADX INFO: renamed from: e */
    private final InterfaceC20227i f26886e = C20228j.m95603a(g.f26899a);

    /* JADX INFO: renamed from: f */
    private final InterfaceC20227i f26887f = C20228j.m95603a(e.f26897a);

    /* JADX INFO: renamed from: g */
    private final InterfaceC20227i f26888g = C20228j.m95603a(b.f26894a);

    /* JADX INFO: renamed from: l */
    private final C5041c f26893l = C5044f.m23195c().f24144o0;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.c$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<C5501a>> {

        /* JADX INFO: renamed from: a */
        public static final b f26894a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5501a> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.c$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<C5502b>> {

        /* JADX INFO: renamed from: a */
        public static final c f26895a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5502b> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.c$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<C5504d>> {

        /* JADX INFO: renamed from: a */
        public static final d f26896a = new d();

        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5504d> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.c$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<C4750d<C5505e>> {

        /* JADX INFO: renamed from: a */
        public static final e f26897a = new e();

        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4750d<C5505e> invoke() {
            return new C4750d<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.c$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<C4749c<C5507g>> {

        /* JADX INFO: renamed from: a */
        public static final f f26898a = new f();

        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5507g> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.c$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<C4749c<C5508h>> {

        /* JADX INFO: renamed from: a */
        public static final g f26899a = new g();

        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5508h> invoke() {
            return new C4749c<>();
        }
    }

    static {
        new a(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m26804a(C6810a.a aVar) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onChangeIndoorBluetooth: " + m26831d() + ", " + aVar);
        }
        C5501a value = m26831d().getValue();
        if (value == null) {
            value = new C5501a(false, "", 0, 0, null, 24, null);
        }
        boolean z10 = false;
        int iM34528a = aVar != null ? aVar.m34528a() : 0;
        String strM23163c = this.f26893l.m23163c();
        if (strM23163c == null) {
            strM23163c = "室内定位中";
        }
        value.m26788b(strM23163c);
        value.m26784a(Color.parseColor("#FFFFFF"));
        if (iM34528a >= 3) {
            C5035a c5035a = C5044f.m23195c().f24128g0;
            if (BNSettingManager.supportBD() && c5035a.m23133j()) {
                value.m26785a(c5035a.m23124a());
            } else {
                value.m26785a((String) null);
            }
        } else {
            value.m26785a((String) null);
        }
        if (this.f26889h) {
            if (aVar != null ? aVar.m34531b() : false) {
                z10 = true;
            }
        }
        value.m26786a(z10);
        m26831d().setValue(value);
        C5507g value2 = m26835h().getValue();
        m26817e(value2 != null ? value2.m26861c() : -1);
    }

    /* JADX INFO: renamed from: c */
    private final void m26811c(int i10) {
        boolean zM26805a;
        C6810a c6810a;
        C4750d<C6810a.a> c4750dM34526b;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onChangeIndoorParkType: " + i10);
        }
        boolean z10 = i10 == 1;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onChangeIndoorParkType:" + this.f26889h + " -> " + z10 + ' ');
        }
        if (this.f26889h != z10) {
            this.f26889h = z10;
            C5978b c5978bM25963a = m25963a();
            m26804a((c5978bM25963a == null || (c6810a = (C6810a) c5978bM25963a.m25968b(C6810a.class)) == null || (c4750dM34526b = c6810a.m34526b()) == null) ? null : c4750dM34526b.getValue());
            C5508h value = m26836i().getValue();
            if (value == null || value.m26867b() == (zM26805a = m26805a(value))) {
                return;
            }
            value.m26866a(zM26805a);
            m26836i().setValue(value);
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m26814d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RGSatelliteSignal", "onChangeSatelliteSignal: " + i10 + ", " + m26833f().getValue());
        }
        C5504d value = m26833f().getValue();
        value.getClass();
        C5504d c5504d = value;
        c5504d.m26844b(i10);
        c5504d.m26842a(m26826l());
        boolean zMo26838k = mo26838k();
        if (this.f26890i) {
            String strM23166f = this.f26893l.m23166f();
            if (strM23166f == null) {
                strM23166f = "隧道定位中";
            }
            c5504d.m26841a(strM23166f);
            m26813c(c5504d);
        } else if (this.f26891j) {
            String strM23167g = this.f26893l.m23167g();
            if (strM23167g == null) {
                strM23167g = "地库定位中";
            }
            c5504d.m26841a(strM23167g);
            m26813c(c5504d);
        } else if (i10 == 0) {
            String strM23168h = this.f26893l.m23168h();
            if (strM23168h == null) {
                strM23168h = "定位信号弱";
            }
            c5504d.m26841a(strM23168h);
            m26810b(c5504d);
        } else if (i10 != 1) {
            m26803a(c5504d, 2);
        } else {
            m26803a(c5504d, 1);
        }
        if (!zMo26838k) {
            c5504d.m26841a("");
        }
        m26833f().setValue(c5504d);
    }

    /* JADX INFO: renamed from: e */
    private final void m26817e(int i10) {
        int i11;
        boolean zM26805a;
        String string;
        C5501a value;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onChangeVdrState: " + i10 + ", " + m26835h().getValue() + ", 是否在隧道: " + this.f26890i);
        }
        C5507g value2 = m26835h().getValue();
        if (value2 == null) {
            i11 = i10;
            value2 = new C5507g(false, "", i11, 0, null, 24, null);
        } else {
            i11 = i10;
        }
        value2.m26859b(i11);
        boolean z10 = false;
        if (i11 == -1 || i11 == 0) {
            value2.m26857a(false);
        } else {
            value2.m26857a((this.f26890i || (mo26837j() && (value = m26831d().getValue()) != null && value.m26791e())) ? false : true);
            C5502b value3 = m26832e().getValue();
            if (value3 != null && value3.m26794c()) {
                string = "";
            } else if (BNSettingManager.supportBD()) {
                string = m26806b(i11);
            } else {
                string = JarUtils.getResources().getString(C4662R.string.nsdk_vdr_location_tips);
                string.getClass();
            }
            value2.m26856a(string);
            value2.m26860b(BNSettingManager.supportBD() ? m26796a(i11) : null);
            value2.m26855a(C4662R.drawable.bnav_drawable_rg_vdr_signal);
        }
        m26835h().setValue(value2);
        m26827m();
        C5508h value4 = m26836i().getValue();
        if (value4 != null && value4.m26867b() != (zM26805a = m26805a(value4))) {
            value4.m26866a(zM26805a);
            m26836i().setValue(value4);
        }
        C5505e value5 = m26834g().getValue();
        if (value5 != null) {
            if (!value2.m26863e() && value5.m26853b()) {
                z10 = true;
            }
            if (value5.m26853b() != z10) {
                value5.m26852a(z10);
                m26834g().setValue(value5);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private final boolean m26826l() {
        C5501a value;
        C5507g value2 = m26835h().getValue();
        boolean z10 = value2 != null && value2.m26863e();
        return !this.f26889h ? !(!z10 || this.f26890i || this.f26891j) : !(((value = m26831d().getValue()) == null || !value.m26791e()) && (!z10 || this.f26890i || this.f26891j));
    }

    /* JADX INFO: renamed from: m */
    private final void m26827m() {
        boolean zM26826l;
        C5504d value = m26833f().getValue();
        if (value == null || (zM26826l = m26826l()) == value.m26850f()) {
            return;
        }
        value.m26842a(zM26826l);
        m26833f().setValue(value);
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: b */
    public void mo25966b() {
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C4749c<C5504d> c4749cM26833f = m26833f();
            C5504d value = m26833f().getValue();
            if (value == null) {
                value = new C5504d(false, 0, "", 0, 0, false);
            }
            c4749cM26833f.setValue(value);
            C5482w c5482w = (C5482w) c5978bM25963a.m25968b(C5482w.class);
            if (c5482w != null) {
                m26835h().addSource(c5482w.m26663d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.i
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26797a(this.f26915a, (C5482w.a) obj);
                    }
                });
            }
            C5462e c5462e = (C5462e) c5978bM25963a.m25968b(C5462e.class);
            if (c5462e != null) {
                m26833f().addSource(c5462e.m26440g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.j
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26808b(this.f26916a, (Boolean) obj);
                    }
                });
                m26833f().addSource(c5462e.m26439f(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.k
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26801a(this.f26917a, (Integer) obj);
                    }
                });
                m26833f().addSource(c5462e.m26441h(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.l
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26812c(this.f26918a, (Boolean) obj);
                    }
                });
                m26833f().addSource(c5462e.m26442i(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.m
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26815d(this.f26919a, (Boolean) obj);
                    }
                });
                m26833f().addSource(c5462e.m26437d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.n
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26800a(this.f26920a, (Boolean) obj);
                    }
                });
            }
            final C5484y c5484y = (C5484y) c5978bM25963a.m25968b(C5484y.class);
            if (c5484y != null) {
                m26836i().addSource(c5484y.m26681c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.o
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26798a(this.f26921a, c5484y, (Integer) obj);
                    }
                });
                m26836i().addSource(c5484y.m26680b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.p
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26807b(this.f26923a, c5484y, (Integer) obj);
                    }
                });
            }
            C6810a c6810a = (C6810a) c5978bM25963a.m25968b(C6810a.class);
            if (c6810a != null) {
                m26831d().addSource(c6810a.m34526b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.q
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5503c.m26799a(this.f26925a, (C6810a.a) obj);
                    }
                });
                if (c5978bM25963a.m29092N() != null) {
                    C4750d<Integer> c4750dM34527c = c6810a.m34527c();
                    LifecycleOwner lifecycleOwnerM29092N = c5978bM25963a.m29092N();
                    lifecycleOwnerM29092N.getClass();
                    c4750dM34527c.observe(lifecycleOwnerM29092N, new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.data.vm.devicestate.r
                        @Override // androidx.lifecycle.InterfaceC1017b0
                        public final void onChanged(Object obj) {
                            C5503c.m26809b(this.f26926a, (Integer) obj);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final C4749c<C5504d> m26833f() {
        return (C4749c) this.f26883b.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final C4750d<C5505e> m26834g() {
        return (C4750d) this.f26887f.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final C4749c<C5507g> m26835h() {
        return (C4749c) this.f26884c.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final C4749c<C5508h> m26836i() {
        return (C4749c) this.f26886e.getValue();
    }

    /* JADX INFO: renamed from: k */
    public boolean mo26838k() {
        C5502b value = m26832e().getValue();
        return value == null || value.m26793b() == 0;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.data.vm.devicestate.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean mo26837j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m26812c(C5503c c5503c, Boolean bool) {
        c5503c.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onCreate: 是否在隧道: " + c5503c.f26890i + " -> " + bool + ' ');
        }
        bool.getClass();
        c5503c.f26890i = bool.booleanValue();
        C5504d value = c5503c.m26833f().getValue();
        if (value != null) {
            c5503c.m26814d(value.m26843b());
        }
        C5507g value2 = c5503c.m26835h().getValue();
        c5503c.m26817e(value2 != null ? value2.m26861c() : -1);
    }

    /* JADX INFO: renamed from: c */
    private final void m26813c(C5504d c5504d) {
        c5504d.m26840a(C4662R.drawable.nsdk_drawable_rg_ic_satellite_white);
        c5504d.m26847c(Color.parseColor("#FFFFFF"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m26815d(C5503c c5503c, Boolean bool) {
        c5503c.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onCreate: 是否在地库: " + c5503c.f26891j + " -> " + bool + ' ');
        }
        bool.getClass();
        c5503c.f26891j = bool.booleanValue();
        C5504d value = c5503c.m26833f().getValue();
        if (value != null) {
            c5503c.m26814d(value.m26843b());
        }
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<C5501a> m26831d() {
        return (C4749c) this.f26888g.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final void m26816d(C5504d c5504d) {
        c5504d.m26840a(C4662R.drawable.nsdk_drawable_rg_ic_satellite_yellow);
        c5504d.m26847c(Color.parseColor("#FBE000"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26801a(C5503c c5503c, Integer num) {
        c5503c.getClass();
        num.getClass();
        c5503c.m26814d(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26800a(C5503c c5503c, Boolean bool) {
        c5503c.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onCreate: 是否车道级导航: " + c5503c.f26892k + " -> " + bool + ' ');
        }
        bool.getClass();
        c5503c.f26892k = bool.booleanValue();
        C5504d value = c5503c.m26833f().getValue();
        if (value != null) {
            c5503c.m26814d(value.m26843b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26798a(C5503c c5503c, C5484y c5484y, Integer num) {
        c5503c.getClass();
        c5484y.getClass();
        num.getClass();
        c5503c.m26830a(num.intValue(), c5484y.m26680b().getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26799a(C5503c c5503c, C6810a.a aVar) {
        c5503c.getClass();
        c5503c.m26804a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m26797a(C5503c c5503c, C5482w.a aVar) {
        c5503c.getClass();
        c5503c.m26817e(aVar != null ? aVar.m26665a() : -1);
    }

    /* JADX INFO: renamed from: a */
    public final void m26830a(int i10, Integer num) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onChangeVoice: " + i10 + ", " + num + "， " + m26836i().getValue());
        }
        C5508h value = m26836i().getValue();
        if (value == null) {
            value = new C5508h(false, 0);
        }
        value.m26865a(0);
        if ((num != null ? num.intValue() : 1) <= 0) {
            value.m26865a(C4662R.drawable.nsdk_rg_ic_zero_volume);
            C7411b.m39083r().m39086a("11.0.11.6", "1", "0");
        } else if (i10 == 2) {
            value.m26865a(C4662R.drawable.nsdk_rg_ic_no_volume);
        } else if (i10 == 3) {
            value.m26865a(C4662R.drawable.nsdk_rg_ic_play_warning_volume);
        }
        value.m26866a(m26805a(value));
        m26836i().setValue(value);
    }

    /* JADX INFO: renamed from: a */
    private final boolean m26805a(C5508h c5508h) {
        if (c5508h.m26864a() == 0) {
            return false;
        }
        C5507g value = m26835h().getValue();
        return (value == null || !value.m26863e()) && !this.f26889h;
    }

    /* JADX INFO: renamed from: a */
    private final String m26796a(int i10) {
        C5035a c5035a = C5044f.m23195c().f24128g0;
        if (i10 == 100 && c5035a.m23133j()) {
            return c5035a.m23124a();
        }
        if ((i10 == 1 && c5035a.m23134k()) || (i10 == 5 && c5035a.m23135l())) {
            return c5035a.m23125b();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private final void m26803a(C5504d c5504d, int i10) {
        if (c5504d.m26849e() && !C4820j.m21713h()) {
            if (this.f26892k) {
                c5504d.m26840a(C4662R.drawable.nsdk_drawable_rg_ic_satellite_beidou);
                String strM23161a = this.f26893l.m23161a();
                if (strM23161a == null) {
                    strM23161a = "北斗高精";
                }
                c5504d.m26841a(strM23161a);
                c5504d.m26847c(Color.parseColor("#FFFFFF"));
                return;
            }
            String strM23162b = this.f26893l.m23162b();
            if (strM23162b == null) {
                strM23162b = "北斗定位";
            }
            c5504d.m26841a(strM23162b);
            m26813c(c5504d);
            return;
        }
        if (i10 == 1) {
            String strM23164d = this.f26893l.m23164d();
            if (strM23164d == null) {
                strM23164d = "中";
            }
            c5504d.m26841a(strM23164d);
            m26816d(c5504d);
            return;
        }
        if (i10 != 2) {
            return;
        }
        String strM23165e = this.f26893l.m23165e();
        if (strM23165e == null) {
            strM23165e = "强";
        }
        c5504d.m26841a(strM23165e);
        m26802a(c5504d);
    }

    /* JADX INFO: renamed from: a */
    private final void m26802a(C5504d c5504d) {
        c5504d.m26840a(C4662R.drawable.nsdk_drawable_rg_ic_satellite_green);
        c5504d.m26847c(Color.parseColor("#62D336"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m26808b(C5503c c5503c, Boolean bool) {
        c5503c.getClass();
        C5504d value = c5503c.m26833f().getValue();
        if (value != null) {
            bool.getClass();
            value.m26845b(bool.booleanValue());
        }
        C5504d value2 = c5503c.m26833f().getValue();
        if (value2 != null) {
            c5503c.m26814d(value2.m26843b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m26807b(C5503c c5503c, C5484y c5484y, Integer num) {
        c5503c.getClass();
        c5484y.getClass();
        Integer value = c5484y.m26681c().getValue();
        value.getClass();
        c5503c.m26830a(value.intValue(), num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m26809b(C5503c c5503c, Integer num) {
        c5503c.getClass();
        num.getClass();
        c5503c.m26811c(num.intValue());
    }

    /* JADX INFO: renamed from: b */
    private final String m26806b(int i10) {
        String strM23127d;
        C5035a c5035a = C5044f.m23195c().f24128g0;
        if (i10 == 100 && c5035a.m23133j()) {
            strM23127d = c5035a.m23126c();
        } else {
            strM23127d = ((i10 == 1 && c5035a.m23134k()) || (i10 == 5 && c5035a.m23135l())) ? c5035a.m23127d() : null;
        }
        if (TextUtils.isEmpty(strM23127d)) {
            String string = JarUtils.getResources().getString(C4662R.string.nsdk_vdr_location_tips);
            string.getClass();
            return string;
        }
        strM23127d.getClass();
        return strM23127d;
    }

    /* JADX INFO: renamed from: b */
    private final void m26810b(C5504d c5504d) {
        c5504d.m26840a(C4662R.drawable.nsdk_drawable_rg_ic_satellite_red);
        c5504d.m26847c(Color.parseColor("#F44335"));
    }

    /* JADX INFO: renamed from: e */
    public final C4749c<C5502b> m26832e() {
        return (C4749c) this.f26885d.getValue();
    }
}
