package cn;

import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.LifecycleOwner;
import bm.AbstractC1644a5;
import bo.InterfaceC2014e;
import co.C2524c;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.qix.library.bean.BadgeInfoReturn;
import com.zijun.zrun.R;
import java.util.List;
import ml.InterfaceC16036c2;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p409j8.C14800v;
import p467lq.C15836a;
import p583qj.C17709h;
import p585ql.C17726d0;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import pk.EnumC17471d;

/* JADX INFO: renamed from: cn.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2362g0 extends AbstractC1636e<AbstractC1644a5> {

    /* JADX INFO: renamed from: i */
    public final List<String> f10742i = C20803r.m97728o(C14800v.m76699b(R.string.common_low), C14800v.m76699b(R.string.common_mid), C14800v.m76699b(R.string.common_high));

    /* JADX INFO: renamed from: j */
    public final List<String> f10743j = C20803r.m97728o(C14800v.m76699b(R.string.common_extra_low), C14800v.m76699b(R.string.common_low), C14800v.m76699b(R.string.common_mid), C14800v.m76699b(R.string.common_high));

    /* JADX INFO: renamed from: cn.g0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeSettingsFragment$observe$1", m71961f = "BadgeSettingsFragment.kt", m71962l = {48}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10744h;

        /* JADX INFO: renamed from: cn.g0$a$a, reason: collision with other inner class name */
        public static final class C21464a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C2362g0 f10746a;

            public C21464a(C2362g0 c2362g0) {
                this.f10746a = c2362g0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(BadgeInfoReturn badgeInfoReturn, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f10746a.m9940E();
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2362g0.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10744h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<BadgeInfoReturn> interfaceC2041k0M86767B1 = C17762r.f90892k1.m86958a().m86767B1();
                C21464a c21464a = new C21464a(C2362g0.this);
                this.f10744h = 1;
                if (interfaceC2041k0M86767B1.mo1397a(c21464a, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C19620j0.m93943a();
            return null;
        }
    }

    /* JADX INFO: renamed from: cn.g0$b */
    public static final class b extends OnBindView<CustomDialog> {
        public b(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m9944a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static void m9945b(WheelView wheelView, C2362g0 c2362g0, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("当前选择: " + str, new Object[0]);
            ((AbstractC1644a5) c2362g0.m8331l()).f7431G.setText(str.toString());
            C21275b0.f103086a.m99175p("video_fps", Integer.valueOf(wheelView.getCurrentPosition()));
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            wheelView.setData(C2362g0.this.f10743j);
            wheelView.setTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setCurvedEnabled(true);
            wheelView.setCurtainEnabled(true);
            wheelView.setSelectedTextBold(true);
            wheelView.setTextSize(60.0f);
            wheelView.setSelectedTextSize(60.0f);
            wheelView.setCurtainCorner(1);
            wheelView.setCurtainRadius(40.0f);
            wheelView.setCyclicEnabled(false);
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final C2362g0 c2362g0 = C2362g0.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: cn.h0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2362g0.b.m9945b(wheelView, c2362g0, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: cn.i0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2362g0.b.m9944a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: cn.g0$c */
    public static final class c extends OnBindView<CustomDialog> {
        public c(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m9946a(CustomDialog customDialog, View view) {
            customDialog.dismiss();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static void m9947b(WheelView wheelView, C2362g0 c2362g0, CustomDialog customDialog, View view) {
            String str = (String) wheelView.getCurrentItem();
            C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("当前选择: " + str + " index: " + wheelView.getCurrentPosition(), new Object[0]);
            ((AbstractC1644a5) c2362g0.m8331l()).f7432H.setText(str);
            C21275b0.f103086a.m99175p("video_hd", Integer.valueOf(wheelView.getCurrentPosition()));
            customDialog.dismiss();
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(final CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            final WheelView wheelView = (WheelView) view.findViewById(R.id.wheel_view);
            wheelView.setData(C2362g0.this.f10742i);
            wheelView.setTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setSelectedTextColor(C14784f.m76622a(R.color.theme_color));
            wheelView.setCurvedEnabled(true);
            wheelView.setCurtainEnabled(true);
            wheelView.setSelectedTextBold(true);
            wheelView.setTextSize(60.0f);
            wheelView.setSelectedTextSize(60.0f);
            wheelView.setCurtainCorner(1);
            wheelView.setCurtainRadius(40.0f);
            wheelView.setCyclicEnabled(false);
            Button button = (Button) view.findViewById(R.id.ok_bt);
            final C2362g0 c2362g0 = C2362g0.this;
            button.setOnClickListener(new View.OnClickListener() { // from class: cn.j0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2362g0.c.m9947b(wheelView, c2362g0, customDialog, view2);
                }
            });
            ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: cn.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C2362g0.c.m9946a(customDialog, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: cn.g0$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.BadgeSettingsFragment$showUnbindDeviceDialog$2$1", m71961f = "BadgeSettingsFragment.kt", m71962l = {222}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10749h;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2362g0.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f10749h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15836a.f84054a.m80962q(C2362g0.this.m8332m()).mo80953a("=== 开始解绑设备 ===", new Object[0]);
                    InterfaceC16036c2 interfaceC16036c2Mo66942p = C17726d0.f90531a.m86442b().mo66942p();
                    int iM85422c = EnumC17471d.BAJI.m85422c();
                    this.f10749h = 1;
                    if (interfaceC16036c2Mo66942p.mo81756b(iM85422c, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C17762r.m86744q1(C17762r.f90892k1.m86958a(), false, 1, null);
                PopTip.show(C2362g0.this.getString(R.string.device_unbind_success)).iconSuccess();
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C2362g0.this.m8332m()).mo80955c(e10, "解绑设备时发生异常", new Object[0]);
                PopTip.show(C2362g0.this.getString(R.string.device_unbind_failed)).iconError();
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m9926A(C2362g0 c2362g0, View view) {
        C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("应用版本点击", new Object[0]);
        C19531e.m93722s(C17709h.m86336c("/app/AboutActivity"), null, null, 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H */
    private final void m9930H() {
        ((AbstractC1644a5) m8331l()).f7440P.setOnClickListener(new View.OnClickListener() { // from class: cn.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2362g0.m9939z(this.f11677a, view);
            }
        });
        ((AbstractC1644a5) m8331l()).f7438N.setOnClickListener(new View.OnClickListener() { // from class: cn.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2362g0.m9933t(this.f11863a, view);
            }
        });
        ((AbstractC1644a5) m8331l()).f7430F.setOnClickListener(new View.OnClickListener() { // from class: cn.z
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2362g0.m9932s(this.f11870a, view);
            }
        });
        ((AbstractC1644a5) m8331l()).f7426B.setOnClickListener(new View.OnClickListener() { // from class: cn.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2362g0.m9926A(this.f10384a, view);
            }
        });
        ((AbstractC1644a5) m8331l()).f7428D.setOnClickListener(new View.OnClickListener() { // from class: cn.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2362g0.m9934u(this.f10482a, view);
            }
        });
        ((AbstractC1644a5) m8331l()).f7434J.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: cn.c0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                C2362g0.m9936w(this.f10584a, compoundButton, z10);
            }
        });
        ((AbstractC1644a5) m8331l()).f7436L.setOnClickListener(new View.OnClickListener() { // from class: cn.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C2362g0.m9938y(this.f10716a, view);
            }
        });
    }

    /* JADX INFO: renamed from: I */
    private final void m9931I() {
        MessageDialog message = MessageDialog.build().setTitle(getString(R.string.device_unbind)).setMessage(getString(R.string.device_unbind_confirm));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(requireContext().getColor(R.color.theme_color));
        message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: cn.e0
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C2362g0.m9937x(this.f10726a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: cn.f0
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C2362g0.m9935v((MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: s */
    public static void m9932s(C2362g0 c2362g0, View view) {
        C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("固件升级点击", new Object[0]);
        if (C17762r.f90892k1.m86958a().m86784F2()) {
            C19531e.m93722s(C17709h.m86336c("/app/UpgradeActivity"), null, null, 3, null);
        } else {
            PopTip.show(c2362g0.getString(R.string.device_not_connected)).iconError();
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m9933t(C2362g0 c2362g0, View view) {
        C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("视频帧率设置点击", new Object[0]);
        c2362g0.m9941F();
    }

    /* JADX INFO: renamed from: u */
    public static void m9934u(C2362g0 c2362g0, View view) {
        C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("意见反馈点击", new Object[0]);
        C19531e.m93722s(C17709h.m86336c("/app/FeedbackActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m9935v(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static void m9936w(C2362g0 c2362g0, CompoundButton compoundButton, boolean z10) {
        compoundButton.getClass();
        C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("视频声音开关状态变化: " + z10, new Object[0]);
        C21275b0.f103086a.m99175p("video_voice_state", Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: x */
    public static boolean m9937x(C2362g0 c2362g0, MessageDialog messageDialog, View view) {
        LifecycleOwner viewLifecycleOwner = c2362g0.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, c2362g0.new d(null), 3, null);
        return false;
    }

    /* JADX INFO: renamed from: y */
    public static void m9938y(C2362g0 c2362g0, View view) {
        C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("解绑设备点击", new Object[0]);
        if (C21275b0.f103086a.m99167a("device_bind_state", false)) {
            c2362g0.m9931I();
        } else {
            PopTip.show(c2362g0.getString(R.string.device_please_bind)).iconWarning();
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m9939z(C2362g0 c2362g0, View view) {
        C15836a.f84054a.m80962q(c2362g0.m8332m()).mo80953a("视频质量设置点击", new Object[0]);
        c2362g0.m9942G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public final void m9940E() {
        ((AbstractC1644a5) m8331l()).f7432H.setText(this.f10742i.get(C2490w.f11666a.m10582g()));
        ((AbstractC1644a5) m8331l()).f7431G.setText(this.f10743j.get(C21275b0.f103086a.m99171i("video_fps", 1)));
    }

    /* JADX INFO: renamed from: F */
    public final void m9941F() {
        CustomDialog.show(new b(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: G */
    public final void m9942G() {
        CustomDialog.show(new c(R.layout.single_picker_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_badge_settings;
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m9940E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        m9940E();
        ((AbstractC1644a5) m8331l()).f7434J.setChecked(C21275b0.f103086a.m99167a("video_voice_state", true));
        m9930H();
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new a(null), 3, null);
    }
}
