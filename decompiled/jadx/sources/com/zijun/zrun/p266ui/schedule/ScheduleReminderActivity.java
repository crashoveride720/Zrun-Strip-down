package com.zijun.zrun.p266ui.schedule;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1678cb;
import bm.AbstractC1912u2;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.jieli.jl_rcsp.constant.Command;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.qix.library.sdk.BTCommandManager;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.schedule.ScheduleReminderActivity;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15520o0;
import nl.C16522u;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p402j1.C14715a;
import p409j8.C14784f;
import p409j8.C14791m;
import p422jn.C15089i;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.AbstractC17727d1;
import p585ql.AbstractC17748k1;
import p585ql.AbstractC17751l1;
import p585ql.C17719b;
import p585ql.C17745j1;
import p585ql.C17762r;
import p585ql.EnumC17729e0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class ScheduleReminderActivity extends AbstractActivityC12349a<AbstractC1912u2> {

    /* JADX INFO: renamed from: n */
    public static final C12801a f72210n = new C12801a(null);

    /* JADX INFO: renamed from: i */
    public CustomDialog f72212i;

    /* JADX INFO: renamed from: m */
    public boolean f72216m;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72211h = new C1066y0(C15512k0.m79893b(C15089i.class), new C12811k(this), new C12810j(this), new C12812l(null, this));

    /* JADX INFO: renamed from: j */
    public final long f72213j = System.currentTimeMillis();

    /* JADX INFO: renamed from: k */
    public final SimpleDateFormat f72214k = new SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.getDefault());

    /* JADX INFO: renamed from: l */
    public long f72215l = -1;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$1", m71961f = "ScheduleReminderActivity.kt", m71962l = {137}, m71963m = "invokeSuspend")
    public static final class C12802b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72217h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$1$1", m71961f = "ScheduleReminderActivity.kt", m71962l = {138}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72219h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ScheduleReminderActivity f72220i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$b$a$a, reason: collision with other inner class name */
            public static final class C21666a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ScheduleReminderActivity f72221a;

                public C21666a(ScheduleReminderActivity scheduleReminderActivity) {
                    this.f72221a = scheduleReminderActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(List<C16522u> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    T next;
                    if (list.isEmpty()) {
                        RecyclerView recyclerView = this.f72221a.getMBind().f8842E;
                        recyclerView.getClass();
                        C1571b.m8230o(recyclerView, C20803r.m97725l());
                    } else {
                        ScheduleReminderActivity scheduleReminderActivity = this.f72221a;
                        Iterator<T> it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = (T) null;
                                break;
                            }
                            next = it.next();
                        } while (((C16522u) next).m83073a() < scheduleReminderActivity.f72213j);
                        C16522u c16522u = next;
                        this.f72221a.f72215l = c16522u != null ? c16522u.m83074b() : -1L;
                        RecyclerView recyclerView2 = this.f72221a.getMBind().f8842E;
                        recyclerView2.getClass();
                        C1571b.m8230o(recyclerView2, list);
                        if (!this.f72221a.f72216m) {
                            this.f72221a.f72216m = true;
                            int iM78084U = this.f72221a.m69183a0().m78084U(list, this.f72221a.f72213j);
                            C15836a.f84054a.m80962q(this.f72221a.getTAG()).mo80953a("日程数据更新: " + list.size() + "条, 滚动到: " + iM78084U, new Object[0]);
                            this.f72221a.m69185c0(iM78084U);
                        }
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScheduleReminderActivity scheduleReminderActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72220i = scheduleReminderActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72220i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72219h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<List<C16522u>> interfaceC2041k0M78082S = this.f72220i.m69183a0().m78082S();
                    C21666a c21666a = new C21666a(this.f72220i);
                    this.f72219h = 1;
                    if (interfaceC2041k0M78082S.mo1397a(c21666a, this) == objM10689f) {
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

        public C12802b(InterfaceC2014e<? super C12802b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ScheduleReminderActivity.this.new C12802b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12802b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72217h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ScheduleReminderActivity scheduleReminderActivity = ScheduleReminderActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(scheduleReminderActivity, null);
                this.f72217h = 1;
                if (C1030g0.m5278b(scheduleReminderActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$2", m71961f = "ScheduleReminderActivity.kt", m71962l = {Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP}, m71963m = "invokeSuspend")
    public static final class C12803c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72222h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$2$1", m71961f = "ScheduleReminderActivity.kt", m71962l = {Command.CMD_NFC_OPERATION}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72224h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ScheduleReminderActivity f72225i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$c$a$a, reason: collision with other inner class name */
            public static final class C21667a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public static final C21667a<T> f72226a = new C21667a<>();

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(List<C16522u> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    C17762r.f90892k1.m86958a().m86795I3(list);
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScheduleReminderActivity scheduleReminderActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72225i = scheduleReminderActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72225i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72224h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2026d<List<C16522u>> interfaceC2026dM78081R = this.f72225i.m69183a0().m78081R();
                    InterfaceC2028e<? super List<C16522u>> interfaceC2028e = C21667a.f72226a;
                    this.f72224h = 1;
                    if (interfaceC2026dM78081R.mo1397a(interfaceC2028e, this) == objM10689f) {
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

        public C12803c(InterfaceC2014e<? super C12803c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ScheduleReminderActivity.this.new C12803c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12803c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72222h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ScheduleReminderActivity scheduleReminderActivity = ScheduleReminderActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(scheduleReminderActivity, null);
                this.f72222h = 1;
                if (C1030g0.m5278b(scheduleReminderActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$3", m71961f = "ScheduleReminderActivity.kt", m71962l = {172}, m71963m = "invokeSuspend")
    public static final class C12804d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72227h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$3$1", m71961f = "ScheduleReminderActivity.kt", m71962l = {173}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72229h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ScheduleReminderActivity f72230i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$d$a$a, reason: collision with other inner class name */
            public static final class C21668a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public static final C21668a<T> f72231a = new C21668a<>();

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC17748k1 abstractC17748k1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (abstractC17748k1 instanceof AbstractC17748k1.c) {
                        WaitDialog.show("处理中...");
                    } else if (abstractC17748k1 instanceof AbstractC17748k1.d) {
                        WaitDialog.dismiss();
                        C17745j1.f90597u.m86536a().m86525J();
                    } else if (abstractC17748k1 instanceof AbstractC17748k1.a) {
                        WaitDialog.dismiss();
                        PopTip.show(((AbstractC17748k1.a) abstractC17748k1).m86548a()).iconError();
                        C17745j1.f90597u.m86536a().m86525J();
                    } else {
                        if (!(abstractC17748k1 instanceof AbstractC17748k1.b)) {
                            C16666h.m83504a();
                            return null;
                        }
                        WaitDialog.dismiss();
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScheduleReminderActivity scheduleReminderActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72230i = scheduleReminderActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72230i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72229h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<AbstractC17748k1> interfaceC2041k0M78083T = this.f72230i.m69183a0().m78083T();
                    InterfaceC2028e<? super AbstractC17748k1> interfaceC2028e = C21668a.f72231a;
                    this.f72229h = 1;
                    if (interfaceC2041k0M78083T.mo1397a(interfaceC2028e, this) == objM10689f) {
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

        public C12804d(InterfaceC2014e<? super C12804d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ScheduleReminderActivity.this.new C12804d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12804d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72227h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ScheduleReminderActivity scheduleReminderActivity = ScheduleReminderActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(scheduleReminderActivity, null);
                this.f72227h = 1;
                if (C1030g0.m5278b(scheduleReminderActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$4", m71961f = "ScheduleReminderActivity.kt", m71962l = {198}, m71963m = "invokeSuspend")
    public static final class C12805e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72232h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$4$1", m71961f = "ScheduleReminderActivity.kt", m71962l = {199}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72234h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ScheduleReminderActivity f72235i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$e$a$a, reason: collision with other inner class name */
            public static final class C21669a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ScheduleReminderActivity f72236a;

                public C21669a(ScheduleReminderActivity scheduleReminderActivity) {
                    this.f72236a = scheduleReminderActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    C15836a.f84054a.m80962q(this.f72236a.getTAG()).mo80953a("收到 scheduleCloseEvent 且 Activity 在栈顶，关闭页面", new Object[0]);
                    this.f72236a.finish();
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScheduleReminderActivity scheduleReminderActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72235i = scheduleReminderActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72235i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72234h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<C20221e0> interfaceC2021a0M86896k2 = C17762r.f90892k1.m86958a().m86896k2();
                    C21669a c21669a = new C21669a(this.f72235i);
                    this.f72234h = 1;
                    if (interfaceC2021a0M86896k2.mo1397a(c21669a, this) == objM10689f) {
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

        public C12805e(InterfaceC2014e<? super C12805e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ScheduleReminderActivity.this.new C12805e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12805e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72232h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ScheduleReminderActivity scheduleReminderActivity = ScheduleReminderActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.RESUMED;
                a aVar = new a(scheduleReminderActivity, null);
                this.f72232h = 1;
                if (C1030g0.m5278b(scheduleReminderActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$5", m71961f = "ScheduleReminderActivity.kt", m71962l = {208}, m71963m = "invokeSuspend")
    public static final class C12806f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72237h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$5$1", m71961f = "ScheduleReminderActivity.kt", m71962l = {209}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72239h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ScheduleReminderActivity f72240i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$f$a$a, reason: collision with other inner class name */
            public static final class C21670a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ScheduleReminderActivity f72241a;

                public C21670a(ScheduleReminderActivity scheduleReminderActivity) {
                    this.f72241a = scheduleReminderActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC17751l1 abstractC17751l1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (abstractC17751l1 instanceof AbstractC17751l1.b) {
                        this.f72241a.getMBind().f8840C.setText("");
                    } else if (abstractC17751l1 instanceof AbstractC17751l1.e) {
                        AbstractC17751l1.e eVar = (AbstractC17751l1.e) abstractC17751l1;
                        this.f72241a.getMBind().f8840C.setText(eVar.m86613a());
                        this.f72241a.getMBind().f8840C.setSelection(eVar.m86613a().length());
                    } else if (abstractC17751l1 instanceof AbstractC17751l1.d) {
                        AbstractC17751l1.d dVar = (AbstractC17751l1.d) abstractC17751l1;
                        this.f72241a.getMBind().f8840C.setText(dVar.m86612a());
                        this.f72241a.getMBind().f8840C.setSelection(dVar.m86612a().length());
                    } else if (!(abstractC17751l1 instanceof AbstractC17751l1.f)) {
                        if (abstractC17751l1 instanceof AbstractC17751l1.c) {
                            WaitDialog.dismiss();
                        } else {
                            if (!(abstractC17751l1 instanceof AbstractC17751l1.a)) {
                                C16666h.m83504a();
                                return null;
                            }
                            PopTip.show(((AbstractC17751l1.a) abstractC17751l1).m86611a()).iconError();
                        }
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScheduleReminderActivity scheduleReminderActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72240i = scheduleReminderActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72240i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72239h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<AbstractC17751l1> interfaceC2021a0M78085V = this.f72240i.m69183a0().m78085V();
                    C21670a c21670a = new C21670a(this.f72240i);
                    this.f72239h = 1;
                    if (interfaceC2021a0M78085V.mo1397a(c21670a, this) == objM10689f) {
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

        public C12806f(InterfaceC2014e<? super C12806f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ScheduleReminderActivity.this.new C12806f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12806f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72237h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ScheduleReminderActivity scheduleReminderActivity = ScheduleReminderActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(scheduleReminderActivity, null);
                this.f72237h = 1;
                if (C1030g0.m5278b(scheduleReminderActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$6", m71961f = "ScheduleReminderActivity.kt", m71962l = {243}, m71963m = "invokeSuspend")
    public static final class C12807g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72242h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$g$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleReminderActivity$observeViewModel$6$1", m71961f = "ScheduleReminderActivity.kt", m71962l = {244}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72244h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ScheduleReminderActivity f72245i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$g$a$a, reason: collision with other inner class name */
            public static final class C21671a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ScheduleReminderActivity f72246a;

                public C21671a(ScheduleReminderActivity scheduleReminderActivity) {
                    this.f72246a = scheduleReminderActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC17727d1 abstractC17727d1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (abstractC17727d1 instanceof AbstractC17727d1.b) {
                        C15836a.f84054a.m80962q(this.f72246a.getTAG()).mo80953a("收到 ScheduleDialogEvent.Show，打开录音弹窗", new Object[0]);
                        if (this.f72246a.f72212i == null) {
                            this.f72246a.m69181g0();
                        }
                    } else {
                        if (!(abstractC17727d1 instanceof AbstractC17727d1.a)) {
                            C16666h.m83504a();
                            return null;
                        }
                        C15836a.f84054a.m80962q(this.f72246a.getTAG()).mo80953a("收到 ScheduleDialogEvent.Dismiss，关闭录音弹窗", new Object[0]);
                        this.f72246a.m69182h0();
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScheduleReminderActivity scheduleReminderActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72245i = scheduleReminderActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72245i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72244h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<AbstractC17727d1> interfaceC2021a0M86900l2 = C17762r.f90892k1.m86958a().m86900l2();
                    C21671a c21671a = new C21671a(this.f72245i);
                    this.f72244h = 1;
                    if (interfaceC2021a0M86900l2.mo1397a(c21671a, this) == objM10689f) {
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

        public C12807g(InterfaceC2014e<? super C12807g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ScheduleReminderActivity.this.new C12807g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12807g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72242h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ScheduleReminderActivity scheduleReminderActivity = ScheduleReminderActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(scheduleReminderActivity, null);
                this.f72242h = 1;
                if (C1030g0.m5278b(scheduleReminderActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$h */
    public static final class ViewTreeObserverOnGlobalLayoutListenerC12808h implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f72248b;

        public ViewTreeObserverOnGlobalLayoutListenerC12808h(int i10) {
            this.f72248b = i10;
        }

        /* JADX INFO: renamed from: a */
        public static void m69193a(LinearLayoutManager linearLayoutManager, int i10) {
            linearLayoutManager.scrollToPositionWithOffset(i10, 0);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerView.AbstractC1126h adapter;
            ScheduleReminderActivity.this.getMBind().f8842E.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            RecyclerView.AbstractC1134p layoutManager = ScheduleReminderActivity.this.getMBind().f8842E.getLayoutManager();
            final LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null || (adapter = ScheduleReminderActivity.this.getMBind().f8842E.getAdapter()) == null) {
                return;
            }
            int itemCount = adapter.getItemCount();
            int height = ScheduleReminderActivity.this.getMBind().f8842E.getHeight();
            int height2 = 0;
            for (int i10 = this.f72248b; i10 < itemCount; i10++) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i10);
                if (viewFindViewByPosition != null) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
                    layoutParams.getClass();
                    RecyclerView.C1135q c1135q = (RecyclerView.C1135q) layoutParams;
                    height2 += viewFindViewByPosition.getHeight() + ((ViewGroup.MarginLayoutParams) c1135q).topMargin + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin;
                }
            }
            if (height2 < height) {
                ScheduleReminderActivity.this.getMBind().f8842E.setPadding(ScheduleReminderActivity.this.getMBind().f8842E.getPaddingLeft(), ScheduleReminderActivity.this.getMBind().f8842E.getPaddingTop(), ScheduleReminderActivity.this.getMBind().f8842E.getPaddingRight(), ScheduleReminderActivity.this.getMBind().f8842E.getPaddingBottom() + (height - height2));
            }
            RecyclerView recyclerView = ScheduleReminderActivity.this.getMBind().f8842E;
            final int i11 = this.f72248b;
            recyclerView.post(new Runnable() { // from class: jn.g
                @Override // java.lang.Runnable
                public final void run() {
                    ScheduleReminderActivity.ViewTreeObserverOnGlobalLayoutListenerC12808h.m69193a(linearLayoutManager, i11);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$i */
    public static final class C12809i extends OnBindView<CustomDialog> {
        public C12809i(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m69194a(ScheduleReminderActivity scheduleReminderActivity, View view) {
            scheduleReminderActivity.m69182h0();
            BTCommandManager.getInstance().command_a2d_switch_schedule(false);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.stop_record_btn);
            final ScheduleReminderActivity scheduleReminderActivity = ScheduleReminderActivity.this;
            textView.setOnClickListener(new View.OnClickListener() { // from class: jn.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ScheduleReminderActivity.C12809i.m69194a(scheduleReminderActivity, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$j */
    public static final class C12810j extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72250f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12810j(ActivityC12919j activityC12919j) {
            super(0);
            this.f72250f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72250f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$k */
    public static final class C12811k extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72251f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12811k(ActivityC12919j activityC12919j) {
            super(0);
            this.f72251f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72251f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$l */
    public static final class C12812l extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72252f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72253g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12812l(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72252f = interfaceC16556a;
            this.f72253g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72252f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72253g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public static C20221e0 m69164K(ScheduleReminderActivity scheduleReminderActivity, int i10, int i11, int i12, int i13, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C16522u c16522u = (C16522u) aVar.m93082k();
        AbstractC1678cb abstractC1678cb = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1678cb.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1678cb)) {
                    objInvoke = null;
                }
                AbstractC1678cb abstractC1678cb2 = (AbstractC1678cb) objInvoke;
                aVar.m93086o(abstractC1678cb2);
                abstractC1678cb = abstractC1678cb2;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1678cb = (AbstractC1678cb) (interfaceC18964aM93084m instanceof AbstractC1678cb ? interfaceC18964aM93084m : null);
        }
        if (abstractC1678cb != null) {
            Object[] objArr = c16522u.m83073a() < scheduleReminderActivity.f72213j;
            boolean z10 = c16522u.m83074b() == scheduleReminderActivity.f72215l;
            Date date = new Date(c16522u.m83073a());
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            String str = calendar.get(11) < 12 ? "AM" : "PM";
            abstractC1678cb.f7637B.setText(scheduleReminderActivity.f72214k.format(date) + " " + str);
            abstractC1678cb.f7640E.setText(scheduleReminderActivity.m69184b0(calendar));
            abstractC1678cb.f7636A.setText(c16522u.m83076d());
            abstractC1678cb.f7638C.setVisibility(z10 ? 0 : 8);
            if (objArr != false) {
                i11 = i10;
            }
            abstractC1678cb.f7637B.setTextColor(i11);
            abstractC1678cb.f7636A.setTextColor(i11);
            TextView textView = abstractC1678cb.f7640E;
            if (objArr == true) {
                textView.setTextColor(i10);
                abstractC1678cb.f7640E.setBackgroundColor(i12);
            } else {
                textView.setTextColor(i13);
                abstractC1678cb.f7640E.setBackgroundResource(R.drawable.bg_week_tag);
            }
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: M */
    public static void m69165M(ScheduleReminderActivity scheduleReminderActivity, View view) {
        scheduleReminderActivity.m69186d0();
    }

    /* JADX INFO: renamed from: N */
    public static boolean m69166N(ScheduleReminderActivity scheduleReminderActivity, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        scheduleReminderActivity.m69186d0();
        return true;
    }

    /* JADX INFO: renamed from: O */
    public static void m69167O(ScheduleReminderActivity scheduleReminderActivity, View view) {
        BTCommandManager.getInstance().command_a2d_switch_schedule(true);
        scheduleReminderActivity.m69181g0();
    }

    /* JADX INFO: renamed from: P */
    public static int m69168P(C16522u c16522u, int i10) {
        c16522u.getClass();
        return R.layout.item_schedule_reminder;
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m69169Q(final ScheduleReminderActivity scheduleReminderActivity, final int i10, final int i11, final int i12, final int i13, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: jn.e
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(ScheduleReminderActivity.m69168P((C16522u) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16522u.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16522u.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16522u.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: jn.f
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return ScheduleReminderActivity.m69164K(this.f81706a, i10, i11, i12, i13, (C19275e.a) obj);
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: e0 */
    private final void m69179e0() {
        getMBind().f8844G.setOnClickListener(new View.OnClickListener() { // from class: jn.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleReminderActivity.m69167O(this.f81703a, view);
            }
        });
        getMBind().f8839B.setOnClickListener(new View.OnClickListener() { // from class: jn.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleReminderActivity.m69165M(this.f81704a, view);
            }
        });
        getMBind().f8840C.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: jn.d
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                return ScheduleReminderActivity.m69166N(this.f81705a, textView, i10, keyEvent);
            }
        });
    }

    /* JADX INFO: renamed from: f0 */
    private final void m69180f0() {
        final int iM76421b = C14715a.m76421b(this, R.color.gray_3);
        final int iM76421b2 = C14715a.m76421b(this, R.color.font_color_black);
        final int iM76421b3 = C14715a.m76421b(this, R.color.theme_orange);
        final int iM76421b4 = C14715a.m76421b(this, R.color.gray_light);
        RecyclerView recyclerView = getMBind().f8842E;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), new InterfaceC16571p() { // from class: jn.a
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return ScheduleReminderActivity.m69169Q(this.f81698a, iM76421b, iM76421b2, iM76421b4, iM76421b3, (C19275e) obj, (RecyclerView) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final void m69181g0() {
        this.f72212i = CustomDialog.show(new C12809i(R.layout.record_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final void m69182h0() {
        CustomDialog customDialog = this.f72212i;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f72212i = null;
    }

    private final void observeViewModel() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12802b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12803c(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12804d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12805e(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12806f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12807g(null), 3, null);
    }

    /* JADX INFO: renamed from: a0 */
    public final C15089i m69183a0() {
        return (C15089i) this.f72211h.getValue();
    }

    /* JADX INFO: renamed from: b0 */
    public final String m69184b0(Calendar calendar) {
        switch (calendar.get(7)) {
            case 1:
                String string = getString(R.string.sun);
                string.getClass();
                return string;
            case 2:
                String string2 = getString(R.string.mon);
                string2.getClass();
                return string2;
            case 3:
                String string3 = getString(R.string.tue);
                string3.getClass();
                return string3;
            case 4:
                String string4 = getString(R.string.wed);
                string4.getClass();
                return string4;
            case 5:
                String string5 = getString(R.string.thu);
                string5.getClass();
                return string5;
            case 6:
                String string6 = getString(R.string.fri);
                string6.getClass();
                return string6;
            case 7:
                String string7 = getString(R.string.sat);
                string7.getClass();
                return string7;
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m69185c0(int i10) {
        getMBind().f8842E.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC12808h(i10));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m69186d0() {
        String string;
        String string2;
        Editable text = getMBind().f8840C.getText();
        if (text == null || (string2 = text.toString()) == null || (string = C19614g0.m93920m1(string2).toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            PopTip.show("请输入日程指令");
            return;
        }
        m69183a0().m78086W(string);
        Editable text2 = getMBind().f8840C.getText();
        if (text2 != null) {
            text2.clear();
        }
        C14791m.m76662c(this);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_schedule_reminder;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        BTCommandManager.getInstance().command_a2d_into_schedule(true);
        String string = getString(R.string.schedule_reminder);
        string.getClass();
        Toolbar toolbar = getMBind().f8843F.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        m69180f0();
        observeViewModel();
        m69179e0();
        C17719b.f90458u.m86435a().m86414R(EnumC17729e0.AI_SCHEDULE);
        C17745j1.m86492O(C17745j1.f90597u.m86536a(), null, 1, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        BTCommandManager.getInstance().command_a2d_into_schedule(false);
        CustomDialog customDialog = this.f72212i;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f72212i = null;
        C17745j1.f90597u.m86536a().m86533x();
        C17719b.f90458u.m86435a().m86414R(EnumC17729e0.NONE);
        super.onDestroy();
        if (this.f69615b != 0) {
            getMBind().m4550K();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleReminderActivity$a */
    public static final class C12801a {
        public /* synthetic */ C12801a(C15509j c15509j) {
            this();
        }

        public C12801a() {
        }
    }
}
