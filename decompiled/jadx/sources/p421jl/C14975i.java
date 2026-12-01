package p421jl;

import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import jo.C15108l;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import org.bouncycastle.crypto.signers.PSSSigner;
import p020ap.C1314j;
import p020ap.InterfaceC1311g;
import p020ap.InterfaceC1313i;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17778z;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p765yn.C20792l;
import p766yo.C20834e1;
import p766yo.C20841f3;
import p766yo.C20852i;
import p766yo.C20876n;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.C20923y2;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: jl.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C14975i {

    /* JADX INFO: renamed from: c */
    public static volatile long f81226c;

    /* JADX INFO: renamed from: f */
    public static volatile boolean f81229f;

    /* JADX INFO: renamed from: a */
    public static final C14975i f81224a = new C14975i();

    /* JADX INFO: renamed from: b */
    public static volatile long f81225b = 1100;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC20877n0 f81227d = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: e */
    public static final InterfaceC1311g<a> f81228e = C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: renamed from: jl.i$b */
    public enum b {
        SUCCESS,
        RETRYABLE_FAIL,
        TIMEOUT;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f81239e = C13782b.m73170a(m77499a());
    }

    /* JADX INFO: renamed from: jl.i$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatImageFilePusher$ensureWorker$1$1", m71961f = "ChatImageFilePusher.kt", m71962l = {108, 109}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f81240h;

        /* JADX INFO: renamed from: i */
        public Object f81241i;

        /* JADX INFO: renamed from: j */
        public int f81242j;

        public c(InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new c(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0043  */
        /* JADX WARN: Code duplicated, block: B:18:0x004e  */
        /* JADX WARN: Code duplicated, block: B:21:0x0067  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
        
            if (r4.m77494n(r8, r7) == r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0064 -> B:7:0x0019). Please report as a decompilation issue!!! */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC1313i it;
            InterfaceC1313i interfaceC1313i;
            Object objMo7060b;
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f81242j;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                it = C14975i.f81228e.iterator();
                this.f81240h = it;
                this.f81241i = null;
                this.f81242j = 1;
                objMo7060b = it.mo7060b(this);
                if (objMo7060b != objM10689f) {
                    interfaceC1313i = it;
                    obj = objMo7060b;
                    if (!((Boolean) obj).booleanValue()) {
                        return C20221e0.f100007a;
                    }
                    a aVar = (a) interfaceC1313i.next();
                    C14975i c14975i = C14975i.f81224a;
                    this.f81240h = interfaceC1313i;
                    this.f81241i = C13441l.m71974a(aVar);
                    this.f81242j = 2;
                }
                return objM10689f;
            }
            if (i10 == 1) {
                interfaceC1313i = (InterfaceC1313i) this.f81240h;
                C20234p.m95621b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return C20221e0.f100007a;
                }
                a aVar2 = (a) interfaceC1313i.next();
                C14975i c14975i2 = C14975i.f81224a;
                this.f81240h = interfaceC1313i;
                this.f81241i = C13441l.m71974a(aVar2);
                this.f81242j = 2;
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                interfaceC1313i = (InterfaceC1313i) this.f81240h;
                C20234p.m95621b(obj);
            }
            it = interfaceC1313i;
            this.f81240h = it;
            this.f81241i = null;
            this.f81242j = 1;
            objMo7060b = it.mo7060b(this);
            if (objMo7060b != objM10689f) {
                interfaceC1313i = it;
                obj = objMo7060b;
                if (!((Boolean) obj).booleanValue()) {
                    return C20221e0.f100007a;
                }
                a aVar3 = (a) interfaceC1313i.next();
                C14975i c14975i3 = C14975i.f81224a;
                this.f81240h = interfaceC1313i;
                this.f81241i = C13441l.m71974a(aVar3);
                this.f81242j = 2;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: jl.i$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatImageFilePusher", m71961f = "ChatImageFilePusher.kt", m71962l = {203}, m71963m = "pushOnce")
    public static final class d extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f81243h;

        /* JADX INFO: renamed from: i */
        public Object f81244i;

        /* JADX INFO: renamed from: j */
        public long f81245j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f81246k;

        /* JADX INFO: renamed from: m */
        public int f81248m;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f81246k = obj;
            this.f81248m |= Integer.MIN_VALUE;
            return C14975i.this.m77493m(null, null, this);
        }
    }

    /* JADX INFO: renamed from: jl.i$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatImageFilePusher$pushOnce$result$1", m71961f = "ChatImageFilePusher.kt", m71962l = {300}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super b>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f81249h;

        /* JADX INFO: renamed from: i */
        public Object f81250i;

        /* JADX INFO: renamed from: j */
        public long f81251j;

        /* JADX INFO: renamed from: k */
        public int f81252k;

        /* JADX INFO: renamed from: l */
        public int f81253l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ byte[] f81254m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ a f81255n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ long f81256o;

        /* JADX INFO: renamed from: jl.i$e$a */
        public static final class a implements UpdateListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ a f81257a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ long f81258b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AtomicBoolean f81259c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC20867l<b> f81260d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(a aVar, long j10, AtomicBoolean atomicBoolean, InterfaceC20867l<? super b> interfaceC20867l) {
                this.f81257a = aVar;
                this.f81258b = j10;
                this.f81259c = atomicBoolean;
                this.f81260d = interfaceC20867l;
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onResponseUpdateProgress(float f10) {
                C15836a.f84054a.m80962q("ChatImageFilePusher").mo80953a("图片推送进度: " + ((int) f10) + "%, imageId=" + this.f81257a.m77497c(), new Object[0]);
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onResponseUpdateRequest(int i10) {
                C15836a.f84054a.m80962q("ChatImageFilePusher").mo80953a("图片推送设备应答: state=" + i10 + ", imageId=" + this.f81257a.m77497c() + ", 距开推 " + (System.currentTimeMillis() - this.f81258b) + "ms", new Object[0]);
                if (i10 != 1) {
                    C14975i.f81224a.m77487g(this.f81257a.m77497c());
                    e.m77501k(this.f81259c, this.f81260d, b.RETRYABLE_FAIL, "图片推送失败: 设备拒绝升级请求(state=" + i10 + "), imageId=" + this.f81257a.m77497c());
                }
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onReturnNewVersionInfo(int i10, String str, int i11) {
                C15836a.f84054a.m80962q("ChatImageFilePusher").mo80953a("图片升级请求已下发: type=" + i10 + ", size=" + i11 + ", imageId=" + this.f81257a.m77497c(), new Object[0]);
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onUpdateCompleted() {
                C14975i.f81224a.m77489i(this.f81257a.m77497c());
                e.m77501k(this.f81259c, this.f81260d, b.SUCCESS, "图片推送完成: imageId=" + this.f81257a.m77497c() + ", 开推→完成耗时 " + (System.currentTimeMillis() - this.f81258b) + "ms, " + this.f81257a.m77498d());
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onUpdateError() {
                C14975i.f81224a.m77487g(this.f81257a.m77497c());
                e.m77501k(this.f81259c, this.f81260d, b.RETRYABLE_FAIL, "图片推送失败: onUpdateError, imageId=" + this.f81257a.m77497c() + ", " + this.f81257a.m77498d());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(byte[] bArr, a aVar, long j10, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f81254m = bArr;
            this.f81255n = aVar;
            this.f81256o = j10;
        }

        /* JADX INFO: renamed from: k */
        public static final void m77501k(AtomicBoolean atomicBoolean, InterfaceC20867l<? super b> interfaceC20867l, b bVar, String str) {
            if (atomicBoolean.compareAndSet(false, true)) {
                C15836a.f84054a.m80962q("ChatImageFilePusher").mo80953a(str, new Object[0]);
                interfaceC20867l.mo75281h(bVar, null);
            }
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f81254m, this.f81255n, this.f81256o, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super b> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f81253l;
            if (i10 != 0) {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                return obj;
            }
            C20234p.m95621b(obj);
            byte[] bArr = this.f81254m;
            a aVar = this.f81255n;
            long j10 = this.f81256o;
            this.f81249h = bArr;
            this.f81250i = aVar;
            this.f81251j = j10;
            this.f81252k = 0;
            this.f81253l = 1;
            C20876n c20876n = new C20876n(C2523b.m10686c(this), 1);
            c20876n.m97993G();
            UpdateManager.getInstance().init(new a(aVar, j10, new AtomicBoolean(false), c20876n), false);
            UpdateManager.getInstance().startUpdate(bArr);
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(this);
            }
            return objM97990A == objM10689f ? objM10689f : objM97990A;
        }
    }

    /* JADX INFO: renamed from: jl.i$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatImageFilePusher", m71961f = "ChatImageFilePusher.kt", m71962l = {134, 137, 147, 148, BNExpandConstraintLayout.MIN_DISTANCE}, m71963m = "pushToWatchBlocking")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f81261h;

        /* JADX INFO: renamed from: i */
        public Object f81262i;

        /* JADX INFO: renamed from: j */
        public Object f81263j;

        /* JADX INFO: renamed from: k */
        public Object f81264k;

        /* JADX INFO: renamed from: l */
        public int f81265l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f81266m;

        /* JADX INFO: renamed from: o */
        public int f81268o;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f81266m = obj;
            this.f81268o |= Integer.MIN_VALUE;
            return C14975i.this.m77494n(null, this);
        }
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m77486f(byte[] bArr, long j10, int i10) {
        byte[] bArr2 = new byte[27];
        bArr2[0] = PSSSigner.TRAILER_IMPLICIT;
        bArr2[1] = CommandCode.COMMAND_TEST_GET_USER_CONFIG;
        bArr2[2] = 15;
        bArr2[3] = (byte) i10;
        for (int i11 = 0; i11 < 8; i11++) {
            bArr2[i11 + 4] = (byte) (j10 >>> (i11 * 8));
        }
        for (int i12 = 0; i12 < 4; i12++) {
            bArr2[i12 + 13] = (byte) (bArr.length >>> (i12 * 8));
        }
        int iM77488h = m77488h(bArr);
        bArr2[25] = (byte) (iM77488h & 255);
        bArr2[26] = (byte) ((iM77488h >>> 8) & 255);
        return C20792l.m97633t(bArr2, bArr);
    }

    /* JADX INFO: renamed from: g */
    public final void m77487g(long j10) {
        f81226c = System.currentTimeMillis();
        long j11 = f81225b;
        long jMin = Math.min(((long) 2) * j11, 3000L);
        if (jMin != j11) {
            f81225b = jMin;
            C15836a.f84054a.m80962q("ChatImageFilePusher").mo80959n("恢复窗上调: " + j11 + "ms -> " + jMin + "ms(设备秒拒，自愈阈值爬升), imageId=" + j10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: h */
    public final int m77488h(byte[] bArr) {
        int i10 = 65535;
        for (byte b10 : bArr) {
            int i11 = (((i10 << 8) | (i10 >>> 8)) & 65535) ^ (b10 & 255);
            int i12 = i11 ^ ((i11 & 255) >>> 4);
            int i13 = i12 ^ ((i12 << 12) & 65535);
            i10 = i13 ^ (((i13 & 255) << 5) & 65535);
        }
        return i10 & 65535;
    }

    /* JADX INFO: renamed from: i */
    public final void m77489i(long j10) {
        long j11 = f81225b;
        long jMax = Math.max(j11 - 200, 1100L);
        if (jMax != j11) {
            f81225b = jMax;
            C15836a.f84054a.m80962q("ChatImageFilePusher").mo80953a("恢复窗回落: " + j11 + "ms -> " + jMax + "ms, imageId=" + j10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: j */
    public final Object m77490j(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        long jCurrentTimeMillis = System.currentTimeMillis() - f81226c;
        if (f81226c <= 0 || jCurrentTimeMillis >= f81225b) {
            return C20221e0.f100007a;
        }
        long j11 = f81225b - jCurrentTimeMillis;
        C15836a.f84054a.m80962q("ChatImageFilePusher").mo80953a("图片推送间隔保护: 距上一条终局 " + jCurrentTimeMillis + "ms，冷却 " + j11 + "ms(窗=" + f81225b + "ms), imageId=" + j10, new Object[0]);
        Object objM98062a = C20917x0.m98062a(j11, interfaceC2014e);
        return objM98062a == C2524c.m10689f() ? objM98062a : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: k */
    public final void m77491k() {
        if (f81229f) {
            return;
        }
        synchronized (this) {
            if (f81229f) {
                return;
            }
            f81229f = true;
            C20852i.m97865d(f81227d, null, null, new c(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m77492l(String str, long j10, int i10, String str2) {
        str.getClass();
        str2.getClass();
        if (str.length() == 0 || !new File(str).exists()) {
            C15836a.f84054a.m80962q("ChatImageFilePusher").mo80954b("push: 源文件不存在(" + str2 + "): " + str, new Object[0]);
            return;
        }
        m77491k();
        f81228e.mo7021a(new a(str, j10, i10, str2, 0L, 16, null));
        C15836a.f84054a.m80962q("ChatImageFilePusher").mo80953a("push: 已入队(" + str2 + "): " + str + ", imageId=" + j10, new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: m */
    public final Object m77493m(a aVar, byte[] bArr, InterfaceC2014e<? super b> interfaceC2014e) throws Throwable {
        d dVar;
        a aVar2;
        if (interfaceC2014e instanceof d) {
            dVar = (d) interfaceC2014e;
            int i10 = dVar.f81248m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f81248m = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2014e);
            }
        } else {
            dVar = new d(interfaceC2014e);
        }
        Object objM97835e = dVar.f81246k;
        Object objM10689f = C2524c.m10689f();
        int i11 = dVar.f81248m;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objM97835e);
                long jCurrentTimeMillis = System.currentTimeMillis();
                C15836a.f84054a.m80962q("ChatImageFilePusher").mo80953a("图片推送开始: imageId=" + aVar.m77497c() + ", 距入队 " + (jCurrentTimeMillis - aVar.m77496b()) + "ms, size=" + (bArr.length - 27), new Object[0]);
                aVar2 = aVar;
                e eVar = new e(bArr, aVar2, jCurrentTimeMillis, null);
                dVar.f81243h = aVar2;
                dVar.f81244i = C13441l.m71974a(bArr);
                dVar.f81245j = jCurrentTimeMillis;
                dVar.f81248m = 1;
                objM97835e = C20841f3.m97835e(90000L, eVar, dVar);
                if (objM97835e == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a aVar3 = (a) dVar.f81243h;
                C20234p.m95621b(objM97835e);
                aVar2 = aVar3;
            }
            b bVar = (b) objM97835e;
            if (bVar != null) {
                try {
                    C20233o.a aVar4 = C20233o.f100018b;
                    UpdateManager.getInstance().close();
                    C20233o.m95611b(C20221e0.f100007a);
                    return bVar;
                } catch (Throwable th2) {
                    C20233o.a aVar5 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th2));
                    return bVar;
                }
            }
            C15836a.f84054a.m80962q("ChatImageFilePusher").mo80959n("图片推送超时(90s): imageId=" + aVar2.m77497c() + ", " + aVar2.m77498d(), new Object[0]);
            b bVar2 = b.TIMEOUT;
            try {
                C20233o.a aVar6 = C20233o.f100018b;
                UpdateManager.getInstance().close();
                C20233o.m95611b(C20221e0.f100007a);
                return bVar2;
            } catch (Throwable th3) {
                C20233o.a aVar7 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th3));
                return bVar2;
            }
        } catch (Throwable th4) {
            try {
                C20233o.a aVar8 = C20233o.f100018b;
                UpdateManager.getInstance().close();
                C20233o.m95611b(C20221e0.f100007a);
                throw th4;
            } catch (Throwable th5) {
                C20233o.a aVar9 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th5));
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    /* JADX WARN: Code duplicated, block: B:61:0x019f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x0219  */
    /* JADX WARN: Code duplicated, block: B:70:0x021a A[PHI: r0 r3 r4 r6 r9 r10 r11 r12
      0x021a: PHI (r0v30 byte[]) = (r0v32 byte[]), (r0v55 byte[]) binds: [B:68:0x0217, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x021a: PHI (r3v18 int) = (r3v19 int), (r3v31 int) binds: [B:68:0x0217, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x021a: PHI (r4v10 jl.i$b) = (r4v12 jl.i$b), (r4v23 jl.i$b) binds: [B:68:0x0217, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x021a: PHI (r6v10 jl.i$a) = (r6v11 jl.i$a), (r6v24 jl.i$a) binds: [B:68:0x0217, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x021a: PHI (r9v5 byte[]) = (r9v7 byte[]), (r9v17 byte[]) binds: [B:68:0x0217, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x021a: PHI (r10v3 char) = (r10v4 char), (r10v14 char) binds: [B:68:0x0217, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x021a: PHI (r11v4 java.lang.String) = (r11v5 java.lang.String), (r11v9 java.lang.String) binds: [B:68:0x0217, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x021a: PHI (r12v6 java.lang.String) = (r12v7 java.lang.String), (r12v12 java.lang.String) binds: [B:68:0x0217, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0245 A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:77:0x0245, B:59:0x019b, B:63:0x01a3, B:67:0x01fa, B:74:0x0229, B:78:0x0251, B:80:0x0255, B:58:0x0197), top: B:97:0x0197 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0255 A[Catch: all -> 0x0220, TRY_LEAVE, TryCatch #0 {all -> 0x0220, blocks: (B:77:0x0245, B:59:0x019b, B:63:0x01a3, B:67:0x01fa, B:74:0x0229, B:78:0x0251, B:80:0x0255, B:58:0x0197), top: B:97:0x0197 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:97:0x0197 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x016d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0255, please report this as an issue */
    /* JADX INFO: renamed from: n */
    public final Object m77494n(a aVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        f fVar;
        Object objM95611b;
        byte[] bArr;
        byte[] bArr2;
        a aVar2;
        String str;
        String str2;
        int i10;
        a aVar3;
        byte[] bArr3;
        byte[] bArr4;
        Throwable th2;
        char c10;
        byte[] bArr5;
        a aVar4;
        byte[] bArr6;
        int i11;
        b bVar;
        Object objM77493m;
        int i12;
        byte[] bArr7;
        a aVar5;
        b bVar2;
        byte[] bArr8;
        long jM77497c;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i13 = fVar.f81268o;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                fVar.f81268o = i13 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2014e);
            }
        } else {
            fVar = new f(interfaceC2014e);
        }
        f fVar2 = fVar;
        Object obj = fVar2.f81266m;
        Object objM10689f = C2524c.m10689f();
        int i14 = fVar2.f81268o;
        char c11 = 3;
        int i15 = 2;
        if (i14 == 0) {
            C20234p.m95621b(obj);
            try {
                C20233o.a aVar6 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C15108l.m78117i(new File(aVar.m77498d())));
            } catch (Throwable th3) {
                C20233o.a aVar7 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th3));
            }
            bArr = (byte[]) (C20233o.m95616g(objM95611b) ? null : objM95611b);
            if (bArr == null || bArr.length == 0) {
                C15836a.f84054a.m80962q("ChatImageFilePusher").mo80954b("图片推送放弃: 读取文件失败 " + aVar.m77498d() + ", imageId=" + aVar.m77497c(), new Object[0]);
                return C20221e0.f100007a;
            }
            byte[] bArrM77486f = m77486f(bArr, aVar.m77497c(), aVar.m77495a());
            long jM77497c2 = aVar.m77497c();
            fVar2.f81261h = aVar;
            fVar2.f81262i = C13441l.m71974a(bArr);
            fVar2.f81263j = bArrM77486f;
            fVar2.f81268o = 1;
            if (m77490j(jM77497c2, fVar2) != objM10689f) {
                bArr2 = bArrM77486f;
                aVar2 = aVar;
            }
            return objM10689f;
        }
        if (i14 == 1) {
            bArr2 = (byte[]) fVar2.f81263j;
            bArr = (byte[]) fVar2.f81262i;
            a aVar8 = (a) fVar2.f81261h;
            C20234p.m95621b(obj);
            aVar2 = aVar8;
        } else if (i14 != 2) {
            try {
                if (i14 == 3) {
                    i11 = fVar2.f81265l;
                    bVar2 = (b) fVar2.f81264k;
                    byte[] bArr9 = (byte[]) fVar2.f81263j;
                    byte[] bArr10 = (byte[]) fVar2.f81262i;
                    a aVar9 = (a) fVar2.f81261h;
                    C20234p.m95621b(obj);
                    str2 = ", imageId=";
                    str = "ChatImageFilePusher";
                    bArr8 = bArr10;
                    bArr7 = bArr9;
                    aVar5 = aVar9;
                    c10 = 3;
                    jM77497c = aVar5.m77497c();
                    fVar2.f81261h = aVar5;
                    fVar2.f81262i = C13441l.m71974a(bArr8);
                    fVar2.f81263j = bArr7;
                    fVar2.f81264k = C13441l.m71974a(bVar2);
                    fVar2.f81265l = i11;
                    fVar2.f81268o = 4;
                    if (m77490j(jM77497c, fVar2) == objM10689f) {
                        byte[] bArr11 = bArr7;
                        bArr5 = bArr8;
                        bVar = bVar2;
                        bArr6 = bArr11;
                        aVar4 = aVar5;
                        fVar2.f81261h = aVar4;
                        fVar2.f81262i = C13441l.m71974a(bArr5);
                        fVar2.f81263j = bArr6;
                        fVar2.f81264k = C13441l.m71974a(bVar);
                        fVar2.f81265l = i11;
                        fVar2.f81268o = 5;
                        objM77493m = m77493m(aVar4, bArr6, fVar2);
                        if (objM77493m != objM10689f) {
                            bVar = (b) objM77493m;
                            i12 = i11 + 1;
                            bArr4 = bArr6;
                            bArr3 = bArr5;
                            c11 = c10;
                            i15 = 2;
                        }
                    }
                    return objM10689f;
                }
                if (i14 == 4) {
                    i11 = fVar2.f81265l;
                    bVar2 = (b) fVar2.f81264k;
                    bArr7 = (byte[]) fVar2.f81263j;
                    byte[] bArr12 = (byte[]) fVar2.f81262i;
                    aVar5 = (a) fVar2.f81261h;
                    C20234p.m95621b(obj);
                    str = "ChatImageFilePusher";
                    str2 = ", imageId=";
                    bArr8 = bArr12;
                    c10 = 3;
                    byte[] bArr13 = bArr7;
                    bArr5 = bArr8;
                    bVar = bVar2;
                    bArr6 = bArr13;
                    aVar4 = aVar5;
                    fVar2.f81261h = aVar4;
                    fVar2.f81262i = C13441l.m71974a(bArr5);
                    fVar2.f81263j = bArr6;
                    fVar2.f81264k = C13441l.m71974a(bVar);
                    fVar2.f81265l = i11;
                    fVar2.f81268o = 5;
                    objM77493m = m77493m(aVar4, bArr6, fVar2);
                    if (objM77493m != objM10689f) {
                        bVar = (b) objM77493m;
                        i12 = i11 + 1;
                        bArr4 = bArr6;
                        bArr3 = bArr5;
                        c11 = c10;
                        i15 = 2;
                    }
                    return objM10689f;
                }
                if (i14 != 5) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i16 = fVar2.f81265l;
                byte[] bArr14 = (byte[]) fVar2.f81263j;
                byte[] bArr15 = (byte[]) fVar2.f81262i;
                a aVar10 = (a) fVar2.f81261h;
                C20234p.m95621b(obj);
                str = "ChatImageFilePusher";
                str2 = ", imageId=";
                aVar4 = aVar10;
                bVar = (b) obj;
                i12 = i16 + 1;
                bArr4 = bArr14;
                bArr3 = bArr15;
                c11 = 3;
                i15 = 2;
            } catch (Throwable th4) {
                th2 = th4;
                str = "ChatImageFilePusher";
                f81226c = System.currentTimeMillis();
                try {
                    C20233o.a aVar11 = C20233o.f100018b;
                    UpdateManager.getInstance().close();
                    C20233o.m95611b(C20221e0.f100007a);
                } catch (Throwable th5) {
                    C20233o.a aVar12 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th5));
                }
                C17778z.f91519a.m86991c(str);
                throw th2;
            }
        } else {
            bArr4 = (byte[]) fVar2.f81263j;
            bArr3 = (byte[]) fVar2.f81262i;
            aVar3 = (a) fVar2.f81261h;
            C20234p.m95621b(obj);
            str2 = ", imageId=";
            str = "ChatImageFilePusher";
            i10 = 0;
            if (!((Boolean) obj).booleanValue()) {
                C15836a.f84054a.m80962q(str).mo80959n("升级通道排队超时，图片推送放弃: " + aVar3.m77498d() + str2 + aVar3.m77497c(), new Object[i10]);
                return C20221e0.f100007a;
            }
            try {
                bVar = b.RETRYABLE_FAIL;
                aVar4 = aVar3;
                i12 = i10;
            } catch (Throwable th6) {
                th2 = th6;
                f81226c = System.currentTimeMillis();
                C20233o.a aVar13 = C20233o.f100018b;
                UpdateManager.getInstance().close();
                C20233o.m95611b(C20221e0.f100007a);
                C17778z.f91519a.m86991c(str);
                throw th2;
            }
        }
        if (bVar == b.RETRYABLE_FAIL || i12 > i15) {
            if (bVar != b.SUCCESS) {
                C15836a.f84054a.m80962q(str).mo80954b("图片推送最终失败(" + bVar + "): " + aVar4.m77498d() + str2 + aVar4.m77497c(), new Object[0]);
            }
            f81226c = System.currentTimeMillis();
            try {
                C20233o.a aVar14 = C20233o.f100018b;
                UpdateManager.getInstance().close();
                C20233o.m95611b(C20221e0.f100007a);
            } catch (Throwable th7) {
                C20233o.a aVar15 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th7));
            }
            C17778z.f91519a.m86991c(str);
            return C20221e0.f100007a;
        }
        if (i12 > 0) {
            C15836a.f84054a.m80962q(str).mo80959n("图片推送第 " + i12 + " 次重试: " + aVar4.m77498d() + str2 + aVar4.m77497c(), new Object[0]);
            fVar2.f81261h = aVar4;
            fVar2.f81262i = C13441l.m71974a(bArr3);
            fVar2.f81263j = bArr4;
            fVar2.f81264k = C13441l.m71974a(bVar);
            fVar2.f81265l = i12;
            c10 = 3;
            fVar2.f81268o = 3;
            if (C20917x0.m98062a(800L, fVar2) != objM10689f) {
                byte[] bArr16 = bArr3;
                bVar2 = bVar;
                bArr8 = bArr16;
                bArr7 = bArr4;
                i11 = i12;
                aVar5 = aVar4;
                jM77497c = aVar5.m77497c();
                fVar2.f81261h = aVar5;
                fVar2.f81262i = C13441l.m71974a(bArr8);
                fVar2.f81263j = bArr7;
                fVar2.f81264k = C13441l.m71974a(bVar2);
                fVar2.f81265l = i11;
                fVar2.f81268o = 4;
                if (m77490j(jM77497c, fVar2) == objM10689f) {
                    byte[] bArr17 = bArr7;
                    bArr5 = bArr8;
                    bVar = bVar2;
                    bArr6 = bArr17;
                    aVar4 = aVar5;
                    fVar2.f81261h = aVar4;
                    fVar2.f81262i = C13441l.m71974a(bArr5);
                    fVar2.f81263j = bArr6;
                    fVar2.f81264k = C13441l.m71974a(bVar);
                    fVar2.f81265l = i11;
                    fVar2.f81268o = 5;
                    objM77493m = m77493m(aVar4, bArr6, fVar2);
                    if (objM77493m != objM10689f) {
                        bVar = (b) objM77493m;
                        i12 = i11 + 1;
                        bArr4 = bArr6;
                        bArr3 = bArr5;
                        c11 = c10;
                        i15 = 2;
                        if (bVar == b.RETRYABLE_FAIL) {
                        }
                        if (bVar != b.SUCCESS) {
                            C15836a.f84054a.m80962q(str).mo80954b("图片推送最终失败(" + bVar + "): " + aVar4.m77498d() + str2 + aVar4.m77497c(), new Object[0]);
                        }
                        f81226c = System.currentTimeMillis();
                        C20233o.a aVar16 = C20233o.f100018b;
                        UpdateManager.getInstance().close();
                        C20233o.m95611b(C20221e0.f100007a);
                        C17778z.f91519a.m86991c(str);
                        return C20221e0.f100007a;
                    }
                }
            }
        } else {
            c10 = c11;
            bArr5 = bArr3;
            bArr6 = bArr4;
            i11 = i12;
            fVar2.f81261h = aVar4;
            fVar2.f81262i = C13441l.m71974a(bArr5);
            fVar2.f81263j = bArr6;
            fVar2.f81264k = C13441l.m71974a(bVar);
            fVar2.f81265l = i11;
            fVar2.f81268o = 5;
            objM77493m = m77493m(aVar4, bArr6, fVar2);
            if (objM77493m != objM10689f) {
                bVar = (b) objM77493m;
                i12 = i11 + 1;
                bArr4 = bArr6;
                bArr3 = bArr5;
                c11 = c10;
                i15 = 2;
                if (bVar == b.RETRYABLE_FAIL) {
                }
                if (bVar != b.SUCCESS) {
                    C15836a.f84054a.m80962q(str).mo80954b("图片推送最终失败(" + bVar + "): " + aVar4.m77498d() + str2 + aVar4.m77497c(), new Object[0]);
                }
                f81226c = System.currentTimeMillis();
                C20233o.a aVar17 = C20233o.f100018b;
                UpdateManager.getInstance().close();
                C20233o.m95611b(C20221e0.f100007a);
                C17778z.f91519a.m86991c(str);
                return C20221e0.f100007a;
            }
        }
        return objM10689f;
        byte[] bArr18 = bArr;
        C17778z c17778z = C17778z.f91519a;
        fVar2.f81261h = aVar2;
        fVar2.f81262i = C13441l.m71974a(bArr18);
        fVar2.f81263j = bArr2;
        fVar2.f81268o = 2;
        byte[] bArr19 = bArr2;
        str = "ChatImageFilePusher";
        str2 = ", imageId=";
        i10 = 0;
        Object objM86989b = C17778z.m86989b(c17778z, "ChatImageFilePusher", 0, 0L, fVar2, 6, null);
        if (objM86989b != objM10689f) {
            aVar3 = aVar2;
            obj = objM86989b;
            bArr3 = bArr18;
            bArr4 = bArr19;
            if (!((Boolean) obj).booleanValue()) {
                C15836a.f84054a.m80962q(str).mo80959n("升级通道排队超时，图片推送放弃: " + aVar3.m77498d() + str2 + aVar3.m77497c(), new Object[i10]);
                return C20221e0.f100007a;
            }
            bVar = b.RETRYABLE_FAIL;
            aVar4 = aVar3;
            i12 = i10;
            if (bVar == b.RETRYABLE_FAIL) {
            }
            if (bVar != b.SUCCESS) {
                C15836a.f84054a.m80962q(str).mo80954b("图片推送最终失败(" + bVar + "): " + aVar4.m77498d() + str2 + aVar4.m77497c(), new Object[0]);
            }
            f81226c = System.currentTimeMillis();
            C20233o.a aVar18 = C20233o.f100018b;
            UpdateManager.getInstance().close();
            C20233o.m95611b(C20221e0.f100007a);
            C17778z.f91519a.m86991c(str);
            return C20221e0.f100007a;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: jl.i$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f81230a;

        /* JADX INFO: renamed from: b */
        public final long f81231b;

        /* JADX INFO: renamed from: c */
        public final int f81232c;

        /* JADX INFO: renamed from: d */
        public final String f81233d;

        /* JADX INFO: renamed from: e */
        public final long f81234e;

        public /* synthetic */ a(String str, long j10, int i10, String str2, long j11, int i11, C15509j c15509j) {
            this(str, j10, i10, str2, (i11 & 16) != 0 ? System.currentTimeMillis() : j11);
        }

        /* JADX INFO: renamed from: a */
        public final int m77495a() {
            return this.f81232c;
        }

        /* JADX INFO: renamed from: b */
        public final long m77496b() {
            return this.f81234e;
        }

        /* JADX INFO: renamed from: c */
        public final long m77497c() {
            return this.f81231b;
        }

        /* JADX INFO: renamed from: d */
        public final String m77498d() {
            return this.f81230a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f81230a, aVar.f81230a) && this.f81231b == aVar.f81231b && this.f81232c == aVar.f81232c && C15526s.m79938b(this.f81233d, aVar.f81233d) && this.f81234e == aVar.f81234e;
        }

        public int hashCode() {
            return (((((((this.f81230a.hashCode() * 31) + Long.hashCode(this.f81231b)) * 31) + Integer.hashCode(this.f81232c)) * 31) + this.f81233d.hashCode()) * 31) + Long.hashCode(this.f81234e);
        }

        public String toString() {
            return "ImagePushTask(jpegPath=" + this.f81230a + ", imageId=" + this.f81231b + ", chathelperType=" + this.f81232c + ", logTag=" + this.f81233d + ", enqueueAtMs=" + this.f81234e + ")";
        }

        public a(String str, long j10, int i10, String str2, long j11) {
            str.getClass();
            str2.getClass();
            this.f81230a = str;
            this.f81231b = j10;
            this.f81232c = i10;
            this.f81233d = str2;
            this.f81234e = j11;
        }
    }
}
