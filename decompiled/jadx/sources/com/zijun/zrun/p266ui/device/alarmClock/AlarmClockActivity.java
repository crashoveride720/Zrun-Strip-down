package com.zijun.zrun.p266ui.device.alarmClock;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1068z0;
import androidx.recyclerview.widget.RecyclerView;
import ba.C1571b;
import bm.AbstractC1831o;
import bm.AbstractC1969y7;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.android.common.util.DeviceId;
import com.drake.statelayout.StateLayout;
import com.jieli.jl_rcsp.constant.Command;
import com.kongzue.dialogx.dialogs.CustomDialog;
import com.kongzue.dialogx.dialogs.PopTip;
import com.kongzue.dialogx.dialogs.WaitDialog;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.alarmClock.AlarmClockActivity;
import gm.C14053r;
import gm.C14054s;
import gm.C14055t;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15520o0;
import kotlin.jvm.internal.C15526s;
import nl.C16499b;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p409j8.C14784f;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.AbstractC17731f;
import p585ql.AbstractC17752m;
import p585ql.AbstractC17754n;
import p585ql.C17719b;
import p585ql.C17726d0;
import p585ql.C17749l;
import p585ql.C17762r;
import p585ql.EnumC17729e0;
import p614rp.C18248r0;
import p650u5.InterfaceC18964a;
import p678v9.C19275e;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class AlarmClockActivity extends AbstractActivityC12349a<AbstractC1831o> {

    /* JADX INFO: renamed from: h */
    public C14054s f69862h;

    /* JADX INFO: renamed from: i */
    public boolean f69863i;

    /* JADX INFO: renamed from: j */
    public CustomDialog f69864j;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$init$4", m71961f = "AlarmClockActivity.kt", m71962l = {119}, m71963m = "invokeSuspend")
    public static final class C12394a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69865h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$a$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ AlarmClockActivity f69867a;

            public a(AlarmClockActivity alarmClockActivity) {
                this.f69867a = alarmClockActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16499b> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                boolean zIsEmpty = list.isEmpty();
                AlarmClockActivity alarmClockActivity = this.f69867a;
                if (zIsEmpty) {
                    StateLayout.m43898q(alarmClockActivity.getMBind().f8482C, null, 1, null);
                } else {
                    StateLayout.m43897o(alarmClockActivity.getMBind().f8482C, null, 1, null);
                }
                RecyclerView recyclerView = this.f69867a.getMBind().f8481B;
                recyclerView.getClass();
                C1571b.m8230o(recyclerView, list);
                int size = list.size();
                AlarmClockActivity alarmClockActivity2 = this.f69867a;
                if (size >= 8) {
                    alarmClockActivity2.getMBind().f8480A.setVisibility(8);
                } else {
                    alarmClockActivity2.getMBind().f8480A.setVisibility(0);
                }
                return C20221e0.f100007a;
            }
        }

        public C12394a(InterfaceC2014e<? super C12394a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AlarmClockActivity.this.new C12394a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12394a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69865h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C14054s c14054s = AlarmClockActivity.this.f69862h;
                if (c14054s == null) {
                    C15526s.m79949m("viewModel");
                    c14054s = null;
                }
                InterfaceC2026d<List<C16499b>> interfaceC2026dM74034S = c14054s.m74034S();
                a aVar = new a(AlarmClockActivity.this);
                this.f69865h = 1;
                if (interfaceC2026dM74034S.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$observeAiAlarm$1", m71961f = "AlarmClockActivity.kt", m71962l = {Command.CMD_HEALTH_SETTING}, m71963m = "invokeSuspend")
    public static final class C12395b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69868h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$observeAiAlarm$1$1", m71961f = "AlarmClockActivity.kt", m71962l = {Command.CMD_SPORTS_INFO_STATUS_SYNC}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69870h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AlarmClockActivity f69871i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$b$a$a, reason: collision with other inner class name */
            public static final class C21582a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AlarmClockActivity f69872a;

                public C21582a(AlarmClockActivity alarmClockActivity) {
                    this.f69872a = alarmClockActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    C15836a.f84054a.m80962q(this.f69872a.getTAG()).mo80953a("收到 aiAlarmCloseEvent 且 Activity 在栈顶，关闭页面", new Object[0]);
                    this.f69872a.finish();
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlarmClockActivity alarmClockActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69871i = alarmClockActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69871i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69870h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<C20221e0> interfaceC2021a0M86946x1 = C17762r.f90892k1.m86958a().m86946x1();
                    C21582a c21582a = new C21582a(this.f69871i);
                    this.f69870h = 1;
                    if (interfaceC2021a0M86946x1.mo1397a(c21582a, this) == objM10689f) {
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

        public C12395b(InterfaceC2014e<? super C12395b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AlarmClockActivity.this.new C12395b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12395b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69868h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AlarmClockActivity alarmClockActivity = AlarmClockActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.RESUMED;
                a aVar = new a(alarmClockActivity, null);
                this.f69868h = 1;
                if (C1030g0.m5278b(alarmClockActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$observeAiAlarm$2", m71961f = "AlarmClockActivity.kt", m71962l = {175}, m71963m = "invokeSuspend")
    public static final class C12396c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69873h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$observeAiAlarm$2$1", m71961f = "AlarmClockActivity.kt", m71962l = {176}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69875h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AlarmClockActivity f69876i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$c$a$a, reason: collision with other inner class name */
            public static final class C21583a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AlarmClockActivity f69877a;

                public C21583a(AlarmClockActivity alarmClockActivity) {
                    this.f69877a = alarmClockActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC17731f abstractC17731f, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (abstractC17731f instanceof AbstractC17731f.b) {
                        C15836a.f84054a.m80962q(this.f69877a.getTAG()).mo80953a("收到 AiAlarmDialogEvent.Show，打开录音弹窗", new Object[0]);
                        if (this.f69877a.f69864j == null) {
                            this.f69877a.m67264W();
                        }
                    } else {
                        if (!(abstractC17731f instanceof AbstractC17731f.a)) {
                            C16666h.m83504a();
                            return null;
                        }
                        C15836a.f84054a.m80962q(this.f69877a.getTAG()).mo80953a("收到 AiAlarmDialogEvent.Dismiss，关闭录音弹窗", new Object[0]);
                        this.f69877a.m67265X();
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlarmClockActivity alarmClockActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69876i = alarmClockActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69876i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69875h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<AbstractC17731f> interfaceC2021a0M86950y1 = C17762r.f90892k1.m86958a().m86950y1();
                    C21583a c21583a = new C21583a(this.f69876i);
                    this.f69875h = 1;
                    if (interfaceC2021a0M86950y1.mo1397a(c21583a, this) == objM10689f) {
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

        public C12396c(InterfaceC2014e<? super C12396c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AlarmClockActivity.this.new C12396c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12396c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69873h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AlarmClockActivity alarmClockActivity = AlarmClockActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(alarmClockActivity, null);
                this.f69873h = 1;
                if (C1030g0.m5278b(alarmClockActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$observeAiAlarm$3", m71961f = "AlarmClockActivity.kt", m71962l = {195}, m71963m = "invokeSuspend")
    public static final class C12397d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69878h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$observeAiAlarm$3$1", m71961f = "AlarmClockActivity.kt", m71962l = {196}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69880h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AlarmClockActivity f69881i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$d$a$a, reason: collision with other inner class name */
            public static final class C21584a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ AlarmClockActivity f69882a;

                public C21584a(AlarmClockActivity alarmClockActivity) {
                    this.f69882a = alarmClockActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC17752m abstractC17752m, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (abstractC17752m instanceof AbstractC17752m.c) {
                        WaitDialog.show(this.f69882a.getString(R.string.ai_processing));
                    } else if (abstractC17752m instanceof AbstractC17752m.d) {
                        WaitDialog.dismiss();
                        C17749l.f90693t.m86598a().m86587M();
                    } else if (abstractC17752m instanceof AbstractC17752m.a) {
                        WaitDialog.dismiss();
                        PopTip.show(((AbstractC17752m.a) abstractC17752m).m86614a()).iconError();
                        C17749l.f90693t.m86598a().m86587M();
                    } else {
                        if (!(abstractC17752m instanceof AbstractC17752m.b)) {
                            C16666h.m83504a();
                            return null;
                        }
                        WaitDialog.dismiss();
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AlarmClockActivity alarmClockActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f69881i = alarmClockActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f69881i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69880h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<AbstractC17752m> interfaceC2041k0M86578D = C17749l.f90693t.m86598a().m86578D();
                    C21584a c21584a = new C21584a(this.f69881i);
                    this.f69880h = 1;
                    if (interfaceC2041k0M86578D.mo1397a(c21584a, this) == objM10689f) {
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

        public C12397d(InterfaceC2014e<? super C12397d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AlarmClockActivity.this.new C12397d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12397d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69878h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AlarmClockActivity alarmClockActivity = AlarmClockActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(alarmClockActivity, null);
                this.f69878h = 1;
                if (C1030g0.m5278b(alarmClockActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$observeAiAlarm$4", m71961f = "AlarmClockActivity.kt", m71962l = {221}, m71963m = "invokeSuspend")
    public static final class C12398e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f69883h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$e$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$observeAiAlarm$4$1", m71961f = "AlarmClockActivity.kt", m71962l = {222}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f69885h;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$e$a$a, reason: collision with other inner class name */
            public static final class C21585a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public static final C21585a<T> f69886a = new C21585a<>();

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC17754n abstractC17754n, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (abstractC17754n instanceof AbstractC17754n.c) {
                        WaitDialog.dismiss();
                    } else if (abstractC17754n instanceof AbstractC17754n.a) {
                        PopTip.show(((AbstractC17754n.a) abstractC17754n).m86615a()).iconError();
                    }
                    return C20221e0.f100007a;
                }
            }

            public a(InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f69885h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2021a0<AbstractC17754n> interfaceC2021a0M86580F = C17749l.f90693t.m86598a().m86580F();
                    InterfaceC2028e<? super AbstractC17754n> interfaceC2028e = C21585a.f69886a;
                    this.f69885h = 1;
                    if (interfaceC2021a0M86580F.mo1397a(interfaceC2028e, this) == objM10689f) {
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

        public C12398e(InterfaceC2014e<? super C12398e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return AlarmClockActivity.this.new C12398e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12398e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f69883h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                AlarmClockActivity alarmClockActivity = AlarmClockActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(null);
                this.f69883h = 1;
                if (C1030g0.m5278b(alarmClockActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.alarmClock.AlarmClockActivity$f */
    public static final class C12399f extends OnBindView<CustomDialog> {
        public C12399f(int i10) {
            super(i10);
        }

        /* JADX INFO: renamed from: a */
        public static void m67271a(AlarmClockActivity alarmClockActivity, View view) {
            alarmClockActivity.m67265X();
            C17762r.f90892k1.m86958a().m86777D3(false);
        }

        @Override // com.kongzue.dialogx.interfaces.OnBindView
        public void onBind(CustomDialog customDialog, View view) {
            customDialog.getClass();
            view.getClass();
            TextView textView = (TextView) view.findViewById(R.id.stop_record_btn);
            final AlarmClockActivity alarmClockActivity = AlarmClockActivity.this;
            textView.setOnClickListener(new View.OnClickListener() { // from class: gm.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AlarmClockActivity.C12399f.m67271a(alarmClockActivity, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: K */
    public static C20221e0 m67253K(C19275e.a aVar, int i10) {
        aVar.getClass();
        C19531e.m93722s(C17709h.m86336c("/app/AddAlarmClockActivity").m93733u("isUpdate", true).m93737y("alarmClockEntity", aVar.m93082k()), null, null, 3, null);
        return C20221e0.f100007a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    public static C20221e0 m67254M(AlarmClockActivity alarmClockActivity, C19275e.a aVar, int i10) {
        aVar.getClass();
        C16499b c16499b = (C16499b) aVar.m93082k();
        c16499b.m82920k(!c16499b.m82917h());
        RecyclerView recyclerView = alarmClockActivity.getMBind().f8481B;
        recyclerView.getClass();
        List<Object> listM8222g = C1571b.m8222g(recyclerView);
        if (listM8222g != null) {
            C14054s c14054s = alarmClockActivity.f69862h;
            C14054s c14054s2 = c14054s;
            if (c14054s == null) {
                C15526s.m79949m("viewModel");
                c14054s2 = 0;
            }
            c14054s2.m74036U(listM8222g);
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: N */
    public static int m67255N(C16499b c16499b, int i10) {
        c16499b.getClass();
        return R.layout.item_alarm_clock;
    }

    /* JADX INFO: renamed from: O */
    public static C20221e0 m67256O(final AlarmClockActivity alarmClockActivity, C19275e c19275e, RecyclerView recyclerView) {
        c19275e.getClass();
        recyclerView.getClass();
        InterfaceC16571p interfaceC16571p = new InterfaceC16571p() { // from class: gm.m
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AlarmClockActivity.m67255N((C16499b) obj, ((Integer) obj2).intValue()));
            }
        };
        if (Modifier.isInterface(C16499b.class.getModifiers())) {
            c19275e.m93039A().put(C15512k0.m79901j(C16499b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        } else {
            c19275e.m93047I().put(C15512k0.m79901j(C16499b.class), (InterfaceC16571p) C15520o0.m79916e(interfaceC16571p, 2));
        }
        c19275e.m93052N(new InterfaceC16567l() { // from class: gm.n
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return AlarmClockActivity.m67258Q(this.f77631a, (C19275e.a) obj);
            }
        });
        c19275e.m93055Q(R.id.item_layout, new InterfaceC16571p() { // from class: gm.o
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AlarmClockActivity.m67253K((C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        c19275e.m93055Q(R.id.switch_s, new InterfaceC16571p() { // from class: gm.p
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AlarmClockActivity.m67254M(this.f77632a, (C19275e.a) obj, ((Integer) obj2).intValue());
            }
        });
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: P */
    public static void m67257P(View view) {
        C19531e.m93722s(C17709h.m86336c("/app/AddAlarmClockActivity"), null, null, 3, null);
    }

    /* JADX INFO: renamed from: Q */
    public static C20221e0 m67258Q(AlarmClockActivity alarmClockActivity, C19275e.a aVar) throws IllegalAccessException {
        aVar.getClass();
        C16499b c16499b = (C16499b) aVar.m93082k();
        AbstractC1969y7 abstractC1969y7 = null;
        if (aVar.m93084m() == null) {
            try {
                Object objInvoke = AbstractC1969y7.class.getMethod(DeviceId.CUIDInfo.I_FIXED, View.class).invoke(null, aVar.itemView);
                if (!(objInvoke instanceof AbstractC1969y7)) {
                    objInvoke = null;
                }
                AbstractC1969y7 abstractC1969y8 = (AbstractC1969y7) objInvoke;
                aVar.m93086o(abstractC1969y8);
                abstractC1969y7 = abstractC1969y8;
            } catch (InvocationTargetException unused) {
            }
        } else {
            InterfaceC18964a interfaceC18964aM93084m = aVar.m93084m();
            abstractC1969y7 = (AbstractC1969y7) (interfaceC18964aM93084m instanceof AbstractC1969y7 ? interfaceC18964aM93084m : null);
        }
        if (abstractC1969y7 != null) {
            TextView textView = abstractC1969y7.f9115D;
            C15518n0 c15518n0 = C15518n0.f83341a;
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(c16499b.m82910a()), Integer.valueOf(c16499b.m82912c())}, 2)));
            abstractC1969y7.f9114C.setChecked(c16499b.m82917h());
            abstractC1969y7.f9113B.setText(C21328y0.f103277a.m99417m(alarmClockActivity, c16499b.m82913d()));
        }
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: V */
    public final void m67263V() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12395b(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12396c(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12397d(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12398e(null), 3, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m67264W() {
        this.f69864j = CustomDialog.show(new C12399f(R.layout.record_dialog_layout)).setCancelable(false).setMaskColor(C14784f.m76622a(R.color.dialog_mask_color));
    }

    /* JADX INFO: renamed from: X */
    public final void m67265X() {
        CustomDialog customDialog = this.f69864j;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f69864j = null;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_alarm_clock;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        C14054s c14054s = (C14054s) new C1068z0(this, new C14055t(new C14053r(C17726d0.f90531a.m86442b().mo66932f()))).m5379a(C14054s.class);
        this.f69862h = c14054s;
        if (c14054s == null) {
            C15526s.m79949m("viewModel");
            c14054s = null;
        }
        c14054s.m74035T();
        String string = getString(R.string.device_alarm_clock_reminder);
        string.getClass();
        Toolbar toolbar = getMBind().f8483D.f8961D;
        toolbar.getClass();
        m66921J(string, toolbar);
        getMBind().f8482C.setEmptyLayout(R.layout.alarm_clock_empty_layout);
        C17762r.a aVar = C17762r.f90892k1;
        boolean zM86772C2 = aVar.m86958a().m86772C2();
        this.f69863i = zM86772C2;
        if (zM86772C2) {
            aVar.m86958a().m86765A3(true);
            aVar.m86958a().m86769B3();
            C17719b.f90458u.m86435a().m86414R(EnumC17729e0.AI_ALARM);
            C17749l.m86550Q(C17749l.f90693t.m86598a(), null, 1, null);
        }
        m67263V();
        getMBind().f8480A.setOnClickListener(new View.OnClickListener() { // from class: gm.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlarmClockActivity.m67257P(view);
            }
        });
        RecyclerView recyclerView = getMBind().f8481B;
        recyclerView.getClass();
        C1571b.m8231p(C1571b.m8220e(C1571b.m8227l(recyclerView, 0, false, false, false, 15, null), R.drawable.divider, null, false, 6, null), new InterfaceC16571p() { // from class: gm.l
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return AlarmClockActivity.m67256O(this.f77630a, (C19275e) obj, (RecyclerView) obj2);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12394a(null), 3, null);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (this.f69863i) {
            C17762r.f90892k1.m86958a().m86765A3(false);
            C17749l.f90693t.m86598a().m86597z();
            C17719b.f90458u.m86435a().m86414R(EnumC17729e0.NONE);
        }
        CustomDialog customDialog = this.f69864j;
        if (customDialog != null) {
            customDialog.dismiss();
        }
        this.f69864j = null;
        super.onDestroy();
        if (this.f69615b != 0) {
            getMBind().m4550K();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        RecyclerView recyclerView = getMBind().f8481B;
        recyclerView.getClass();
        List<Object> listM8222g = C1571b.m8222g(recyclerView);
        if (listM8222g == null || listM8222g.isEmpty()) {
            return;
        }
        C14054s c14054s = this.f69862h;
        C14054s c14054s2 = c14054s;
        if (c14054s == null) {
            C15526s.m79949m("viewModel");
            c14054s2 = 0;
        }
        RecyclerView recyclerView2 = getMBind().f8481B;
        recyclerView2.getClass();
        List<Object> listM8222g2 = C1571b.m8222g(recyclerView2);
        listM8222g2.getClass();
        c14054s2.m74037V(listM8222g2);
    }
}
