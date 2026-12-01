package pm;

import android.content.Context;
import androidx.lifecycle.C1064x0;
import bo.InterfaceC2014e;
import cm.C2267j0;
import co.C2524c;
import com.baidu.entity.p068pb.PoiResult;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15506h0;
import ml.InterfaceC16028b3;
import nl.C16517p;
import no.InterfaceC16571p;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p034bl.C1637f;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2028e;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17726d0;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20803r;
import p765yn.C20804s;
import p766yo.C20852i;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: pm.n0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17503n0 extends C1637f {

    /* JADX INFO: renamed from: s */
    public final Context f89131s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC2058w<List<C2267j0>> f89132t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2041k0<List<C2267j0>> f89133u;

    /* JADX INFO: renamed from: pm.n0$a */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationHistoryViewModel$deleteAllHistory$1", m71961f = "InterpretationHistoryViewModel.kt", m71962l = {118, WebSocketProtocol.PAYLOAD_SHORT}, m71963m = "invokeSuspend")
    public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f89134h;

        /* JADX INFO: renamed from: i */
        public Object f89135i;

        /* JADX INFO: renamed from: j */
        public Object f89136j;

        /* JADX INFO: renamed from: k */
        public Object f89137k;

        /* JADX INFO: renamed from: l */
        public Object f89138l;

        /* JADX INFO: renamed from: m */
        public Object f89139m;

        /* JADX INFO: renamed from: n */
        public Object f89140n;

        /* JADX INFO: renamed from: o */
        public int f89141o;

        /* JADX INFO: renamed from: p */
        public int f89142p;

        /* JADX INFO: renamed from: q */
        public int f89143q;

        public a(InterfaceC2014e<? super a> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17503n0.this.new a(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(7:(1:(4:6|53|7|8)(2:11|12))(2:13|14)|49|31|(2:35|(1:39))|43|23|(4:25|26|27|28)(3:44|47|48)) */
        /* JADX WARN: Code duplicated, block: B:25:0x00a3 A[Catch: Exception -> 0x004e, TRY_LEAVE, TryCatch #1 {Exception -> 0x004e, blocks: (B:23:0x009d, B:25:0x00a3, B:42:0x0120, B:44:0x0148, B:14:0x004a, B:22:0x0075, B:19:0x0054), top: B:51:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:44:0x0148 A[Catch: Exception -> 0x004e, TRY_LEAVE, TryCatch #1 {Exception -> 0x004e, blocks: (B:23:0x009d, B:25:0x00a3, B:42:0x0120, B:44:0x0148, B:14:0x004a, B:22:0x0075, B:19:0x0054), top: B:51:0x000b }] */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x00da, code lost:
        
            if (r0 == r2) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x011f, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x0144, code lost:
        
            p467lq.C15836a.f84054a.m80962q(r9.m8338O()).mo80955c(r0, "删除音频文件失败: id=" + r7.m9471b(), new java.lang.Object[0]);
         */
        /* JADX WARN: Instruction removed from duplicated block: B:44:0x0148, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00da -> B:49:0x00dd). Please report as a decompilation issue!!! */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            List list;
            C17503n0 c17503n0;
            Iterator it;
            List list2;
            C15506h0 c15506h0;
            Iterable iterable;
            int i10;
            C2267j0 c2267j0;
            boolean z10;
            Object objMo81734f;
            String strM83041a;
            Object objM10689f = C2524c.m10689f();
            int i11 = this.f89143q;
            boolean z11 = true;
            try {
                if (i11 == 0) {
                    C20234p.m95621b(obj);
                    list = (List) C17503n0.this.f89132t.getValue();
                    InterfaceC16028b3 interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                    this.f89134h = list;
                    this.f89143q = 1;
                    if (interfaceC16028b3Mo66946t.mo81737i(this) == objM10689f) {
                    }
                    return objM10689f;
                }
                if (i11 == 1) {
                    list = (List) this.f89134h;
                    C20234p.m95621b(obj);
                } else {
                    if (i11 != 2) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i10 = this.f89141o;
                    c2267j0 = (C2267j0) this.f89140n;
                    it = (Iterator) this.f89138l;
                    c17503n0 = (C17503n0) this.f89137k;
                    iterable = (Iterable) this.f89136j;
                    c15506h0 = (C15506h0) this.f89135i;
                    list2 = (List) this.f89134h;
                    try {
                        C20234p.m95621b(obj);
                        objMo81734f = obj;
                        z10 = true;
                    } catch (Exception e10) {
                        z10 = z11;
                        C15836a.f84054a.m80962q(c17503n0.m8338O()).mo80955c(e10, "删除音频文件失败: id=" + c2267j0.m9471b(), new Object[0]);
                        z11 = z10;
                        if (it.hasNext()) {
                            C15836a.f84054a.m80962q(C17503n0.this.m8338O()).mo80956h("✅ 已删除所有历史记录: " + list2.size() + " 条，删除音频文件: " + c15506h0.f83332a + " 个", new Object[0]);
                            return C20221e0.f100007a;
                        }
                        Object next = it.next();
                        c2267j0 = (C2267j0) next;
                        InterfaceC16028b3 interfaceC16028b3Mo66946t2 = C17726d0.f90531a.m86442b().mo66946t();
                        long jM9471b = c2267j0.m9471b();
                        this.f89134h = list2;
                        this.f89135i = c15506h0;
                        z10 = z11;
                        this.f89136j = C13441l.m71974a(iterable);
                        this.f89137k = c17503n0;
                        this.f89138l = it;
                        this.f89139m = C13441l.m71974a(next);
                        this.f89140n = c2267j0;
                        this.f89141o = i10;
                        this.f89142p = 0;
                        this.f89143q = 2;
                        objMo81734f = interfaceC16028b3Mo66946t2.mo81734f(jM9471b, this);
                    }
                }
                C16517p c16517p = (C16517p) objMo81734f;
                if (c16517p != null && (strM83041a = c16517p.m83041a()) != null) {
                    File file = new File(strM83041a);
                    if (file.exists() && file.delete()) {
                        c15506h0.f83332a++;
                        C15836a.f84054a.m80962q(c17503n0.m8338O()).mo80953a("删除音频文件成功: " + strM83041a, new Object[0]);
                    }
                }
                z11 = z10;
                if (it.hasNext()) {
                    C15836a.f84054a.m80962q(C17503n0.this.m8338O()).mo80956h("✅ 已删除所有历史记录: " + list2.size() + " 条，删除音频文件: " + c15506h0.f83332a + " 个", new Object[0]);
                    return C20221e0.f100007a;
                }
                Object next2 = it.next();
                c2267j0 = (C2267j0) next2;
                InterfaceC16028b3 interfaceC16028b3Mo66946t3 = C17726d0.f90531a.m86442b().mo66946t();
                long jM9471b2 = c2267j0.m9471b();
                this.f89134h = list2;
                this.f89135i = c15506h0;
                z10 = z11;
                this.f89136j = C13441l.m71974a(iterable);
                this.f89137k = c17503n0;
                this.f89138l = it;
                this.f89139m = C13441l.m71974a(next2);
                this.f89140n = c2267j0;
                this.f89141o = i10;
                this.f89142p = 0;
                this.f89143q = 2;
                objMo81734f = interfaceC16028b3Mo66946t3.mo81734f(jM9471b2, this);
                C15836a.f84054a.m80962q(C17503n0.this.m8338O()).mo80953a("删除所有数据库记录成功", new Object[0]);
                C15506h0 c15506h1 = new C15506h0();
                List list3 = list;
                c17503n0 = C17503n0.this;
                it = list3.iterator();
                list2 = list;
                c15506h0 = c15506h1;
                iterable = list3;
                i10 = 0;
                if (it.hasNext()) {
                    Object next3 = it.next();
                    c2267j0 = (C2267j0) next3;
                    InterfaceC16028b3 interfaceC16028b3Mo66946t4 = C17726d0.f90531a.m86442b().mo66946t();
                    long jM9471b3 = c2267j0.m9471b();
                    this.f89134h = list2;
                    this.f89135i = c15506h0;
                    z10 = z11;
                    this.f89136j = C13441l.m71974a(iterable);
                    this.f89137k = c17503n0;
                    this.f89138l = it;
                    this.f89139m = C13441l.m71974a(next3);
                    this.f89140n = c2267j0;
                    this.f89141o = i10;
                    this.f89142p = 0;
                    this.f89143q = 2;
                    objMo81734f = interfaceC16028b3Mo66946t4.mo81734f(jM9471b3, this);
                } else {
                    C15836a.f84054a.m80962q(C17503n0.this.m8338O()).mo80956h("✅ 已删除所有历史记录: " + list2.size() + " 条，删除音频文件: " + c15506h0.f83332a + " 个", new Object[0]);
                }
            } catch (Exception e11) {
                C15836a.f84054a.m80962q(C17503n0.this.m8338O()).mo80955c(e11, "删除所有历史记录失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: pm.n0$b */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationHistoryViewModel$deleteHistory$1", m71961f = "InterpretationHistoryViewModel.kt", m71962l = {83, PoiResult.Contents.BOUND_FIELD_NUMBER}, m71963m = "invokeSuspend")
    public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f89145h;

        /* JADX INFO: renamed from: i */
        public int f89146i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f89147j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C17503n0 f89148k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, C17503n0 c17503n0, InterfaceC2014e<? super b> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f89147j = j10;
            this.f89148k = c17503n0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new b(this.f89147j, this.f89148k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C16517p c16517p;
            C15836a.a aVar;
            String strM83041a;
            C17503n0 c17503n0;
            File file;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89146i;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16028b3 interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                    long j10 = this.f89147j;
                    this.f89146i = 1;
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
                    c16517p = (C16517p) this.f89145h;
                    C20234p.m95621b(obj);
                }
                aVar = C15836a.f84054a;
                aVar.m80962q(this.f89148k.m8338O()).mo80953a("删除数据库记录成功: id=" + this.f89147j, new Object[0]);
                if (c16517p != null && (strM83041a = c16517p.m83041a()) != null) {
                    c17503n0 = this.f89148k;
                    try {
                        file = new File(strM83041a);
                        if (file.exists() && file.delete()) {
                            aVar.m80962q(c17503n0.m8338O()).mo80953a("删除音频文件成功: ".concat(strM83041a), new Object[0]);
                        }
                    } catch (Exception e10) {
                        C15836a.f84054a.m80962q(c17503n0.m8338O()).mo80955c(e10, "删除音频文件失败: ".concat(strM83041a), new Object[0]);
                    }
                }
                return C20221e0.f100007a;
                C16517p c16517p2 = (C16517p) obj;
                InterfaceC16028b3 interfaceC16028b3Mo66946t2 = C17726d0.f90531a.m86442b().mo66946t();
                long j11 = this.f89147j;
                this.f89145h = c16517p2;
                this.f89146i = 2;
                if (interfaceC16028b3Mo66946t2.mo81732d(j11, this) != objM10689f) {
                    c16517p = c16517p2;
                    aVar = C15836a.f84054a;
                    aVar.m80962q(this.f89148k.m8338O()).mo80953a("删除数据库记录成功: id=" + this.f89147j, new Object[0]);
                    if (c16517p != null) {
                        c17503n0 = this.f89148k;
                        file = new File(strM83041a);
                        if (file.exists()) {
                            aVar.m80962q(c17503n0.m8338O()).mo80953a("删除音频文件成功: ".concat(strM83041a), new Object[0]);
                        }
                    }
                    return C20221e0.f100007a;
                }
                return objM10689f;
            } catch (Exception e11) {
                C15836a.f84054a.m80962q(this.f89148k.m8338O()).mo80955c(e11, "删除历史记录失败: id=" + this.f89147j, new Object[0]);
            }
        }
    }

    /* JADX INFO: renamed from: pm.n0$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationHistoryViewModel", m71961f = "InterpretationHistoryViewModel.kt", m71962l = {155}, m71963m = "getAudioFilePath")
    public static final class c extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public long f89149h;

        /* JADX INFO: renamed from: i */
        public Object f89150i;

        /* JADX INFO: renamed from: j */
        public int f89151j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f89152k;

        /* JADX INFO: renamed from: m */
        public int f89154m;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f89152k = obj;
            this.f89154m |= Integer.MIN_VALUE;
            return C17503n0.this.m85433V(0L, this);
        }
    }

    /* JADX INFO: renamed from: pm.n0$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationHistoryViewModel$loadHistory$1", m71961f = "InterpretationHistoryViewModel.kt", m71962l = {42}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89155h;

        /* JADX INFO: renamed from: pm.n0$d$a */
        public static final class a<T> implements InterfaceC2028e {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C17503n0 f89157a;

            public a(C17503n0 c17503n0) {
                this.f89157a = c17503n0;
            }

            @Override // p035bp.InterfaceC2028e
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<C16517p> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                List<C16517p> list2 = list;
                C17503n0 c17503n0 = this.f89157a;
                ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(c17503n0.m85435X((C16517p) it.next()));
                }
                this.f89157a.f89132t.setValue(arrayList);
                C15836a.f84054a.m80962q(this.f89157a.m8338O()).mo80953a("加载历史记录: " + arrayList.size() + " 条", new Object[0]);
                return C20221e0.f100007a;
            }
        }

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C17503n0.this.new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89155h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC2026d<List<C16517p>> interfaceC2026dMo81731c = C17726d0.f90531a.m86442b().mo66946t().mo81731c();
                    a aVar = new a(C17503n0.this);
                    this.f89155h = 1;
                    if (interfaceC2026dMo81731c.mo1397a(aVar, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(C17503n0.this.m8338O()).mo80955c(e10, "加载历史记录失败", new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: pm.n0$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.ui.device.interpretation.InterpretationHistoryViewModel$updateTitle$1", m71961f = "InterpretationHistoryViewModel.kt", m71962l = {65}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f89158h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f89159i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f89160j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ C17503n0 f89161k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10, String str, C17503n0 c17503n0, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f89159i = j10;
            this.f89160j = str;
            this.f89161k = c17503n0;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f89159i, this.f89160j, this.f89161k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f89158h;
            try {
                if (i10 == 0) {
                    C20234p.m95621b(obj);
                    InterfaceC16028b3 interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                    long j10 = this.f89159i;
                    String str = this.f89160j;
                    this.f89158h = 1;
                    if (interfaceC16028b3Mo66946t.mo81730b(j10, str, this) == objM10689f) {
                        return objM10689f;
                    }
                } else {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                }
                C15836a.f84054a.m80962q(this.f89161k.m8338O()).mo80953a("更新标题成功: id=" + this.f89159i + ", title=" + this.f89160j, new Object[0]);
            } catch (Exception e10) {
                C15836a.f84054a.m80962q(this.f89161k.m8338O()).mo80955c(e10, "更新标题失败: id=" + this.f89159i, new Object[0]);
            }
            return C20221e0.f100007a;
        }
    }

    public C17503n0(Context context) {
        context.getClass();
        this.f89131s = context;
        InterfaceC2058w<List<C2267j0>> interfaceC2058wM8759a = C2045m0.m8759a(C20803r.m97725l());
        this.f89132t = interfaceC2058wM8759a;
        this.f89133u = C2030f.m8696b(interfaceC2058wM8759a);
        m85434W();
    }

    /* JADX INFO: renamed from: T */
    public final void m85431T() {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new a(null), 3, null);
    }

    /* JADX INFO: renamed from: U */
    public final void m85432U(long j10) {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new b(j10, this, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: V */
    public final Object m85433V(long j10, InterfaceC2014e<? super String> interfaceC2014e) throws Throwable {
        c cVar;
        Object objM95611b;
        if (interfaceC2014e instanceof c) {
            cVar = (c) interfaceC2014e;
            int i10 = cVar.f89154m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f89154m = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC2014e);
            }
        } else {
            cVar = new c(interfaceC2014e);
        }
        Object objMo81734f = cVar.f89152k;
        Object objM10689f = C2524c.m10689f();
        int i11 = cVar.f89154m;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objMo81734f);
                C20233o.a aVar = C20233o.f100018b;
                InterfaceC16028b3 interfaceC16028b3Mo66946t = C17726d0.f90531a.m86442b().mo66946t();
                cVar.f89150i = C13441l.m71974a(this);
                cVar.f89149h = j10;
                cVar.f89151j = 0;
                cVar.f89154m = 1;
                objMo81734f = interfaceC16028b3Mo66946t.mo81734f(j10, cVar);
                if (objMo81734f == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j10 = cVar.f89149h;
                C20234p.m95621b(objMo81734f);
            }
            C16517p c16517p = (C16517p) objMo81734f;
            objM95611b = C20233o.m95611b(c16517p != null ? c16517p.m83041a() : null);
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        Object obj = C20233o.m95616g(objM95611b) ? null : objM95611b;
        C15836a.f84054a.m80962q(m8338O()).mo80953a("获取音频文件路径: id=" + j10 + ", path=" + ((String) obj), new Object[0]);
        return obj;
    }

    /* JADX INFO: renamed from: W */
    public final void m85434W() {
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new d(null), 3, null);
    }

    /* JADX INFO: renamed from: X */
    public final C2267j0 m85435X(C16517p c16517p) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault());
        long jM83044d = c16517p.m83044d();
        String strM83047g = c16517p.m83047g();
        String str = simpleDateFormat.format(new Date(c16517p.m83042b()));
        str.getClass();
        return new C2267j0(jM83044d, strM83047g, str, "");
    }

    /* JADX INFO: renamed from: Y */
    public final void m85436Y(long j10, String str) {
        str.getClass();
        C20852i.m97865d(C1064x0.m5375a(this), null, null, new e(j10, str, this, null), 3, null);
    }

    public final InterfaceC2041k0<List<C2267j0>> getHistoryList() {
        return this.f89133u;
    }
}
