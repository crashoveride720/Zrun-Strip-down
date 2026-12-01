package com.baidu.navisdk.pronavi.jmode.p145vm;

import android.graphics.Color;
import androidx.lifecycle.InterfaceC1017b0;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.lifecycle.C4749c;
import com.baidu.navisdk.pronavi.base.C5429d;
import com.baidu.navisdk.pronavi.data.model.C5462e;
import com.baidu.navisdk.pronavi.data.model.C5482w;
import com.baidu.navisdk.pronavi.data.model.C5484y;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5504d;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5507g;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5508h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5740b extends C5429d {

    /* JADX INFO: renamed from: b */
    private final InterfaceC20227i f27622b = C20228j.m95603a(b.f27625a);

    /* JADX INFO: renamed from: c */
    private final InterfaceC20227i f27623c = C20228j.m95603a(c.f27626a);

    /* JADX INFO: renamed from: d */
    private final InterfaceC20227i f27624d = C20228j.m95603a(d.f27627a);

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.b$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<C4749c<C5504d>> {

        /* JADX INFO: renamed from: a */
        public static final b f27625a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5504d> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.b$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<C4749c<C5507g>> {

        /* JADX INFO: renamed from: a */
        public static final c f27626a = new c();

        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C4749c<C5507g> invoke() {
            return new C4749c<>();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.b$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<C4749c<C5508h>> {

        /* JADX INFO: renamed from: a */
        public static final d f27627a = new d();

        public d() {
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
    private final void m27972a(int i10) {
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onChangeSatelliteSignal: " + i10 + ", " + m27986d().getValue());
        }
        C5504d value = m27986d().getValue();
        if (value == null) {
            i11 = i10;
            value = new C5504d(false, 0, "", 0, i11, false);
        } else {
            i11 = i10;
        }
        value.m26844b(i11);
        C5507g value2 = m27987e().getValue();
        value.m26842a(!(value2 != null && value2.m26863e()));
        if (i11 == 0) {
            value.m26840a(C4662R.drawable.nsdk_drawable_rg_jmodel_ic_satellite_red);
            value.m26841a("");
            value.m26847c(Color.parseColor("#f44335"));
        } else if (i11 != 1) {
            if (value.m26849e()) {
                value.m26840a(C4662R.drawable.nsdk_drawable_rg_ic_satellite_beidou);
                value.m26841a("北斗定位");
                value.m26847c(Color.parseColor("#ffffff"));
            } else {
                value.m26840a(C4662R.drawable.nsdk_drawable_rg_jmodel_ic_satellite_green);
                value.m26841a("强");
                value.m26847c(Color.parseColor("#62d336"));
            }
            value.m26841a("");
        } else {
            value.m26840a(C4662R.drawable.nsdk_drawable_rg_jmodel_ic_satellite_yellow);
            value.m26841a("");
            value.m26847c(Color.parseColor("#fbe000"));
        }
        m27986d().setValue(value);
    }

    /* JADX INFO: renamed from: b */
    private final void m27977b(int i10) {
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onChangeVdrState: " + i10 + ", " + m27987e().getValue());
        }
        C5507g value = m27987e().getValue();
        if (value == null) {
            i11 = i10;
            value = new C5507g(false, "", i11, 0, null, 24, null);
        } else {
            i11 = i10;
        }
        value.m26859b(i11);
        boolean z10 = false;
        if (i11 == -1 || i11 == 0) {
            value.m26857a(false);
        } else {
            value.m26857a(true);
            String string = JarUtils.getResources().getString(C4662R.string.nsdk_vdr_location_tips);
            string.getClass();
            value.m26856a(string);
        }
        m27987e().setValue(value);
        C5504d value2 = m27986d().getValue();
        if (value2 != null) {
            value2.m26842a(!value.m26863e());
            m27986d().setValue(value2);
        }
        C5508h value3 = m27988f().getValue();
        if (value3 != null) {
            if (!value.m26863e() && value3.m26864a() != 0) {
                z10 = true;
            }
            if (value3.m26867b() != z10) {
                value3.m26866a(z10);
                m27988f().setValue(value3);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final C4749c<C5504d> m27986d() {
        return (C4749c) this.f27622b.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final C4749c<C5507g> m27987e() {
        return (C4749c) this.f27623c.getValue();
    }

    /* JADX INFO: renamed from: f */
    public final C4749c<C5508h> m27988f() {
        return (C4749c) this.f27624d.getValue();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.jmode.vm.b$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final void m27978b(C5740b c5740b, C5484y c5484y, Integer num) {
        c5740b.getClass();
        c5484y.getClass();
        Integer value = c5484y.m26681c().getValue();
        value.getClass();
        c5740b.m27984a(value.intValue(), num);
    }

    @Override // com.baidu.navisdk.pageframe.store.data.C5404c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo25965a(C5978b c5978b) {
        super.mo25965a(c5978b);
        C5978b c5978bM25963a = m25963a();
        if (c5978bM25963a != null) {
            C5482w c5482w = (C5482w) c5978bM25963a.m25968b(C5482w.class);
            if (c5482w != null) {
                m27987e().addSource(c5482w.m26663d(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.vm.g
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5740b.m27973a(this.f27663a, (C5482w.a) obj);
                    }
                });
            }
            C5462e c5462e = (C5462e) c5978bM25963a.m25968b(C5462e.class);
            if (c5462e != null) {
                m27986d().addSource(c5462e.m26439f(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.vm.h
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5740b.m27976a(this.f27664a, (Integer) obj);
                    }
                });
                m27986d().addSource(c5462e.m26440g(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.vm.i
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5740b.m27975a(this.f27665a, (Boolean) obj);
                    }
                });
            }
            final C5484y c5484y = (C5484y) c5978bM25963a.m25968b(C5484y.class);
            if (c5484y != null) {
                m27988f().addSource(c5484y.m26681c(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.vm.j
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5740b.m27974a(this.f27666a, c5484y, (Integer) obj);
                    }
                });
                m27988f().addSource(c5484y.m26680b(), new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.jmode.vm.k
                    @Override // androidx.lifecycle.InterfaceC1017b0
                    public final void onChanged(Object obj) {
                        C5740b.m27978b(this.f27668a, c5484y, (Integer) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27973a(C5740b c5740b, C5482w.a aVar) {
        c5740b.getClass();
        c5740b.m27977b(aVar != null ? aVar.m26665a() : -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27976a(C5740b c5740b, Integer num) {
        c5740b.getClass();
        num.getClass();
        c5740b.m27972a(num.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27975a(C5740b c5740b, Boolean bool) {
        c5740b.getClass();
        C5504d value = c5740b.m27986d().getValue();
        if (value != null) {
            bool.getClass();
            value.m26845b(bool.booleanValue());
        }
        C5504d value2 = c5740b.m27986d().getValue();
        if (value2 != null) {
            c5740b.m27972a(value2.m26843b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m27974a(C5740b c5740b, C5484y c5484y, Integer num) {
        c5740b.getClass();
        c5484y.getClass();
        num.getClass();
        c5740b.m27984a(num.intValue(), c5484y.m26680b().getValue());
    }

    /* JADX INFO: renamed from: a */
    public final void m27984a(int i10, Integer num) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDeviceStateViewVM", "onChangeVoice: " + i10 + ", " + num + "， " + m27988f().getValue());
        }
        C5508h value = m27988f().getValue();
        boolean z10 = false;
        if (value == null) {
            value = new C5508h(false, 0);
        }
        value.m26865a(0);
        if ((num != null ? num.intValue() : 1) <= 0) {
            value.m26865a(C4662R.drawable.nsdk_rg_ic_jmodel_zero_volume);
        } else if (i10 == 2) {
            value.m26865a(C4662R.drawable.nsdk_rg_jmodel_ic_no_volume);
        } else if (i10 == 3) {
            value.m26865a(C4662R.drawable.nsdk_rg_ic_jmodel_play_warning_volume);
        }
        if (value.m26864a() != 0) {
            C5507g value2 = m27987e().getValue();
            if (!(value2 != null && value2.m26863e())) {
                z10 = true;
            }
        }
        value.m26866a(z10);
        m27988f().setValue(value);
    }
}
