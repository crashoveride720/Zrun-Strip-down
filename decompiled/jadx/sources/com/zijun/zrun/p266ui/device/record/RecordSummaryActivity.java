package com.zijun.zrun.p266ui.device.record;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1049q;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import bm.AbstractC1860q2;
import bo.InterfaceC2014e;
import co.C2524c;
import com.baidu.location.BDLocation;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.bean.AIFunctionReturn;
import com.zijun.zrun.R;
import com.zijun.zrun.base.AbstractActivityC12349a;
import com.zijun.zrun.p266ui.device.record.RecordSummaryActivity;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import no.InterfaceC16556a;
import no.InterfaceC16571p;
import org.bouncycastle.math.Primes;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p269d.ActivityC12919j;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p448l2.AbstractC15623a;
import p467lq.C15836a;
import p508o6.C16666h;
import p583qj.C17709h;
import p585ql.AbstractC17724c1;
import p585ql.C17762r;
import p614rp.C18248r0;
import p683vj.C19531e;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: loaded from: classes5.dex */
public final class RecordSummaryActivity extends AbstractActivityC12349a<AbstractC1860q2> {

    /* JADX INFO: renamed from: o */
    public static final C12611a f71162o = new C12611a(null);

    /* JADX INFO: renamed from: h */
    public final InterfaceC20227i f71163h = new C1066y0(C15512k0.m79893b(C12629e.class), new C12620j(this), new C12619i(this), new C12621k(null, this));

    /* JADX INFO: renamed from: i */
    public final InterfaceC20227i f71164i = new C1066y0(C15512k0.m79893b(C12626b.class), new C12623m(this), new C12622l(this), new C12624n(null, this));

    /* JADX INFO: renamed from: j */
    public String f71165j = "";

    /* JADX INFO: renamed from: k */
    public String f71166k = "";

    /* JADX INFO: renamed from: l */
    public String f71167l = "00:00";

    /* JADX INFO: renamed from: m */
    public String f71168m = "";

    /* JADX INFO: renamed from: n */
    public int f71169n = 1;

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryActivity$observeFragmentDisplayState$1", m71961f = "RecordSummaryActivity.kt", m71962l = {93}, m71963m = "invokeSuspend")
    public static final class C12612b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71170h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordSummaryActivity f71172a;

            public a(RecordSummaryActivity recordSummaryActivity) {
                this.f71172a = recordSummaryActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12629e.a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (aVar instanceof C12629e.a.b) {
                    C15836a.f84054a.m80962q(this.f71172a.getTAG()).mo80953a("Fragment状态: 加载中", new Object[0]);
                } else if (aVar instanceof C12629e.a.c) {
                    this.f71172a.m68326i0();
                    C15836a.f84054a.m80962q(this.f71172a.getTAG()).mo80953a("Fragment状态: 显示转写Fragment", new Object[0]);
                } else if (aVar instanceof C12629e.a.d) {
                    this.f71172a.m68327j0();
                    C15836a.f84054a.m80962q(this.f71172a.getTAG()).mo80953a("Fragment状态: 显示摘要Fragment", new Object[0]);
                } else {
                    if (!(aVar instanceof C12629e.a.C21639a)) {
                        C16666h.m83504a();
                        return null;
                    }
                    C15836a.f84054a.m80962q(this.f71172a.getTAG()).mo80954b("Fragment状态错误: " + ((C12629e.a.C21639a) aVar).m68582a(), new Object[0]);
                    this.f71172a.m68326i0();
                }
                return C20221e0.f100007a;
            }
        }

        public C12612b(InterfaceC2014e<? super C12612b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordSummaryActivity.this.new C12612b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12612b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71170h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<C12629e.a> interfaceC2041k0M68573r0 = RecordSummaryActivity.this.m68317X().m68573r0();
                a aVar = new a(RecordSummaryActivity.this);
                this.f71170h = 1;
                if (interfaceC2041k0M68573r0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryActivity$observeRecordDialogEvent$1", m71961f = "RecordSummaryActivity.kt", m71962l = {Primes.SMALL_FACTOR_LIMIT}, m71963m = "invokeSuspend")
    public static final class C12613c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71173h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordSummaryActivity f71175a;

            public a(RecordSummaryActivity recordSummaryActivity) {
                this.f71175a = recordSummaryActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC17724c1 abstractC17724c1, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (abstractC17724c1 instanceof AbstractC17724c1.b) {
                    C15836a.f84054a.m80962q(this.f71175a.getTAG()).mo80953a("设备端发起录音，RecordSummaryActivity 准备返回 RecordListActivity", new Object[0]);
                    C12626b.a value = this.f71175a.m68312S().m68378b0().getValue();
                    if ((value instanceof C12626b.a.d) || (value instanceof C12626b.a.c) || (value instanceof C12626b.a.f)) {
                        this.f71175a.m68312S().m68383g0();
                    }
                    this.f71175a.m68318Y();
                } else {
                    if (!(abstractC17724c1 instanceof AbstractC17724c1.a)) {
                        C16666h.m83504a();
                        return null;
                    }
                    C15836a.f84054a.m80962q(this.f71175a.getTAG()).mo80953a("设备端结束录音，RecordSummaryActivity 不处理", new Object[0]);
                }
                return C20221e0.f100007a;
            }
        }

        public C12613c(InterfaceC2014e<? super C12613c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordSummaryActivity.this.new C12613c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12613c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71173h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<AbstractC17724c1> interfaceC2021a0M86880g2 = C17762r.f90892k1.m86958a().m86880g2();
                a aVar = new a(RecordSummaryActivity.this);
                this.f71173h = 1;
                if (interfaceC2021a0M86880g2.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryActivity$observeRecordListCloseEvent$1", m71961f = "RecordSummaryActivity.kt", m71962l = {Command.CMD_PHONE_NUMBER_PLAY_MODE}, m71963m = "invokeSuspend")
    public static final class C12614d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71176h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordSummaryActivity f71178a;

            public a(RecordSummaryActivity recordSummaryActivity) {
                this.f71178a = recordSummaryActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C20221e0 c20221e0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                C15836a.f84054a.m80962q(this.f71178a.getTAG()).mo80953a("收到关闭录音列表事件，RecordSummaryActivity finish", new Object[0]);
                this.f71178a.finish();
                return C20221e0.f100007a;
            }
        }

        public C12614d(InterfaceC2014e<? super C12614d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordSummaryActivity.this.new C12614d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12614d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71176h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2021a0<C20221e0> interfaceC2021a0M86884h2 = C17762r.f90892k1.m86958a().m86884h2();
                a aVar = new a(RecordSummaryActivity.this);
                this.f71176h = 1;
                if (interfaceC2021a0M86884h2.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryActivity$setupAudioPlayer$2", m71961f = "RecordSummaryActivity.kt", m71962l = {BDLocation.TypeServerError}, m71963m = "invokeSuspend")
    public static final class C12615e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71179h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$e$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordSummaryActivity f71181a;

            public a(RecordSummaryActivity recordSummaryActivity) {
                this.f71181a = recordSummaryActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68333a(boolean z10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71181a.m68311l0(z10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68333a(((Boolean) obj).booleanValue(), interfaceC2014e);
            }
        }

        public C12615e(InterfaceC2014e<? super C12615e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordSummaryActivity.this.new C12615e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12615e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71179h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Boolean> interfaceC2041k0M68554F0 = RecordSummaryActivity.this.m68317X().m68554F0();
                a aVar = new a(RecordSummaryActivity.this);
                this.f71179h = 1;
                if (interfaceC2041k0M68554F0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryActivity$setupAudioPlayer$3", m71961f = "RecordSummaryActivity.kt", m71962l = {174}, m71963m = "invokeSuspend")
    public static final class C12616f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71182h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$f$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordSummaryActivity f71184a;

            public a(RecordSummaryActivity recordSummaryActivity) {
                this.f71184a = recordSummaryActivity;
            }

            /* JADX INFO: renamed from: a */
            public final Object m68334a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71184a.getMBind().f8613B.setProgress(i10);
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m68334a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public C12616f(InterfaceC2014e<? super C12616f> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordSummaryActivity.this.new C12616f(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12616f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71182h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<Integer> interfaceC2041k0M68576u0 = RecordSummaryActivity.this.m68317X().m68576u0();
                a aVar = new a(RecordSummaryActivity.this);
                this.f71182h = 1;
                if (interfaceC2041k0M68576u0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryActivity$setupAudioPlayer$4", m71961f = "RecordSummaryActivity.kt", m71962l = {181}, m71963m = "invokeSuspend")
    public static final class C12617g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71185h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$g$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordSummaryActivity f71187a;

            public a(RecordSummaryActivity recordSummaryActivity) {
                this.f71187a = recordSummaryActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71187a.getMBind().f8617F.setText(str);
                return C20221e0.f100007a;
            }
        }

        public C12617g(InterfaceC2014e<? super C12617g> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordSummaryActivity.this.new C12617g(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12617g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71185h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M68572q0 = RecordSummaryActivity.this.m68317X().m68572q0();
                a aVar = new a(RecordSummaryActivity.this);
                this.f71185h = 1;
                if (interfaceC2041k0M68572q0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.record.RecordSummaryActivity$setupAudioPlayer$5", m71961f = "RecordSummaryActivity.kt", m71962l = {188}, m71963m = "invokeSuspend")
    public static final class C12618h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f71188h;

        /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$h$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ RecordSummaryActivity f71190a;

            public a(RecordSummaryActivity recordSummaryActivity) {
                this.f71190a = recordSummaryActivity;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f71190a.getMBind().f8618G.setText(str);
                return C20221e0.f100007a;
            }
        }

        public C12618h(InterfaceC2014e<? super C12618h> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return RecordSummaryActivity.this.new C12618h(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((C12618h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f71188h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2041k0<String> interfaceC2041k0M68580y0 = RecordSummaryActivity.this.m68317X().m68580y0();
                a aVar = new a(RecordSummaryActivity.this);
                this.f71188h = 1;
                if (interfaceC2041k0M68580y0.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$i */
    public static final class C12619i extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71191f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12619i(ActivityC12919j activityC12919j) {
            super(0);
            this.f71191f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71191f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$j */
    public static final class C12620j extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71192f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12620j(ActivityC12919j activityC12919j) {
            super(0);
            this.f71192f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71192f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$k */
    public static final class C12621k extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71193f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71194g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12621k(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71193f = interfaceC16556a;
            this.f71194g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71193f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71194g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$l */
    public static final class C12622l extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71195f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12622l(ActivityC12919j activityC12919j) {
            super(0);
            this.f71195f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f71195f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$m */
    public static final class C12623m extends AbstractC15528u implements InterfaceC16556a<C1015a1> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ActivityC12919j f71196f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12623m(ActivityC12919j activityC12919j) {
            super(0);
            this.f71196f = activityC12919j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1015a1 invoke() {
            return this.f71196f.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$n */
    public static final class C12624n extends AbstractC15528u implements InterfaceC16556a<AbstractC15623a> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC16556a f71197f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ ActivityC12919j f71198g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12624n(InterfaceC16556a interfaceC16556a, ActivityC12919j activityC12919j) {
            super(0);
            this.f71197f = interfaceC16556a;
            this.f71198g = activityC12919j;
        }

        @Override // no.InterfaceC16556a
        public final AbstractC15623a invoke() {
            AbstractC15623a abstractC15623a;
            InterfaceC16556a interfaceC16556a = this.f71197f;
            return (interfaceC16556a == null || (abstractC15623a = (AbstractC15623a) interfaceC16556a.invoke()) == null) ? this.f71198g.getDefaultViewModelCreationExtras() : abstractC15623a;
        }
    }

    /* JADX INFO: renamed from: K */
    public static void m68302K(RecordSummaryActivity recordSummaryActivity, View view) {
        recordSummaryActivity.m68317X().m68562O0();
        C15836a.f84054a.m80962q(recordSummaryActivity.getTAG()).mo80953a("点击播放按钮", new Object[0]);
    }

    /* JADX INFO: renamed from: a0 */
    private final void m68309a0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12613c(null), 3, null);
    }

    /* JADX INFO: renamed from: h0 */
    private final void m68310h0() {
        getMBind().f8614C.setOnClickListener(new View.OnClickListener() { // from class: vm.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecordSummaryActivity.m68302K(this.f98079a, view);
            }
        });
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12615e(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12616f(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12617g(null), 3, null);
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12618h(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public final void m68311l0(boolean z10) {
        if (z10) {
            getMBind().f8614C.setImageResource(R.mipmap.stop_play_icon);
        } else {
            getMBind().f8614C.setImageResource(R.mipmap.start_play_icon);
        }
    }

    /* JADX INFO: renamed from: S */
    public final C12626b m68312S() {
        return (C12626b) this.f71164i.getValue();
    }

    /* JADX INFO: renamed from: T */
    public final String m68313T() {
        return this.f71167l;
    }

    /* JADX INFO: renamed from: U */
    public final String m68314U() {
        return this.f71168m;
    }

    /* JADX INFO: renamed from: V */
    public final String m68315V() {
        return this.f71165j;
    }

    /* JADX INFO: renamed from: W */
    public final String m68316W() {
        return this.f71166k;
    }

    /* JADX INFO: renamed from: X */
    public final C12629e m68317X() {
        return (C12629e) this.f71163h.getValue();
    }

    /* JADX INFO: renamed from: Y */
    public final void m68318Y() {
        C19531e.m93722s(C17709h.m86336c("/app/RecordListActivity").m93735w("functionType", this.f71169n).m93734v(603979776), null, null, 3, null);
        finish();
    }

    /* JADX INFO: renamed from: Z */
    public final void m68319Z() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12612b(null), 3, null);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m68320b0() {
        C20852i.m97865d(C1049q.m5330a(this), null, null, new C12614d(null), 3, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m68321c0(int i10) {
        this.f71169n = i10;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m68322d0(String str) {
        str.getClass();
        this.f71167l = str;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m68323e0(String str) {
        str.getClass();
        this.f71168m = str;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m68324f0(String str) {
        str.getClass();
        this.f71165j = str;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m68325g0(String str) {
        str.getClass();
        this.f71166k = str;
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public int getLayoutID() {
        return R.layout.activity_record_summary;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m68326i0() {
        getSupportFragmentManager().m4873p().m5120q(R.id.fragment_container, new C12625a()).mo4963h();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("显示转写Fragment", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    @Override // com.zijun.zrun.base.AbstractActivityC12349a
    public void init() {
        boolean z10;
        String str = this.f71166k;
        Toolbar toolbar = getMBind().f8616E.f8961D;
        toolbar.getClass();
        m66921J(str, toolbar);
        AIFunctionReturn aIFunctionReturn = (AIFunctionReturn) C21275b0.f103086a.m99172k().m63907f("ai_function_config", AIFunctionReturn.class);
        C12611a c12611a = f71162o;
        int i10 = this.f71169n;
        if (aIFunctionReturn != null) {
            z10 = aIFunctionReturn.isSupportNewAIRecord();
        }
        boolean zM68329a = c12611a.m68329a(i10, z10);
        m68317X().m68558J0(zM68329a);
        C15836a.a aVar = C15836a.f84054a;
        aVar.m80962q(getTAG()).mo80953a("translate_btn 隐藏: " + zM68329a + " (functionType=" + this.f71169n + ", isSupportNewAIRecord=" + (aIFunctionReturn != null ? Boolean.valueOf(aIFunctionReturn.isSupportNewAIRecord()) : null) + ")", new Object[0]);
        m68317X().m68553E0(this);
        m68317X().m68557I0(this.f71165j, this.f71168m, this.f71167l);
        aVar.m80962q(getTAG()).mo80953a("接收音频信息: id=" + this.f71165j + ", title=" + this.f71166k + ", duration=" + this.f71167l + ", path=" + this.f71168m, new Object[0]);
        m68319Z();
        m68317X().m68567l0(this.f71165j);
        m68310h0();
        m68309a0();
        m68320b0();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m68327j0() {
        getSupportFragmentManager().m4873p().m5120q(R.id.fragment_container, new C12628d()).mo4963h();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("显示摘要Fragment", new Object[0]);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m68328k0() {
        m68317X().m68555G0(this.f71165j);
        m68327j0();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("转写完成，刷新数据并切换到摘要Fragment", new Object[0]);
    }

    @Override // com.zijun.zrun.base.AbstractActivityC12349a, androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C12626b.a value = m68312S().m68378b0().getValue();
        if ((value instanceof C12626b.a.d) || (value instanceof C12626b.a.c) || (value instanceof C12626b.a.f)) {
            m68312S().m68383g0();
        }
        super.onDestroy();
        m68317X().m68561M0();
        C15836a.f84054a.m80962q(getTAG()).mo80953a("Activity销毁，停止播放", new Object[0]);
    }

    /* JADX INFO: renamed from: com.zijun.zrun.ui.device.record.RecordSummaryActivity$a */
    public static final class C12611a {
        public /* synthetic */ C12611a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m68329a(int i10, boolean z10) {
            return i10 == 2 && z10;
        }

        public C12611a() {
        }
    }
}
