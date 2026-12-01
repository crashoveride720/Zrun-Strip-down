package cn;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.qix.library.bean.BadgeInfoReturn;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.zrun.R;
import java.io.File;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p009a8.C0154h;
import p009a8.C0162p;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17762r;
import p611rl.C18166c;
import p611rl.C18170g;
import p611rl.C18172i;
import p611rl.InterfaceC18164a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20796n;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.C20852i;
import p766yo.C20876n;
import p766yo.C20881o0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;
import p789zl.C21275b0;
import to.C18912h;

/* JADX INFO: renamed from: cn.b2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2319b2 {

    /* JADX INFO: renamed from: f */
    public static final a f10484f = new a(null);

    /* JADX INFO: renamed from: a */
    public final Context f10485a;

    /* JADX INFO: renamed from: b */
    public InterfaceC20820b2 f10486b;

    /* JADX INFO: renamed from: c */
    public C18172i f10487c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20877n0 f10488d;

    /* JADX INFO: renamed from: e */
    public Typeface f10489e;

    /* JADX INFO: renamed from: cn.b2$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f10490a;

        /* JADX INFO: renamed from: b */
        public final int f10491b;

        /* JADX INFO: renamed from: c */
        public final int f10492c;

        /* JADX INFO: renamed from: d */
        public final int f10493d;

        /* JADX INFO: renamed from: e */
        public final int f10494e;

        /* JADX INFO: renamed from: f */
        public final int f10495f;

        /* JADX INFO: renamed from: g */
        public final int f10496g;

        public b(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            str.getClass();
            this.f10490a = str;
            this.f10491b = i10;
            this.f10492c = i11;
            this.f10493d = i12;
            this.f10494e = i13;
            this.f10495f = i14;
            this.f10496g = i15;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ b m9790b(b bVar, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                str = bVar.f10490a;
            }
            if ((i16 & 2) != 0) {
                i10 = bVar.f10491b;
            }
            if ((i16 & 4) != 0) {
                i11 = bVar.f10492c;
            }
            if ((i16 & 8) != 0) {
                i12 = bVar.f10493d;
            }
            if ((i16 & 16) != 0) {
                i13 = bVar.f10494e;
            }
            if ((i16 & 32) != 0) {
                i14 = bVar.f10495f;
            }
            if ((i16 & 64) != 0) {
                i15 = bVar.f10496g;
            }
            int i17 = i14;
            int i18 = i15;
            int i19 = i13;
            int i20 = i11;
            return bVar.m9791a(str, i10, i20, i12, i19, i17, i18);
        }

        /* JADX INFO: renamed from: a */
        public final b m9791a(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
            str.getClass();
            return new b(str, i10, i11, i12, i13, i14, i15);
        }

        /* JADX INFO: renamed from: c */
        public final int m9792c() {
            return this.f10494e;
        }

        /* JADX INFO: renamed from: d */
        public final int m9793d() {
            return this.f10491b;
        }

        /* JADX INFO: renamed from: e */
        public final int m9794e() {
            return this.f10493d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f10490a, bVar.f10490a) && this.f10491b == bVar.f10491b && this.f10492c == bVar.f10492c && this.f10493d == bVar.f10493d && this.f10494e == bVar.f10494e && this.f10495f == bVar.f10495f && this.f10496g == bVar.f10496g;
        }

        /* JADX INFO: renamed from: f */
        public final int m9795f() {
            return this.f10492c;
        }

        /* JADX INFO: renamed from: g */
        public final int m9796g() {
            return this.f10496g;
        }

        /* JADX INFO: renamed from: h */
        public final String m9797h() {
            return this.f10490a;
        }

        public int hashCode() {
            return (((((((((((this.f10490a.hashCode() * 31) + Integer.hashCode(this.f10491b)) * 31) + Integer.hashCode(this.f10492c)) * 31) + Integer.hashCode(this.f10493d)) * 31) + Integer.hashCode(this.f10494e)) * 31) + Integer.hashCode(this.f10495f)) * 31) + Integer.hashCode(this.f10496g);
        }

        /* JADX INFO: renamed from: i */
        public final int m9798i() {
            return this.f10495f;
        }

        public String toString() {
            return "DanmakuConfig(text=" + this.f10490a + ", durationSeconds=" + this.f10491b + ", fontSizeSp=" + this.f10492c + ", fontColor=" + this.f10493d + ", backgroundColor=" + this.f10494e + ", width=" + this.f10495f + ", height=" + this.f10496g + ")";
        }
    }

    /* JADX INFO: renamed from: cn.b2$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo9799a(String str, String str2);

        void onError(String str);

        void onProgress(int i10);
    }

    /* JADX INFO: renamed from: cn.b2$d */
    public static final class d implements InterfaceC18164a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f10497a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20867l<Boolean> f10498b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C2319b2 f10499c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ c f10500d;

        /* JADX INFO: renamed from: cn.b2$d$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$convertToAviSync$2$1$onStatistics$1", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10501h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10502i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f10503j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, int i10, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10502i = cVar;
                this.f10503j = i10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f10502i, this.f10503j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10501h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f10502i.onProgress(this.f10503j);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(String str, InterfaceC20867l<? super Boolean> interfaceC20867l, C2319b2 c2319b2, c cVar) {
            this.f10497a = str;
            this.f10498b = interfaceC20867l;
            this.f10499c = c2319b2;
            this.f10500d = cVar;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80959n("AVI转换已取消", new Object[0]);
            if (this.f10498b.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f10498b;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C15836a.b bVarM80962q = C15836a.f84054a.m80962q("DanmakuVideoGenerator");
            if (str == null) {
                str = th2 != null ? th2.getMessage() : null;
            }
            bVarM80962q.mo80954b("AVI转换失败: " + str, new Object[0]);
            if (this.f10498b.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f10498b;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80953a("AVI转换完成: " + this.f10497a, new Object[0]);
            if (this.f10498b.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f10498b;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.TRUE));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C20852i.m97865d(this.f10499c.f10488d, C20834e1.m97805c(), null, new a(this.f10500d, ((C18912h.m91900l((int) c0162p.m785a(), 0, 100) * 25) / 100) + 75, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: cn.b2$e */
    public static final class e implements InterfaceC16567l<Throwable, C20221e0> {
        public e() {
        }

        /* JADX INFO: renamed from: b */
        public final void m9800b(Throwable th2) {
            C18172i c18172i = C2319b2.this.f10487c;
            if (c18172i != null) {
                c18172i.m88490b();
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m9800b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.b2$f */
    public static final class f implements InterfaceC18164a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f10505a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC20867l<Boolean> f10506b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f10507c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C2319b2 f10508d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ c f10509e;

        /* JADX INFO: renamed from: cn.b2$f$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$encodeToMp4Sync$2$1$onStatistics$1", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10510h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10511i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f10512j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, int i10, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10511i = cVar;
                this.f10512j = i10;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f10511i, this.f10512j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10510h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f10511i.onProgress(this.f10512j);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(String str, InterfaceC20867l<? super Boolean> interfaceC20867l, long j10, C2319b2 c2319b2, c cVar) {
            this.f10505a = str;
            this.f10506b = interfaceC20867l;
            this.f10507c = j10;
            this.f10508d = c2319b2;
            this.f10509e = cVar;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80959n("MP4编码已取消", new Object[0]);
            if (this.f10506b.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f10506b;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C15836a.b bVarM80962q = C15836a.f84054a.m80962q("DanmakuVideoGenerator");
            if (str == null) {
                str = th2 != null ? th2.getMessage() : null;
            }
            bVarM80962q.mo80954b("MP4编码失败: " + str, new Object[0]);
            if (this.f10506b.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f10506b;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.FALSE));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80953a("MP4编码完成: " + this.f10505a, new Object[0]);
            if (this.f10506b.isActive()) {
                InterfaceC20867l<Boolean> interfaceC20867l = this.f10506b;
                C20233o.a aVar = C20233o.f100018b;
                interfaceC20867l.resumeWith(C20233o.m95611b(Boolean.TRUE));
            }
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            super.onLog(c0154h);
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
            C20852i.m97865d(this.f10508d.f10488d, C20834e1.m97805c(), null, new a(this.f10509e, (((this.f10507c > 0 ? C18912h.m91900l((int) ((c0162p.m785a() / this.f10507c) * ((double) 100)), 0, 100) : 0) * 25) / 100) + 50, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: cn.b2$g */
    public static final class g implements InterfaceC16567l<Throwable, C20221e0> {
        public g() {
        }

        /* JADX INFO: renamed from: b */
        public final void m9801b(Throwable th2) {
            C18172i c18172i = C2319b2.this.f10487c;
            if (c18172i != null) {
                c18172i.m88490b();
            }
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(Throwable th2) {
            m9801b(th2);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: cn.b2$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generate$1", m71961f = "DanmakuVideoGenerator.kt", m71962l = {108, 110, 112, 114, 116, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 124, 130, 137}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f10514h;

        /* JADX INFO: renamed from: i */
        public Object f10515i;

        /* JADX INFO: renamed from: j */
        public Object f10516j;

        /* JADX INFO: renamed from: k */
        public Object f10517k;

        /* JADX INFO: renamed from: l */
        public Object f10518l;

        /* JADX INFO: renamed from: m */
        public long f10519m;

        /* JADX INFO: renamed from: n */
        public int f10520n;

        /* JADX INFO: renamed from: o */
        public int f10521o;

        /* JADX INFO: renamed from: p */
        public int f10522p;

        /* JADX INFO: renamed from: q */
        public int f10523q;

        /* JADX INFO: renamed from: r */
        public boolean f10524r;

        /* JADX INFO: renamed from: s */
        public boolean f10525s;

        /* JADX INFO: renamed from: t */
        public int f10526t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ b f10528v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ c f10529w;

        /* JADX INFO: renamed from: cn.b2$h$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generate$1$1", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10530h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10531i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c cVar, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10531i = cVar;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f10531i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10530h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f10531i.onProgress(5);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: cn.b2$h$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generate$1$2", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10532h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10533i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(c cVar, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10533i = cVar;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f10533i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10532h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f10533i.onProgress(50);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: cn.b2$h$c */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generate$1$3", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10534h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10535i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C2319b2 f10536j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(c cVar, C2319b2 c2319b2, InterfaceC2014e<? super c> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10535i = cVar;
                this.f10536j = c2319b2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new c(this.f10535i, this.f10536j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10534h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                c cVar = this.f10535i;
                String string = this.f10536j.f10485a.getString(R.string.danmaku_generate_failed);
                string.getClass();
                cVar.onError(string);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: cn.b2$h$d */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generate$1$4", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10537h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10538i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(c cVar, InterfaceC2014e<? super d> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10538i = cVar;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new d(this.f10538i, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10537h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f10538i.onProgress(75);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: cn.b2$h$e */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generate$1$5", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10539h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10540i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C2319b2 f10541j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(c cVar, C2319b2 c2319b2, InterfaceC2014e<? super e> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10540i = cVar;
                this.f10541j = c2319b2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new e(this.f10540i, this.f10541j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10539h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                c cVar = this.f10540i;
                String string = this.f10541j.f10485a.getString(R.string.danmaku_generate_failed);
                string.getClass();
                cVar.onError(string);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: cn.b2$h$f */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generate$1$6", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class f extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10542h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10543i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f10544j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f10545k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(c cVar, String str, String str2, InterfaceC2014e<? super f> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10543i = cVar;
                this.f10544j = str;
                this.f10545k = str2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new f(this.f10543i, this.f10544j, this.f10545k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((f) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10542h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f10543i.onProgress(100);
                c cVar = this.f10543i;
                String str = this.f10544j;
                str.getClass();
                String str2 = this.f10545k;
                str2.getClass();
                cVar.mo9799a(str, str2);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: cn.b2$h$g */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generate$1$7", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class g extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f10546h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ c f10547i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Exception f10548j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C2319b2 f10549k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(c cVar, Exception exc, C2319b2 c2319b2, InterfaceC2014e<? super g> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f10547i = cVar;
                this.f10548j = exc;
                this.f10549k = c2319b2;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new g(this.f10547i, this.f10548j, this.f10549k, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((g) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f10546h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                c cVar = this.f10547i;
                String message = this.f10548j.getMessage();
                if (message == null) {
                    message = this.f10549k.f10485a.getString(R.string.danmaku_generate_failed);
                    message.getClass();
                }
                cVar.onError(message);
                return C20221e0.f100007a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(b bVar, c cVar, InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10528v = bVar;
            this.f10529w = cVar;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C2319b2.this.new h(this.f10528v, this.f10529w, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:55:0x0283  */
        /* JADX WARN: Code duplicated, block: B:58:0x02c4  */
        /* JADX WARN: Code duplicated, block: B:59:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:62:0x02fe  */
        /* JADX WARN: Code duplicated, block: B:63:0x0300  */
        /* JADX WARN: Code duplicated, block: B:66:0x0314 A[Catch: Exception -> 0x0039, TryCatch #1 {Exception -> 0x0039, blocks: (B:8:0x0034, B:13:0x0050, B:84:0x0435, B:16:0x0075, B:79:0x03df, B:81:0x03e7, B:86:0x0438, B:19:0x009d, B:75:0x03a8, B:22:0x00b6, B:69:0x035d, B:25:0x00d9, B:64:0x030c, B:66:0x0314, B:71:0x0360, B:28:0x0101, B:60:0x02d2, B:32:0x0131, B:56:0x0291, B:35:0x0154, B:49:0x0252, B:39:0x016d, B:41:0x0184, B:42:0x0187, B:44:0x01a2, B:45:0x01a5), top: B:98:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:68:0x035b  */
        /* JADX WARN: Code duplicated, block: B:71:0x0360 A[Catch: Exception -> 0x0039, TryCatch #1 {Exception -> 0x0039, blocks: (B:8:0x0034, B:13:0x0050, B:84:0x0435, B:16:0x0075, B:79:0x03df, B:81:0x03e7, B:86:0x0438, B:19:0x009d, B:75:0x03a8, B:22:0x00b6, B:69:0x035d, B:25:0x00d9, B:64:0x030c, B:66:0x0314, B:71:0x0360, B:28:0x0101, B:60:0x02d2, B:32:0x0131, B:56:0x0291, B:35:0x0154, B:49:0x0252, B:39:0x016d, B:41:0x0184, B:42:0x0187, B:44:0x01a2, B:45:0x01a5), top: B:98:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:73:0x039b  */
        /* JADX WARN: Code duplicated, block: B:74:0x039d  */
        /* JADX WARN: Code duplicated, block: B:77:0x03db  */
        /* JADX WARN: Code duplicated, block: B:78:0x03dd  */
        /* JADX WARN: Code duplicated, block: B:81:0x03e7 A[Catch: Exception -> 0x0039, TryCatch #1 {Exception -> 0x0039, blocks: (B:8:0x0034, B:13:0x0050, B:84:0x0435, B:16:0x0075, B:79:0x03df, B:81:0x03e7, B:86:0x0438, B:19:0x009d, B:75:0x03a8, B:22:0x00b6, B:69:0x035d, B:25:0x00d9, B:64:0x030c, B:66:0x0314, B:71:0x0360, B:28:0x0101, B:60:0x02d2, B:32:0x0131, B:56:0x0291, B:35:0x0154, B:49:0x0252, B:39:0x016d, B:41:0x0184, B:42:0x0187, B:44:0x01a2, B:45:0x01a5), top: B:98:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:83:0x0433  */
        /* JADX WARN: Code duplicated, block: B:86:0x0438 A[Catch: Exception -> 0x0039, TRY_LEAVE, TryCatch #1 {Exception -> 0x0039, blocks: (B:8:0x0034, B:13:0x0050, B:84:0x0435, B:16:0x0075, B:79:0x03df, B:81:0x03e7, B:86:0x0438, B:19:0x009d, B:75:0x03a8, B:22:0x00b6, B:69:0x035d, B:25:0x00d9, B:64:0x030c, B:66:0x0314, B:71:0x0360, B:28:0x0101, B:60:0x02d2, B:32:0x0131, B:56:0x0291, B:35:0x0154, B:49:0x0252, B:39:0x016d, B:41:0x0184, B:42:0x0187, B:44:0x01a2, B:45:0x01a5), top: B:98:0x000d }] */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x048b, code lost:
        
            if (p766yo.C20842g.m97842g(r8, r11, r5) == r7) goto L93;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x04c4, code lost:
        
            if (p766yo.C20842g.m97842g(r1, r2, r5) == r7) goto L93;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            File file;
            b bVarM9790b;
            int i10;
            File file2;
            String str;
            String str2;
            int i11;
            long j10;
            int i12;
            int i13;
            File file3;
            long j11;
            Object objM9784q;
            b bVar;
            int i14;
            int i15;
            int i16;
            String str3;
            String str4;
            File file4;
            int i17;
            long j12;
            File file5;
            AbstractC20875m2 abstractC20875m2M97805c;
            b bVar2;
            b bVar3;
            File file6;
            b bVar4;
            int i18;
            int i19;
            File file7;
            long j13;
            int i20;
            String str5;
            String str6;
            int i21;
            Object objM9782o;
            String str7;
            int i22;
            b bVar5;
            File file8;
            int i23;
            int i24;
            long j14;
            File file9;
            boolean zBooleanValue;
            b bVar6;
            String str8;
            File file10;
            AbstractC20875m2 abstractC20875m2M97805c2;
            d dVar;
            int i25;
            String str9;
            File file11;
            int i26;
            File file12;
            int i27;
            int i28;
            String str10;
            b bVar7;
            AbstractC20875m2 abstractC20875m2M97805c3;
            c cVar;
            b bVar8;
            Object objM9781n;
            b bVar9;
            boolean zBooleanValue2;
            AbstractC20875m2 abstractC20875m2M97805c4;
            e eVar;
            h hVar = this;
            Object objM10689f = C2524c.m10689f();
            try {
                switch (hVar.f10526t) {
                    case 0:
                        C20234p.m95621b(obj);
                        File file13 = new File(C2319b2.this.f10485a.getCacheDir(), "danmaku_output");
                        if (!file13.exists()) {
                            file13.mkdirs();
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        file = new File(file13, "frames_" + jCurrentTimeMillis);
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        String absolutePath = new File(file13, "danmaku_" + jCurrentTimeMillis + ".mp4").getAbsolutePath();
                        String absolutePath2 = new File(file13, "danmaku_" + jCurrentTimeMillis + ".avi").getAbsolutePath();
                        C20232n c20232nM9785r = C2319b2.this.m9785r();
                        int iIntValue = ((Number) c20232nM9785r.m95606a()).intValue();
                        int iIntValue2 = ((Number) c20232nM9785r.m95607b()).intValue();
                        bVarM9790b = b.m9790b(hVar.f10528v, null, 0, 0, 0, 0, iIntValue, iIntValue2, 31, null);
                        i10 = iIntValue2;
                        int iM9787t = C2319b2.this.m9787t();
                        int iM9793d = bVarM9790b.m9793d() * iM9787t;
                        AbstractC20875m2 abstractC20875m2M97805c5 = C20834e1.m97805c();
                        a aVar = new a(hVar.f10529w, null);
                        hVar.f10514h = C13441l.m71974a(file13);
                        hVar.f10515i = file;
                        hVar.f10516j = absolutePath;
                        hVar.f10517k = absolutePath2;
                        hVar.f10518l = bVarM9790b;
                        hVar.f10519m = jCurrentTimeMillis;
                        hVar.f10520n = iIntValue;
                        hVar.f10521o = i10;
                        hVar.f10522p = iM9787t;
                        hVar.f10523q = iM9793d;
                        hVar.f10526t = 1;
                        if (C20842g.m97842g(abstractC20875m2M97805c5, aVar, hVar) != objM10689f) {
                            file2 = file13;
                            str = absolutePath;
                            str2 = absolutePath2;
                            i11 = iIntValue;
                            j10 = jCurrentTimeMillis;
                            i12 = iM9787t;
                            i13 = iM9793d;
                            file3 = file;
                            j11 = j10;
                            C2319b2 c2319b2 = C2319b2.this;
                            c cVar2 = hVar.f10529w;
                            hVar.f10514h = C13441l.m71974a(file2);
                            hVar.f10515i = file3;
                            hVar.f10516j = str;
                            hVar.f10517k = str2;
                            hVar.f10518l = C13441l.m71974a(bVarM9790b);
                            hVar.f10519m = j11;
                            hVar.f10520n = i11;
                            hVar.f10521o = i10;
                            hVar.f10522p = i12;
                            hVar.f10523q = i13;
                            hVar.f10526t = 2;
                            try {
                                objM9784q = c2319b2.m9784q(bVarM9790b, file3, i13, i12, cVar2, hVar);
                                hVar = hVar;
                                if (objM9784q != objM10689f) {
                                    int i29 = i12;
                                    bVar = bVarM9790b;
                                    i14 = i29;
                                    i15 = i13;
                                    i16 = i11;
                                    str3 = str2;
                                    str4 = str;
                                    file4 = file3;
                                    i17 = i10;
                                    j12 = j11;
                                    file5 = file2;
                                    abstractC20875m2M97805c = C20834e1.m97805c();
                                    bVar3 = bVar;
                                    bVar2 = new b(hVar.f10529w, null);
                                    hVar.f10514h = C13441l.m71974a(file5);
                                    hVar.f10515i = file4;
                                    hVar.f10516j = str4;
                                    hVar.f10517k = str3;
                                    hVar.f10518l = C13441l.m71974a(bVar3);
                                    hVar.f10519m = j12;
                                    hVar.f10520n = i16;
                                    hVar.f10521o = i17;
                                    hVar.f10522p = i14;
                                    hVar.f10523q = i15;
                                    hVar.f10526t = 3;
                                    if (C20842g.m97842g(abstractC20875m2M97805c, bVar2, hVar) != objM10689f) {
                                        file6 = file5;
                                        long j15 = j12;
                                        bVar4 = bVar3;
                                        i18 = i16;
                                        i19 = i14;
                                        file7 = file4;
                                        j13 = j15;
                                        i20 = i17;
                                        str5 = str4;
                                        str6 = str3;
                                        i21 = i15;
                                        C2319b2 c2319b3 = C2319b2.this;
                                        str5.getClass();
                                        c cVar3 = hVar.f10529w;
                                        hVar.f10514h = C13441l.m71974a(file6);
                                        hVar.f10515i = file7;
                                        hVar.f10516j = str5;
                                        hVar.f10517k = str6;
                                        hVar.f10518l = C13441l.m71974a(bVar4);
                                        hVar.f10519m = j13;
                                        hVar.f10520n = i18;
                                        hVar.f10521o = i20;
                                        hVar.f10522p = i19;
                                        hVar.f10523q = i21;
                                        hVar.f10526t = 4;
                                        objM9782o = c2319b3.m9782o(file7, str5, i19, cVar3, hVar);
                                        if (objM9782o == objM10689f) {
                                            str7 = str5;
                                            i22 = i20;
                                            bVar5 = bVar4;
                                            long j16 = j13;
                                            file8 = file7;
                                            i23 = i19;
                                            i24 = i18;
                                            j14 = j16;
                                            file9 = file6;
                                            zBooleanValue = ((Boolean) objM9782o).booleanValue();
                                            if (!zBooleanValue) {
                                                abstractC20875m2M97805c3 = C20834e1.m97805c();
                                                cVar = new c(hVar.f10529w, C2319b2.this, null);
                                                hVar.f10514h = C13441l.m71974a(file9);
                                                hVar.f10515i = C13441l.m71974a(file8);
                                                hVar.f10516j = C13441l.m71974a(str7);
                                                hVar.f10517k = C13441l.m71974a(str6);
                                                hVar.f10518l = C13441l.m71974a(bVar5);
                                                hVar.f10519m = j14;
                                                hVar.f10520n = i24;
                                                hVar.f10521o = i22;
                                                hVar.f10522p = i23;
                                                hVar.f10523q = i21;
                                                hVar.f10524r = zBooleanValue;
                                                hVar.f10526t = 5;
                                                if (C20842g.m97842g(abstractC20875m2M97805c3, cVar, hVar) == objM10689f) {
                                                }
                                                return C20221e0.f100007a;
                                            }
                                            bVar6 = bVar5;
                                            str8 = str6;
                                            file10 = file9;
                                            abstractC20875m2M97805c2 = C20834e1.m97805c();
                                            dVar = new d(hVar.f10529w, null);
                                            hVar.f10514h = C13441l.m71974a(file10);
                                            hVar.f10515i = file8;
                                            hVar.f10516j = str7;
                                            hVar.f10517k = str8;
                                            hVar.f10518l = C13441l.m71974a(bVar6);
                                            hVar.f10519m = j14;
                                            hVar.f10520n = i24;
                                            hVar.f10521o = i22;
                                            hVar.f10522p = i23;
                                            hVar.f10523q = i21;
                                            hVar.f10524r = zBooleanValue;
                                            hVar.f10526t = 6;
                                            if (C20842g.m97842g(abstractC20875m2M97805c2, dVar, hVar) != objM10689f) {
                                                i25 = i24;
                                                str9 = str8;
                                                file11 = file10;
                                                i26 = i22;
                                                file12 = file8;
                                                i27 = i23;
                                                i28 = i21;
                                                str10 = str7;
                                                bVar7 = bVar6;
                                                C2319b2 c2319b4 = C2319b2.this;
                                                str10.getClass();
                                                str9.getClass();
                                                c cVar4 = hVar.f10529w;
                                                bVar8 = bVar7;
                                                hVar.f10514h = C13441l.m71974a(file11);
                                                hVar.f10515i = file12;
                                                hVar.f10516j = str10;
                                                hVar.f10517k = str9;
                                                hVar.f10518l = C13441l.m71974a(bVar8);
                                                hVar.f10519m = j14;
                                                hVar.f10520n = i25;
                                                hVar.f10521o = i26;
                                                hVar.f10522p = i27;
                                                hVar.f10523q = i28;
                                                hVar.f10524r = zBooleanValue;
                                                hVar.f10526t = 7;
                                                objM9781n = c2319b4.m9781n(str10, str9, cVar4, hVar);
                                                if (objM9781n == objM10689f) {
                                                    bVar9 = bVar8;
                                                    zBooleanValue2 = ((Boolean) objM9781n).booleanValue();
                                                    if (!zBooleanValue2) {
                                                        abstractC20875m2M97805c4 = C20834e1.m97805c();
                                                        b bVar10 = bVar9;
                                                        eVar = new e(hVar.f10529w, C2319b2.this, null);
                                                        hVar.f10514h = C13441l.m71974a(file11);
                                                        hVar.f10515i = C13441l.m71974a(file12);
                                                        hVar.f10516j = C13441l.m71974a(str10);
                                                        hVar.f10517k = C13441l.m71974a(str9);
                                                        hVar.f10518l = C13441l.m71974a(bVar10);
                                                        hVar.f10519m = j14;
                                                        hVar.f10520n = i25;
                                                        hVar.f10521o = i26;
                                                        hVar.f10522p = i27;
                                                        hVar.f10523q = i28;
                                                        hVar.f10524r = zBooleanValue;
                                                        hVar.f10525s = zBooleanValue2;
                                                        hVar.f10526t = 8;
                                                        if (C20842g.m97842g(abstractC20875m2M97805c4, eVar, hVar) == objM10689f) {
                                                        }
                                                        return C20221e0.f100007a;
                                                    }
                                                    b bVar11 = bVar9;
                                                    String str11 = str9;
                                                    String str12 = str10;
                                                    C2319b2.this.m9780m(file12);
                                                    AbstractC20875m2 abstractC20875m2M97805c6 = C20834e1.m97805c();
                                                    f fVar = new f(hVar.f10529w, str12, str11, null);
                                                    hVar.f10514h = C13441l.m71974a(file11);
                                                    hVar.f10515i = C13441l.m71974a(file12);
                                                    hVar.f10516j = C13441l.m71974a(str12);
                                                    hVar.f10517k = C13441l.m71974a(str11);
                                                    hVar.f10518l = C13441l.m71974a(bVar11);
                                                    hVar.f10519m = j14;
                                                    hVar.f10520n = i25;
                                                    hVar.f10521o = i26;
                                                    hVar.f10522p = i27;
                                                    hVar.f10523q = i28;
                                                    hVar.f10524r = zBooleanValue;
                                                    hVar.f10525s = zBooleanValue2;
                                                    hVar.f10526t = 9;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                hVar = hVar;
                                C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80955c(e, "弹幕视频生成失败", new Object[0]);
                                AbstractC20875m2 abstractC20875m2M97805c7 = C20834e1.m97805c();
                                g gVar = new g(hVar.f10529w, e, C2319b2.this, null);
                                hVar.f10514h = C13441l.m71974a(e);
                                hVar.f10515i = null;
                                hVar.f10516j = null;
                                hVar.f10517k = null;
                                hVar.f10518l = null;
                                hVar.f10526t = 10;
                                break;
                            }
                        }
                        return objM10689f;
                    case 1:
                        int i30 = hVar.f10523q;
                        int i31 = hVar.f10522p;
                        int i32 = hVar.f10521o;
                        int i33 = hVar.f10520n;
                        long j17 = hVar.f10519m;
                        b bVar12 = (b) hVar.f10518l;
                        String str13 = (String) hVar.f10517k;
                        String str14 = (String) hVar.f10516j;
                        file = (File) hVar.f10515i;
                        File file14 = (File) hVar.f10514h;
                        C20234p.m95621b(obj);
                        i12 = i31;
                        bVarM9790b = bVar12;
                        str = str14;
                        file2 = file14;
                        str2 = str13;
                        i13 = i30;
                        j10 = j17;
                        i10 = i32;
                        i11 = i33;
                        file3 = file;
                        j11 = j10;
                        C2319b2 c2319b5 = C2319b2.this;
                        c cVar5 = hVar.f10529w;
                        hVar.f10514h = C13441l.m71974a(file2);
                        hVar.f10515i = file3;
                        hVar.f10516j = str;
                        hVar.f10517k = str2;
                        hVar.f10518l = C13441l.m71974a(bVarM9790b);
                        hVar.f10519m = j11;
                        hVar.f10520n = i11;
                        hVar.f10521o = i10;
                        hVar.f10522p = i12;
                        hVar.f10523q = i13;
                        hVar.f10526t = 2;
                        objM9784q = c2319b5.m9784q(bVarM9790b, file3, i13, i12, cVar5, hVar);
                        hVar = hVar;
                        if (objM9784q != objM10689f) {
                            int i210 = i12;
                            bVar = bVarM9790b;
                            i14 = i210;
                            i15 = i13;
                            i16 = i11;
                            str3 = str2;
                            str4 = str;
                            file4 = file3;
                            i17 = i10;
                            j12 = j11;
                            file5 = file2;
                            abstractC20875m2M97805c = C20834e1.m97805c();
                            bVar3 = bVar;
                            bVar2 = new b(hVar.f10529w, null);
                            hVar.f10514h = C13441l.m71974a(file5);
                            hVar.f10515i = file4;
                            hVar.f10516j = str4;
                            hVar.f10517k = str3;
                            hVar.f10518l = C13441l.m71974a(bVar3);
                            hVar.f10519m = j12;
                            hVar.f10520n = i16;
                            hVar.f10521o = i17;
                            hVar.f10522p = i14;
                            hVar.f10523q = i15;
                            hVar.f10526t = 3;
                            if (C20842g.m97842g(abstractC20875m2M97805c, bVar2, hVar) != objM10689f) {
                                file6 = file5;
                                long j18 = j12;
                                bVar4 = bVar3;
                                i18 = i16;
                                i19 = i14;
                                file7 = file4;
                                j13 = j18;
                                i20 = i17;
                                str5 = str4;
                                str6 = str3;
                                i21 = i15;
                                C2319b2 c2319b6 = C2319b2.this;
                                str5.getClass();
                                c cVar6 = hVar.f10529w;
                                hVar.f10514h = C13441l.m71974a(file6);
                                hVar.f10515i = file7;
                                hVar.f10516j = str5;
                                hVar.f10517k = str6;
                                hVar.f10518l = C13441l.m71974a(bVar4);
                                hVar.f10519m = j13;
                                hVar.f10520n = i18;
                                hVar.f10521o = i20;
                                hVar.f10522p = i19;
                                hVar.f10523q = i21;
                                hVar.f10526t = 4;
                                objM9782o = c2319b6.m9782o(file7, str5, i19, cVar6, hVar);
                                if (objM9782o == objM10689f) {
                                    str7 = str5;
                                    i22 = i20;
                                    bVar5 = bVar4;
                                    long j19 = j13;
                                    file8 = file7;
                                    i23 = i19;
                                    i24 = i18;
                                    j14 = j19;
                                    file9 = file6;
                                    zBooleanValue = ((Boolean) objM9782o).booleanValue();
                                    if (!zBooleanValue) {
                                        abstractC20875m2M97805c3 = C20834e1.m97805c();
                                        cVar = new c(hVar.f10529w, C2319b2.this, null);
                                        hVar.f10514h = C13441l.m71974a(file9);
                                        hVar.f10515i = C13441l.m71974a(file8);
                                        hVar.f10516j = C13441l.m71974a(str7);
                                        hVar.f10517k = C13441l.m71974a(str6);
                                        hVar.f10518l = C13441l.m71974a(bVar5);
                                        hVar.f10519m = j14;
                                        hVar.f10520n = i24;
                                        hVar.f10521o = i22;
                                        hVar.f10522p = i23;
                                        hVar.f10523q = i21;
                                        hVar.f10524r = zBooleanValue;
                                        hVar.f10526t = 5;
                                        if (C20842g.m97842g(abstractC20875m2M97805c3, cVar, hVar) == objM10689f) {
                                        }
                                        return C20221e0.f100007a;
                                    }
                                    bVar6 = bVar5;
                                    str8 = str6;
                                    file10 = file9;
                                    abstractC20875m2M97805c2 = C20834e1.m97805c();
                                    dVar = new d(hVar.f10529w, null);
                                    hVar.f10514h = C13441l.m71974a(file10);
                                    hVar.f10515i = file8;
                                    hVar.f10516j = str7;
                                    hVar.f10517k = str8;
                                    hVar.f10518l = C13441l.m71974a(bVar6);
                                    hVar.f10519m = j14;
                                    hVar.f10520n = i24;
                                    hVar.f10521o = i22;
                                    hVar.f10522p = i23;
                                    hVar.f10523q = i21;
                                    hVar.f10524r = zBooleanValue;
                                    hVar.f10526t = 6;
                                    if (C20842g.m97842g(abstractC20875m2M97805c2, dVar, hVar) != objM10689f) {
                                        i25 = i24;
                                        str9 = str8;
                                        file11 = file10;
                                        i26 = i22;
                                        file12 = file8;
                                        i27 = i23;
                                        i28 = i21;
                                        str10 = str7;
                                        bVar7 = bVar6;
                                        C2319b2 c2319b7 = C2319b2.this;
                                        str10.getClass();
                                        str9.getClass();
                                        c cVar7 = hVar.f10529w;
                                        bVar8 = bVar7;
                                        hVar.f10514h = C13441l.m71974a(file11);
                                        hVar.f10515i = file12;
                                        hVar.f10516j = str10;
                                        hVar.f10517k = str9;
                                        hVar.f10518l = C13441l.m71974a(bVar8);
                                        hVar.f10519m = j14;
                                        hVar.f10520n = i25;
                                        hVar.f10521o = i26;
                                        hVar.f10522p = i27;
                                        hVar.f10523q = i28;
                                        hVar.f10524r = zBooleanValue;
                                        hVar.f10526t = 7;
                                        objM9781n = c2319b7.m9781n(str10, str9, cVar7, hVar);
                                        if (objM9781n == objM10689f) {
                                            bVar9 = bVar8;
                                            zBooleanValue2 = ((Boolean) objM9781n).booleanValue();
                                            if (!zBooleanValue2) {
                                                abstractC20875m2M97805c4 = C20834e1.m97805c();
                                                b bVar13 = bVar9;
                                                eVar = new e(hVar.f10529w, C2319b2.this, null);
                                                hVar.f10514h = C13441l.m71974a(file11);
                                                hVar.f10515i = C13441l.m71974a(file12);
                                                hVar.f10516j = C13441l.m71974a(str10);
                                                hVar.f10517k = C13441l.m71974a(str9);
                                                hVar.f10518l = C13441l.m71974a(bVar13);
                                                hVar.f10519m = j14;
                                                hVar.f10520n = i25;
                                                hVar.f10521o = i26;
                                                hVar.f10522p = i27;
                                                hVar.f10523q = i28;
                                                hVar.f10524r = zBooleanValue;
                                                hVar.f10525s = zBooleanValue2;
                                                hVar.f10526t = 8;
                                                if (C20842g.m97842g(abstractC20875m2M97805c4, eVar, hVar) == objM10689f) {
                                                }
                                                return C20221e0.f100007a;
                                            }
                                            b bVar14 = bVar9;
                                            String str15 = str9;
                                            String str16 = str10;
                                            C2319b2.this.m9780m(file12);
                                            AbstractC20875m2 abstractC20875m2M97805c8 = C20834e1.m97805c();
                                            f fVar2 = new f(hVar.f10529w, str16, str15, null);
                                            hVar.f10514h = C13441l.m71974a(file11);
                                            hVar.f10515i = C13441l.m71974a(file12);
                                            hVar.f10516j = C13441l.m71974a(str16);
                                            hVar.f10517k = C13441l.m71974a(str15);
                                            hVar.f10518l = C13441l.m71974a(bVar14);
                                            hVar.f10519m = j14;
                                            hVar.f10520n = i25;
                                            hVar.f10521o = i26;
                                            hVar.f10522p = i27;
                                            hVar.f10523q = i28;
                                            hVar.f10524r = zBooleanValue;
                                            hVar.f10525s = zBooleanValue2;
                                            hVar.f10526t = 9;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        return objM10689f;
                    case 2:
                        i15 = hVar.f10523q;
                        i14 = hVar.f10522p;
                        i17 = hVar.f10521o;
                        i16 = hVar.f10520n;
                        j12 = hVar.f10519m;
                        bVar = (b) hVar.f10518l;
                        str3 = (String) hVar.f10517k;
                        str4 = (String) hVar.f10516j;
                        file4 = (File) hVar.f10515i;
                        file5 = (File) hVar.f10514h;
                        C20234p.m95621b(obj);
                        abstractC20875m2M97805c = C20834e1.m97805c();
                        bVar3 = bVar;
                        bVar2 = new b(hVar.f10529w, null);
                        hVar.f10514h = C13441l.m71974a(file5);
                        hVar.f10515i = file4;
                        hVar.f10516j = str4;
                        hVar.f10517k = str3;
                        hVar.f10518l = C13441l.m71974a(bVar3);
                        hVar.f10519m = j12;
                        hVar.f10520n = i16;
                        hVar.f10521o = i17;
                        hVar.f10522p = i14;
                        hVar.f10523q = i15;
                        hVar.f10526t = 3;
                        if (C20842g.m97842g(abstractC20875m2M97805c, bVar2, hVar) != objM10689f) {
                            file6 = file5;
                            long j110 = j12;
                            bVar4 = bVar3;
                            i18 = i16;
                            i19 = i14;
                            file7 = file4;
                            j13 = j110;
                            i20 = i17;
                            str5 = str4;
                            str6 = str3;
                            i21 = i15;
                            C2319b2 c2319b8 = C2319b2.this;
                            str5.getClass();
                            c cVar8 = hVar.f10529w;
                            hVar.f10514h = C13441l.m71974a(file6);
                            hVar.f10515i = file7;
                            hVar.f10516j = str5;
                            hVar.f10517k = str6;
                            hVar.f10518l = C13441l.m71974a(bVar4);
                            hVar.f10519m = j13;
                            hVar.f10520n = i18;
                            hVar.f10521o = i20;
                            hVar.f10522p = i19;
                            hVar.f10523q = i21;
                            hVar.f10526t = 4;
                            objM9782o = c2319b8.m9782o(file7, str5, i19, cVar8, hVar);
                            if (objM9782o == objM10689f) {
                                str7 = str5;
                                i22 = i20;
                                bVar5 = bVar4;
                                long j111 = j13;
                                file8 = file7;
                                i23 = i19;
                                i24 = i18;
                                j14 = j111;
                                file9 = file6;
                                zBooleanValue = ((Boolean) objM9782o).booleanValue();
                                if (!zBooleanValue) {
                                    abstractC20875m2M97805c3 = C20834e1.m97805c();
                                    cVar = new c(hVar.f10529w, C2319b2.this, null);
                                    hVar.f10514h = C13441l.m71974a(file9);
                                    hVar.f10515i = C13441l.m71974a(file8);
                                    hVar.f10516j = C13441l.m71974a(str7);
                                    hVar.f10517k = C13441l.m71974a(str6);
                                    hVar.f10518l = C13441l.m71974a(bVar5);
                                    hVar.f10519m = j14;
                                    hVar.f10520n = i24;
                                    hVar.f10521o = i22;
                                    hVar.f10522p = i23;
                                    hVar.f10523q = i21;
                                    hVar.f10524r = zBooleanValue;
                                    hVar.f10526t = 5;
                                    if (C20842g.m97842g(abstractC20875m2M97805c3, cVar, hVar) == objM10689f) {
                                    }
                                    return C20221e0.f100007a;
                                }
                                bVar6 = bVar5;
                                str8 = str6;
                                file10 = file9;
                                abstractC20875m2M97805c2 = C20834e1.m97805c();
                                dVar = new d(hVar.f10529w, null);
                                hVar.f10514h = C13441l.m71974a(file10);
                                hVar.f10515i = file8;
                                hVar.f10516j = str7;
                                hVar.f10517k = str8;
                                hVar.f10518l = C13441l.m71974a(bVar6);
                                hVar.f10519m = j14;
                                hVar.f10520n = i24;
                                hVar.f10521o = i22;
                                hVar.f10522p = i23;
                                hVar.f10523q = i21;
                                hVar.f10524r = zBooleanValue;
                                hVar.f10526t = 6;
                                if (C20842g.m97842g(abstractC20875m2M97805c2, dVar, hVar) != objM10689f) {
                                    i25 = i24;
                                    str9 = str8;
                                    file11 = file10;
                                    i26 = i22;
                                    file12 = file8;
                                    i27 = i23;
                                    i28 = i21;
                                    str10 = str7;
                                    bVar7 = bVar6;
                                    C2319b2 c2319b9 = C2319b2.this;
                                    str10.getClass();
                                    str9.getClass();
                                    c cVar9 = hVar.f10529w;
                                    bVar8 = bVar7;
                                    hVar.f10514h = C13441l.m71974a(file11);
                                    hVar.f10515i = file12;
                                    hVar.f10516j = str10;
                                    hVar.f10517k = str9;
                                    hVar.f10518l = C13441l.m71974a(bVar8);
                                    hVar.f10519m = j14;
                                    hVar.f10520n = i25;
                                    hVar.f10521o = i26;
                                    hVar.f10522p = i27;
                                    hVar.f10523q = i28;
                                    hVar.f10524r = zBooleanValue;
                                    hVar.f10526t = 7;
                                    objM9781n = c2319b9.m9781n(str10, str9, cVar9, hVar);
                                    if (objM9781n == objM10689f) {
                                        bVar9 = bVar8;
                                        zBooleanValue2 = ((Boolean) objM9781n).booleanValue();
                                        if (!zBooleanValue2) {
                                            abstractC20875m2M97805c4 = C20834e1.m97805c();
                                            b bVar15 = bVar9;
                                            eVar = new e(hVar.f10529w, C2319b2.this, null);
                                            hVar.f10514h = C13441l.m71974a(file11);
                                            hVar.f10515i = C13441l.m71974a(file12);
                                            hVar.f10516j = C13441l.m71974a(str10);
                                            hVar.f10517k = C13441l.m71974a(str9);
                                            hVar.f10518l = C13441l.m71974a(bVar15);
                                            hVar.f10519m = j14;
                                            hVar.f10520n = i25;
                                            hVar.f10521o = i26;
                                            hVar.f10522p = i27;
                                            hVar.f10523q = i28;
                                            hVar.f10524r = zBooleanValue;
                                            hVar.f10525s = zBooleanValue2;
                                            hVar.f10526t = 8;
                                            if (C20842g.m97842g(abstractC20875m2M97805c4, eVar, hVar) == objM10689f) {
                                            }
                                            return C20221e0.f100007a;
                                        }
                                        b bVar16 = bVar9;
                                        String str17 = str9;
                                        String str18 = str10;
                                        C2319b2.this.m9780m(file12);
                                        AbstractC20875m2 abstractC20875m2M97805c9 = C20834e1.m97805c();
                                        f fVar3 = new f(hVar.f10529w, str18, str17, null);
                                        hVar.f10514h = C13441l.m71974a(file11);
                                        hVar.f10515i = C13441l.m71974a(file12);
                                        hVar.f10516j = C13441l.m71974a(str18);
                                        hVar.f10517k = C13441l.m71974a(str17);
                                        hVar.f10518l = C13441l.m71974a(bVar16);
                                        hVar.f10519m = j14;
                                        hVar.f10520n = i25;
                                        hVar.f10521o = i26;
                                        hVar.f10522p = i27;
                                        hVar.f10523q = i28;
                                        hVar.f10524r = zBooleanValue;
                                        hVar.f10525s = zBooleanValue2;
                                        hVar.f10526t = 9;
                                        break;
                                    }
                                }
                            }
                        }
                        return objM10689f;
                    case 3:
                        i15 = hVar.f10523q;
                        int i34 = hVar.f10522p;
                        i17 = hVar.f10521o;
                        int i35 = hVar.f10520n;
                        long j20 = hVar.f10519m;
                        b bVar17 = (b) hVar.f10518l;
                        str3 = (String) hVar.f10517k;
                        str4 = (String) hVar.f10516j;
                        File file15 = (File) hVar.f10515i;
                        File file16 = (File) hVar.f10514h;
                        C20234p.m95621b(obj);
                        file6 = file16;
                        i19 = i34;
                        file7 = file15;
                        j13 = j20;
                        i18 = i35;
                        bVar4 = bVar17;
                        i20 = i17;
                        str5 = str4;
                        str6 = str3;
                        i21 = i15;
                        C2319b2 c2319b10 = C2319b2.this;
                        str5.getClass();
                        c cVar10 = hVar.f10529w;
                        hVar.f10514h = C13441l.m71974a(file6);
                        hVar.f10515i = file7;
                        hVar.f10516j = str5;
                        hVar.f10517k = str6;
                        hVar.f10518l = C13441l.m71974a(bVar4);
                        hVar.f10519m = j13;
                        hVar.f10520n = i18;
                        hVar.f10521o = i20;
                        hVar.f10522p = i19;
                        hVar.f10523q = i21;
                        hVar.f10526t = 4;
                        objM9782o = c2319b10.m9782o(file7, str5, i19, cVar10, hVar);
                        if (objM9782o == objM10689f) {
                            str7 = str5;
                            i22 = i20;
                            bVar5 = bVar4;
                            long j112 = j13;
                            file8 = file7;
                            i23 = i19;
                            i24 = i18;
                            j14 = j112;
                            file9 = file6;
                            zBooleanValue = ((Boolean) objM9782o).booleanValue();
                            if (!zBooleanValue) {
                                abstractC20875m2M97805c3 = C20834e1.m97805c();
                                cVar = new c(hVar.f10529w, C2319b2.this, null);
                                hVar.f10514h = C13441l.m71974a(file9);
                                hVar.f10515i = C13441l.m71974a(file8);
                                hVar.f10516j = C13441l.m71974a(str7);
                                hVar.f10517k = C13441l.m71974a(str6);
                                hVar.f10518l = C13441l.m71974a(bVar5);
                                hVar.f10519m = j14;
                                hVar.f10520n = i24;
                                hVar.f10521o = i22;
                                hVar.f10522p = i23;
                                hVar.f10523q = i21;
                                hVar.f10524r = zBooleanValue;
                                hVar.f10526t = 5;
                                if (C20842g.m97842g(abstractC20875m2M97805c3, cVar, hVar) == objM10689f) {
                                }
                                return C20221e0.f100007a;
                            }
                            bVar6 = bVar5;
                            str8 = str6;
                            file10 = file9;
                            abstractC20875m2M97805c2 = C20834e1.m97805c();
                            dVar = new d(hVar.f10529w, null);
                            hVar.f10514h = C13441l.m71974a(file10);
                            hVar.f10515i = file8;
                            hVar.f10516j = str7;
                            hVar.f10517k = str8;
                            hVar.f10518l = C13441l.m71974a(bVar6);
                            hVar.f10519m = j14;
                            hVar.f10520n = i24;
                            hVar.f10521o = i22;
                            hVar.f10522p = i23;
                            hVar.f10523q = i21;
                            hVar.f10524r = zBooleanValue;
                            hVar.f10526t = 6;
                            if (C20842g.m97842g(abstractC20875m2M97805c2, dVar, hVar) != objM10689f) {
                                i25 = i24;
                                str9 = str8;
                                file11 = file10;
                                i26 = i22;
                                file12 = file8;
                                i27 = i23;
                                i28 = i21;
                                str10 = str7;
                                bVar7 = bVar6;
                                C2319b2 c2319b11 = C2319b2.this;
                                str10.getClass();
                                str9.getClass();
                                c cVar11 = hVar.f10529w;
                                bVar8 = bVar7;
                                hVar.f10514h = C13441l.m71974a(file11);
                                hVar.f10515i = file12;
                                hVar.f10516j = str10;
                                hVar.f10517k = str9;
                                hVar.f10518l = C13441l.m71974a(bVar8);
                                hVar.f10519m = j14;
                                hVar.f10520n = i25;
                                hVar.f10521o = i26;
                                hVar.f10522p = i27;
                                hVar.f10523q = i28;
                                hVar.f10524r = zBooleanValue;
                                hVar.f10526t = 7;
                                objM9781n = c2319b11.m9781n(str10, str9, cVar11, hVar);
                                if (objM9781n == objM10689f) {
                                    bVar9 = bVar8;
                                    zBooleanValue2 = ((Boolean) objM9781n).booleanValue();
                                    if (!zBooleanValue2) {
                                        abstractC20875m2M97805c4 = C20834e1.m97805c();
                                        b bVar18 = bVar9;
                                        eVar = new e(hVar.f10529w, C2319b2.this, null);
                                        hVar.f10514h = C13441l.m71974a(file11);
                                        hVar.f10515i = C13441l.m71974a(file12);
                                        hVar.f10516j = C13441l.m71974a(str10);
                                        hVar.f10517k = C13441l.m71974a(str9);
                                        hVar.f10518l = C13441l.m71974a(bVar18);
                                        hVar.f10519m = j14;
                                        hVar.f10520n = i25;
                                        hVar.f10521o = i26;
                                        hVar.f10522p = i27;
                                        hVar.f10523q = i28;
                                        hVar.f10524r = zBooleanValue;
                                        hVar.f10525s = zBooleanValue2;
                                        hVar.f10526t = 8;
                                        if (C20842g.m97842g(abstractC20875m2M97805c4, eVar, hVar) == objM10689f) {
                                        }
                                        return C20221e0.f100007a;
                                    }
                                    b bVar19 = bVar9;
                                    String str19 = str9;
                                    String str110 = str10;
                                    C2319b2.this.m9780m(file12);
                                    AbstractC20875m2 abstractC20875m2M97805c10 = C20834e1.m97805c();
                                    f fVar4 = new f(hVar.f10529w, str110, str19, null);
                                    hVar.f10514h = C13441l.m71974a(file11);
                                    hVar.f10515i = C13441l.m71974a(file12);
                                    hVar.f10516j = C13441l.m71974a(str110);
                                    hVar.f10517k = C13441l.m71974a(str19);
                                    hVar.f10518l = C13441l.m71974a(bVar19);
                                    hVar.f10519m = j14;
                                    hVar.f10520n = i25;
                                    hVar.f10521o = i26;
                                    hVar.f10522p = i27;
                                    hVar.f10523q = i28;
                                    hVar.f10524r = zBooleanValue;
                                    hVar.f10525s = zBooleanValue2;
                                    hVar.f10526t = 9;
                                    break;
                                }
                            }
                        }
                        return objM10689f;
                    case 4:
                        int i36 = hVar.f10523q;
                        i23 = hVar.f10522p;
                        i22 = hVar.f10521o;
                        i24 = hVar.f10520n;
                        j14 = hVar.f10519m;
                        bVar5 = (b) hVar.f10518l;
                        String str20 = (String) hVar.f10517k;
                        String str21 = (String) hVar.f10516j;
                        file8 = (File) hVar.f10515i;
                        file9 = (File) hVar.f10514h;
                        C20234p.m95621b(obj);
                        str7 = str21;
                        str6 = str20;
                        i21 = i36;
                        objM9782o = obj;
                        zBooleanValue = ((Boolean) objM9782o).booleanValue();
                        if (!zBooleanValue) {
                            abstractC20875m2M97805c3 = C20834e1.m97805c();
                            cVar = new c(hVar.f10529w, C2319b2.this, null);
                            hVar.f10514h = C13441l.m71974a(file9);
                            hVar.f10515i = C13441l.m71974a(file8);
                            hVar.f10516j = C13441l.m71974a(str7);
                            hVar.f10517k = C13441l.m71974a(str6);
                            hVar.f10518l = C13441l.m71974a(bVar5);
                            hVar.f10519m = j14;
                            hVar.f10520n = i24;
                            hVar.f10521o = i22;
                            hVar.f10522p = i23;
                            hVar.f10523q = i21;
                            hVar.f10524r = zBooleanValue;
                            hVar.f10526t = 5;
                            if (C20842g.m97842g(abstractC20875m2M97805c3, cVar, hVar) == objM10689f) {
                            }
                            return C20221e0.f100007a;
                        }
                        bVar6 = bVar5;
                        str8 = str6;
                        file10 = file9;
                        abstractC20875m2M97805c2 = C20834e1.m97805c();
                        dVar = new d(hVar.f10529w, null);
                        hVar.f10514h = C13441l.m71974a(file10);
                        hVar.f10515i = file8;
                        hVar.f10516j = str7;
                        hVar.f10517k = str8;
                        hVar.f10518l = C13441l.m71974a(bVar6);
                        hVar.f10519m = j14;
                        hVar.f10520n = i24;
                        hVar.f10521o = i22;
                        hVar.f10522p = i23;
                        hVar.f10523q = i21;
                        hVar.f10524r = zBooleanValue;
                        hVar.f10526t = 6;
                        if (C20842g.m97842g(abstractC20875m2M97805c2, dVar, hVar) != objM10689f) {
                            i25 = i24;
                            str9 = str8;
                            file11 = file10;
                            i26 = i22;
                            file12 = file8;
                            i27 = i23;
                            i28 = i21;
                            str10 = str7;
                            bVar7 = bVar6;
                            C2319b2 c2319b12 = C2319b2.this;
                            str10.getClass();
                            str9.getClass();
                            c cVar12 = hVar.f10529w;
                            bVar8 = bVar7;
                            hVar.f10514h = C13441l.m71974a(file11);
                            hVar.f10515i = file12;
                            hVar.f10516j = str10;
                            hVar.f10517k = str9;
                            hVar.f10518l = C13441l.m71974a(bVar8);
                            hVar.f10519m = j14;
                            hVar.f10520n = i25;
                            hVar.f10521o = i26;
                            hVar.f10522p = i27;
                            hVar.f10523q = i28;
                            hVar.f10524r = zBooleanValue;
                            hVar.f10526t = 7;
                            objM9781n = c2319b12.m9781n(str10, str9, cVar12, hVar);
                            if (objM9781n == objM10689f) {
                                bVar9 = bVar8;
                                zBooleanValue2 = ((Boolean) objM9781n).booleanValue();
                                if (!zBooleanValue2) {
                                    abstractC20875m2M97805c4 = C20834e1.m97805c();
                                    b bVar110 = bVar9;
                                    eVar = new e(hVar.f10529w, C2319b2.this, null);
                                    hVar.f10514h = C13441l.m71974a(file11);
                                    hVar.f10515i = C13441l.m71974a(file12);
                                    hVar.f10516j = C13441l.m71974a(str10);
                                    hVar.f10517k = C13441l.m71974a(str9);
                                    hVar.f10518l = C13441l.m71974a(bVar110);
                                    hVar.f10519m = j14;
                                    hVar.f10520n = i25;
                                    hVar.f10521o = i26;
                                    hVar.f10522p = i27;
                                    hVar.f10523q = i28;
                                    hVar.f10524r = zBooleanValue;
                                    hVar.f10525s = zBooleanValue2;
                                    hVar.f10526t = 8;
                                    if (C20842g.m97842g(abstractC20875m2M97805c4, eVar, hVar) == objM10689f) {
                                    }
                                    return C20221e0.f100007a;
                                }
                                b bVar111 = bVar9;
                                String str111 = str9;
                                String str112 = str10;
                                C2319b2.this.m9780m(file12);
                                AbstractC20875m2 abstractC20875m2M97805c11 = C20834e1.m97805c();
                                f fVar5 = new f(hVar.f10529w, str112, str111, null);
                                hVar.f10514h = C13441l.m71974a(file11);
                                hVar.f10515i = C13441l.m71974a(file12);
                                hVar.f10516j = C13441l.m71974a(str112);
                                hVar.f10517k = C13441l.m71974a(str111);
                                hVar.f10518l = C13441l.m71974a(bVar111);
                                hVar.f10519m = j14;
                                hVar.f10520n = i25;
                                hVar.f10521o = i26;
                                hVar.f10522p = i27;
                                hVar.f10523q = i28;
                                hVar.f10524r = zBooleanValue;
                                hVar.f10525s = zBooleanValue2;
                                hVar.f10526t = 9;
                                break;
                            }
                        }
                        return objM10689f;
                    case 5:
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    case 6:
                        zBooleanValue = hVar.f10524r;
                        i28 = hVar.f10523q;
                        i27 = hVar.f10522p;
                        i26 = hVar.f10521o;
                        i25 = hVar.f10520n;
                        j14 = hVar.f10519m;
                        bVar7 = (b) hVar.f10518l;
                        str9 = (String) hVar.f10517k;
                        str10 = (String) hVar.f10516j;
                        file12 = (File) hVar.f10515i;
                        file11 = (File) hVar.f10514h;
                        C20234p.m95621b(obj);
                        C2319b2 c2319b13 = C2319b2.this;
                        str10.getClass();
                        str9.getClass();
                        c cVar13 = hVar.f10529w;
                        bVar8 = bVar7;
                        hVar.f10514h = C13441l.m71974a(file11);
                        hVar.f10515i = file12;
                        hVar.f10516j = str10;
                        hVar.f10517k = str9;
                        hVar.f10518l = C13441l.m71974a(bVar8);
                        hVar.f10519m = j14;
                        hVar.f10520n = i25;
                        hVar.f10521o = i26;
                        hVar.f10522p = i27;
                        hVar.f10523q = i28;
                        hVar.f10524r = zBooleanValue;
                        hVar.f10526t = 7;
                        objM9781n = c2319b13.m9781n(str10, str9, cVar13, hVar);
                        if (objM9781n == objM10689f) {
                            bVar9 = bVar8;
                            zBooleanValue2 = ((Boolean) objM9781n).booleanValue();
                            if (!zBooleanValue2) {
                                abstractC20875m2M97805c4 = C20834e1.m97805c();
                                b bVar112 = bVar9;
                                eVar = new e(hVar.f10529w, C2319b2.this, null);
                                hVar.f10514h = C13441l.m71974a(file11);
                                hVar.f10515i = C13441l.m71974a(file12);
                                hVar.f10516j = C13441l.m71974a(str10);
                                hVar.f10517k = C13441l.m71974a(str9);
                                hVar.f10518l = C13441l.m71974a(bVar112);
                                hVar.f10519m = j14;
                                hVar.f10520n = i25;
                                hVar.f10521o = i26;
                                hVar.f10522p = i27;
                                hVar.f10523q = i28;
                                hVar.f10524r = zBooleanValue;
                                hVar.f10525s = zBooleanValue2;
                                hVar.f10526t = 8;
                                if (C20842g.m97842g(abstractC20875m2M97805c4, eVar, hVar) == objM10689f) {
                                }
                                return C20221e0.f100007a;
                            }
                            b bVar113 = bVar9;
                            String str113 = str9;
                            String str114 = str10;
                            C2319b2.this.m9780m(file12);
                            AbstractC20875m2 abstractC20875m2M97805c12 = C20834e1.m97805c();
                            f fVar6 = new f(hVar.f10529w, str114, str113, null);
                            hVar.f10514h = C13441l.m71974a(file11);
                            hVar.f10515i = C13441l.m71974a(file12);
                            hVar.f10516j = C13441l.m71974a(str114);
                            hVar.f10517k = C13441l.m71974a(str113);
                            hVar.f10518l = C13441l.m71974a(bVar113);
                            hVar.f10519m = j14;
                            hVar.f10520n = i25;
                            hVar.f10521o = i26;
                            hVar.f10522p = i27;
                            hVar.f10523q = i28;
                            hVar.f10524r = zBooleanValue;
                            hVar.f10525s = zBooleanValue2;
                            hVar.f10526t = 9;
                            break;
                        }
                        return objM10689f;
                    case 7:
                        zBooleanValue = hVar.f10524r;
                        i28 = hVar.f10523q;
                        i27 = hVar.f10522p;
                        i26 = hVar.f10521o;
                        i25 = hVar.f10520n;
                        j14 = hVar.f10519m;
                        b bVar20 = (b) hVar.f10518l;
                        str9 = (String) hVar.f10517k;
                        str10 = (String) hVar.f10516j;
                        file12 = (File) hVar.f10515i;
                        file11 = (File) hVar.f10514h;
                        C20234p.m95621b(obj);
                        bVar9 = bVar20;
                        objM9781n = obj;
                        zBooleanValue2 = ((Boolean) objM9781n).booleanValue();
                        if (!zBooleanValue2) {
                            abstractC20875m2M97805c4 = C20834e1.m97805c();
                            b bVar114 = bVar9;
                            eVar = new e(hVar.f10529w, C2319b2.this, null);
                            hVar.f10514h = C13441l.m71974a(file11);
                            hVar.f10515i = C13441l.m71974a(file12);
                            hVar.f10516j = C13441l.m71974a(str10);
                            hVar.f10517k = C13441l.m71974a(str9);
                            hVar.f10518l = C13441l.m71974a(bVar114);
                            hVar.f10519m = j14;
                            hVar.f10520n = i25;
                            hVar.f10521o = i26;
                            hVar.f10522p = i27;
                            hVar.f10523q = i28;
                            hVar.f10524r = zBooleanValue;
                            hVar.f10525s = zBooleanValue2;
                            hVar.f10526t = 8;
                            if (C20842g.m97842g(abstractC20875m2M97805c4, eVar, hVar) == objM10689f) {
                            }
                            return C20221e0.f100007a;
                        }
                        b bVar115 = bVar9;
                        String str115 = str9;
                        String str116 = str10;
                        C2319b2.this.m9780m(file12);
                        AbstractC20875m2 abstractC20875m2M97805c13 = C20834e1.m97805c();
                        f fVar7 = new f(hVar.f10529w, str116, str115, null);
                        hVar.f10514h = C13441l.m71974a(file11);
                        hVar.f10515i = C13441l.m71974a(file12);
                        hVar.f10516j = C13441l.m71974a(str116);
                        hVar.f10517k = C13441l.m71974a(str115);
                        hVar.f10518l = C13441l.m71974a(bVar115);
                        hVar.f10519m = j14;
                        hVar.f10520n = i25;
                        hVar.f10521o = i26;
                        hVar.f10522p = i27;
                        hVar.f10523q = i28;
                        hVar.f10524r = zBooleanValue;
                        hVar.f10525s = zBooleanValue2;
                        hVar.f10526t = 9;
                        break;
                        return objM10689f;
                    case 8:
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    case 9:
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    case 10:
                        C20234p.m95621b(obj);
                        return C20221e0.f100007a;
                    default:
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Exception e11) {
                e = e11;
            }
        }
    }

    /* JADX INFO: renamed from: cn.b2$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator", m71961f = "DanmakuVideoGenerator.kt", m71962l = {187}, m71963m = "generateFramesOptimized")
    public static final class i extends AbstractC13433d {

        /* JADX INFO: renamed from: A */
        public float f10550A;

        /* JADX INFO: renamed from: B */
        public /* synthetic */ Object f10551B;

        /* JADX INFO: renamed from: D */
        public int f10553D;

        /* JADX INFO: renamed from: h */
        public Object f10554h;

        /* JADX INFO: renamed from: i */
        public Object f10555i;

        /* JADX INFO: renamed from: j */
        public Object f10556j;

        /* JADX INFO: renamed from: k */
        public Object f10557k;

        /* JADX INFO: renamed from: l */
        public Object f10558l;

        /* JADX INFO: renamed from: m */
        public Object f10559m;

        /* JADX INFO: renamed from: n */
        public Object f10560n;

        /* JADX INFO: renamed from: o */
        public Object f10561o;

        /* JADX INFO: renamed from: p */
        public int f10562p;

        /* JADX INFO: renamed from: q */
        public int f10563q;

        /* JADX INFO: renamed from: r */
        public int f10564r;

        /* JADX INFO: renamed from: s */
        public int f10565s;

        /* JADX INFO: renamed from: t */
        public int f10566t;

        /* JADX INFO: renamed from: u */
        public float f10567u;

        /* JADX INFO: renamed from: v */
        public float f10568v;

        /* JADX INFO: renamed from: w */
        public float f10569w;

        /* JADX INFO: renamed from: x */
        public float f10570x;

        /* JADX INFO: renamed from: y */
        public float f10571y;

        /* JADX INFO: renamed from: z */
        public float f10572z;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f10551B = obj;
            this.f10553D |= Integer.MIN_VALUE;
            return C2319b2.this.m9784q(null, null, 0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: cn.b2$j */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.main.badge.DanmakuVideoGenerator$generateFramesOptimized$3", m71961f = "DanmakuVideoGenerator.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class j extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f10573h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ c f10574i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f10575j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(c cVar, int i10, InterfaceC2014e<? super j> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f10574i = cVar;
            this.f10575j = i10;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new j(this.f10574i, this.f10575j, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((j) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.f10573h != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            this.f10574i.onProgress(this.f10575j);
            return C20221e0.f100007a;
        }
    }

    public C2319b2(Context context) {
        context.getClass();
        this.f10485a = context;
        this.f10488d = C20881o0.m98017a(C20834e1.m97803a());
    }

    /* JADX INFO: renamed from: l */
    public final void m9779l() {
        InterfaceC20820b2 interfaceC20820b2 = this.f10486b;
        if (interfaceC20820b2 != null) {
            InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
        }
        C18172i c18172i = this.f10487c;
        if (c18172i != null) {
            c18172i.m88490b();
        }
        C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80953a("弹幕视频生成已取消", new Object[0]);
    }

    /* JADX INFO: renamed from: m */
    public final void m9780m(File file) {
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    file2.delete();
                }
            }
            file.delete();
            C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80953a("临时帧文件已清理", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80960o(e10, "清理临时文件失败", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: n */
    public final Object m9781n(String str, String str2, c cVar, InterfaceC2014e<? super Boolean> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        int iM9788u = m9788u();
        C18166c c18166cM88481b = new C18166c().m88481b("-y").m88481b("-i", str);
        c18166cM88481b.m88481b("-vf", "eq=contrast=1.3:brightness=-0.1");
        c18166cM88481b.m88481b("-c:v", "mjpeg").m88481b("-q:v", String.valueOf(iM9788u)).m88481b("-an").m88481b("-f", "avi").m88481b(str2);
        String[] strArrM88482c = c18166cM88481b.m88482c();
        C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80953a("FFmpeg AVI命令: " + C20796n.m97686b0(strArrM88482c, " ", null, null, 0, null, null, 62, null), new Object[0]);
        this.f10487c = C18170g.f93269a.m88488e(strArrM88482c, new d(str2, c20876n, this, cVar));
        c20876n.mo75287q(new e());
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: o */
    public final Object m9782o(File file, String str, int i10, c cVar, InterfaceC2014e<? super Boolean> interfaceC2014e) {
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        File[] fileArrListFiles = file.listFiles();
        long length = (((long) (fileArrListFiles != null ? fileArrListFiles.length : 0)) * 1000) / ((long) C18912h.m91892d(i10, 1));
        String[] strArrM88482c = new C18166c().m88481b("-y").m88481b("-framerate", String.valueOf(i10)).m88481b("-i", file.getAbsolutePath() + "/frame_%05d.jpg").m88481b("-c:v", "mpeg4").m88481b("-pix_fmt", "yuv420p").m88481b("-q:v", "1").m88481b("-an").m88481b(str).m88482c();
        C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80953a("FFmpeg MP4命令: " + C20796n.m97686b0(strArrM88482c, " ", null, null, 0, null, null, 62, null), new Object[0]);
        this.f10487c = C18170g.f93269a.m88488e(strArrM88482c, new f(str, c20876n, length, this, cVar));
        c20876n.mo75287q(new g());
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: p */
    public final void m9783p(b bVar, c cVar) {
        bVar.getClass();
        cVar.getClass();
        this.f10486b = C20852i.m97865d(this.f10488d, null, null, new h(bVar, cVar, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0105  */
    /* JADX WARN: Code duplicated, block: B:23:0x010f A[Catch: all -> 0x021d, TRY_LEAVE, TryCatch #3 {all -> 0x021d, blocks: (B:21:0x0107, B:23:0x010f, B:26:0x016a, B:28:0x0171, B:32:0x0189, B:45:0x0224, B:46:0x0227, B:24:0x0161, B:43:0x0222), top: B:57:0x0107, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0171 A[Catch: all -> 0x021d, TryCatch #3 {all -> 0x021d, blocks: (B:21:0x0107, B:23:0x010f, B:26:0x016a, B:28:0x0171, B:32:0x0189, B:45:0x0224, B:46:0x0227, B:24:0x0161, B:43:0x0222), top: B:57:0x0107, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x01e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0176 -> B:38:0x0205). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x01ea -> B:37:0x01f8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: q */
    public final java.lang.Object m9784q(cn.C2319b2.b r24, java.io.File r25, int r26, int r27, cn.C2319b2.c r28, bo.InterfaceC2014e<? super p739xn.C20221e0> r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.C2319b2.m9784q(cn.b2$b, java.io.File, int, int, cn.b2$c, bo.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: r */
    public final C20232n<Integer, Integer> m9785r() {
        BadgeInfoReturn value = C17762r.f90892k1.m86958a().m86767B1().getValue();
        int pictureWidth = value != null ? value.getPictureWidth() : 368;
        int pictureHeigh = value != null ? value.getPictureHeigh() : 368;
        return (pictureWidth <= 0 || pictureHeigh <= 0) ? C20238t.m95628a(368, 368) : C20238t.m95628a(Integer.valueOf(pictureWidth), Integer.valueOf(pictureHeigh));
    }

    /* JADX INFO: renamed from: s */
    public final Typeface m9786s() {
        Typeface typefaceCreateFromAsset;
        if (this.f10489e == null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(this.f10485a.getAssets(), "PingFang_Medium.ttf");
            } catch (Exception e10) {
                C15836a.f84054a.m80962q("DanmakuVideoGenerator").mo80960o(e10, "加载自定义字体失败，使用默认字体", new Object[0]);
                typefaceCreateFromAsset = Typeface.DEFAULT_BOLD;
            }
            this.f10489e = typefaceCreateFromAsset;
        }
        Typeface typeface = this.f10489e;
        typeface.getClass();
        return typeface;
    }

    /* JADX INFO: renamed from: t */
    public final int m9787t() {
        return C2490w.f11666a.m10583h(C21275b0.f103086a.m99171i("video_fps", 1));
    }

    /* JADX INFO: renamed from: u */
    public final int m9788u() {
        C2490w c2490w = C2490w.f11666a;
        return c2490w.m10584i(c2490w.m10582g());
    }

    /* JADX INFO: renamed from: v */
    public final int m9789v(int i10) {
        return (int) TypedValue.applyDimension(2, i10, this.f10485a.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: cn.b2$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
