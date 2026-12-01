package com.baidu.navisdk.pronavi.p154ui.guidepanel;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.InterfaceC1017b0;
import androidx.lifecycle.LifecycleOwner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.imageloader.config.ImageDiskCacheStrategy;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.subview.InterfaceC7030a;
import com.baidu.navisdk.p159ui.util.C7089k;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5501a;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5502b;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5504d;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5505e;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5506f;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5507g;
import com.baidu.navisdk.pronavi.data.p138vm.devicestate.C5508h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C6166e {

    /* JADX INFO: renamed from: a */
    private Context f28729a;

    /* JADX INFO: renamed from: b */
    private ViewGroup f28730b;

    /* JADX INFO: renamed from: c */
    private TextView f28731c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f28732d;

    /* JADX INFO: renamed from: e */
    private ImageView f28733e;

    /* JADX INFO: renamed from: f */
    private ImageView f28734f;

    /* JADX INFO: renamed from: g */
    private TextView f28735g;

    /* JADX INFO: renamed from: h */
    private ImageView f28736h;

    /* JADX INFO: renamed from: i */
    private ViewGroup f28737i;

    /* JADX INFO: renamed from: j */
    private View f28738j;

    /* JADX INFO: renamed from: k */
    private TextView f28739k;

    /* JADX INFO: renamed from: l */
    private View f28740l;

    /* JADX INFO: renamed from: m */
    private TextView f28741m;

    /* JADX INFO: renamed from: n */
    private ImageView f28742n;

    /* JADX INFO: renamed from: o */
    private boolean f28743o;

    /* JADX INFO: renamed from: p */
    private ImageView f28744p;

    /* JADX INFO: renamed from: q */
    private C5506f f28745q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC20227i f28746r = C20228j.m95603a(new b());

    /* JADX INFO: renamed from: s */
    private final InterfaceC20227i f28747s = C20228j.m95603a(new f());

    /* JADX INFO: renamed from: t */
    private final InterfaceC20227i f28748t = C20228j.m95603a(new d());

    /* JADX INFO: renamed from: u */
    private final InterfaceC20227i f28749u = C20228j.m95603a(new g());

    /* JADX INFO: renamed from: v */
    private final InterfaceC20227i f28750v = C20228j.m95603a(new e());

    /* JADX INFO: renamed from: w */
    private final InterfaceC20227i f28751w = C20228j.m95603a(new c());

    /* JADX INFO: renamed from: x */
    private boolean f28752x;

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.e$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<InterfaceC1017b0<C5502b>> {
        public b() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m30110a(C6166e c6166e, C5502b c5502b) {
            c6166e.getClass();
            c6166e.m30081a(c5502b);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC1017b0<C5502b> invoke() {
            final C6166e c6166e = C6166e.this;
            return new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.f
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6166e.b.m30110a(c6166e, (C5502b) obj);
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.e$c */
    public static final class c extends AbstractC15528u implements InterfaceC16556a<InterfaceC1017b0<C5501a>> {
        public c() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m30112a(C6166e c6166e, C5501a c5501a) {
            c6166e.getClass();
            c5501a.getClass();
            c6166e.m30080a(c5501a);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC1017b0<C5501a> invoke() {
            final C6166e c6166e = C6166e.this;
            return new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.g
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6166e.c.m30112a(c6166e, (C5501a) obj);
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.e$d */
    public static final class d extends AbstractC15528u implements InterfaceC16556a<InterfaceC1017b0<C5504d>> {
        public d() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m30114a(C6166e c6166e, C5504d c5504d) {
            c6166e.getClass();
            c6166e.m30082a(c5504d);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC1017b0<C5504d> invoke() {
            final C6166e c6166e = C6166e.this;
            return new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.h
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6166e.d.m30114a(c6166e, (C5504d) obj);
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.e$e */
    public static final class e extends AbstractC15528u implements InterfaceC16556a<InterfaceC1017b0<C5505e>> {
        public e() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m30116a(C6166e c6166e, C5505e c5505e) {
            c6166e.getClass();
            c5505e.getClass();
            c6166e.m30083a(c5505e);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC1017b0<C5505e> invoke() {
            final C6166e c6166e = C6166e.this;
            return new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.i
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6166e.e.m30116a(c6166e, (C5505e) obj);
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.e$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<InterfaceC1017b0<C5507g>> {
        public f() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m30118a(C6166e c6166e, C5507g c5507g) {
            c6166e.getClass();
            c6166e.m30084a(c5507g);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC1017b0<C5507g> invoke() {
            final C6166e c6166e = C6166e.this;
            return new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.j
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6166e.f.m30118a(c6166e, (C5507g) obj);
                }
            };
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.e$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<InterfaceC1017b0<C5508h>> {
        public g() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m30120a(C6166e c6166e, C5508h c5508h) {
            c6166e.getClass();
            c5508h.getClass();
            c6166e.m30085a(c5508h);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final InterfaceC1017b0<C5508h> invoke() {
            final C6166e c6166e = C6166e.this;
            return new InterfaceC1017b0() { // from class: com.baidu.navisdk.pronavi.ui.guidepanel.k
                @Override // androidx.lifecycle.InterfaceC1017b0
                public final void onChanged(Object obj) {
                    C6166e.g.m30120a(c6166e, (C5508h) obj);
                }
            };
        }
    }

    static {
        new a(null);
    }

    public C6166e(Context context, ViewGroup viewGroup, InterfaceC7030a interfaceC7030a) {
        this.f28729a = context;
        this.f28730b = viewGroup;
        m30099p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30080a(C5501a c5501a) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideDeviceStateView", "onChangeIndoorBluetooth: " + c5501a);
        }
        if (!c5501a.m26791e()) {
            ImageView imageView = this.f28734f;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextView textView = this.f28735g;
            if (textView == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(c5501a.m26787b())) {
            ImageView imageView2 = this.f28734f;
            imageView2.getClass();
            imageView2.setImageResource(c5501a.m26783a());
        } else {
            Context context = this.f28729a;
            context.getClass();
            ImageLoader.with(context.getApplicationContext()).load(c5501a.m26787b()).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(this.f28734f);
        }
        ImageView imageView3 = this.f28734f;
        if (imageView3 != null) {
            imageView3.setVisibility(0);
        }
        TextView textView2 = this.f28735g;
        if (textView2 != null) {
            textView2.setVisibility(0);
            textView2.setTextColor(c5501a.m26790d());
            textView2.setText(c5501a.m26789c());
        }
    }

    /* JADX INFO: renamed from: i */
    private final void m30092i() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideDeviceStateView", "bindVM: " + this.f28752x);
        }
        if (this.f28752x) {
            return;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        this.f28745q = c5978bM34245v != null ? (C5506f) c5978bM34245v.mo25969c(C5506f.class) : null;
        LifecycleOwner lifecycleOwnerM34231h = C6784b.m34169g0().m34231h();
        if (lifecycleOwnerM34231h == null || this.f28745q == null) {
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideDeviceStateView", "bindVM run:" + this.f28745q);
        }
        this.f28752x = true;
        C5506f c5506f = this.f28745q;
        if (c5506f != null) {
            c5506f.m26832e().observe(lifecycleOwnerM34231h, m30093j());
            c5506f.m26833f().observe(lifecycleOwnerM34231h, m30095l());
            c5506f.m26835h().observe(lifecycleOwnerM34231h, m30097n());
            c5506f.m26836i().observe(lifecycleOwnerM34231h, m30098o());
            c5506f.m26834g().observe(lifecycleOwnerM34231h, m30096m());
            c5506f.m26831d().observe(lifecycleOwnerM34231h, m30094k());
        }
    }

    /* JADX INFO: renamed from: j */
    private final InterfaceC1017b0<C5502b> m30093j() {
        return (InterfaceC1017b0) this.f28746r.getValue();
    }

    /* JADX INFO: renamed from: k */
    private final InterfaceC1017b0<C5501a> m30094k() {
        return (InterfaceC1017b0) this.f28751w.getValue();
    }

    /* JADX INFO: renamed from: l */
    private final InterfaceC1017b0<C5504d> m30095l() {
        return (InterfaceC1017b0) this.f28748t.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final InterfaceC1017b0<C5505e> m30096m() {
        return (InterfaceC1017b0) this.f28750v.getValue();
    }

    /* JADX INFO: renamed from: n */
    private final InterfaceC1017b0<C5507g> m30097n() {
        return (InterfaceC1017b0) this.f28747s.getValue();
    }

    /* JADX INFO: renamed from: o */
    private final InterfaceC1017b0<C5508h> m30098o() {
        return (InterfaceC1017b0) this.f28749u.getValue();
    }

    /* JADX INFO: renamed from: p */
    private final void m30099p() {
        ViewGroup viewGroup = this.f28730b;
        if (viewGroup == null) {
            LogUtil.m37974e("RGSimpleGuideDeviceStateView", "mRootViewGroup == null");
            return;
        }
        this.f28737i = (ViewGroup) viewGroup.findViewById(C4662R.id.bnav_rg_device_status_container);
        this.f28732d = (ViewGroup) viewGroup.findViewById(C4662R.id.bnav_rg_sg_satelite_panel);
        this.f28731c = (TextView) viewGroup.findViewById(C4662R.id.bnav_rg_sg_satelite_num);
        this.f28733e = (ImageView) viewGroup.findViewById(C4662R.id.bnav_rg_sg_satelite_icon);
        this.f28734f = (ImageView) viewGroup.findViewById(C4662R.id.bnav_rg_indoor_park_bluetooth_icon);
        this.f28735g = (TextView) viewGroup.findViewById(C4662R.id.bnav_rg_indoor_park_bluetooth_desc);
        this.f28736h = (ImageView) viewGroup.findViewById(C4662R.id.bnav_rg_sg_volume_icon);
        this.f28738j = viewGroup.findViewById(C4662R.id.bnav_rg_service_area_panel);
        this.f28739k = (TextView) viewGroup.findViewById(C4662R.id.bnav_rg_service_area_subscribed_num);
        this.f28740l = viewGroup.findViewById(C4662R.id.bnav_rg_vdr_signal_panel);
        this.f28741m = (TextView) viewGroup.findViewById(C4662R.id.bnav_rg_vdr_signal_tv);
        this.f28742n = (ImageView) viewGroup.findViewById(C4662R.id.bnav_rg_vdr_signal_icon);
        this.f28744p = (ImageView) viewGroup.findViewById(C4662R.id.bnav_rg_cur_area_state_label);
        ImageView imageView = this.f28736h;
        if (imageView == null) {
            return;
        }
        imageView.setTag(null);
    }

    /* JADX INFO: renamed from: q */
    private final void m30100q() {
        C5506f c5506f = this.f28745q;
        if (c5506f != null) {
            this.f28752x = false;
            c5506f.m26832e().removeObserver(m30093j());
            c5506f.m26833f().removeObserver(m30095l());
            c5506f.m26835h().removeObserver(m30097n());
            c5506f.m26836i().removeObserver(m30098o());
            c5506f.m26834g().removeObserver(m30096m());
            c5506f.m26831d().removeObserver(m30094k());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m30103b() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSimpleGuideDeviceStateView", "default simple exitVdrLowPrecisionGuide: ");
        }
        this.f28743o = false;
    }

    /* JADX INFO: renamed from: c */
    public final void m30104c() {
    }

    /* JADX INFO: renamed from: d */
    public final void m30105d() {
        ViewGroup viewGroup = this.f28737i;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX INFO: renamed from: e */
    public final void m30106e() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGSimpleGuideDeviceStateView", "default simple intoVdrLowPrecisionGuide: " + this.f28743o);
        }
        this.f28743o = true;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m30107f() {
        return this.f28743o;
    }

    /* JADX INFO: renamed from: g */
    public final void m30108g() {
        m30092i();
    }

    /* JADX INFO: renamed from: h */
    public final void m30109h() {
        ViewGroup viewGroup = this.f28737i;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.guidepanel.e$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m30102a(ViewGroup viewGroup, int i10) {
        this.f28730b = viewGroup;
        m30099p();
    }

    /* JADX INFO: renamed from: a */
    public final void m30101a() {
        this.f28743o = false;
        C7089k.m37846a(this.f28733e);
        C7089k.m37846a(this.f28736h);
        ImageView imageView = this.f28736h;
        if (imageView != null) {
            imageView.setTag(null);
        }
        m30100q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30081a(C5502b c5502b) {
        ImageView imageView = this.f28744p;
        if (imageView != null) {
            if (c5502b != null && c5502b.m26794c() && c5502b.m26795d()) {
                imageView.setVisibility(0);
                imageView.setImageResource(c5502b.m26792a());
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30084a(C5507g c5507g) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideDeviceStateView", "onChangeVdrState: " + c5507g);
        }
        if (c5507g != null && c5507g.m26863e()) {
            View view = this.f28740l;
            if (view != null) {
                view.setVisibility(0);
            }
            TextView textView = this.f28741m;
            if (textView != null) {
                textView.setText(c5507g.m26854a());
            }
            if (this.f28742n != null && !TextUtils.isEmpty(c5507g.m26862d())) {
                Context context = this.f28729a;
                context.getClass();
                ImageLoader.with(context.getApplicationContext()).load(c5507g.m26862d()).diskCacheStrategy(ImageDiskCacheStrategy.SOURCE).into(this.f28742n);
                return;
            } else {
                ImageView imageView = this.f28742n;
                if (imageView != null) {
                    imageView.setImageResource(c5507g.m26858b());
                    return;
                }
                return;
            }
        }
        View view2 = this.f28740l;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30082a(C5504d c5504d) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideDeviceStateView", "onChangeSatelliteSignal: " + c5504d);
        }
        if (c5504d != null) {
            boolean zM26850f = c5504d.m26850f();
            ViewGroup viewGroup = this.f28732d;
            if (!zM26850f) {
                if (viewGroup == null) {
                    return;
                }
                viewGroup.setVisibility(8);
                return;
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            ImageView imageView = this.f28733e;
            if (imageView != null) {
                imageView.setImageResource(c5504d.m26839a());
            }
            TextView textView = this.f28731c;
            if (textView != null) {
                textView.setTextColor(c5504d.m26848d());
            }
            TextView textView2 = this.f28731c;
            if (textView2 != null) {
                textView2.setText(c5504d.m26846c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30083a(C5505e c5505e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideDeviceStateView", "onChangeServiceSubscribe: " + c5505e);
        }
        if (c5505e.m26853b()) {
            TextView textView = this.f28739k;
            if (textView != null) {
                textView.setText(String.valueOf(c5505e.m26851a()));
            }
            View view = this.f28738j;
            if (view == null) {
                return;
            }
            view.setVisibility(0);
            return;
        }
        View view2 = this.f28738j;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m30085a(C5508h c5508h) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGSimpleGuideDeviceStateView", "onChangeVolumeIcon: " + c5508h);
        }
        boolean zM26867b = c5508h.m26867b();
        ImageView imageView = this.f28736h;
        if (!zM26867b) {
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(8);
        } else {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            ImageView imageView2 = this.f28736h;
            if (imageView2 != null) {
                imageView2.setImageResource(c5508h.m26864a());
            }
        }
    }
}
