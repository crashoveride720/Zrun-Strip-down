package com.zijun.zrun.p266ui.home.menstrualcycle;

import android.content.Intent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1707ec;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.home.menstrualcycle.MenstruationActivity;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p402j1.C14715a;
import p448l2.AbstractC15623a;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import zm.C21335c;
import zm.C21337d;
import zm.C21342f0;
import zm.C21344g0;
import zm.InterfaceC21331a;

/* JADX INFO: loaded from: classes5.dex */
public final class MenstruationActivity extends AbstractActivityC12349a<AbstractC1707ec> {

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71839h = new C1066y0(C15512k0.m79893b(C21342f0.class), new C12713e(this), new C12712d(this), new C12714f(null, this));

    /* JADX INFO: renamed from: i */
    public C21335c f71840i;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$observeViewModel$1", m71961f = "MenstruationActivity.kt", m71962l = {58}, m71963m = "invokeSuspend")
    public static final class C12709a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71841h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MenstruationActivity f71843a;

            public a(MenstruationActivity menstruationActivity) {
                this.f71843a = menstruationActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<? extends C21337d> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C21335c c21335c = this.f71843a.f71840i;
                if (c21335c == null) {
                    C15526s.m79949m("calendarAdapter");
                    c21335c = null;
                }
                c21335c.m99428d(list);
                return C20221e0.f100007a;
            }
        }

        public C12709a(InterfaceC2014e<? super C12709a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MenstruationActivity.this.new C12709a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12709a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71841h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<List<C21337d>> interfaceC2041k0M99463T = MenstruationActivity.this.m68803R().m99463T();
                a aVar = new a(MenstruationActivity.this);
                this.f71841h = 1;
                if (interfaceC2041k0M99463T.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$observeViewModel$2", m71961f = "MenstruationActivity.kt", m71962l = {64}, m71963m = "invokeSuspend")
    public static final class C12710b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71844h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MenstruationActivity f71846a;

            public a(MenstruationActivity menstruationActivity) {
                this.f71846a = menstruationActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71846a.getMBind().f7832B.setText(str);
                return C20221e0.f100007a;
            }
        }

        public C12710b(InterfaceC2014e<? super C12710b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MenstruationActivity.this.new C12710b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12710b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71844h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M99462S = MenstruationActivity.this.m68803R().m99462S();
                a aVar = new a(MenstruationActivity.this);
                this.f71844h = 1;
                if (interfaceC2041k0M99462S.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$observeViewModel$3", m71961f = "MenstruationActivity.kt", m71962l = {70}, m71963m = "invokeSuspend")
    public static final class C12711c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71847h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ MenstruationActivity f71849a;

            public a(MenstruationActivity menstruationActivity) {
                this.f71849a = menstruationActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C21344g0 c21344g0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71849a.getMBind().f7834D.setText(this.f71849a.getString(c21344g0.m99474b()));
                this.f71849a.getMBind().f7834D.setTextColor(C14715a.m76421b(this.f71849a, c21344g0.m99473a()));
                return C20221e0.f100007a;
            }
        }

        public C12711c(InterfaceC2014e<? super C12711c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return MenstruationActivity.this.new C12711c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12711c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71847h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C21344g0> interfaceC2041k0M99464U = MenstruationActivity.this.m68803R().m99464U();
                a aVar = new a(MenstruationActivity.this);
                this.f71847h = 1;
                if (interfaceC2041k0M99464U.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$d */
    public static final class C12712d extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71850f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12712d(ActivityC12919j activityC12919j) {
            super(0);
            this.f71850f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71850f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$e */
    public static final class C12713e extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71851f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12713e(ActivityC12919j activityC12919j) {
            super(0);
            this.f71851f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71851f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.home.menstrualcycle.MenstruationActivity$f */
    public static final class C12714f extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71852f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71853g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12714f(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71852f = interfaceC16556a;
            this.f71853g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71852f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71853g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68797K(MenstruationActivity menstruationActivity, View view) {
        menstruationActivity.startActivity(new Intent(menstruationActivity, (Class<?>) MenstruationSettingActivity.class));
    }

    /* JADX INFO: renamed from: M */
    public static void m68798M(MenstruationActivity menstruationActivity, View view) {
        menstruationActivity.m68803R().m99465V();
    }

    /* JADX INFO: renamed from: N */
    public static void m68799N(MenstruationActivity menstruationActivity, int i10, C21337d c21337d) {
        C21342f0 c21342f0M68803R = menstruationActivity.m68803R();
        c21337d.getClass();
        c21342f0M68803R.m99467X(c21337d);
    }

    /* JADX INFO: renamed from: O */
    public static void m68800O(MenstruationActivity menstruationActivity, View view) {
        menstruationActivity.m68803R().m99466W();
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12709a(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12710b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12711c(null), 3, null);
    }

    /* JADX INFO: renamed from: R */
    public final C21342f0 m68803R() {
        return (C21342f0) this.f71839h.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final void m68804S() {
        this.f71840i = new C21335c(this, C20803r.m97725l(), new InterfaceC21331a() { // from class: zm.k
            @Override // zm.InterfaceC21331a
            /* JADX INFO: renamed from: a */
            public final void mo99424a(int i10, C21337d c21337d) {
                MenstruationActivity.m68799N(this.f103338a, i10, c21337d);
            }
        });
        GridView gridView = getMBind().f7831A;
        C21335c c21335c = this.f71840i;
        if (c21335c == null) {
            C15526s.m79949m("calendarAdapter");
            c21335c = null;
        }
        gridView.setAdapter((ListAdapter) c21335c);
    }

    /* JADX INFO: renamed from: T */
    public final void m68805T() {
        getMBind().f7835E.setOnClickListener(new View.OnClickListener() { // from class: zm.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationActivity.m68800O(this.f103336a, view);
            }
        });
        getMBind().f7833C.setOnClickListener(new View.OnClickListener() { // from class: zm.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationActivity.m68798M(this.f103337a, view);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.uf_menstruation_activity0;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        String string = getString(R.string.home_menstrual);
        string.getClass();
        Toolbar toolbar = getMBind().f7836F.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        TextView textView = getMBind().f7836F.f8959B;
        textView.setText(getString(R.string.badge_settings_title));
        textView.setVisibility(0);
        textView.setOnClickListener(new View.OnClickListener() { // from class: zm.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MenstruationActivity.m68797K(this.f103335a, view);
            }
        });
        m68804S();
        m68805T();
        observeViewModel();
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m68803R().m99468Y();
    }
}
