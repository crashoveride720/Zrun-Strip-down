package p016an;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0759b3;
import androidx.core.view.C0808n1;
import androidx.fragment.app.C1004v0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import androidx.lifecycle.InterfaceC1031h;
import androidx.lifecycle.LifecycleOwner;
import bm.AbstractC1757i6;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.p259uc.crashsdk.export.ExitType;
import com.zijun.zrun.R;
import com.zijun.zrun.core.services.SportForegroundService;
import com.zijun.zrun.p266ui.sport.C12841a;
import com.zijun.zrun.p266ui.sport.EnumC12842b;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kn.C15477v;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p034bl.AbstractC1636e;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p402j1.C14715a;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p583qj.C17709h;
import p610rk.C18163l;
import p610rk.InterfaceC18154c;
import p610rk.InterfaceC18155d;
import p610rk.InterfaceC18162k;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p700wa.C19685a;
import p737xl.C20206a;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;
import p766yo.AbstractC20858j0;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import p789zl.C21295i;
import pl.C17472a;

/* JADX INFO: renamed from: an.t2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0426t2 extends AbstractC1636e<AbstractC1757i6> {

    /* JADX INFO: renamed from: q */
    public static final a f1598q = new a(null);

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f1599i;

    /* JADX INFO: renamed from: j */
    public EnumC12842b f1600j;

    /* JADX INFO: renamed from: k */
    public boolean f1601k;

    /* JADX INFO: renamed from: l */
    public InterfaceC18155d f1602l;

    /* JADX INFO: renamed from: m */
    public InterfaceC18154c f1603m;

    /* JADX INFO: renamed from: n */
    public final b f1604n;

    /* JADX INFO: renamed from: o */
    public boolean f1605o;

    /* JADX INFO: renamed from: p */
    public boolean f1606p;

    /* JADX INFO: renamed from: an.t2$b */
    public static final class b implements InterfaceC18162k {
        public b() {
        }

        @Override // p610rk.InterfaceC18162k
        /* JADX INFO: renamed from: a */
        public void mo1606a(C18163l c18163l, float f10, float f11, int i10) {
            c18163l.getClass();
            InterfaceC18155d interfaceC18155d = C0426t2.this.f1602l;
            if (interfaceC18155d != null) {
                interfaceC18155d.mo82883c(c18163l);
            }
        }

        @Override // p610rk.InterfaceC18162k
        public void onError(int i10, String str) {
            str.getClass();
            C15836a.f84054a.m80962q(C0426t2.this.m8332m()).mo80959n("首页定位失败 code=" + i10 + " msg=" + str, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: an.t2$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.SportFragment$observe$1", m71961f = "SportFragment.kt", m71962l = {ExitType.UNEXP_BACKGROUND_CRASH}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1608h;

        /* JADX INFO: renamed from: an.t2$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.SportFragment$observe$1$1", m71961f = "SportFragment.kt", m71962l = {RGLaneInfoModel.DEFAULT_ERROR_ID}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f1610h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C0426t2 f1611i;

            /* JADX INFO: renamed from: an.t2$c$a$a, reason: collision with other inner class name */
            public static final class C21407a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C0426t2 f1612a;

                public C21407a(C0426t2 c0426t2) {
                    this.f1612a = c0426t2;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(C0430u2.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    TextView textView = ((AbstractC1757i6) this.f1612a.m8331l()).f8135K;
                    C15518n0 c15518n0 = C15518n0.f83341a;
                    textView.setText(String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{C13431b.m71956c(aVar.m1616a())}, 1)));
                    ((AbstractC1757i6) this.f1612a.m8331l()).f8138N.setText(this.f1612a.getString(R.string.sport_month_total, C13431b.m71956c(aVar.m1617b())));
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0426t2 c0426t2, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f1611i = c0426t2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f1611i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f1610h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<C0430u2.a> interfaceC2041k0M1613T = this.f1611i.m1594R().m1613T();
                    C21407a c21407a = new C21407a(this.f1611i);
                    this.f1610h = 1;
                    if (interfaceC2041k0M1613T.mo1397a(c21407a, this) == objM10689f) {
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

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C0426t2.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1608h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                LifecycleOwner viewLifecycleOwner = C0426t2.this.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(C0426t2.this, null);
                this.f1608h = 1;
                if (C1030g0.m5278b(viewLifecycleOwner, bVar, aVar, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: an.t2$d */
    public static final class d implements OnPermissionCallback {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FragmentActivity f1614b;

        public d(FragmentActivity fragmentActivity) {
            this.f1614b = fragmentActivity;
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                XXPermissions.startPermissionActivity((Activity) this.f1614b, Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION);
            } else {
                PopTip.show(R.string.sport_permission_denied);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(List<String> list, boolean z10) {
            list.getClass();
            if (z10) {
                C0426t2.this.m1603a0();
            } else {
                PopTip.show(R.string.sport_permission_denied);
            }
        }
    }

    /* JADX INFO: renamed from: an.t2$f */
    public static final class f extends AbstractC15528u implements InterfaceC16556a<Fragment> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f1620f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Fragment fragment) {
            super(0);
            this.f1620f = fragment;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.f1620f;
        }
    }

    /* JADX INFO: renamed from: an.t2$g */
    public static final class g extends AbstractC15528u implements InterfaceC16556a<InterfaceC1018b1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f1621f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC16556a interfaceC16556a) {
            super(0);
            this.f1621f = interfaceC16556a;
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1018b1 invoke() {
            return (InterfaceC1018b1) this.f1621f.invoke();
        }
    }

    /* JADX INFO: renamed from: an.t2$h */
    public static final class h extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC20227i f1622f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1622f = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return C1004v0.m5167c(this.f1622f).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: an.t2$i */
    public static final class i extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f1623f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f1624g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC16556a interfaceC16556a, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1623f = interfaceC16556a;
            this.f1624g = interfaceC20227i;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f1623f;
            if (interfaceC16556a != null && (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) != null) {
                return abstractC15623a;
            }
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f1624g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return interfaceC1031h != null ? interfaceC1031h.getDefaultViewModelCreationExtras() : AbstractC15623a.a.f83571b;
        }
    }

    /* JADX INFO: renamed from: an.t2$j */
    public static final class j extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f1625f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC20227i f1626g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Fragment fragment, InterfaceC20227i interfaceC20227i) {
            super(0);
            this.f1625f = fragment;
            this.f1626g = interfaceC20227i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            C1068z0.c defaultViewModelProviderFactory;
            InterfaceC1018b1 interfaceC1018b1M5167c = C1004v0.m5167c(this.f1626g);
            InterfaceC1031h interfaceC1031h = interfaceC1018b1M5167c instanceof InterfaceC1031h ? (InterfaceC1031h) interfaceC1018b1M5167c : null;
            return (interfaceC1031h == null || (defaultViewModelProviderFactory = interfaceC1031h.getDefaultViewModelProviderFactory()) == null) ? this.f1625f.getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
        }
    }

    public C0426t2() {
        InterfaceC20227i interfaceC20227iM95604b = C20228j.m95604b(EnumC20229k.NONE, new g(new f(this)));
        this.f1599i = C1004v0.m5166b(this, C15512k0.m79893b(C0430u2.class), new h(interfaceC20227iM95604b), new i(null, interfaceC20227iM95604b), new j(this, interfaceC20227iM95604b));
        this.f1600j = EnumC12842b.RUN;
        this.f1604n = new b();
    }

    /* JADX INFO: renamed from: A */
    public static boolean m1570A(C0426t2 c0426t2, MessageDialog messageDialog, View view) {
        c0426t2.f1606p = false;
        C20206a c20206a = C20206a.f99975a;
        Context contextRequireContext = c0426t2.requireContext();
        contextRequireContext.getClass();
        c20206a.m95549b(contextRequireContext);
        return false;
    }

    /* JADX INFO: renamed from: B */
    public static void m1571B(C0426t2 c0426t2, View view) {
        c0426t2.m1605c0(false);
    }

    /* JADX INFO: renamed from: C */
    public static void m1572C(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/SportRecordsActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: D */
    public static void m1573D(C0426t2 c0426t2, View view) {
        c0426t2.m1602Z(EnumC12842b.RIDE);
    }

    /* JADX INFO: renamed from: E */
    public static boolean m1574E(C0426t2 c0426t2, MessageDialog messageDialog, View view) {
        c0426t2.f1605o = false;
        c0426t2.m1599W();
        return false;
    }

    /* JADX INFO: renamed from: F */
    public static void m1575F(C0426t2 c0426t2, View view) {
        c0426t2.m1602Z(EnumC12842b.RUN);
    }

    /* JADX INFO: renamed from: G */
    public static void m1576G(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/SportSettingActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: s */
    public static C20221e0 m1580s(C0426t2 c0426t2, boolean z10) {
        C19531e.m93722s(C17709h.m86336c("/app/SportActivity").m93735w("extra_sport_type", c0426t2.f1600j.m69391g()).m93733u("extra_sport_indoor", z10), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: t */
    public static void m1581t(C0426t2 c0426t2, View view) {
        c0426t2.m1602Z(EnumC12842b.CLIMB);
    }

    /* JADX INFO: renamed from: u */
    public static void m1582u(C0426t2 c0426t2, View view) {
        c0426t2.m1602Z(EnumC12842b.WALK);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m1583v(C0426t2 c0426t2, MessageDialog messageDialog, View view) {
        c0426t2.f1605o = false;
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m1584w(C0426t2 c0426t2, C20206a.a aVar, MessageDialog messageDialog, View view) {
        c0426t2.f1606p = false;
        c0426t2.m1600X(aVar);
        return false;
    }

    /* JADX INFO: renamed from: x */
    public static void m1585x(C0426t2 c0426t2, View view) {
        c0426t2.m1605c0(true);
    }

    /* JADX INFO: renamed from: y */
    public static void m1586y(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/SportTrackListActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: z */
    public static void m1587z(final C0426t2 c0426t2, View view) {
        final boolean zM1593Q = c0426t2.m1593Q();
        C15477v c15477v = C15477v.f83288a;
        FragmentActivity fragmentActivityRequireActivity = c0426t2.requireActivity();
        fragmentActivityRequireActivity.getClass();
        c15477v.m79847e(fragmentActivityRequireActivity, zM1593Q, new InterfaceC16556a() { // from class: an.j2
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C0426t2.m1580s(this.f1361a, zM1593Q);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public final void m1588K() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Window window = activity.getWindow();
        C0808n1.m4223b(window, false);
        window.setStatusBarColor(C14715a.m76421b(activity, R.color.theme_background));
        new C0759b3(window, window.getDecorView()).m3933c(true);
        LinearLayout linearLayout = ((AbstractC1757i6) m8331l()).f8133I;
        linearLayout.getClass();
        C19685a.m94168g(linearLayout, false, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    public final void m1589M() {
        TextView textView = ((AbstractC1757i6) m8331l()).f8137M;
        textView.setBackgroundResource(!this.f1601k ? R.drawable.bg_sport_toggle_thumb : 0);
        textView.setTextColor(C14715a.m76421b(requireContext(), !this.f1601k ? R.color.font_color_black : R.color.white));
        textView.setTypeface(null, !this.f1601k ? 1 : 0);
        TextView textView2 = ((AbstractC1757i6) m8331l()).f8136L;
        textView2.setBackgroundResource(this.f1601k ? R.drawable.bg_sport_toggle_thumb : 0);
        textView2.setTextColor(C14715a.m76421b(requireContext(), this.f1601k ? R.color.font_color_black : R.color.white));
        textView2.setTypeface(null, this.f1601k ? 1 : 0);
    }

    /* JADX INFO: renamed from: N */
    public final void m1590N(TextView textView, boolean z10) {
        textView.setBackgroundResource(z10 ? R.drawable.bg_sport_tab_pill : 0);
        textView.setTextColor(C14715a.m76421b(requireContext(), z10 ? R.color.white : R.color.font_color_black));
        textView.setTypeface(null, z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: O */
    public final void m1591O() {
        if (!isAdded() || !m1597U() || m1593Q() || m1595S() || this.f1605o) {
            return;
        }
        this.f1605o = true;
        MessageDialog.build().setTitle(R.string.sport_perm_location_title).setMessage(R.string.sport_perm_location_message).setOkButton(R.string.sport_perm_location_go, new OnDialogButtonClickListener() { // from class: an.h2
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C0426t2.m1574E(this.f1353a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(R.string.sport_perm_location_cancel, new OnDialogButtonClickListener() { // from class: an.i2
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C0426t2.m1583v(this.f1357a, (MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: P */
    public final void m1592P() {
        final C20206a.a aVarM95550c;
        if (C12841a.f72396a.m69353G() || this.f1606p || (aVarM95550c = C20206a.f99975a.m95550c()) == null) {
            return;
        }
        this.f1606p = true;
        MessageDialog.build().setTitle(R.string.sport_restore_title).setMessage(R.string.sport_restore_message).setOkButton(R.string.sport_restore_continue, new OnDialogButtonClickListener() { // from class: an.f2
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C0426t2.m1584w(this.f1197a, aVarM95550c, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(R.string.sport_restore_abandon, new OnDialogButtonClickListener() { // from class: an.g2
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return C0426t2.m1570A(this.f1201a, (MessageDialog) baseDialog, view);
            }
        }).show();
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m1593Q() {
        return this.f1600j == EnumC12842b.RUN && this.f1601k;
    }

    /* JADX INFO: renamed from: R */
    public final C0430u2 m1594R() {
        return (C0430u2) this.f1599i.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final boolean m1595S() {
        Context context = getContext();
        if (context == null) {
            return false;
        }
        return XXPermissions.isGrantedPermissions(context, Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T */
    public final void m1596T() {
        InterfaceC18155d interfaceC18155dM85425b = C17472a.f89091a.m85425b();
        this.f1602l = interfaceC18155dM85425b;
        if (interfaceC18155dM85425b == null) {
            C15836a.f84054a.m80962q(m8332m()).mo80959n("无百度地图实现，首页地图区留白", new Object[0]);
            return;
        }
        FrameLayout frameLayout = ((AbstractC1757i6) m8331l()).f8130F;
        frameLayout.getClass();
        interfaceC18155dM85425b.mo82881a(frameLayout, C14715a.m76421b(requireContext(), R.color.theme_color));
        interfaceC18155dM85425b.mo82887g(true);
        if (XXPermissions.isGrantedPermissions(requireContext(), Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION)) {
            m1603a0();
        }
    }

    /* JADX INFO: renamed from: U */
    public final boolean m1597U() {
        BottomNavigationView bottomNavigationView;
        FragmentActivity activity = getActivity();
        return (activity == null || (bottomNavigationView = (BottomNavigationView) activity.findViewById(R.id.bnv)) == null || bottomNavigationView.getSelectedItemId() != R.id.f_sport) ? false : true;
    }

    /* JADX INFO: renamed from: V */
    public final void m1598V() {
        m1591O();
    }

    /* JADX INFO: renamed from: W */
    public final void m1599W() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        XXPermissions.with(activity).permission(Permission.ACCESS_FINE_LOCATION, Permission.ACCESS_COARSE_LOCATION).request(new d(activity));
    }

    /* JADX INFO: renamed from: X */
    public final void m1600X(C20206a.a aVar) {
        Context applicationContext = requireContext().getApplicationContext();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new e(applicationContext, aVar, null), 3, null);
    }

    /* JADX INFO: renamed from: Y */
    public final void m1601Y() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.getWindow().setStatusBarColor(0);
        C19685a.m94162a(activity, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Z */
    public final void m1602Z(EnumC12842b enumC12842b) {
        this.f1600j = enumC12842b;
        TextView textView = ((AbstractC1757i6) m8331l()).f8141Q;
        textView.getClass();
        EnumC12842b enumC12842b2 = EnumC12842b.RUN;
        m1590N(textView, enumC12842b == enumC12842b2);
        TextView textView2 = ((AbstractC1757i6) m8331l()).f8142R;
        textView2.getClass();
        m1590N(textView2, enumC12842b == EnumC12842b.WALK);
        TextView textView3 = ((AbstractC1757i6) m8331l()).f8140P;
        textView3.getClass();
        m1590N(textView3, enumC12842b == EnumC12842b.RIDE);
        TextView textView4 = ((AbstractC1757i6) m8331l()).f8139O;
        textView4.getClass();
        m1590N(textView4, enumC12842b == EnumC12842b.CLIMB);
        ((AbstractC1757i6) m8331l()).f8131G.setVisibility(enumC12842b == enumC12842b2 ? 0 : 8);
        if (m1593Q()) {
            m1604b0();
        } else {
            m1603a0();
        }
        m1594R().m1615V(enumC12842b);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m1603a0() {
        if (!m1593Q() && this.f1603m == null && m1595S()) {
            InterfaceC18154c interfaceC18154cM85424a = C17472a.f89091a.m85424a();
            Context applicationContext = requireContext().getApplicationContext();
            applicationContext.getClass();
            interfaceC18154cM85424a.start(applicationContext, this.f1604n);
            this.f1603m = interfaceC18154cM85424a;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final void m1604b0() {
        InterfaceC18154c interfaceC18154c = this.f1603m;
        if (interfaceC18154c != null) {
            interfaceC18154c.stop();
        }
        this.f1603m = null;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m1605c0(boolean z10) {
        if (this.f1601k == z10) {
            return;
        }
        this.f1601k = z10;
        C21275b0.f103086a.m99175p("sport_indoor", Boolean.valueOf(z10));
        m1589M();
        if (z10) {
            m1604b0();
        } else {
            m1603a0();
        }
    }

    @Override // p034bl.AbstractC1634c
    /* JADX INFO: renamed from: k */
    public int mo1277k() {
        return R.layout.fragment_sport_home;
    }

    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onDestroyView() {
        m1604b0();
        InterfaceC18155d interfaceC18155d = this.f1602l;
        if (interfaceC18155d != null) {
            interfaceC18155d.onDestroy();
        }
        this.f1602l = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (z10) {
            m1601Y();
            m1604b0();
            InterfaceC18155d interfaceC18155d = this.f1602l;
            if (interfaceC18155d != null) {
                interfaceC18155d.onPause();
                return;
            }
            return;
        }
        m1588K();
        InterfaceC18155d interfaceC18155d2 = this.f1602l;
        if (interfaceC18155d2 != null) {
            interfaceC18155d2.onResume();
        }
        m1603a0();
        m1591O();
    }

    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onPause() {
        InterfaceC18155d interfaceC18155d;
        super.onPause();
        if (isHidden() || (interfaceC18155d = this.f1602l) == null) {
            return;
        }
        interfaceC18155d.onPause();
    }

    @Override // p034bl.AbstractC1636e, p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m1594R().m1615V(this.f1600j);
        if (!isHidden()) {
            m1588K();
            InterfaceC18155d interfaceC18155d = this.f1602l;
            if (interfaceC18155d != null) {
                interfaceC18155d.onResume();
            }
            m1603a0();
            m1591O();
        }
        C21275b0.f103086a.m99178s("kv_main_return_tab");
        m1592P();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: p */
    public void mo1278p() {
        if (C21295i.f103124a.m99216b()) {
            ((AbstractC1757i6) m8331l()).f8141Q.setOnClickListener(new View.OnClickListener() { // from class: an.e2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1575F(this.f1194a, view);
                }
            });
            ((AbstractC1757i6) m8331l()).f8142R.setOnClickListener(new View.OnClickListener() { // from class: an.k2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1582u(this.f1511a, view);
                }
            });
            ((AbstractC1757i6) m8331l()).f8140P.setOnClickListener(new View.OnClickListener() { // from class: an.l2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1573D(this.f1513a, view);
                }
            });
            ((AbstractC1757i6) m8331l()).f8139O.setOnClickListener(new View.OnClickListener() { // from class: an.m2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1581t(this.f1516a, view);
                }
            });
            this.f1601k = C21275b0.m99160b(C21275b0.f103086a, "sport_indoor", false, 2, null);
            m1589M();
            ((AbstractC1757i6) m8331l()).f8137M.setOnClickListener(new View.OnClickListener() { // from class: an.n2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1571B(this.f1520a, view);
                }
            });
            ((AbstractC1757i6) m8331l()).f8136L.setOnClickListener(new View.OnClickListener() { // from class: an.o2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1585x(this.f1521a, view);
                }
            });
            ((AbstractC1757i6) m8331l()).f8127C.setOnClickListener(new View.OnClickListener() { // from class: an.p2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1587z(this.f1524a, view);
                }
            });
            ((AbstractC1757i6) m8331l()).f8125A.setOnClickListener(new View.OnClickListener() { // from class: an.q2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1572C(view);
                }
            });
            ((AbstractC1757i6) m8331l()).f8128D.setOnClickListener(new View.OnClickListener() { // from class: an.r2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1586y(view);
                }
            });
            ((AbstractC1757i6) m8331l()).f8126B.setOnClickListener(new View.OnClickListener() { // from class: an.s2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C0426t2.m1576G(view);
                }
            });
            m1588K();
            m1596T();
            m1602Z(this.f1600j);
        }
    }

    @Override // p034bl.AbstractC1636e
    /* JADX INFO: renamed from: r */
    public void mo1279r() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        C20852i.m97865d(C1049q.m5330a(viewLifecycleOwner), null, null, new c(null), 3, null);
    }

    /* JADX INFO: renamed from: an.t2$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: an.t2$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.SportFragment$restoreAndEnter$1", m71961f = "SportFragment.kt", m71962l = {433}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f1615h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f1616i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C20206a.a f1617j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, C20206a.a aVar, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f1616i = context;
            this.f1617j = aVar;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f1616i, this.f1617j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f1615h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AbstractC20858j0 abstractC20858j0M97804b = C20834e1.m97804b();
                a aVar = new a(this.f1616i, null);
                this.f1615h = 1;
                obj = C20842g.m97842g(abstractC20858j0M97804b, aVar, this);
                if (obj == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C12841a c12841a = C12841a.f72396a;
            Context context = this.f1616i;
            context.getClass();
            c12841a.m69357K(context, this.f1617j, (List) obj);
            SportForegroundService.C12360a c12360a = SportForegroundService.f69716e;
            Context context2 = this.f1616i;
            context2.getClass();
            c12360a.m67069a(context2);
            C19531e.m93722s(C17709h.m86336c("/app/SportActivity").m93735w("extra_sport_type", this.f1617j.m95560g()).m93733u("extra_sport_indoor", this.f1617j.m95557d()).m93735w("extra_sport_track_id", this.f1617j.m95558e()), null, null, 3, null);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: an.t2$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.SportFragment$restoreAndEnter$1$points$1", m71961f = "SportFragment.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super List<? extends C18163l>>, Object> {

            /* JADX INFO: renamed from: h */
            public int f1618h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Context f1619i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f1619i = context;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f1619i, interfaceC2014e);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<C18163l>> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f1618h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                C20206a c20206a = C20206a.f99975a;
                Context context = this.f1619i;
                context.getClass();
                return c20206a.m95551d(context);
            }

            @Override // no.InterfaceC16571p
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super List<? extends C18163l>> interfaceC2014e) {
                return invoke2(interfaceC20877n0, (InterfaceC2014e<? super List<C18163l>>) interfaceC2014e);
            }
        }
    }
}
