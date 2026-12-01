package com.zijun.zrun.p266ui.main;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1937w1;
import bo.InterfaceC2014e;
import co.C2524c;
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
import com.zijun.zrun.p266ui.main.MainActivity;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p016an.C0354b2;
import p016an.C0377h1;
import p016an.C0417r1;
import p016an.C0423t;
import p016an.C0426t2;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.AbstractC12931v;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p421jl.C14963g;
import p448l2.AbstractC15623a;
import p574q9.C17647a;
import p585ql.C17762r;
import p585ql.C17779z0;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p700wa.C19685a;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20232n;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.C20917x0;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: loaded from: classes5.dex */
public final class MainActivity extends AbstractActivityC12349a<AbstractC1937w1> {

    /* JADX INFO: renamed from: h */
    public AppService f71901h;

    /* JADX INFO: renamed from: i */
    public boolean f71902i;

    /* JADX INFO: renamed from: j */
    public List<Fragment> f71903j;

    /* JADX INFO: renamed from: k */
    public int f71904k;

    /* JADX INFO: renamed from: l */
    public Fragment f71905l;

    /* JADX INFO: renamed from: m */
    public Fragment f71906m;

    /* JADX INFO: renamed from: n */
    public Fragment f71907n;

    /* JADX INFO: renamed from: o */
    public Fragment f71908o;

    /* JADX INFO: renamed from: p */
    public long f71909p;

    /* JADX INFO: renamed from: r */
    public boolean f71911r;

    /* JADX INFO: renamed from: s */
    public boolean f71912s;

    /* JADX INFO: renamed from: t */
    public boolean f71913t;

    /* JADX INFO: renamed from: v */
    public C17647a f71915v;

    /* JADX INFO: renamed from: q */
    public final long f71910q = 2000;

    /* JADX INFO: renamed from: u */
    public final InterfaceC20227i f71914u = new C1066y0(C15512k0.m79893b(C0417r1.class), new C12737h(this), new C12736g(this), new C12738i(null, this));

    /* JADX INFO: renamed from: w */
    public final InterfaceC20227i f71916w = C20228j.m95603a(new InterfaceC16556a() { // from class: an.l1
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return MainActivity.m68878Q(this.f1512a);
        }
    });

    /* JADX INFO: renamed from: x */
    public final ServiceConnectionC12730a f71917x = new ServiceConnectionC12730a();

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$a */
    public static final class ServiceConnectionC12730a implements ServiceConnection {
        public ServiceConnectionC12730a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            componentName.getClass();
            iBinder.getClass();
            MainActivity.this.f71901h = ((AppService.BinderC12352b) iBinder).m67013a();
            MainActivity.this.f71902i = true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            componentName.getClass();
            MainActivity.this.f71902i = false;
            MainActivity.this.f71901h = null;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$observeHideHome$1", m71961f = "MainActivity.kt", m71962l = {187}, m71963m = "invokeSuspend")
    public static final class C12731b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71919h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$observeHideHome$1$1", m71961f = "MainActivity.kt", m71962l = {188}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71921h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ MainActivity f71922i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$b$a$a, reason: collision with other inner class name */
            public static final class C21650a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ MainActivity f71923a;

                public C21650a(MainActivity mainActivity) {
                    this.f71923a = mainActivity;
                }

                /* JADX INFO: renamed from: a */
                public final Object m68912a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    MenuItem menuItemFindItem = this.f71923a.getMBind().f8936A.getMenu().findItem(R.id.f69568f1);
                    if (menuItemFindItem != null) {
                        menuItemFindItem.setVisible(!z10);
                    }
                    if (z10 && this.f71923a.f71904k == 0) {
                        this.f71923a.m68910w0(1);
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m68912a(((Boolean) obj).booleanValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71922i = mainActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71922i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71921h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Boolean> interfaceC2041k0M1529U = this.f71922i.m68899j0().m1529U();
                    C21650a c21650a = new C21650a(this.f71922i);
                    this.f71921h = 1;
                    if (interfaceC2041k0M1529U.mo1397a(c21650a, this) == objM10689f) {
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

        public C12731b(InterfaceC2014e<? super C12731b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MainActivity.this.new C12731b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12731b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71919h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                MainActivity mainActivity = MainActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(mainActivity, null);
                this.f71919h = 1;
                if (C1030g0.m5278b(mainActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$observeSportTabVisibility$1", m71961f = "MainActivity.kt", m71962l = {204}, m71963m = "invokeSuspend")
    public static final class C12732c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71924h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$observeSportTabVisibility$1$1", m71961f = "MainActivity.kt", m71962l = {FAUEnum.PR_TRACK_FAILED}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71926h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ MainActivity f71927i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$c$a$a, reason: collision with other inner class name */
            public static final class C21651a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ MainActivity f71928a;

                public C21651a(MainActivity mainActivity) {
                    this.f71928a = mainActivity;
                }

                /* JADX INFO: renamed from: a */
                public final Object m68913a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    MenuItem menuItemFindItem = this.f71928a.getMBind().f8936A.getMenu().findItem(R.id.f_sport);
                    if (menuItemFindItem != null) {
                        menuItemFindItem.setVisible(z10);
                    }
                    if (!z10 && menuItemFindItem != null && this.f71928a.f71904k == 1) {
                        this.f71928a.m68910w0(2);
                    }
                    if (z10) {
                        this.f71928a.m68893d0();
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m68913a(((Boolean) obj).booleanValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71927i = mainActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71927i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71926h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<Boolean> interfaceC2041k0M1530V = this.f71927i.m68899j0().m1530V();
                    C21651a c21651a = new C21651a(this.f71927i);
                    this.f71926h = 1;
                    if (interfaceC2041k0M1530V.mo1397a(c21651a, this) == objM10689f) {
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

        public C12732c(InterfaceC2014e<? super C12732c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MainActivity.this.new C12732c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12732c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71924h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                MainActivity mainActivity = MainActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(mainActivity, null);
                this.f71924h = 1;
                if (C1030g0.m5278b(mainActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$observeSyncProgress$1", m71961f = "MainActivity.kt", m71962l = {154}, m71963m = "invokeSuspend")
    public static final class C12733d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71929h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$observeSyncProgress$1$1", m71961f = "MainActivity.kt", m71962l = {155}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f71931h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ MainActivity f71932i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$d$a$a, reason: collision with other inner class name */
            public static final class C21652a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ MainActivity f71933a;

                public C21652a(MainActivity mainActivity) {
                    this.f71933a = mainActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(C20232n<Integer, Integer> c20232n, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (c20232n == null || this.f71933a.isFinishing() || this.f71933a.isDestroyed()) {
                        this.f71933a.m68897h0();
                    } else {
                        this.f71933a.m68909v0(c20232n.m95608c().intValue(), c20232n.m95609d().intValue());
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71932i = mainActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f71932i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71931h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<C20232n<Integer, Integer>> interfaceC2041k0M1531W = this.f71932i.m68899j0().m1531W();
                    C21652a c21652a = new C21652a(this.f71932i);
                    this.f71931h = 1;
                    if (interfaceC2041k0M1531W.mo1397a(c21652a, this) == objM10689f) {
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

        public C12733d(InterfaceC2014e<? super C12733d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MainActivity.this.new C12733d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12733d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71929h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                MainActivity mainActivity = MainActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(mainActivity, null);
                this.f71929h = 1;
                if (C1030g0.m5278b(mainActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$e */
    public static final class C12734e extends AbstractC12931v {
        public C12734e() {
            super(true);
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: d */
        public void mo4911d() {
            MainActivity.this.m68900k0();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$setupBleObserver$1", m71961f = "MainActivity.kt", m71962l = {102}, m71963m = "invokeSuspend")
    public static final class C12735f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71935h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$setupBleObserver$1$1", m71961f = "MainActivity.kt", m71962l = {104}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f71937h;

            /* JADX INFO: renamed from: i */
            public int f71938i;

            /* JADX INFO: renamed from: j */
            public /* synthetic */ Object f71939j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ MainActivity f71940k;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$f$a$a, reason: collision with other inner class name */
            public static final class C21653a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C15510j0<Integer> f71941a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ MainActivity f71942b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC20877n0 f71943c;

                /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$f$a$a$a, reason: collision with other inner class name */
                @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.MainActivity$setupBleObserver$1$1$1$1", m71961f = "MainActivity.kt", m71962l = {WebSocketProtocol.PAYLOAD_SHORT}, m71963m = "invokeSuspend")
                public static final class C21654a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

                    /* JADX INFO: renamed from: h */
                    public int f71944h;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ MainActivity f71945i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C21654a(MainActivity mainActivity, InterfaceC2014e<? super C21654a> interfaceC2014e) {
                        super(2, interfaceC2014e);
                        this.f71945i = mainActivity;
                    }

                    @Override // p314eo.AbstractC13430a
                    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                        return new C21654a(this.f71945i, interfaceC2014e);
                    }

                    @Override // no.InterfaceC16571p
                    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                        return ((C21654a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
                    }

                    @Override // p314eo.AbstractC13430a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Object objM10689f = C2524c.m10689f();
                        int i10 = this.f71944h;
                        if (i10 == 0) {
                            C20234p.m95621b(obj);
                            this.f71944h = 1;
                            if (C20917x0.m98062a(500L, this) == objM10689f) {
                                return objM10689f;
                            }
                        } else {
                            if (i10 != 1) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            C20234p.m95621b(obj);
                        }
                        this.f71945i.m68899j0().m1527S();
                        return C20221e0.f100007a;
                    }
                }

                public C21653a(C15510j0<Integer> c15510j0, MainActivity mainActivity, InterfaceC20877n0 interfaceC20877n0) {
                    this.f71941a = c15510j0;
                    this.f71942b = mainActivity;
                    this.f71943c = interfaceC20877n0;
                }

                /* JADX INFO: renamed from: a */
                public final Object m68915a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    Integer num = this.f71941a.f83335a;
                    if (num != null && num.intValue() == i10) {
                        return C20221e0.f100007a;
                    }
                    C17762r.a aVar = C17762r.f90892k1;
                    if (i10 == aVar.m86960c()) {
                        this.f71942b.f71912s = true;
                        this.f71942b.m68896g0();
                        C14963g.f81212a.m77462i(this.f71942b);
                        this.f71941a.f83335a = (T) C13431b.m71958e(i10);
                        C20852i.m97865d(this.f71943c, null, null, new C21654a(this.f71942b, null), 3, null);
                    } else if (i10 == aVar.m86963f()) {
                        this.f71942b.f71912s = false;
                        this.f71942b.f71913t = false;
                        this.f71941a.f83335a = (T) C13431b.m71958e(i10);
                    }
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m68915a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MainActivity mainActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f71940k = mainActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                a aVar = new a(this.f71940k, interfaceC2014e);
                aVar.f71939j = obj;
                return aVar;
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                InterfaceC20877n0 interfaceC20877n0 = (InterfaceC20877n0) this.f71939j;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f71938i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    C15510j0 c15510j0 = new C15510j0();
                    InterfaceC2041k0<Integer> interfaceC2041k0M1528T = this.f71940k.m68899j0().m1528T();
                    C21653a c21653a = new C21653a(c15510j0, this.f71940k, interfaceC20877n0);
                    this.f71939j = C13441l.m71974a(interfaceC20877n0);
                    this.f71937h = C13441l.m71974a(c15510j0);
                    this.f71938i = 1;
                    if (interfaceC2041k0M1528T.mo1397a(c21653a, this) == objM10689f) {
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

        public C12735f(InterfaceC2014e<? super C12735f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MainActivity.this.new C12735f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12735f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71935h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                MainActivity mainActivity = MainActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(mainActivity, null);
                this.f71935h = 1;
                if (C1030g0.m5278b(mainActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$g */
    public static final class C12736g extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71946f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12736g(ActivityC12919j activityC12919j) {
            super(0);
            this.f71946f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71946f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$h */
    public static final class C12737h extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71947f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12737h(ActivityC12919j activityC12919j) {
            super(0);
            this.f71947f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71947f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.main.MainActivity$i */
    public static final class C12738i extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71948f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71949g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12738i(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71948f = interfaceC16556a;
            this.f71949g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71948f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71949g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static boolean m68873K(MessageDialog messageDialog, View view) {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public static void m68874M(MainActivity mainActivity, List list, boolean z10) {
        list.getClass();
        if (list.contains(Permission.BIND_NOTIFICATION_LISTENER_SERVICE)) {
            mainActivity.m68911x0();
        }
    }

    /* JADX INFO: renamed from: N */
    public static boolean m68875N(MainActivity mainActivity, MessageDialog messageDialog, View view) {
        mainActivity.m68906r0();
        return false;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m68876O(MainActivity mainActivity, MenuItem menuItem) {
        menuItem.getClass();
        C21275b0.f103086a.m99178s("kv_main_return_tab");
        int itemId = menuItem.getItemId();
        if (itemId == R.id.f69568f1) {
            mainActivity.m68910w0(0);
            return true;
        }
        if (itemId == R.id.f_sport) {
            mainActivity.m68910w0(1);
            return true;
        }
        if (itemId == R.id.f69569f2) {
            mainActivity.m68910w0(2);
            return true;
        }
        if (itemId == R.id.f69570f3) {
            mainActivity.m68910w0(3);
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    public static void m68877P(MainActivity mainActivity, List list, boolean z10) {
        AppService appServiceM66881l;
        list.getClass();
        if (z10) {
            mainActivity.m68903n0();
            return;
        }
        if (list.contains(Permission.BLUETOOTH_CONNECT)) {
            MyApp.f69527f.m66896a().m66891v();
        }
        if (list.contains(Permission.READ_PHONE_STATE) && list.contains(Permission.READ_PHONE_NUMBERS) && (appServiceM66881l = MyApp.f69527f.m66896a().m66881l()) != null) {
            appServiceM66881l.m67006t();
        }
        mainActivity.m68894e0();
    }

    /* JADX INFO: renamed from: Q */
    public static MessageDialog m68878Q(final MainActivity mainActivity) {
        MessageDialog message = MessageDialog.build().setTitle(mainActivity.getString(R.string.notification_title)).setMessage(mainActivity.getString(R.string.notification_message));
        TextInfo textInfo = new TextInfo();
        textInfo.setFontColor(mainActivity.getColor(R.color.theme_color));
        return message.setCancelTextInfo(textInfo).setCancelable(false).setOkButton(mainActivity.getString(R.string.common_confirm), new OnDialogButtonClickListener() { // from class: an.n1
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return MainActivity.m68875N(this.f1519a, (MessageDialog) baseDialog, view);
            }
        }).setCancelButton(mainActivity.getString(R.string.common_cancel), new OnDialogButtonClickListener() { // from class: an.o1
            @Override // com.kongzue.dialogx.interfaces.OnDialogButtonClickListener
            public final boolean onClick(BaseDialog baseDialog, View view) {
                return MainActivity.m68873K((MessageDialog) baseDialog, view);
            }
        });
    }

    /* JADX INFO: renamed from: q0 */
    private final void m68891q0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12733d(null), 3, null);
    }

    /* JADX INFO: renamed from: t0 */
    private final void m68892t0() {
        getOnBackPressedDispatcher().m69801i(new C12734e());
    }

    /* JADX INFO: renamed from: d0 */
    public final void m68893d0() {
        C21275b0 c21275b0 = C21275b0.f103086a;
        if (c21275b0.m99171i("kv_main_return_tab", -1) != 1) {
            return;
        }
        if (System.currentTimeMillis() - c21275b0.m99173l("kv_main_return_tab_at", 0L) > 7200000) {
            return;
        }
        c21275b0.m99178s("kv_main_return_tab");
        m68910w0(1);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m68894e0() {
        if (XXPermissions.isGrantedPermissions(this, Permission.BIND_NOTIFICATION_LISTENER_SERVICE) || m68898i0().isShow()) {
            return;
        }
        m68898i0().show();
    }

    /* JADX INFO: renamed from: f0 */
    public final void m68895f0() {
        this.f71913t = true;
        if (XXPermissions.isGrantedPermissions(this, Permission.POST_NOTIFICATIONS, Permission.BLUETOOTH_SCAN, Permission.BLUETOOTH_CONNECT, Permission.READ_PHONE_STATE, Permission.READ_PHONE_NUMBERS, Permission.READ_CALL_LOG, Permission.ACCESS_FINE_LOCATION, Permission.READ_SMS, Permission.RECEIVE_SMS, Permission.ANSWER_PHONE_CALLS)) {
            m68903n0();
        } else {
            m68907s0();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m68896g0() {
        if (this.f71912s && this.f71911r && !this.f71913t) {
            m68895f0();
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_main;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m68897h0() {
        C17647a c17647a = this.f71915v;
        if (c17647a != null) {
            if (!c17647a.m86169e()) {
                c17647a = null;
            }
            if (c17647a != null) {
                c17647a.m86167c();
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final MessageDialog m68898i0() {
        return (MessageDialog) this.f71916w.getValue();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        View viewM4557s = getMBind().m4557s();
        viewM4557s.getClass();
        m66915D(viewM4557s);
        BottomNavigationView bottomNavigationView = getMBind().f8936A;
        bottomNavigationView.getClass();
        m66918G(bottomNavigationView);
        C19685a.m94162a(this, true);
        m68892t0();
        m68902m0();
        m68901l0();
        m68908u0();
        m68891q0();
        m68904o0();
        m68905p0();
        C17779z0.f91531a.m87008p(this);
    }

    /* JADX INFO: renamed from: j0 */
    public final C0417r1 m68899j0() {
        return (C0417r1) this.f71914u.getValue();
    }

    /* JADX INFO: renamed from: k0 */
    public final void m68900k0() {
        if (System.currentTimeMillis() - this.f71909p < this.f71910q) {
            moveTaskToBack(true);
            return;
        }
        Toast toastMakeText = Toast.makeText(this, R.string.common_exit_app_hint, 0);
        this.f71909p = System.currentTimeMillis();
        toastMakeText.show();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m68901l0() {
        Fragment fragmentM4862k0 = getSupportFragmentManager().m4862k0("MINE");
        if (fragmentM4862k0 == null) {
            fragmentM4862k0 = new C0354b2();
            getSupportFragmentManager().m4873p().m5114c(R.id.f_content, fragmentM4862k0, "MINE").mo4963h();
        }
        this.f71907n = fragmentM4862k0;
        Fragment fragmentM4862k1 = getSupportFragmentManager().m4862k0("DEVICE");
        if (fragmentM4862k1 == null) {
            fragmentM4862k1 = new C0423t();
            getSupportFragmentManager().m4873p().m5114c(R.id.f_content, fragmentM4862k1, "DEVICE").mo4963h();
        }
        this.f71906m = fragmentM4862k1;
        Fragment fragmentM4862k2 = getSupportFragmentManager().m4862k0("SPORT");
        if (fragmentM4862k2 == null) {
            fragmentM4862k2 = new C0426t2();
            getSupportFragmentManager().m4873p().m5114c(R.id.f_content, fragmentM4862k2, "SPORT").mo4963h();
        }
        this.f71908o = fragmentM4862k2;
        Fragment fragmentM4862k3 = getSupportFragmentManager().m4862k0("HOME");
        if (fragmentM4862k3 == null) {
            fragmentM4862k3 = new C0377h1();
            getSupportFragmentManager().m4873p().m5114c(R.id.f_content, fragmentM4862k3, "HOME").mo4963h();
        }
        this.f71905l = fragmentM4862k3;
        Fragment fragment = this.f71908o;
        fragment.getClass();
        Fragment fragment2 = this.f71906m;
        fragment2.getClass();
        Fragment fragment3 = this.f71907n;
        fragment3.getClass();
        this.f71903j = C20771a0.m97517F0(C20803r.m97728o(fragmentM4862k3, fragment, fragment2, fragment3));
        getSupportFragmentManager().m4851g0();
        m68910w0(this.f71904k);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m68902m0() {
        getMBind().f8936A.setItemIconTintList(null);
        getMBind().f8936A.setOnItemSelectedListener(new NavigationBarView.InterfaceC10419c() { // from class: an.p1
            @Override // com.google.android.material.navigation.NavigationBarView.InterfaceC10419c
            /* JADX INFO: renamed from: a */
            public final boolean mo1525a(MenuItem menuItem) {
                return MainActivity.m68876O(this.f1523a, menuItem);
            }
        });
    }

    /* JADX INFO: renamed from: n0 */
    public final void m68903n0() {
        MyApp.C12341a c12341a = MyApp.f69527f;
        c12341a.m66896a().m66891v();
        m68894e0();
        AppService appServiceM66881l = c12341a.m66896a().m66881l();
        if (appServiceM66881l != null) {
            appServiceM66881l.m67006t();
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m68904o0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12731b(null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, InvocationTargetException {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f71904k = bundle.getInt("FRAGMENT_INDEX", 0);
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        m68897h0();
        super.onDestroy();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f71911r = false;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f71911r = true;
        m68896g0();
        m68899j0().m1526R();
        C14963g.f81212a.m77463j(this);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putInt("FRAGMENT_INDEX", this.f71904k);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m68905p0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12732c(null), 3, null);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m68906r0() {
        XXPermissions.with(this).permission(Permission.BIND_NOTIFICATION_LISTENER_SERVICE).request(new OnPermissionCallback() { // from class: an.q1
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z10) {
                MainActivity.m68874M(this.f1525a, list, z10);
            }
        });
    }

    /* JADX INFO: renamed from: s0 */
    public final void m68907s0() {
        XXPermissions.with(this).permission(Permission.POST_NOTIFICATIONS, Permission.BLUETOOTH_SCAN, Permission.BLUETOOTH_CONNECT, Permission.READ_PHONE_STATE, Permission.READ_PHONE_NUMBERS, Permission.READ_CALL_LOG, Permission.ACCESS_FINE_LOCATION, Permission.READ_SMS, Permission.RECEIVE_SMS, Permission.ANSWER_PHONE_CALLS).request(new OnPermissionCallback() { // from class: an.m1
            @Override // com.hjq.permissions.OnPermissionCallback
            public final void onGranted(List list, boolean z10) {
                MainActivity.m68877P(this.f1515a, list, z10);
            }
        });
    }

    /* JADX INFO: renamed from: u0 */
    public final void m68908u0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12735f(null), 3, null);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m68909v0(int i10, int i11) {
        C17647a c17647a = this.f71915v;
        if (c17647a == null) {
            c17647a = new C17647a(this, new C17647a.c(this).m86174c(1));
            this.f71915v = c17647a;
        }
        c17647a.m86171g((i10 * 100) / i11, getString(R.string.contacts_syncing, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    /* JADX INFO: renamed from: w0 */
    public final void m68910w0(int i10) {
        int i11;
        if (i10 == this.f71904k) {
            return;
        }
        AbstractC0994q0 abstractC0994q0M4873p = getSupportFragmentManager().m4873p();
        abstractC0994q0M4873p.getClass();
        List<Fragment> list = this.f71903j;
        if (list == null) {
            C15526s.m79949m("fragmentList");
            list = null;
        }
        int i12 = 0;
        for (Object obj : list) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C20803r.m97734u();
            }
            Fragment fragment = (Fragment) obj;
            if (i12 == i10) {
                abstractC0994q0M4873p.mo4972v(fragment);
            } else {
                abstractC0994q0M4873p.mo4968n(fragment);
            }
            i12 = i13;
        }
        abstractC0994q0M4873p.mo4964i();
        this.f71904k = i10;
        BottomNavigationView bottomNavigationView = getMBind().f8936A;
        if (i10 == 0) {
            i11 = R.id.f69568f1;
        } else if (i10 != 1) {
            i11 = i10 != 2 ? R.id.f69570f3 : R.id.f69569f2;
        } else {
            i11 = R.id.f_sport;
        }
        bottomNavigationView.setSelectedItemId(i11);
        if (i10 == 1) {
            List<Fragment> list2 = this.f71903j;
            if (list2 == null) {
                C15526s.m79949m("fragmentList");
                list2 = null;
            }
            Object objM97535a0 = C20771a0.m97535a0(list2, 1);
            C0426t2 c0426t2 = objM97535a0 instanceof C0426t2 ? (C0426t2) objM97535a0 : null;
            if (c0426t2 != null) {
                c0426t2.m1598V();
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m68911x0() {
        PackageManager packageManager = getPackageManager();
        packageManager.setComponentEnabledSetting(new ComponentName(this, (Class<?>) NotificationReceiver.class), 2, 1);
        packageManager.setComponentEnabledSetting(new ComponentName(this, (Class<?>) NotificationReceiver.class), 1, 1);
    }
}
