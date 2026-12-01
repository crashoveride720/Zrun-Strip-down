package cn;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import co.C2524c;
import com.zijun.zrun.R;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import nl.C16505e;
import no.InterfaceC16567l;
import no.InterfaceC16572q;
import p020ap.EnumC1304a;
import p034bl.C1637f;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2021a0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2033g0;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17762r;
import p585ql.C17774x;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p765yn.C20803r;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;

/* JADX INFO: renamed from: cn.x5 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2504x5 extends C1637f {

    /* JADX INFO: renamed from: J */
    public static final a f11823J = new a(null);

    /* JADX INFO: renamed from: A */
    public final InterfaceC2058w<Boolean> f11824A;

    /* JADX INFO: renamed from: B */
    public final InterfaceC2041k0<Boolean> f11825B;

    /* JADX INFO: renamed from: C */
    public final InterfaceC2058w<Integer> f11826C;

    /* JADX INFO: renamed from: D */
    public final InterfaceC2041k0<Integer> f11827D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC2057v<c> f11828E;

    /* JADX INFO: renamed from: F */
    public final InterfaceC2021a0<c> f11829F;

    /* JADX INFO: renamed from: G */
    public final C17774x f11830G;

    /* JADX INFO: renamed from: H */
    public final InterfaceC2041k0<String> f11831H;

    /* JADX INFO: renamed from: I */
    public final InterfaceC2041k0<List<C16505e>> f11832I;

    /* JADX INFO: renamed from: s */
    public final InterfaceC2058w<Uri> f11833s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2041k0<Uri> f11834t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2058w<String> f11835u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC2041k0<String> f11836v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC2058w<Boolean> f11837w;

    /* JADX INFO: renamed from: x */
    public final InterfaceC2041k0<Boolean> f11838x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC2058w<b> f11839y;

    /* JADX INFO: renamed from: z */
    public final InterfaceC2041k0<b> f11840z;

    /* JADX INFO: renamed from: cn.x5$b */
    public enum b {
        IDLE,
        PUSHING,
        SUCCESS,
        FAILED;


        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ InterfaceC13781a f11846f = C13782b.m73170a(m10676a());
    }

    /* JADX INFO: renamed from: cn.x5$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageViewModel$selectHistory$1", m71961f = "SingleImageViewModel.kt", m71962l = {208}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11850h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f11852j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, InterfaceC2014e<? super d> interfaceC2014e) {
            super(1, interfaceC2014e);
            this.f11852j = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2504x5.this.new d(this.f11852j, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11850h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                C2504x5.this.f11835u.setValue(this.f11852j);
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(C2504x5.this.m8338O()).mo80953a("设置单图历史路径: " + this.f11852j, new Object[0]);
                if (this.f11852j.length() > 0) {
                    C2504x5.this.f11837w.setValue(C13431b.m71954a(true));
                    aVar.m80962q(C2504x5.this.m8338O()).mo80953a("单图历史记录选择完成，更新hasSelectedImage状态为true", new Object[0]);
                    InterfaceC2057v interfaceC2057v = C2504x5.this.f11828E;
                    c.a aVar2 = c.a.f11847a;
                    this.f11850h = 1;
                    if (interfaceC2057v.emit(aVar2, this) == objM10689f) {
                        return objM10689f;
                    }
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.x5$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageViewModel$setSelectedImage$1", m71961f = "SingleImageViewModel.kt", m71962l = {117}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16567l<InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11853h;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(1, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(InterfaceC2014e<?> interfaceC2014e) {
            return C2504x5.this.new e(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11853h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2057v interfaceC2057v = C2504x5.this.f11828E;
                c.a aVar = c.a.f11847a;
                this.f11853h = 1;
                if (interfaceC2057v.emit(aVar, this) == objM10689f) {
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

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.x5$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageViewModel$special$$inlined$flatMapLatest$1", m71961f = "SingleImageViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class f extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super String>, Integer, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11855h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f11856i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11857j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2504x5 f11858k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC2014e interfaceC2014e, C2504x5 c2504x5) {
            super(3, interfaceC2014e);
            this.f11858k = c2504x5;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11855h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f11856i;
                Object obj2 = this.f11857j;
                int iIntValue = ((Number) obj2).intValue();
                String strM99174n = C21275b0.f103086a.m99174n("device_mac", "");
                String str = strM99174n != null ? strM99174n : "";
                C15836a.f84054a.m80962q(this.f11858k.m8338O()).mo80953a("设备连接状态变化，当前MAC: " + str + ", 连接状态: " + iIntValue, new Object[0]);
                InterfaceC2026d interfaceC2026dM8718x = C2030f.m8718x(str);
                this.f11856i = C13441l.m71974a(interfaceC2028e);
                this.f11857j = C13441l.m71974a(obj2);
                this.f11855h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dM8718x, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super String> interfaceC2028e, Integer num, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            f fVar = new f(interfaceC2014e, this.f11858k);
            fVar.f11856i = interfaceC2028e;
            fVar.f11857j = num;
            return fVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    /* JADX INFO: renamed from: cn.x5$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.SingleImageViewModel$special$$inlined$flatMapLatest$2", m71961f = "SingleImageViewModel.kt", m71962l = {189}, m71963m = "invokeSuspend")
    public static final class g extends AbstractC13442m implements InterfaceC16572q<InterfaceC2028e<? super List<? extends C16505e>>, String, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f11859h;

        /* JADX INFO: renamed from: i */
        public /* synthetic */ Object f11860i;

        /* JADX INFO: renamed from: j */
        public /* synthetic */ Object f11861j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C2504x5 f11862k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC2014e interfaceC2014e, C2504x5 c2504x5) {
            super(3, interfaceC2014e);
            this.f11862k = c2504x5;
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2026d<List<C16505e>> interfaceC2026dM8718x;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f11859h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                InterfaceC2028e interfaceC2028e = (InterfaceC2028e) this.f11860i;
                Object obj2 = this.f11861j;
                String str = (String) obj2;
                if (str.length() > 0) {
                    C15836a.f84054a.m80962q(this.f11862k.m8338O()).mo80953a("查询MAC[" + str + "]的单图历史记录", new Object[0]);
                    interfaceC2026dM8718x = this.f11862k.f11830G.m86985c(str, 0);
                } else {
                    C15836a.f84054a.m80962q(this.f11862k.m8338O()).mo80953a("MAC为空，返回空历史记录", new Object[0]);
                    interfaceC2026dM8718x = C2030f.m8718x(C20803r.m97725l());
                }
                this.f11860i = C13441l.m71974a(interfaceC2028e);
                this.f11861j = C13441l.m71974a(obj2);
                this.f11859h = 1;
                if (C2030f.m8710p(interfaceC2028e, interfaceC2026dM8718x, this) == objM10689f) {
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

        @Override // no.InterfaceC16572q
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2028e<? super List<? extends C16505e>> interfaceC2028e, String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            g gVar = new g(interfaceC2014e, this.f11862k);
            gVar.f11860i = interfaceC2028e;
            gVar.f11861j = str;
            return gVar.invokeSuspend(C20221e0.f100007a);
        }
    }

    public C2504x5() {
        InterfaceC2058w<Uri> interfaceC2058wM8759a = C2045m0.m8759a(null);
        this.f11833s = interfaceC2058wM8759a;
        this.f11834t = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2058w<String> interfaceC2058wM8759a2 = C2045m0.m8759a(null);
        this.f11835u = interfaceC2058wM8759a2;
        this.f11836v = C2030f.m8696b(interfaceC2058wM8759a2);
        Boolean bool = Boolean.FALSE;
        InterfaceC2058w<Boolean> interfaceC2058wM8759a3 = C2045m0.m8759a(bool);
        this.f11837w = interfaceC2058wM8759a3;
        this.f11838x = C2030f.m8696b(interfaceC2058wM8759a3);
        InterfaceC2058w<b> interfaceC2058wM8759a4 = C2045m0.m8759a(b.IDLE);
        this.f11839y = interfaceC2058wM8759a4;
        this.f11840z = C2030f.m8696b(interfaceC2058wM8759a4);
        InterfaceC2058w<Boolean> interfaceC2058wM8759a5 = C2045m0.m8759a(bool);
        this.f11824A = interfaceC2058wM8759a5;
        this.f11825B = C2030f.m8696b(interfaceC2058wM8759a5);
        InterfaceC2058w<Integer> interfaceC2058wM8759a6 = C2045m0.m8759a(0);
        this.f11826C = interfaceC2058wM8759a6;
        this.f11827D = C2030f.m8696b(interfaceC2058wM8759a6);
        InterfaceC2057v<c> interfaceC2057vM8675a = C2025c0.m8675a(0, 10, EnumC1304a.SUSPEND);
        this.f11828E = interfaceC2057vM8675a;
        this.f11829F = C2030f.m8695a(interfaceC2057vM8675a);
        this.f11830G = new C17774x();
        InterfaceC2026d interfaceC2026dM8694H = C2030f.m8694H(C17762r.f90892k1.m86958a().m86799K1(), new f(null, this));
        InterfaceC20877n0 interfaceC20877n0M5375a = C1064x0.m5375a(this);
        InterfaceC2033g0.a aVar = InterfaceC2033g0.f9327a;
        InterfaceC2041k0<String> interfaceC2041k0M8692F = C2030f.m8692F(interfaceC2026dM8694H, interfaceC20877n0M5375a, InterfaceC2033g0.a.m8724b(aVar, 5000L, 0L, 2, null), "");
        this.f11831H = interfaceC2041k0M8692F;
        this.f11832I = C2030f.m8692F(C2030f.m8694H(interfaceC2041k0M8692F, new g(null, this)), C1064x0.m5375a(this), InterfaceC2033g0.a.m8724b(aVar, 5000L, 0L, 2, null), C20803r.m97725l());
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC2041k0<Boolean> m10668V() {
        return this.f11838x;
    }

    /* JADX INFO: renamed from: W */
    public final InterfaceC2041k0<String> m10669W() {
        return this.f11836v;
    }

    /* JADX INFO: renamed from: X */
    public final InterfaceC2041k0<Integer> m10670X() {
        return this.f11827D;
    }

    /* JADX INFO: renamed from: Y */
    public final InterfaceC2041k0<b> m10671Y() {
        return this.f11840z;
    }

    /* JADX INFO: renamed from: Z */
    public final List<Integer> m10672Z() {
        return C20803r.m97728o(Integer.valueOf(R.mipmap.sticker_0), Integer.valueOf(R.mipmap.sticker_1), Integer.valueOf(R.mipmap.sticker_2), Integer.valueOf(R.mipmap.sticker_3), Integer.valueOf(R.mipmap.sticker_4), Integer.valueOf(R.mipmap.sticker_5), Integer.valueOf(R.mipmap.sticker_6), Integer.valueOf(R.mipmap.sticker_7), Integer.valueOf(R.mipmap.sticker_8), Integer.valueOf(R.mipmap.sticker_9));
    }

    /* JADX INFO: renamed from: a0 */
    public final InterfaceC2041k0<Boolean> m10673a0() {
        return this.f11825B;
    }

    /* JADX INFO: renamed from: b0 */
    public final void m10674b0(String str) {
        str.getClass();
        m8339P(new d(str, null));
    }

    /* JADX INFO: renamed from: c0 */
    public final void m10675c0(Context context, Uri uri, String str) {
        context.getClass();
        uri.getClass();
        str.getClass();
        this.f11833s.setValue(uri);
        this.f11835u.setValue(str);
        this.f11837w.setValue(Boolean.TRUE);
        m8339P(new e(null));
        C15836a.f84054a.m80962q(m8338O()).mo80953a("设置选中图片: " + uri + ", 路径: " + str, new Object[0]);
    }

    public final InterfaceC2041k0<List<C16505e>> getHistoryList() {
        return this.f11832I;
    }

    public final InterfaceC2021a0<c> getUiEvents() {
        return this.f11829F;
    }

    /* JADX INFO: renamed from: cn.x5$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: cn.x5$c */
    public static abstract class c {

        /* JADX INFO: renamed from: cn.x5$c$a */
        public static final class a extends c {

            /* JADX INFO: renamed from: a */
            public static final a f11847a = new a();

            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.x5$c$b */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f11848a = new b();

            public b() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.x5$c$c, reason: collision with other inner class name */
        public static final class C21494c extends c {

            /* JADX INFO: renamed from: a */
            public static final C21494c f11849a = new C21494c();

            public C21494c() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: cn.x5$c$d */
        public static final class d extends c {
            /* JADX INFO: renamed from: a */
            public final String m10677a() {
                throw null;
            }
        }

        /* JADX INFO: renamed from: cn.x5$c$e */
        public static final class e extends c {
            /* JADX INFO: renamed from: a */
            public final String m10678a() {
                throw null;
            }
        }

        public /* synthetic */ c(C15509j c15509j) {
            this();
        }

        public c() {
        }
    }
}
