package com.zijun.zrun.p266ui.schedule;

import android.text.Editable;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1030g0;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1938w2;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.schedule.ScheduleTestActivity;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p422jn.C15096p;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.AbstractC17748k1;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class ScheduleTestActivity extends AbstractActivityC12349a<AbstractC1938w2> {

    /* JADX INFO: renamed from: i */
    public static final C12813a f72254i = new C12813a(null);

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f72255h = new C1066y0(C15512k0.m79893b(C15096p.class), new C12816d(this), new C12815c(this), new C12817e(null, this));

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleTestActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleTestActivity$observeScheduleState$1", m71961f = "ScheduleTestActivity.kt", m71962l = {114}, m71963m = "invokeSuspend")
    public static final class C12814b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f72256h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleTestActivity$b$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.schedule.ScheduleTestActivity$observeScheduleState$1$1", m71961f = "ScheduleTestActivity.kt", m71962l = {115}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f72258h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ScheduleTestActivity f72259i;

            /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleTestActivity$b$a$a, reason: collision with other inner class name */
            public static final class C21672a<T> implements InterfaceC2028e {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ ScheduleTestActivity f72260a;

                public C21672a(ScheduleTestActivity scheduleTestActivity) {
                    this.f72260a = scheduleTestActivity;
                }

                @Override // p035bp.InterfaceC2028e
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(AbstractC17748k1 abstractC17748k1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                    if (abstractC17748k1 instanceof AbstractC17748k1.b) {
                        this.f72260a.getMBind().f8957R.setText("状态: 空闲");
                        this.f72260a.m69205V(true);
                    } else if (abstractC17748k1 instanceof AbstractC17748k1.c) {
                        this.f72260a.getMBind().f8957R.setText("状态: 加载中...");
                        this.f72260a.m69205V(false);
                    } else if (abstractC17748k1 instanceof AbstractC17748k1.d) {
                        this.f72260a.getMBind().f8957R.setText("状态: 成功");
                        AbstractC17748k1.d dVar = (AbstractC17748k1.d) abstractC17748k1;
                        this.f72260a.getMBind().f8956Q.setText(dVar.m86549a());
                        this.f72260a.m69205V(true);
                        C15836a.f84054a.m80962q(this.f72260a.getTAG()).mo80953a("日程请求成功: " + dVar.m86549a(), new Object[0]);
                    } else {
                        if (!(abstractC17748k1 instanceof AbstractC17748k1.a)) {
                            C16666h.m83504a();
                            return null;
                        }
                        this.f72260a.getMBind().f8957R.setText("状态: 错误");
                        AbstractC17748k1.a aVar = (AbstractC17748k1.a) abstractC17748k1;
                        this.f72260a.getMBind().f8956Q.setText("错误: " + aVar.m86548a());
                        this.f72260a.m69205V(true);
                        C15836a.f84054a.m80962q(this.f72260a.getTAG()).mo80954b("日程请求失败: " + aVar.m86548a(), new Object[0]);
                    }
                    return C20221e0.f100007a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ScheduleTestActivity scheduleTestActivity, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f72259i = scheduleTestActivity;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f72259i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f72258h;
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2041k0<AbstractC17748k1> interfaceC2041k0M78088R = this.f72259i.m69203T().m78088R();
                    C21672a c21672a = new C21672a(this.f72259i);
                    this.f72258h = 1;
                    if (interfaceC2041k0M78088R.mo1397a(c21672a, this) == objM10689f) {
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

        public C12814b(InterfaceC2014e<? super C12814b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return ScheduleTestActivity.this.new C12814b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12814b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f72256h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                ScheduleTestActivity scheduleTestActivity = ScheduleTestActivity.this;
                AbstractC1035j.b bVar = AbstractC1035j.b.STARTED;
                a aVar = new a(scheduleTestActivity, null);
                this.f72256h = 1;
                if (C1030g0.m5278b(scheduleTestActivity, bVar, aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleTestActivity$c */
    public static final class C12815c extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72261f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12815c(ActivityC12919j activityC12919j) {
            super(0);
            this.f72261f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f72261f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleTestActivity$d */
    public static final class C12816d extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f72262f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12816d(ActivityC12919j activityC12919j) {
            super(0);
            this.f72262f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f72262f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleTestActivity$e */
    public static final class C12817e extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f72263f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f72264g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12817e(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f72263f = interfaceC16556a;
            this.f72264g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f72263f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f72264g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m69195K(ScheduleTestActivity scheduleTestActivity, View view) {
        C15096p.m78087T(scheduleTestActivity.m69203T(), "查看日程", "18880714384", null, 4, null);
    }

    /* JADX INFO: renamed from: M */
    public static void m69196M(ScheduleTestActivity scheduleTestActivity, View view) {
        String string;
        String string2;
        Editable text = scheduleTestActivity.getMBind().f8951L.getText();
        if (text == null || (string2 = text.toString()) == null || (string = C19614g0.m93920m1(string2).toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            Toast.makeText(scheduleTestActivity, "请输入搜索关键词", 0).show();
        } else {
            C15096p.m78087T(scheduleTestActivity.m69203T(), "搜索日程：".concat(string), "18880714384", null, 4, null);
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m69197N(ScheduleTestActivity scheduleTestActivity, View view) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Editable text = scheduleTestActivity.getMBind().f8948I.getText();
        String str = "";
        if (text == null || (string6 = text.toString()) == null || (string = C19614g0.m93920m1(string6).toString()) == null) {
            string = "";
        }
        Editable text2 = scheduleTestActivity.getMBind().f8947H.getText();
        if (text2 != null && (string4 = text2.toString()) != null && (string5 = C19614g0.m93920m1(string4).toString()) != null) {
            str = string5;
        }
        Editable text3 = scheduleTestActivity.getMBind().f8946G.getText();
        String str2 = null;
        if (text3 != null && (string2 = text3.toString()) != null && (string3 = C19614g0.m93920m1(string2).toString()) != null && string3.length() > 0) {
            str2 = string3;
        }
        if (string.length() == 0 || str.length() == 0) {
            Toast.makeText(scheduleTestActivity, "请输入标题和时间", 0).show();
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("新增日程：" + string + "，时间：" + str);
        if (str2 != null) {
            sb2.append("，地点：".concat(str2));
        }
        C15096p.m78087T(scheduleTestActivity.m69203T(), sb2.toString(), "18880714384", null, 4, null);
    }

    /* JADX INFO: renamed from: O */
    public static void m69198O(ScheduleTestActivity scheduleTestActivity, View view) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        Editable text = scheduleTestActivity.getMBind().f8952M.getText();
        if (text == null || (string6 = text.toString()) == null || (string = C19614g0.m93920m1(string6).toString()) == null) {
            string = "";
        }
        Editable text2 = scheduleTestActivity.getMBind().f8954O.getText();
        String str = null;
        if (text2 == null || (string5 = text2.toString()) == null || (string2 = C19614g0.m93920m1(string5).toString()) == null || string2.length() <= 0) {
            string2 = null;
        }
        Editable text3 = scheduleTestActivity.getMBind().f8953N.getText();
        if (text3 != null && (string3 = text3.toString()) != null && (string4 = C19614g0.m93920m1(string3).toString()) != null && string4.length() > 0) {
            str = string4;
        }
        if (string.length() == 0) {
            Toast.makeText(scheduleTestActivity, "请输入日程ID或标题", 0).show();
            return;
        }
        if (string2 == null && str == null) {
            Toast.makeText(scheduleTestActivity, "请输入新标题或新时间", 0).show();
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("修改日程：".concat(string));
        if (string2 != null) {
            sb2.append("，新标题：".concat(string2));
        }
        if (str != null) {
            sb2.append("，新时间：".concat(str));
        }
        C15096p.m78087T(scheduleTestActivity.m69203T(), sb2.toString(), "18880714384", null, 4, null);
    }

    /* JADX INFO: renamed from: P */
    public static void m69199P(ScheduleTestActivity scheduleTestActivity, View view) {
        String string;
        String string2;
        Editable text = scheduleTestActivity.getMBind().f8949J.getText();
        if (text == null || (string2 = text.toString()) == null || (string = C19614g0.m93920m1(string2).toString()) == null) {
            string = "";
        }
        String str = string;
        if (str.length() == 0) {
            Toast.makeText(scheduleTestActivity, "请输入自然语言指令", 0).show();
        } else {
            C15096p.m78087T(scheduleTestActivity.m69203T(), str, "18880714384", null, 4, null);
        }
    }

    /* JADX INFO: renamed from: Q */
    public static void m69200Q(ScheduleTestActivity scheduleTestActivity, View view) {
        String string;
        String string2;
        Editable text = scheduleTestActivity.getMBind().f8950K.getText();
        if (text == null || (string2 = text.toString()) == null || (string = C19614g0.m93920m1(string2).toString()) == null) {
            string = "";
        }
        if (string.length() == 0) {
            Toast.makeText(scheduleTestActivity, "请输入日程ID或标题", 0).show();
        } else {
            C15096p.m78087T(scheduleTestActivity.m69203T(), "删除日程：".concat(string), "18880714384", null, 4, null);
        }
    }

    /* JADX INFO: renamed from: T */
    public final C15096p m69203T() {
        return (C15096p) this.f72255h.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m69204U() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12814b(null), 3, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m69205V(boolean z10) {
        getMBind().f8945F.setEnabled(z10);
        getMBind().f8940A.setEnabled(z10);
        getMBind().f8942C.setEnabled(z10);
        getMBind().f8944E.setEnabled(z10);
        getMBind().f8943D.setEnabled(z10);
        getMBind().f8941B.setEnabled(z10);
    }

    /* JADX INFO: renamed from: W */
    public final void m69206W() {
        getMBind().f8945F.setOnClickListener(new View.OnClickListener() { // from class: jn.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleTestActivity.m69195K(this.f81720a, view);
            }
        });
        getMBind().f8940A.setOnClickListener(new View.OnClickListener() { // from class: jn.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleTestActivity.m69197N(this.f81721a, view);
            }
        });
        getMBind().f8942C.setOnClickListener(new View.OnClickListener() { // from class: jn.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleTestActivity.m69200Q(this.f81722a, view);
            }
        });
        getMBind().f8944E.setOnClickListener(new View.OnClickListener() { // from class: jn.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleTestActivity.m69198O(this.f81723a, view);
            }
        });
        getMBind().f8943D.setOnClickListener(new View.OnClickListener() { // from class: jn.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleTestActivity.m69196M(this.f81724a, view);
            }
        });
        getMBind().f8941B.setOnClickListener(new View.OnClickListener() { // from class: jn.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScheduleTestActivity.m69199P(this.f81725a, view);
            }
        });
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_schedule_test;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        Toolbar toolbar = getMBind().f8955P.f8961D;
        toolbar.getClass();
        m66921J("日程测试", toolbar);
        m69206W();
        m69204U();
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.schedule.ScheduleTestActivity$a */
    public static final class C12813a {
        public /* synthetic */ C12813a(C15509j c15509j) {
            this();
        }

        public C12813a() {
        }
    }
}
