package com.zijun.zrun.p266ui.main.badge;

import android.content.ComponentName;
import android.content.pm.PackageInfo;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Toast;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import bm.AbstractC1752i1;
import bo.InterfaceC2014e;
import cn.C2362g0;
import cn.C2434p;
import cn.C2474u;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.Permission;
import com.hjq.permissions.XXPermissions;
import com.kongzue.dialogx.dialogs.MessageDialog;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.util.TextInfo;
import com.zijun.zrun.MyApp;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.core.services.AppService;
import com.zijun.zrun.core.services.NotificationReceiver;
import com.zijun.zrun.p266ui.main.badge.HomeBadgeActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p269d.AbstractC12931v;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17761q0;
import p585ql.C17762r;
import p585ql.C17779z0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20796n;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class HomeBadgeActivity extends AbstractActivityC12349a<AbstractC1752i1> {

    /* JADX INFO: renamed from: h */
    public long f71990h;

    /* JADX INFO: renamed from: j */
    public C2434p f71992j;

    /* JADX INFO: renamed from: k */
    public C2362g0 f71993k;

    /* JADX INFO: renamed from: l */
    public C2474u f71994l;

    /* JADX INFO: renamed from: m */
    public Fragment f71995m;

    /* JADX INFO: renamed from: n */
    public C17761q0 f71996n;

    /* JADX INFO: renamed from: o */
    public boolean f71997o;

    /* JADX INFO: renamed from: p */
    public boolean f71998p;

    /* JADX INFO: renamed from: q */
    public boolean f71999q;

    /* JADX INFO: renamed from: r */
    public boolean f72000r;

    /* JADX INFO: renamed from: s */
    public boolean f72001s;

    /* JADX INFO: renamed from: i */
    public final long f71991i = 2000;

    /* JADX INFO: renamed from: t */
    public final InterfaceC20227i f72002t = C20228j.m95603a(new InterfaceC16556a() { // from class: cn.m3
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return HomeBadgeActivity.m68958P(this.f11093a);
        }
    });

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.HomeBadgeActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.HomeBadgeActivity$observeConnectionForTabs$1", m71961f = "HomeBadgeActivity.kt", m71962l = {198}, m71963m = "invokeSuspend")
    public static final class C12753a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72003h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.HomeBadgeActivity$a$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.HomeBadgeActivity$observeConnectionForTabs$1$1", m71961f = "HomeBadgeActivity.kt", m71962l = {FAUEnum.PR_TRACK_FAILED}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72005h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeBadgeActivity f72006i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.HomeBadgeActivity$a$a$a, reason: collision with other inner class name */
            public static final class C21655a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ HomeBadgeActivity f72007a;

                public C21655a(HomeBadgeActivity homeBadgeActivity) {
                    this.f72007a = homeBadgeActivity;
                }

                /* JADX INFO: renamed from: a */
                public static C20221e0 m68991a(HomeBadgeActivity homeBadgeActivity) {
                    homeBadgeActivity.m68979d0();
                    return C20221e0.f100007a;
                }

                /* JADX INFO: renamed from: c */
                public final Object m68992c(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    C17762r.a aVar = C17762r.f90892k1;
                    if (i10 == aVar.m86960c()) {
                        this.f72007a.f71998p = true;
                        this.f72007a.m68978c0();
                        boolean z10 = this.f72007a.f72000r;
                        HomeBadgeActivity homeBadgeActivity = this.f72007a;
                        if (z10) {
                            homeBadgeActivity.m68979d0();
                        } else {
                            boolean z11 = homeBadgeActivity.f71997o;
                            final HomeBadgeActivity homeBadgeActivity2 = this.f72007a;
                            if (z11) {
                                homeBadgeActivity2.m68987r0(new InterfaceC16556a() { // from class: cn.s3
                                    @Override // no.InterfaceC16556a
                                    public final Object invoke() {
                                        return HomeBadgeActivity.C12753a.a.C21655a.m68991a(homeBadgeActivity2);
                                    }
                                });
                            } else {
                                homeBadgeActivity2.f71999q = true;
                            }
                        }
                    } else if (i10 == aVar.m86963f()) {
                        this.f72007a.f71998p = false;
                        this.f72007a.f72001s = false;
                        this.f72007a.f72000r = false;
                        this.f72007a.f71999q = false;
                        this.f72007a.m68978c0();
                    } else if (i10 == aVar.m86964g()) {
                        this.f72007a.f71998p = false;
                        this.f72007a.m68978c0();
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m68992c(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.HomeBadgeActivity$a$a$b */
            public static final class b implements InterfaceC2026d<Integer> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ InterfaceC2026d f72008a;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.HomeBadgeActivity$a$a$b$a, reason: collision with other inner class name */
                public static final class C21656a<T> implements InterfaceC2028e {

                    /* JADX INFO: renamed from: a */
                    public final /* synthetic */ InterfaceC2028e f72009a;

                    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.HomeBadgeActivity$a$a$b$a$a, reason: collision with other inner class name */
                    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.HomeBadgeActivity$observeConnectionForTabs$1$1$invokeSuspend$$inlined$filter$1$2", m71961f = "HomeBadgeActivity.kt", m71962l = {50}, m71963m = "emit")
                    public static final class C21657a extends AbstractC13433d {

                        /* JADX INFO: renamed from: h */
                        public /* synthetic */ Object f72010h;

                        /* JADX INFO: renamed from: i */
                        public int f72011i;

                        /* JADX INFO: renamed from: j */
                        public Object f72012j;

                        /* JADX INFO: renamed from: k */
                        public Object f72013k;

                        /* JADX INFO: renamed from: m */
                        public Object f72015m;

                        /* JADX INFO: renamed from: n */
                        public Object f72016n;

                        /* JADX INFO: renamed from: o */
                        public int f72017o;

                        public C21657a(InterfaceC2014e interfaceC2014e) {
                            super(interfaceC2014e);
                        }

                        @Override // p314eo.AbstractC13430a
                        public final Object invokeSuspend(Object obj) {
                            this.f72010h = obj;
                            this.f72011i |= Integer.MIN_VALUE;
                            return C21656a.this.emit(null, this);
                        }
                    }

                    public C21656a(InterfaceC2028e interfaceC2028e) {
                        this.f72009a = interfaceC2028e;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // p035bp.InterfaceC2028e
                    public final Object emit(Object obj, InterfaceC2014e interfaceC2014e) throws Throwable {
                        C21657a c21657a;
                        if (interfaceC2014e instanceof C21657a) {
                            c21657a = (C21657a) interfaceC2014e;
                            int i10 = c21657a.f72011i;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c21657a.f72011i = i10 - Integer.MIN_VALUE;
                            } else {
                                c21657a = new C21657a(interfaceC2014e);
                            }
                        } else {
                            c21657a = new C21657a(interfaceC2014e);
                        }
                        Object obj2 = c21657a.f72010h;
                        Object objM10689f = C2524c.m10689f();
                        int i11 = c21657a.f72011i;
                        if (i11 == 0) {
                            C20234p.m95621b(obj2);
                            InterfaceC2028e interfaceC2028e = this.f72009a;
                            int iIntValue = ((Number) obj).intValue();
                            C17762r.a aVar = C17762r.f90892k1;
                            if (iIntValue == aVar.m86960c() || iIntValue == aVar.m86963f() || iIntValue == aVar.m86964g()) {
                                c21657a.f72012j = C13441l.m71974a(obj);
                                c21657a.f72013k = C13441l.m71974a(c21657a);
                                c21657a.f72015m = C13441l.m71974a(obj);
                                c21657a.f72016n = C13441l.m71974a(interfaceC2028e);
                                c21657a.f72017o = 0;
                                c21657a.f72011i = 1;
                                if (interfaceC2028e.emit(obj, c21657a) == objM10689f) {
                                    return objM10689f;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            C20234p.m95621b(obj2);
                        }
                        return C20221e0.f100007a;
                    }
                }

                public b(InterfaceC2026d interfaceC2026d) {
                    this.f72008a = interfaceC2026d;
                }

                @Override // p035bp.InterfaceC2026d
                /* JADX INFO: renamed from: a */
                public Object mo1397a(InterfaceC2028e<? super Integer> interfaceC2028e, InterfaceC2014e interfaceC2014e) {
                    Object objMo1397a = this.f72008a.mo1397a(new C21656a(interfaceC2028e), interfaceC2014e);
                    return objMo1397a == C2524c.m10689f() ? objMo1397a : C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeBadgeActivity homeBadgeActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72006i = homeBadgeActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72006i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72005h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    b bVar = new b(C17762r.f90892k1.m86958a().m86799K1());
                    C21655a c21655a = new C21655a(this.f72006i);
                    this.f72005h = 1;
                    if (bVar.mo1397a(c21655a, this) == objM10689f) {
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

        public C12753a(InterfaceC2014e<? super C12753a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return HomeBadgeActivity.this.new C12753a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12753a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72003h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                HomeBadgeActivity homeBadgeActivity = HomeBadgeActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(homeBadgeActivity, null);
                this.f72003h = 1;
                if (C1030g0.m5278b(homeBadgeActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.HomeBadgeActivity$b */
    public static final class C12754b extends AbstractC12931v {
        public C12754b() {
            super(true);
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: d */
        public void mo4911d() {
            HomeBadgeActivity.this.m68973i0();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.badge.HomeBadgeActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.HomeBadgeActivity$showDataSyncingDialog$2", m71961f = "HomeBadgeActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_COMPASS_LAYER}, m71963m = "invokeSuspend")
    public static final class C12755c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72019h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC16556a<C20221e0> f72021j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12755c(InterfaceC16556a<C20221e0> interfaceC16556a, InterfaceC2014e<? super C12755c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f72021j = interfaceC16556a;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return HomeBadgeActivity.this.new C12755c(this.f72021j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12755c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72019h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f72019h = 1;
                if (C20917x0.m98062a(5000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            HomeBadgeActivity.this.getMBind().f8088C.setVisibility(8);
            Toast.makeText(HomeBadgeActivity.this, R.string.badge_data_sync_complete_hint, 0).show();
            this.f72021j.invoke();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static boolean m68954K(HomeBadgeActivity homeBadgeActivity, MenuItem menuItem) {
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        if (itemId == R.id.f69568f1) {
            homeBadgeActivity.m68986q0();
            return true;
        }
        if (itemId == R.id.f69570f3) {
            homeBadgeActivity.m68988s0();
            return true;
        }
        if (itemId != R.id.f69569f2) {
            return false;
        }
        homeBadgeActivity.m68989t0();
        return true;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m68955M(HomeBadgeActivity homeBadgeActivity) {
        homeBadgeActivity.m68979d0();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static void m68956N(HomeBadgeActivity homeBadgeActivity, List list, boolean z10) {
        list.getClass();
        if (list.contains(Permission.BIND_NOTIFICATION_LISTENER_SERVICE)) {
            homeBadgeActivity.m68977v0();
        }
    }

    /* JADX INFO: renamed from: O */
    public static boolean m68957O(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: P */
    public static MessageDialog m68958P(final HomeBadgeActivity homeBadgeActivity) {
        MessageDialog message = MessageDialog.build().setTitle(homeBadgeActivity.getString(R.string.notification_title)).setMessage(homeBadgeActivity.getString(R.string.notification_message));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(homeBadgeActivity.getColor(R.color.theme_color));
        return message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(homeBadgeActivity.getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: cn.p3
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return HomeBadgeActivity.m68959Q(this.f11480a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(homeBadgeActivity.getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: cn.q3
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return HomeBadgeActivity.m68957O((MessageDialog) baseDialog, view);
            }
        });
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m68959Q(HomeBadgeActivity homeBadgeActivity, MessageDialog messageDialog, View view) {
        homeBadgeActivity.m68975m0();
        return false;
    }

    /* JADX INFO: renamed from: R */
    public static void m68960R(HomeBadgeActivity homeBadgeActivity, List list, boolean z10) {
        AppService appServiceM66881l;
        list.getClass();
        if (z10) {
            homeBadgeActivity.m68974j0();
            return;
        }
        if (list.contains(Permission.BLUETOOTH_CONNECT)) {
            MyApp.f69527f.m66896a().m66891v();
        }
        if (list.contains(Permission.READ_PHONE_STATE) && list.contains(Permission.READ_PHONE_NUMBERS) && (appServiceM66881l = MyApp.f69527f.m66896a().m66881l()) != null) {
            appServiceM66881l.m67006t();
        }
        homeBadgeActivity.m68971e0();
    }

    /* JADX INFO: renamed from: e0 */
    private final void m68971e0() {
        if (XXPermissions.isGrantedPermissions(this, Permission.BIND_NOTIFICATION_LISTENER_SERVICE) || m68972h0().isShow()) {
            return;
        }
        m68972h0().show();
    }

    /* JADX INFO: renamed from: h0 */
    private final MessageDialog m68972h0() {
        return (MessageDialog) this.f72002t.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final void m68973i0() {
        if (System.currentTimeMillis() - this.f71990h < this.f71991i) {
            moveTaskToBack(true);
            return;
        }
        Toast toastMakeText = Toast.makeText(this, R.string.common_exit_app_hint, 0);
        this.f71990h = System.currentTimeMillis();
        toastMakeText.show();
    }

    /* JADX INFO: renamed from: j0 */
    private final void m68974j0() {
        MyApp.C12341a c12341a = MyApp.f69527f;
        c12341a.m66896a().m66891v();
        m68971e0();
        AppService appServiceM66881l = c12341a.m66896a().m66881l();
        if (appServiceM66881l != null) {
            appServiceM66881l.m67006t();
        }
    }

    /* JADX INFO: renamed from: m0 */
    private final void m68975m0() {
        XXPermissions.with(this).permission(Permission.BIND_NOTIFICATION_LISTENER_SERVICE).request(new OnPermissionCallback() { // from class: cn.r3
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z10) {
                HomeBadgeActivity.m68956N(this.f11497a, list, z10);
            }
        });
    }

    /* JADX INFO: renamed from: o0 */
    private final void m68976o0() {
        getOnBackPressedDispatcher().m69801i(new C12754b());
    }

    /* JADX INFO: renamed from: v0 */
    private final void m68977v0() {
        getPackageManager().setComponentEnabledSetting(new ComponentName(this, (Class<?>) NotificationReceiver.class), 2, 1);
        getPackageManager().setComponentEnabledSetting(new ComponentName(this, (Class<?>) NotificationReceiver.class), 1, 1);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m68978c0() {
        C17762r.a aVar = C17762r.f90892k1;
        boolean z10 = aVar.m86958a().m86799K1().getValue().intValue() == aVar.m86960c() && !C12756a.f72022u.m68998a().isEmpty();
        MenuItem menuItemFindItem = getMBind().f8086A.getMenu().findItem(R.id.f69570f3);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(z10);
        }
        if (z10 || this.f71995m != this.f71994l) {
            return;
        }
        getMBind().f8086A.setSelectedItemId(R.id.f69568f1);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m68979d0() {
        if (this.f71998p && this.f71997o && !this.f72001s && C12756a.f72022u.m69000c()) {
            this.f72001s = true;
            m68980f0();
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m68980f0() {
        List<String> listM68981g0 = m68981g0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM68981g0) {
            if (m68982k0((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            m68974j0();
            return;
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (XXPermissions.isGrantedPermissions(this, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            m68974j0();
        } else {
            m68984n0(arrayList);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final List<String> m68981g0() {
        return C20803r.m97728o(Permission.POST_NOTIFICATIONS, Permission.BLUETOOTH_SCAN, Permission.BLUETOOTH_CONNECT, Permission.READ_PHONE_STATE, Permission.READ_PHONE_NUMBERS, Permission.READ_CALL_LOG, Permission.ACCESS_FINE_LOCATION, Permission.READ_SMS, Permission.RECEIVE_SMS, Permission.ANSWER_PHONE_CALLS);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_home_badge;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Window window = getWindow();
        window.getClass();
        transparentSystemBar2(window);
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        m66915D(viewM4557s);
        BottomNavigationView bottomNavigationView = getMBind().f8086A;
        bottomNavigationView.getClass();
        m66918G(bottomNavigationView);
        m68985p0();
        m68976o0();
        m68978c0();
        m68986q0();
        C17761q0 c17761q0 = new C17761q0(C1049q.m5330a(this));
        this.f71996n = c17761q0;
        c17761q0.m86661d();
        C17779z0.f91531a.m87008p(this);
        m68983l0();
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m68982k0(String str) {
        String[] strArr;
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 4096);
            return (packageInfo == null || (strArr = packageInfo.requestedPermissions) == null || !C20796n.m97661C(strArr, str)) ? false : true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m68983l0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12753a(null), 3, null);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m68984n0(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (m68982k0((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            m68974j0();
            return;
        }
        XXPermissions xXPermissionsWith = XXPermissions.with(this);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        xXPermissionsWith.permission((String[]) Arrays.copyOf(strArr, strArr.length)).request(new OnPermissionCallback() { // from class: cn.o3
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list2, boolean z10) {
                HomeBadgeActivity.m68960R(this.f11413a, list2, z10);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            C17761q0 c17761q0 = this.f71996n;
            if (c17761q0 == null) {
                C15526s.m79949m("otaCheckTrigger");
                c17761q0 = null;
            }
            c17761q0.m86660c();
            this.f71992j = null;
            this.f71993k = null;
            this.f71994l = null;
            this.f71995m = null;
            C15836a.f84054a.m80962q("HomeBadgeActivity").mo80953a("Activity销毁，Fragment缓存已清理", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("HomeBadgeActivity").mo80955c(e10, "清理Fragment缓存时发生异常", new Object[0]);
        }
        super.onDestroy();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f71997o = false;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f71997o = true;
        if (!this.f71999q || this.f72000r) {
            m68979d0();
        } else {
            this.f71999q = false;
            m68987r0(new InterfaceC16556a() { // from class: cn.l3
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return HomeBadgeActivity.m68955M(this.f11086a);
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001d  */
    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        C2474u c2474u;
        C2362g0 c2362g0;
        super.onStart();
        C2434p c2434p = this.f71992j;
        if (c2434p != null) {
            c2434p.getClass();
            if (c2434p.isAdded()) {
                c2474u = this.f71994l;
                if (c2474u != null) {
                    c2474u.getClass();
                    if (c2474u.isAdded()) {
                        c2362g0 = this.f71993k;
                        if (c2362g0 != null) {
                            return;
                        }
                        c2362g0.getClass();
                        if (c2362g0.isAdded()) {
                            return;
                        }
                    }
                } else {
                    c2362g0 = this.f71993k;
                    if (c2362g0 != null) {
                        return;
                    }
                    c2362g0.getClass();
                    if (c2362g0.isAdded()) {
                        return;
                    }
                }
            }
        } else {
            c2474u = this.f71994l;
            if (c2474u != null) {
                c2474u.getClass();
                if (c2474u.isAdded()) {
                    c2362g0 = this.f71993k;
                    if (c2362g0 != null) {
                        return;
                    }
                    c2362g0.getClass();
                    if (c2362g0.isAdded()) {
                        return;
                    }
                }
            } else {
                c2362g0 = this.f71993k;
                if (c2362g0 != null) {
                    return;
                }
                c2362g0.getClass();
                if (c2362g0.isAdded()) {
                    return;
                }
            }
        }
        C15836a.f84054a.m80962q("HomeBadgeActivity").mo80959n("发现异常Fragment状态，重新初始化", new Object[0]);
        this.f71992j = null;
        this.f71993k = null;
        this.f71994l = null;
        this.f71995m = null;
        m68986q0();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m68985p0() {
        getMBind().f8086A.setItemIconTintList(null);
        getMBind().f8086A.setOnItemSelectedListener(new NavigationBarView.InterfaceC10419c() { // from class: cn.n3
            @Override // com.google.android.material.navigation.NavigationBarView.InterfaceC10419c
            /* JADX INFO: renamed from: a */
            public final boolean mo1525a(MenuItem menuItem) {
                return HomeBadgeActivity.m68954K(this.f11101a, menuItem);
            }
        });
        getMBind().f8086A.setSelectedItemId(R.id.f69568f1);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m68986q0() {
        if (this.f71992j == null) {
            this.f71992j = new C2434p();
        }
        C2434p c2434p = this.f71992j;
        c2434p.getClass();
        m68990u0(c2434p);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m68987r0(InterfaceC16556a<C20221e0> interfaceC16556a) {
        if (getMBind().f8088C.getVisibility() == 0) {
            return;
        }
        this.f71999q = false;
        this.f72000r = true;
        getMBind().f8088C.setVisibility(0);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12755c(interfaceC16556a, null), 3, null);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m68988s0() {
        if (this.f71994l == null) {
            this.f71994l = new C2474u();
        }
        C2474u c2474u = this.f71994l;
        c2474u.getClass();
        m68990u0(c2474u);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m68989t0() {
        if (this.f71993k == null) {
            this.f71993k = new C2362g0();
        }
        C2362g0 c2362g0 = this.f71993k;
        c2362g0.getClass();
        m68990u0(c2362g0);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m68990u0(Fragment fragment) {
        if (C15526s.m79938b(this.f71995m, fragment)) {
            return;
        }
        AbstractC0994q0 abstractC0994q0M4873p = getSupportFragmentManager().m4873p();
        abstractC0994q0M4873p.getClass();
        Fragment fragment2 = this.f71995m;
        if (fragment2 != null) {
            abstractC0994q0M4873p.mo4968n(fragment2);
        }
        if (fragment.isAdded()) {
            abstractC0994q0M4873p.mo4972v(fragment);
        } else {
            abstractC0994q0M4873p.m5113b(R.id.f_content, fragment);
        }
        abstractC0994q0M4873p.mo4963h();
        this.f71995m = fragment;
    }
}
