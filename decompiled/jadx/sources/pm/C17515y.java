package pm;

import android.content.Context;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import ml.InterfaceC16028b3;
import nl.C16517p;
import nl.C16518q;
import no.InterfaceC16571p;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p508o6.C16666h;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p687vo.C19620j0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;
import p789zl.C21305n;

/* JADX INFO: renamed from: pm.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C17515y extends C1637f {

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Boolean> f89283A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Boolean> f89284B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<Integer> f89285C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<Integer> f89286D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2058w<String> f89287E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2041k0<String> f89288F;

    /* JADX INFO: renamed from: G */
    public final InterfaceC2058w<String> f89289G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<String> f89290H;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<C16517p> f89291s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<C16517p> f89292t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<List<C16518q>> f89293u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<List<C16518q>> f89294v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<String> f89295w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<String> f89296x;

    /* JADX INFO: renamed from: y */
    public C21305n f89297y;

    /* JADX INFO: renamed from: z */
    public String f89298z;

    /* JADX INFO: renamed from: pm.y$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsViewModel$initAudioPlayer$1", m71961f = "InterpretationDetailsViewModel.kt", m71962l = {WebSocketProtocol.PAYLOAD_SHORT}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89299h;

        /* JADX INFO: renamed from: pm.y$a$a, reason: collision with other inner class name */
        public static final class C21758a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17515y f89301a;

            public C21758a(C17515y c17515y) {
                this.f89301a = c17515y;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(C21305n.b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (bVar instanceof C21305n.b.e) {
                    C21305n.b.e eVar = (C21305n.b.e) bVar;
                    if (C15526s.m79938b(eVar.m99302a(), this.f89301a.f89298z)) {
                        this.f89301a.f89283A.setValue(C13431b.m71954a(true));
                        C15836a.f84054a.m80962q(this.f89301a.m8338O()).mo80953a("播放中: " + eVar.m99302a(), new Object[0]);
                    }
                } else if (bVar instanceof C21305n.b.d) {
                    C21305n.b.d dVar = (C21305n.b.d) bVar;
                    if (C15526s.m79938b(dVar.m99301a(), this.f89301a.f89298z)) {
                        this.f89301a.f89283A.setValue(C13431b.m71954a(false));
                        C15836a.f84054a.m80962q(this.f89301a.m8338O()).mo80953a("暂停: " + dVar.m99301a(), new Object[0]);
                    }
                } else if (bVar instanceof C21305n.b.a) {
                    C21305n.b.a aVar = (C21305n.b.a) bVar;
                    if (C15526s.m79938b(aVar.m99299a(), this.f89301a.f89298z)) {
                        this.f89301a.f89283A.setValue(C13431b.m71954a(false));
                        this.f89301a.f89285C.setValue(C13431b.m71958e(0));
                        this.f89301a.f89287E.setValue("00:00");
                        C15836a.f84054a.m80962q(this.f89301a.m8338O()).mo80953a("播放完成: " + aVar.m99299a(), new Object[0]);
                    }
                } else if (bVar instanceof C21305n.b.c) {
                    this.f89301a.f89283A.setValue(C13431b.m71954a(false));
                    C15836a.f84054a.m80962q(this.f89301a.m8338O()).mo80953a("播放器空闲", new Object[0]);
                } else {
                    if (!(bVar instanceof C21305n.b.C21799b)) {
                        C16666h.m83504a();
                        return null;
                    }
                    this.f89301a.f89283A.setValue(C13431b.m71954a(false));
                    C15836a.f84054a.m80962q(this.f89301a.m8338O()).mo80954b("播放错误: " + ((C21305n.b.C21799b) bVar).m99300a(), new Object[0]);
                }
                return C20221e0.f100007a;
            }
        }

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17515y.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2041k0<C21305n.b> interfaceC2041k0M99282H;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89299h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21305n c21305n = C17515y.this.f89297y;
                if (c21305n == null || (interfaceC2041k0M99282H = c21305n.m99282H()) == null) {
                    return C20221e0.f100007a;
                }
                C21758a c21758a = new C21758a(C17515y.this);
                this.f89299h = 1;
                if (interfaceC2041k0M99282H.mo1397a(c21758a, this) == objM10689f) {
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

    /* JADX INFO: renamed from: pm.y$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsViewModel$initAudioPlayer$2", m71961f = "InterpretationDetailsViewModel.kt", m71962l = {162}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89302h;

        /* JADX INFO: renamed from: pm.y$b$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17515y f89304a;

            public a(C17515y c17515y) {
                this.f89304a = c17515y;
            }

            /* JADX INFO: renamed from: a */
            public final Object m85520a(int i10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f89304a.f89285C.setValue(C13431b.m71958e(i10));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m85520a(((Number) obj).intValue(), interfaceC2014e);
            }
        }

        public b(InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17515y.this.new b(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2041k0<Integer> interfaceC2041k0M99281G;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89302h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21305n c21305n = C17515y.this.f89297y;
                if (c21305n == null || (interfaceC2041k0M99281G = c21305n.m99281G()) == null) {
                    return C20221e0.f100007a;
                }
                a aVar = new a(C17515y.this);
                this.f89302h = 1;
                if (interfaceC2041k0M99281G.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: pm.y$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsViewModel$initAudioPlayer$3", m71961f = "InterpretationDetailsViewModel.kt", m71962l = {169}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89305h;

        /* JADX INFO: renamed from: pm.y$c$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17515y f89307a;

            public a(C17515y c17515y) {
                this.f89307a = c17515y;
            }

            /* JADX INFO: renamed from: a */
            public final Object m85521a(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                this.f89307a.f89287E.setValue(this.f89307a.m85506d0(j10));
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m85521a(((Number) obj).longValue(), interfaceC2014e);
            }
        }

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17515y.this.new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2041k0<Long> interfaceC2041k0M99280F;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89305h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21305n c21305n = C17515y.this.f89297y;
                if (c21305n == null || (interfaceC2041k0M99280F = c21305n.m99280F()) == null) {
                    return C20221e0.f100007a;
                }
                a aVar = new a(C17515y.this);
                this.f89305h = 1;
                if (interfaceC2041k0M99280F.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: pm.y$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsViewModel$initAudioPlayer$4", m71961f = "InterpretationDetailsViewModel.kt", m71962l = {177}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89308h;

        /* JADX INFO: renamed from: pm.y$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17515y f89310a;

            public a(C17515y c17515y) {
                this.f89310a = c17515y;
            }

            /* JADX INFO: renamed from: a */
            public final Object m85522a(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                if (j10 > 0) {
                    this.f89310a.f89289G.setValue(this.f89310a.m85506d0(j10));
                    C15836a.f84054a.m80962q(this.f89310a.m8338O()).mo80953a("✅ 更新音频实际时长: " + this.f89310a.m85506d0(j10), new Object[0]);
                }
                return C20221e0.f100007a;
            }

            @Override // p035bp.InterfaceC2028e
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC2014e interfaceC2014e) {
                return m85522a(((Number) obj).longValue(), interfaceC2014e);
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17515y.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2041k0<Long> interfaceC2041k0M99283I;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89308h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C21305n c21305n = C17515y.this.f89297y;
                if (c21305n == null || (interfaceC2041k0M99283I = c21305n.m99283I()) == null) {
                    return C20221e0.f100007a;
                }
                a aVar = new a(C17515y.this);
                this.f89308h = 1;
                if (interfaceC2041k0M99283I.mo1397a(aVar, this) == objM10689f) {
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

    /* JADX INFO: renamed from: pm.y$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationDetailsViewModel$loadHistoryDetails$1", m71961f = "InterpretationDetailsViewModel.kt", m71962l = {69, 89}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f89311h;

        /* JADX INFO: renamed from: i */
        public Object f89312i;

        /* JADX INFO: renamed from: j */
        public int f89313j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f89314k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ C17515y f89315l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10, C17515y c17515y, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f89314k = j10;
            this.f89315l = c17515y;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f89314k, this.f89315l, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0148 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:27:0x0101, B:29:0x0148, B:37:0x019f, B:30:0x0168, B:32:0x0170, B:35:0x017c, B:36:0x018e, B:13:0x002e, B:19:0x004b, B:21:0x004f, B:23:0x0071, B:16:0x0035), top: B:42:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0168 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:27:0x0101, B:29:0x0148, B:37:0x019f, B:30:0x0168, B:32:0x0170, B:35:0x017c, B:36:0x018e, B:13:0x002e, B:19:0x004b, B:21:0x004f, B:23:0x0071, B:16:0x0035), top: B:42:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0170 A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:27:0x0101, B:29:0x0148, B:37:0x019f, B:30:0x0168, B:32:0x0170, B:35:0x017c, B:36:0x018e, B:13:0x002e, B:19:0x004b, B:21:0x004f, B:23:0x0071, B:16:0x0035), top: B:42:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x0179  */
        /* JADX WARN: Code duplicated, block: B:35:0x017c A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:27:0x0101, B:29:0x0148, B:37:0x019f, B:30:0x0168, B:32:0x0170, B:35:0x017c, B:36:0x018e, B:13:0x002e, B:19:0x004b, B:21:0x004f, B:23:0x0071, B:16:0x0035), top: B:42:0x0011 }] */
        /* JADX WARN: Code duplicated, block: B:36:0x018e A[Catch: Exception -> 0x0024, TryCatch #0 {Exception -> 0x0024, blocks: (B:7:0x001f, B:27:0x0101, B:29:0x0148, B:37:0x019f, B:30:0x0168, B:32:0x0170, B:35:0x017c, B:36:0x018e, B:13:0x002e, B:19:0x004b, B:21:0x004f, B:23:0x0071, B:16:0x0035), top: B:42:0x0011 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:29:0x0148, please report this as an issue */
        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C16517p c16517p;
            C15836a.a aVar;
            C21305n c21305n;
            boolean zM99288N;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89313j;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16028b3 interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                    long j10 = this.f89314k;
                    this.f89313j = 1;
                    obj = interfaceC16028b3Mo66946t.mo81734f(j10, this);
                    if (obj == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i10 == 1) {
                    C20234p.m95621b(obj);
                } else {
                    if (i10 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c16517p = (C16517p) this.f89311h;
                    C20234p.m95621b(obj);
                }
                List list = (List) obj;
                this.f89315l.f89293u.setValue(list);
                aVar = C15836a.f84054a;
                aVar.m80962q(this.f89315l.m8338O()).mo80953a("加载历史记录成功: title=" + c16517p.m83047g() + ", 字幕数=" + list.size(), new Object[0]);
                if (new File(c16517p.m83041a()).exists()) {
                    c21305n = this.f89315l.f89297y;
                    if (c21305n != null) {
                        zM99288N = c21305n.m99288N(c16517p.m83041a());
                    } else {
                        zM99288N = false;
                    }
                    if (zM99288N) {
                        aVar.m80962q(this.f89315l.m8338O()).mo80953a("✅ 音频文件预加载成功，等待获取实际时长", new Object[0]);
                    } else {
                        aVar.m80962q(this.f89315l.m8338O()).mo80959n("音频文件预加载失败，将使用数据库时长", new Object[0]);
                    }
                } else {
                    aVar.m80962q(this.f89315l.m8338O()).mo80959n("音频文件不存在: " + c16517p.m83041a(), new Object[0]);
                }
                this.f89315l.m85517o0();
                return C20221e0.f100007a;
                C16517p c16517p2 = (C16517p) obj;
                if (c16517p2 == null) {
                    C15836a.f84054a.m80962q(this.f89315l.m8338O()).mo80954b("未找到历史记录: id=" + this.f89314k, new Object[0]);
                    return C20221e0.f100007a;
                }
                this.f89315l.f89291s.setValue(c16517p2);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault());
                InterfaceC2058w interfaceC2058w = this.f89315l.f89295w;
                String str = simpleDateFormat.format(new Date(c16517p2.m83042b()));
                str.getClass();
                interfaceC2058w.setValue(str);
                this.f89315l.f89298z = c16517p2.m83041a();
                this.f89315l.f89289G.setValue(this.f89315l.m85506d0(c16517p2.m83043c()));
                C15836a.f84054a.m80962q(this.f89315l.m8338O()).mo80953a("初始时长（数据库）: " + this.f89315l.m85506d0(c16517p2.m83043c()), new Object[0]);
                InterfaceC16028b3 interfaceC16028b3Mo66946t2 = C17726d0.f90531a.m86442b().mo66946t();
                long j11 = this.f89314k;
                this.f89311h = c16517p2;
                this.f89312i = C13441l.m71974a(simpleDateFormat);
                this.f89313j = 2;
                Object objMo81736h = interfaceC16028b3Mo66946t2.mo81736h(j11, this);
                if (objMo81736h != objM10689f) {
                    c16517p = c16517p2;
                    obj = objMo81736h;
                    List list2 = (List) obj;
                    this.f89315l.f89293u.setValue(list2);
                    aVar = C15836a.f84054a;
                    aVar.m80962q(this.f89315l.m8338O()).mo80953a("加载历史记录成功: title=" + c16517p.m83047g() + ", 字幕数=" + list2.size(), new Object[0]);
                    if (new File(c16517p.m83041a()).exists()) {
                        aVar.m80962q(this.f89315l.m8338O()).mo80959n("音频文件不存在: " + c16517p.m83041a(), new Object[0]);
                    } else {
                        c21305n = this.f89315l.f89297y;
                        if (c21305n != null) {
                            zM99288N = c21305n.m99288N(c16517p.m83041a());
                        } else {
                            zM99288N = false;
                        }
                        if (zM99288N) {
                            aVar.m80962q(this.f89315l.m8338O()).mo80953a("✅ 音频文件预加载成功，等待获取实际时长", new Object[0]);
                        } else {
                            aVar.m80962q(this.f89315l.m8338O()).mo80959n("音频文件预加载失败，将使用数据库时长", new Object[0]);
                        }
                    }
                    this.f89315l.m85517o0();
                    return C20221e0.f100007a;
                }
                return objM10689f;
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f89315l.m8338O()).mo80955c(e10, "加载历史记录失败: id=" + this.f89314k, new Object[0]);
            }
        }
    }

    public C17515y() {
        InterfaceC2058w<C16517p> interfaceC2058wM8759a = C2045m0.m8759a(null);
        this.f89291s = interfaceC2058wM8759a;
        this.f89292t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<List<C16518q>> interfaceC2058wM8759a2 = C2045m0.m8759a(C20803r.m97725l());
        this.f89293u = interfaceC2058wM8759a2;
        this.f89294v = C2030f.m8696b(interfaceC2058wM8759a2);
        InterfaceC2058w<String> interfaceC2058wM8759a3 = C2045m0.m8759a("");
        this.f89295w = interfaceC2058wM8759a3;
        this.f89296x = C2030f.m8696b(interfaceC2058wM8759a3);
        this.f89298z = "";
        InterfaceC2058w<Boolean> interfaceC2058wM8759a4 = C2045m0.m8759a(Boolean.FALSE);
        this.f89283A = interfaceC2058wM8759a4;
        this.f89284B = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<Integer> interfaceC2058wM8759a5 = C2045m0.m8759a(0);
        this.f89285C = interfaceC2058wM8759a5;
        this.f89286D = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<String> interfaceC2058wM8759a6 = C2045m0.m8759a("00:00");
        this.f89287E = interfaceC2058wM8759a6;
        this.f89288F = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2058w<String> interfaceC2058wM8759a7 = C2045m0.m8759a("00:00");
        this.f89289G = interfaceC2058wM8759a7;
        this.f89290H = C2030f.m8696b(interfaceC2058wM8759a7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final String m85506d0(long j10) {
        int i10 = (int) ((j10 + ((long) 999)) / ((long) 1000));
        int i11 = i10 / 60;
        C15518n0 c15518n0 = C15518n0.f83341a;
        return String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i11), Integer.valueOf(i10 % 60)}, 2));
    }

    /* JADX INFO: renamed from: e0 */
    public final InterfaceC2041k0<String> m85507e0() {
        return this.f89296x;
    }

    /* JADX INFO: renamed from: f0 */
    public final InterfaceC2041k0<String> m85508f0() {
        return this.f89288F;
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC2041k0<C16517p> m85509g0() {
        return this.f89292t;
    }

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC2041k0<Integer> m85510h0() {
        return this.f89286D;
    }

    /* JADX INFO: renamed from: i0 */
    public final InterfaceC2041k0<List<C16518q>> m85511i0() {
        return this.f89294v;
    }

    /* JADX INFO: renamed from: j0 */
    public final InterfaceC2041k0<String> m85512j0() {
        return this.f89290H;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m85513k0(Context context) {
        context.getClass();
        this.f89297y = C21305n.f103169t.m99298a(context);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new a(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new b(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new c(null), 3, null);
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new d(null), 3, null);
    }

    /* JADX INFO: renamed from: l0 */
    public final InterfaceC2041k0<Boolean> m85514l0() {
        return this.f89284B;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m85515m0(long j10) {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new e(j10, this, null), 3, null);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m85516n0() {
        C21305n c21305n = this.f89297y;
        if (c21305n != null) {
            c21305n.m99293S();
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("停止播放", new Object[0]);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m85517o0() {
        InterfaceC2041k0<Long> interfaceC2041k0M99280F;
        InterfaceC2041k0<Integer> interfaceC2041k0M99281G;
        InterfaceC2041k0<Long> interfaceC2041k0M99280F2;
        InterfaceC2041k0<Integer> interfaceC2041k0M99281G2;
        InterfaceC2041k0<C21305n.b> interfaceC2041k0M99282H;
        C21305n c21305n = this.f89297y;
        C21305n.b value = (c21305n == null || (interfaceC2041k0M99282H = c21305n.m99282H()) == null) ? null : interfaceC2041k0M99282H.getValue();
        long jLongValue = 0;
        if (value instanceof C21305n.b.e) {
            if (C15526s.m79938b(((C21305n.b.e) value).m99302a(), this.f89298z)) {
                this.f89283A.setValue(Boolean.TRUE);
                InterfaceC2058w<Integer> interfaceC2058w = this.f89285C;
                C21305n c21305n2 = this.f89297y;
                interfaceC2058w.setValue(Integer.valueOf((c21305n2 == null || (interfaceC2041k0M99281G2 = c21305n2.m99281G()) == null) ? 0 : interfaceC2041k0M99281G2.getValue().intValue()));
                InterfaceC2058w<String> interfaceC2058w2 = this.f89287E;
                C21305n c21305n3 = this.f89297y;
                if (c21305n3 != null && (interfaceC2041k0M99280F2 = c21305n3.m99280F()) != null) {
                    jLongValue = interfaceC2041k0M99280F2.getValue().longValue();
                }
                interfaceC2058w2.setValue(m85506d0(jLongValue));
                C15836a.f84054a.m80962q(m8338O()).mo80953a("同步播放状态: 正在播放当前文件", new Object[0]);
                return;
            }
            return;
        }
        if (!(value instanceof C21305n.b.d)) {
            this.f89283A.setValue(Boolean.FALSE);
            this.f89285C.setValue(0);
            this.f89287E.setValue("00:00");
            C15836a.f84054a.m80962q(m8338O()).mo80953a("同步播放状态: 播放器空闲或播放其他文件", new Object[0]);
            return;
        }
        if (C15526s.m79938b(((C21305n.b.d) value).m99301a(), this.f89298z)) {
            this.f89283A.setValue(Boolean.FALSE);
            InterfaceC2058w<Integer> interfaceC2058w3 = this.f89285C;
            C21305n c21305n4 = this.f89297y;
            interfaceC2058w3.setValue(Integer.valueOf((c21305n4 == null || (interfaceC2041k0M99281G = c21305n4.m99281G()) == null) ? 0 : interfaceC2041k0M99281G.getValue().intValue()));
            InterfaceC2058w<String> interfaceC2058w4 = this.f89287E;
            C21305n c21305n5 = this.f89297y;
            if (c21305n5 != null && (interfaceC2041k0M99280F = c21305n5.m99280F()) != null) {
                jLongValue = interfaceC2041k0M99280F.getValue().longValue();
            }
            interfaceC2058w4.setValue(m85506d0(jLongValue));
            C15836a.f84054a.m80962q(m8338O()).mo80953a("同步播放状态: 已暂停当前文件", new Object[0]);
        }
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        super.onCleared();
        C15836a.f84054a.m80962q(m8338O()).mo80953a("InterpretationDetailsViewModel cleared", new Object[0]);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m85518p0() {
        String string;
        InterfaceC2041k0<C21305n.b> interfaceC2041k0M99282H;
        if (this.f89298z.length() == 0) {
            C15836a.f84054a.m80962q(m8338O()).mo80959n("音频文件路径为空，无法播放", new Object[0]);
            return;
        }
        boolean zBooleanValue = this.f89283A.getValue().booleanValue();
        C21305n c21305n = this.f89297y;
        if (zBooleanValue) {
            if (c21305n != null) {
                c21305n.m99286L();
            }
            C15836a.f84054a.m80962q(m8338O()).mo80953a("暂停播放: filePath=" + this.f89298z, new Object[0]);
            return;
        }
        C21305n.b value = (c21305n == null || (interfaceC2041k0M99282H = c21305n.m99282H()) == null) ? null : interfaceC2041k0M99282H.getValue();
        if ((value instanceof C21305n.b.d) && C15526s.m79938b(((C21305n.b.d) value).m99301a(), this.f89298z)) {
            C21305n c21305n2 = this.f89297y;
            if (c21305n2 != null) {
                c21305n2.m99291Q();
            }
            C15836a.f84054a.m80962q(m8338O()).mo80953a("恢复播放: filePath=" + this.f89298z, new Object[0]);
            return;
        }
        C16517p value2 = this.f89291s.getValue();
        if (value2 == null || (string = Long.valueOf(value2.m83044d()).toString()) == null) {
            string = NetworkUtil.NETWORK_CLASS_UNKNOWN;
        }
        C21305n c21305n3 = this.f89297y;
        if (c21305n3 != null) {
            c21305n3.m99287M(this.f89298z, string);
        }
        C15836a.f84054a.m80962q(m8338O()).mo80953a("开始播放: filePath=" + this.f89298z + ", id=" + string, new Object[0]);
    }
}
