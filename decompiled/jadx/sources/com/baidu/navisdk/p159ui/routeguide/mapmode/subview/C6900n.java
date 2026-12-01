package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5502b;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5503c;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5504d;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5505e;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5507g;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5508h;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.n */
/* JADX INFO: loaded from: classes3.dex */
public class C6900n extends AbstractC7058c {

    /* JADX INFO: renamed from: m */
    private View f33076m;

    /* JADX INFO: renamed from: n */
    private TextView f33077n;

    /* JADX INFO: renamed from: o */
    private ImageView f33078o;

    /* JADX INFO: renamed from: p */
    private ImageView f33079p;

    /* JADX INFO: renamed from: q */
    private View f33080q;

    /* JADX INFO: renamed from: r */
    private TextView f33081r;

    /* JADX INFO: renamed from: s */
    protected View f33082s;

    /* JADX INFO: renamed from: t */
    protected TextView f33083t;

    /* JADX INFO: renamed from: u */
    protected ImageView f33084u;

    /* JADX INFO: renamed from: v */
    private boolean f33085v;

    /* JADX INFO: renamed from: w */
    private boolean f33086w;

    /* JADX INFO: renamed from: x */
    private C5503c f33087x;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.n$a */
    public class a implements InterfaceC1017b0<C5502b> {
        public a() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5502b c5502b) {
            C6900n.this.mo24509a(c5502b);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.n$b */
    public class b implements InterfaceC1017b0<C5504d> {
        public b() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5504d c5504d) {
            C6900n.this.m35982a(c5504d);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.n$c */
    public class c implements InterfaceC1017b0<C5507g> {
        public c() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5507g c5507g) {
            C6900n.this.m35984a(c5507g);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.n$d */
    public class d implements InterfaceC1017b0<C5508h> {
        public d() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5508h c5508h) {
            C6900n.this.m35985a(c5508h);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.n$e */
    public class e implements InterfaceC1017b0<C5505e> {
        public e() {
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C5505e c5505e) {
            C6900n.this.m35983a(c5505e);
        }
    }

    public C6900n(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        super(context, viewGroup, interfaceC7030a);
        this.f33077n = null;
        this.f33078o = null;
        this.f33079p = null;
        this.f33081r = null;
        this.f33082s = null;
        this.f33083t = null;
        this.f33084u = null;
        this.f33085v = false;
        this.f33086w = false;
        this.f33087x = null;
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            this.f33085v = interfaceC4704lM21161k.mo19960T();
        }
        m37695Y();
        boolean z10 = this.f33085v;
        View view = this.f34372k;
        if (z10) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35984a(C5507g c5507g) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDeviceStateView", "onChangeVdrState: " + c5507g);
        }
        if (c5507g == null || !c5507g.m26863e()) {
            this.f33082s.setVisibility(8);
            return;
        }
        this.f33082s.setVisibility(0);
        this.f33083t.setText(c5507g.m26854a());
        if (TextUtils.isEmpty(c5507g.m26862d())) {
            this.f33084u.setImageResource(c5507g.m26858b());
        } else {
            ImageLoader.with(this.f34374a.getApplicationContext()).load(c5507g.m26862d()).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(this.f33084u);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private void m35990b0() {
        if (this.f33086w) {
            return;
        }
        this.f33087x = (C5503c) C6784b.m34169g0().m34245v().mo25969c(C5503c.class);
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (this.f33087x == null || lifecycleOwnerM34231h == null) {
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RGSatelliteSignal", mo24507W() + "bindVM2: ");
        }
        this.f33086w = true;
        this.f33087x.m26832e().observe(lifecycleOwnerM34231h, new a());
        this.f33087x.m26833f().observe(lifecycleOwnerM34231h, new b());
        this.f33087x.m26835h().observe(lifecycleOwnerM34231h, new c());
        this.f33087x.m26836i().observe(lifecycleOwnerM34231h, new d());
        this.f33087x.m26834g().observe(lifecycleOwnerM34231h, new e());
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: U */
    public int mo24505U() {
        throw null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: V */
    public int mo24506V() {
        throw null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: W */
    public String mo24507W() {
        throw null;
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: X */
    public void mo35991X() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: Z */
    public void mo24508Z() {
        View view = this.f34372k;
        if (view == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGMMDeviceStateView", "initViewById-> mRootView == null!!!!!");
                return;
            }
            return;
        }
        this.f33076m = view.findViewById(C4662R.id.bnav_rg_sg_satelite_panel);
        this.f33078o = (ImageView) this.f34372k.findViewById(C4662R.id.bnav_rg_sg_satelite_icon);
        this.f33077n = (TextView) this.f34372k.findViewById(C4662R.id.bnav_rg_sg_satelite_num);
        this.f33078o.setVisibility(0);
        this.f33079p = (ImageView) this.f34372k.findViewById(C4662R.id.bnav_rg_sg_volume_icon);
        this.f33080q = this.f34372k.findViewById(C4662R.id.bnav_rg_service_area_panel);
        this.f33081r = (TextView) this.f34372k.findViewById(C4662R.id.bnav_rg_service_area_subscribed_num);
        this.f33082s = this.f34372k.findViewById(C4662R.id.bnav_rg_vdr_signal_panel);
        this.f33083t = (TextView) this.f34372k.findViewById(C4662R.id.bnav_rg_vdr_signal_tv);
        this.f33084u = (ImageView) this.f34372k.findViewById(C4662R.id.bnav_rg_vdr_signal_icon);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: a0 */
    public void mo35992a0() {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: b */
    public void mo23860b() {
        super.mo23860b();
        C7089k.m37846a(this.f33078o);
        C7089k.m37846a(this.f33079p);
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c
    /* JADX INFO: renamed from: e */
    public void mo35993e(int i10) {
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public void mo23854a(ViewGroup viewGroup, int i10) {
        C5503c c5503c;
        super.mo23854a(viewGroup, i10);
        if (mo24506V() == mo24505U() || (c5503c = this.f33087x) == null) {
            return;
        }
        m35982a(c5503c.m26833f().getValue());
        m35984a(this.f33087x.m26835h().getValue());
        m35985a(this.f33087x.m26836i().getValue());
        m35983a(this.f33087x.m26834g().getValue());
    }

    @Override // com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7058c, com.baidu.navisdk.p159ui.routeguide.widget.AbstractC7059d
    /* JADX INFO: renamed from: a */
    public boolean mo23858a(Bundle bundle) {
        if (!this.f33085v) {
            m35990b0();
        }
        return super.mo23858a(bundle);
    }

    /* JADX INFO: renamed from: a */
    public void mo24509a(C5502b c5502b) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(mo24507W(), "onChangeCurAreaState: " + c5502b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35982a(C5504d c5504d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38111a()) {
            enumC7268i.m38105a("RGSatelliteSignal", mo24507W() + "onChangeSatelliteSignal: " + c5504d);
        }
        if (this.f33078o == null || this.f33077n == null || this.f33076m == null) {
            return;
        }
        if (c5504d != null && c5504d.m26850f()) {
            this.f33076m.setVisibility(0);
            this.f33078o.setImageResource(c5504d.m26839a());
            this.f33077n.setTextColor(c5504d.m26848d());
            this.f33077n.setText(c5504d.m26846c());
            return;
        }
        this.f33076m.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35985a(C5508h c5508h) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDeviceStateView", "onChangeVolume: " + c5508h);
        }
        if (this.f33079p != null) {
            if (c5508h != null && c5508h.m26867b()) {
                C6929b0.m36405D().f33556q = true;
                this.f33079p.setVisibility(0);
                this.f33079p.setImageResource(c5508h.m26864a());
            } else {
                C6929b0.m36405D().f33556q = false;
                this.f33079p.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m35983a(C5505e c5505e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGMMDeviceStateView", "onChangeServiceSubscribe: " + c5505e);
        }
        if (this.f33080q == null || this.f33081r == null) {
            return;
        }
        if (c5505e != null && c5505e.m26853b()) {
            this.f33080q.setVisibility(0);
            this.f33081r.setText(c5505e.m26851a() + "");
            return;
        }
        this.f33080q.setVisibility(8);
    }
}
