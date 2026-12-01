package com.zijun.zrun.p266ui.device.music;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.webkit.MimeTypeMap;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1842oa;
import bm.AbstractC1885s1;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.drake.statelayout.StateLayout;
import com.jieli.jl_rcsp.constant.Command;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.music.C12589b;
import com.zijun.zrun.p266ui.device.music.LocalMusicActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p317f.AbstractC13451b;
import p317f.InterfaceC13450a;
import p340g.C13804f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19606c0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21321v;

/* JADX INFO: loaded from: classes5.dex */
public final class LocalMusicActivity extends AbstractActivityC12349a<AbstractC1885s1> {

    /* JADX INFO: renamed from: k */
    public static final C12580a f70910k = new C12580a(null);

    /* JADX INFO: renamed from: i */
    public CustomDialog f70912i;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f70911h = new C1066y0(C15512k0.m79893b(C12588a.class), new C12586g(this), new C12585f(this), new C12587h(null, this));

    /* JADX INFO: renamed from: j */
    public final AbstractC13451b<Intent> f70913j = registerForActivityResult(new C13804f(), new InterfaceC13450a() { // from class: sm.a
        @Override // p317f.InterfaceC13450a
        /* JADX INFO: renamed from: a */
        public final void mo4908a(Object obj) {
            LocalMusicActivity.m68153N(this.f94283a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicActivity$observeViewModel$1", m71961f = "LocalMusicActivity.kt", m71962l = {Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE}, m71963m = "invokeSuspend")
    public static final class C12581b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70914h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LocalMusicActivity f70916a;

            public a(LocalMusicActivity localMusicActivity) {
                this.f70916a = localMusicActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C12589b> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f70916a.getTAG()).mo80953a("音乐列表更新: 数量=" + list.size(), new Object[0]);
                RecyclerView recyclerView = this.f70916a.getMBind().f8709B;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, list);
                boolean zIsEmpty = list.isEmpty();
                LocalMusicActivity localMusicActivity = this.f70916a;
                if (zIsEmpty) {
                    StateLayout.m43898q(localMusicActivity.getMBind().f8710C, null, 1, null);
                } else {
                    StateLayout.m43897o(localMusicActivity.getMBind().f8710C, null, 1, null);
                }
                return C20221e0.f100007a;
            }
        }

        public C12581b(InterfaceC2014e<? super C12581b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return LocalMusicActivity.this.new C12581b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12581b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70914h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2026d<List<C12589b>> interfaceC2026dM68186Q = LocalMusicActivity.this.m68162U().m68186Q();
                a aVar = new a(LocalMusicActivity.this);
                this.f70914h = 1;
                if (interfaceC2026dM68186Q.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicActivity$observeViewModel$2", m71961f = "LocalMusicActivity.kt", m71962l = {BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED}, m71963m = "invokeSuspend")
    public static final class C12582c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70917h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LocalMusicActivity f70919a;

            public a(LocalMusicActivity localMusicActivity) {
                this.f70919a = localMusicActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68168a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f70919a.getTAG()).mo80953a("加载状态: " + z10, new Object[0]);
                if (z10) {
                    StateLayout.m43899s(this.f70919a.getMBind().f8710C, null, false, false, 7, null);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68168a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12582c(InterfaceC2014e<? super C12582c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return LocalMusicActivity.this.new C12582c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12582c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70917h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M68188S = LocalMusicActivity.this.m68162U().m68188S();
                a aVar = new a(LocalMusicActivity.this);
                this.f70917h = 1;
                if (interfaceC2041k0M68188S.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicActivity$observeViewModel$3", m71961f = "LocalMusicActivity.kt", m71962l = {267}, m71963m = "invokeSuspend")
    public static final class C12583d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f70920h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LocalMusicActivity f70922a;

            public a(LocalMusicActivity localMusicActivity) {
                this.f70922a = localMusicActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12588a.c cVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f70922a.m68163V(cVar);
                return C20221e0.f100007a;
            }
        }

        public C12583d(InterfaceC2014e<? super C12583d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return LocalMusicActivity.this.new C12583d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12583d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f70920h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C12588a.c> uiEvents = LocalMusicActivity.this.m68162U().getUiEvents();
                a aVar = new a(LocalMusicActivity.this);
                this.f70920h = 1;
                if (uiEvents.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$e */
    public static final class C12584e extends OnBindView<CustomDialog> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f70923a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ LocalMusicActivity f70924b;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.music.LocalMusicActivity$showProgress$1$onBind$1", m71961f = "LocalMusicActivity.kt", m71962l = {297}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f70925h;

            /* JADX INFO: renamed from: i */
            public int f70926i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f70927j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ LocalMusicActivity f70928k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ProgressBar f70929l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ TextView f70930m;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$e$a$a, reason: collision with other inner class name */
            public static final class C21628a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ProgressBar f70931a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ TextView f70932b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ LocalMusicActivity f70933c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f70934d;

                public C21628a(ProgressBar progressBar, TextView textView, LocalMusicActivity localMusicActivity, boolean z10) {
                    this.f70931a = progressBar;
                    this.f70932b = textView;
                    this.f70933c = localMusicActivity;
                    this.f70934d = z10;
                }

                /* JADX INFO: renamed from: a */
                public final Object m68170a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    this.f70931a.setProgress(i10);
                    this.f70932b.setText(i10 + "%");
                    C15836a.f84054a.m80962q(this.f70933c.getTAG()).mo80958m((this.f70934d ? "上传" : "下载") + "进度更新: " + i10 + "%", new Object[0]);
                    return C20221e0.f100007a;
                }

                @Override // p035bp.InterfaceC2028e
                public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                    return m68170a(((Number) obj).intValue(), interfaceC2014e);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z10, LocalMusicActivity localMusicActivity, ProgressBar progressBar, TextView textView, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f70927j = z10;
                this.f70928k = localMusicActivity;
                this.f70929l = progressBar;
                this.f70930m = textView;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f70927j, this.f70928k, this.f70929l, this.f70930m, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f70926i;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    boolean z10 = this.f70927j;
                    LocalMusicActivity localMusicActivity = this.f70928k;
                    InterfaceC2041k0<Integer> interfaceC2041k0M68187R = z10 ? localMusicActivity.m68162U().m68187R() : localMusicActivity.m68162U().m68184O();
                    C21628a c21628a = new C21628a(this.f70929l, this.f70930m, this.f70928k, this.f70927j);
                    this.f70925h = C13441l.m71974a(interfaceC2041k0M68187R);
                    this.f70926i = 1;
                    if (interfaceC2041k0M68187R.mo1397a(c21628a, this) == objM10689f) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12584e(boolean z10, LocalMusicActivity localMusicActivity, int i10) {
            super(i10);
            this.f70923a = z10;
            this.f70924b = localMusicActivity;
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progressBar);
            TextView textView = (TextView) view.findViewById(R.id.progress_tv);
            ((TextView) view.findViewById(R.id.title_tv)).setText(this.f70923a ? "正在上传" : "正在下载");
            progressBar.setProgress(0);
            textView.setText("0%");
            C20852i.m97865d(C1049q.m5330a(this.f70924b), null, null, new a(this.f70923a, this.f70924b, progressBar, textView, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$f */
    public static final class C12585f extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70935f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12585f(ActivityC12919j activityC12919j) {
            super(0);
            this.f70935f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f70935f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$g */
    public static final class C12586g extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f70936f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12586g(ActivityC12919j activityC12919j) {
            super(0);
            this.f70936f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f70936f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$h */
    public static final class C12587h extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f70937f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f70938g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12587h(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f70937f = interfaceC16556a;
            this.f70938g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f70937f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f70938g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m68151K(LocalMusicActivity localMusicActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C12589b c12589b = (C12589b) aVar.m93082k();
        C15836a.a aVar2 = C15836a.f84054a;
        aVar2.m80962q(localMusicActivity.getTAG()).mo80953a("左滑删除: " + c12589b.m68213f() + ", hasLocal=" + c12589b.m68211d() + ", hasDevice=" + c12589b.m68210c(), new Object[0]);
        if (c12589b.m68211d() && c12589b.m68210c()) {
            aVar2.m80962q(localMusicActivity.getTAG()).mo80953a("同时删除本地和设备文件", new Object[0]);
            localMusicActivity.m68162U().m68197p(c12589b);
        } else if (!c12589b.m68211d() || c12589b.m68210c()) {
            aVar2.m80962q(localMusicActivity.getTAG()).mo80959n("意外状态：仅设备文件触发了左滑删除", new Object[0]);
        } else {
            aVar2.m80962q(localMusicActivity.getTAG()).mo80953a("删除本地文件", new Object[0]);
            localMusicActivity.m68162U().m68198q(c12589b);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static C20221e0 m68152M(final LocalMusicActivity localMusicActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: sm.d
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(LocalMusicActivity.m68154O((C12589b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C12589b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C12589b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C12589b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: sm.e
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return LocalMusicActivity.m68155P(this.f94286a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.status_tv, new InterfaceC16571p() { // from class: sm.f
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return LocalMusicActivity.m68157R(this.f94287a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.delete_tv, new InterfaceC16571p() { // from class: sm.g
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return LocalMusicActivity.m68151K(this.f94288a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static void m68153N(LocalMusicActivity localMusicActivity, ActivityResult activityResult) {
        Uri data;
        Object objIconWarning;
        activityResult.getClass();
        if (activityResult.getResultCode() != -1) {
            C15836a.f84054a.m80962q(localMusicActivity.getTAG()).mo80953a("取消选择音乐", new Object[0]);
            C20221e0 c20221e0 = C20221e0.f100007a;
            return;
        }
        Intent data2 = activityResult.getData();
        if (data2 != null && (data = data2.getData()) != null) {
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(localMusicActivity.getTAG()).mo80953a("选择音乐文件: " + data, new Object[0]);
            if (localMusicActivity.m68166a0(data)) {
                localMusicActivity.m68162U().m68195n(data);
                objIconWarning = C20221e0.f100007a;
            } else {
                aVar.m80962q(localMusicActivity.getTAG()).mo80959n("选择的文件不是MP3格式", new Object[0]);
                objIconWarning = PopTip.show("仅支持MP3格式的音频文件").iconWarning();
            }
            if (objIconWarning != null) {
                return;
            }
        }
        C15836a.f84054a.m80962q(localMusicActivity.getTAG()).mo80953a("未获取到文件URI", new Object[0]);
        C20221e0 c20221e1 = C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: O */
    public static int m68154O(C12589b c12589b, int i10) {
        c12589b.getClass();
        return R.layout.item_music;
    }

    /* JADX INFO: renamed from: P */
    public static C20221e0 m68155P(LocalMusicActivity localMusicActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C12589b c12589b = (C12589b) aVar.m93082k();
        AbstractC1842oa abstractC1842oa = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1842oa.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1842oa)) {
                    objInvoke = null;
                }
                AbstractC1842oa abstractC1842oa2 = (AbstractC1842oa) objInvoke;
                aVar.m93086o(abstractC1842oa2);
                abstractC1842oa = abstractC1842oa2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1842oa = (AbstractC1842oa) (interfaceC18964aM93084m instanceof AbstractC1842oa ? interfaceC18964aM93084m : null);
        }
        if (abstractC1842oa != null) {
            String strM68214g = c12589b.m68214g();
            abstractC1842oa.f8540C.setText(strM68214g + " " + c12589b.m68213f());
            String strM68209b = c12589b.m68209b();
            abstractC1842oa.f8541D.setText(strM68209b);
            abstractC1842oa.f8541D.setVisibility(strM68209b.length() == 0 ? 8 : 0);
            boolean zM68211d = c12589b.m68211d();
            abstractC1842oa.f8542E.setSwipeEnable(zM68211d);
            C15836a.f84054a.m80962q(localMusicActivity.getTAG()).mo80958m(c12589b.m68213f() + " 左滑状态: " + zM68211d + " (hasLocal=" + c12589b.m68211d() + ")", new Object[0]);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: Q */
    public static void m68156Q(LocalMusicActivity localMusicActivity, View view) {
        C15836a.f84054a.m80962q(localMusicActivity.getTAG()).mo80953a("点击添加音乐按钮", new Object[0]);
        localMusicActivity.m68164W();
    }

    /* JADX INFO: renamed from: R */
    public static C20221e0 m68157R(LocalMusicActivity localMusicActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C12589b c12589b = (C12589b) aVar.m93082k();
        String strM68209b = c12589b.m68209b();
        if (C15526s.m79938b(strM68209b, "上传")) {
            C15836a.f84054a.m80962q(localMusicActivity.getTAG()).mo80953a("点击上传: " + c12589b.m68213f(), new Object[0]);
            localMusicActivity.m68162U().m68191V(c12589b);
        } else if (C15526s.m79938b(strM68209b, "删除")) {
            C15836a.f84054a.m80962q(localMusicActivity.getTAG()).mo80953a("点击删除设备文件: " + c12589b.m68213f(), new Object[0]);
            localMusicActivity.m68162U().m68196o(c12589b);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: X */
    private final void m68160X() {
        getMBind().f8708A.setOnClickListener(new View.OnClickListener() { // from class: sm.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LocalMusicActivity.m68156Q(this.f94285a, view);
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    private final void m68161Y() {
        RecyclerView recyclerView = getMBind().f8709B;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(C1571b.m8220e(recyclerView, R.drawable.divider1, null, false, 6, null), 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: sm.b
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return LocalMusicActivity.m68152M(this.f94284a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12581b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12582c(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12583d(null), 3, null);
    }

    /* JADX INFO: renamed from: U */
    public final C12588a m68162U() {
        return (C12588a) this.f70911h.getValue();
    }

    /* JADX INFO: renamed from: V */
    public final void m68163V(C12588a.c cVar) {
        if (cVar instanceof C12588a.c.f) {
            PopTip.show(((C12588a.c.f) cVar).m68203a());
            return;
        }
        if (cVar instanceof C12588a.c.e) {
            PopTip.show(((C12588a.c.e) cVar).m68202a()).iconError();
            return;
        }
        if (cVar instanceof C12588a.c.a) {
            C15836a.f84054a.m80962q(getTAG()).mo80956h("音乐复制成功", new Object[0]);
            return;
        }
        if (cVar instanceof C12588a.c.C21632c) {
            C12588a.c.C21632c c21632c = (C12588a.c.C21632c) cVar;
            C15836a.f84054a.m80962q(getTAG()).mo80956h("下载成功: " + c21632c.m68201a(), new Object[0]);
            PopTip.show(c21632c.m68201a()).iconSuccess();
            return;
        }
        if (cVar instanceof C12588a.c.b) {
            C12588a.c.b bVar = (C12588a.c.b) cVar;
            C15836a.f84054a.m80962q(getTAG()).mo80954b("下载失败: " + bVar.m68200a(), new Object[0]);
            PopTip.show(bVar.m68200a()).iconError();
            return;
        }
        if (cVar instanceof C12588a.c.g) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("显示上传进度弹窗", new Object[0]);
            m68165Z(true);
            return;
        }
        if (cVar instanceof C12588a.c.d) {
            C15836a.f84054a.m80962q(getTAG()).mo80953a("关闭上传进度弹窗", new Object[0]);
            CustomDialog customDialog = this.f70912i;
            if (customDialog != null) {
                customDialog.dismiss();
                return;
            }
            return;
        }
        if (cVar instanceof C12588a.c.i) {
            C12588a.c.i iVar = (C12588a.c.i) cVar;
            C15836a.f84054a.m80962q(getTAG()).mo80956h("上传成功: " + iVar.m68205a(), new Object[0]);
            PopTip.show(iVar.m68205a()).iconSuccess();
            return;
        }
        if (!(cVar instanceof C12588a.c.h)) {
            C16666h.m83504a();
            return;
        }
        C12588a.c.h hVar = (C12588a.c.h) cVar;
        C15836a.f84054a.m80962q(getTAG()).mo80954b("上传失败: " + hVar.m68204a(), new Object[0]);
        PopTip.show(hVar.m68204a()).iconError();
    }

    /* JADX INFO: renamed from: W */
    public final void m68164W() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("audio/mpeg");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"audio/mpeg", "audio/mp3", "audio/mpeg3", "audio/x-mpeg-3"});
        intent.putExtra("android.intent.extra.TITLE", "选择MP3音频文件");
        try {
            this.f70913j.m71989a(intent);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "打开文件选择器失败", new Object[0]);
            PopTip.show("无法打开文件选择器").iconError();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m68165Z(boolean z10) {
        CustomDialog customDialog = this.f70912i;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f70912i = CustomDialog.show(new C12584e(z10, this, R.layout.progress_layout)).setAlign(CustomDialog.ALIGN.BOTTOM_CENTER).setCancelable(false);
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m68166a0(Uri uri) {
        boolean zM93814G;
        try {
            String type = getContentResolver().getType(uri);
            C15836a.a aVar = C15836a.f84054a;
            aVar.m80962q(getTAG()).mo80953a("文件MIME类型: " + type, new Object[0]);
            boolean z10 = type != null && (C19606c0.m93815H(type, "audio/mpeg", true) || C19606c0.m93815H(type, "audio/mp3", true) || C19606c0.m93815H(type, "audio/mpeg3", true) || C19606c0.m93815H(type, "audio/x-mpeg-3", true));
            String strM99373b = C21321v.m99373b(this, uri);
            aVar.m80962q(getTAG()).mo80953a("文件名: " + strM99373b, new Object[0]);
            String lowerCase = null;
            if (strM99373b != null) {
                String lowerCase2 = strM99373b.toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                zM93814G = C19606c0.m93814G(lowerCase2, ".mp3", false, 2, null);
            } else {
                zM93814G = false;
            }
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
            if (fileExtensionFromUrl != null) {
                lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            boolean zM79938b = C15526s.m79938b(lowerCase, "mp3");
            aVar.m80962q(getTAG()).mo80953a("验证结果 - MIME: " + z10 + ", 扩展名: " + zM93814G + ", Map: " + zM79938b, new Object[0]);
            return z10 || zM93814G || zM79938b;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(getTAG()).mo80955c(e10, "验证文件格式时发生异常", new Object[0]);
            return false;
        }
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_local_music;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Toolbar toolbar = getMBind().f8711D.f8961D;
        toolbar.getClass();
        m66921J("本地音乐", toolbar);
        m68161Y();
        m68160X();
        observeViewModel();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CustomDialog customDialog = this.f70912i;
        if (customDialog != null) {
            customDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.music.LocalMusicActivity$a */
    public static final class C12580a {
        public /* synthetic */ C12580a(C15509j c15509j) {
            this();
        }

        public C12580a() {
        }
    }
}
