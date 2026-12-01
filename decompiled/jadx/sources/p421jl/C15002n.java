package p421jl;

import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.UpdateListener;
import com.qix.library.sdk.UpdateManager;
import com.zijun.zrun.MyApp;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicBoolean;
import jo.C15108l;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import org.bouncycastle.crypto.signers.PSSSigner;
import p009a8.C0154h;
import p009a8.C0162p;
import p020ap.C1314j;
import p020ap.InterfaceC1311g;
import p020ap.InterfaceC1313i;
import p314eo.AbstractC13433d;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p585ql.C17778z;
import p611rl.C18170g;
import p611rl.InterfaceC18164a;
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

/* JADX INFO: renamed from: jl.n */
/* JADX INFO: loaded from: classes5.dex */
public final class C15002n {

    /* JADX INFO: renamed from: c */
    public static volatile long f81321c;

    /* JADX INFO: renamed from: h */
    public static volatile boolean f81326h;

    /* JADX INFO: renamed from: k */
    public static volatile boolean f81329k;

    /* JADX INFO: renamed from: a */
    public static final C15002n f81319a = new C15002n();

    /* JADX INFO: renamed from: b */
    public static volatile long f81320b = 1100;

    /* JADX INFO: renamed from: d */
    public static final TreeMap<Long, b> f81322d = new TreeMap<>();

    /* JADX INFO: renamed from: e */
    public static final Object f81323e = new Object();

    /* JADX INFO: renamed from: f */
    public static final LinkedHashMap<Long, Long> f81324f = new LinkedHashMap<>();

    /* JADX INFO: renamed from: g */
    public static final InterfaceC1311g<C20221e0> f81325g = C1314j.m7104b(-1, null, null, 6, null);

    /* JADX INFO: renamed from: i */
    public static final InterfaceC20877n0 f81327i = C20881o0.m98017a(C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97804b()));

    /* JADX INFO: renamed from: j */
    public static final InterfaceC1311g<b> f81328j = C1314j.m7104b(Integer.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: renamed from: jl.n$a */
    public enum a {
        SUCCESS,
        RETRYABLE_FAIL,
        TIMEOUT;


        /* JADX INFO: renamed from: e */
        public static final /* synthetic */ InterfaceC13781a f81334e = C13782b.m73170a(m77561a());
    }

    /* JADX INFO: renamed from: jl.n$c */
    public static final class c implements InterfaceC18164a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f81341a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ File f81342b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC20867l<String> f81343c;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, File file, InterfaceC20867l<? super String> interfaceC20867l) {
            this.f81341a = str;
            this.f81342b = file;
            this.f81343c = interfaceC20867l;
        }

        @Override // p611rl.InterfaceC18164a
        public void onCancel(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80959n("语音转码取消: " + this.f81341a, new Object[0]);
            File file = this.f81342b;
            try {
                C20233o.a aVar = C20233o.f100018b;
                C20233o.m95611b(Boolean.valueOf(file.delete()));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
            }
            this.f81343c.mo75281h(null, null);
        }

        @Override // p611rl.InterfaceC18164a
        public void onError(long j10, Integer num, String str, Throwable th2) {
            C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80954b("语音转码失败(code=" + num + "): " + this.f81341a + ", " + str, new Object[0]);
            File file = this.f81342b;
            try {
                C20233o.a aVar = C20233o.f100018b;
                C20233o.m95611b(Boolean.valueOf(file.delete()));
            } catch (Throwable th3) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th3));
            }
            this.f81343c.mo75281h(null, null);
        }

        @Override // p611rl.InterfaceC18164a
        public void onFinish(long j10, int i10, String str) {
            C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a("语音转码完成: " + this.f81341a + " -> " + this.f81342b.getAbsolutePath(), new Object[0]);
            this.f81343c.mo75281h(this.f81342b.getAbsolutePath(), null);
        }

        @Override // p611rl.InterfaceC18164a
        public void onLog(C0154h c0154h) {
            c0154h.getClass();
        }

        @Override // p611rl.InterfaceC18164a
        public void onStatistics(C0162p c0162p) {
            c0162p.getClass();
        }
    }

    /* JADX INFO: renamed from: jl.n$d */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatVoiceFilePusher$ensureFlusher$1$1", m71961f = "ChatVoiceFilePusher.kt", m71962l = {201, 203, 253}, m71963m = "invokeSuspend")
    public static final class d extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f81344h;

        /* JADX INFO: renamed from: i */
        public Object f81345i;

        /* JADX INFO: renamed from: j */
        public Object f81346j;

        /* JADX INFO: renamed from: k */
        public Object f81347k;

        /* JADX INFO: renamed from: l */
        public Object f81348l;

        /* JADX INFO: renamed from: m */
        public Object f81349m;

        /* JADX INFO: renamed from: n */
        public int f81350n;

        public d(InterfaceC2014e<? super d> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new d(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((d) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0073 A[PHI: r2 r4 r6 r7
          0x0073: PHI (r2v3 ap.i) = (r2v6 ap.i), (r2v10 ap.i) binds: [B:14:0x006f, B:11:0x0048] A[DONT_GENERATE, DONT_INLINE]
          0x0073: PHI (r4v1 int) = (r4v2 int), (r4v0 int) binds: [B:14:0x006f, B:11:0x0048] A[DONT_GENERATE, DONT_INLINE]
          0x0073: PHI (r6v1 java.lang.Object) = (r6v2 java.lang.Object), (r6v0 java.lang.Object) binds: [B:14:0x006f, B:11:0x0048] A[DONT_GENERATE, DONT_INLINE]
          0x0073: PHI (r7v0 java.lang.Object) = (r7v6 java.lang.Object), (r7v14 java.lang.Object) binds: [B:14:0x006f, B:11:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:18:0x007b  */
        /* JADX WARN: Code duplicated, block: B:21:0x0094  */
        /* JADX WARN: Code duplicated, block: B:27:0x00c5 A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00cc A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00d6 A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00f2 A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:36:0x011b A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:45:0x0144 A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0161 A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:48:0x017a A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:49:0x018c A[Catch: all -> 0x00c9, TryCatch #0 {all -> 0x00c9, blocks: (B:25:0x00bb, B:27:0x00c5, B:50:0x0196, B:30:0x00cc, B:32:0x00d6, B:33:0x00f2, B:34:0x0115, B:36:0x011b, B:39:0x0136, B:43:0x0140, B:45:0x0144, B:46:0x0161, B:48:0x017a, B:49:0x018c), top: B:75:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:54:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ac A[LOOP:0: B:55:0x01a6->B:57:0x01ac, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:58:0x01e5  */
        /* JADX WARN: Code duplicated, block: B:60:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:61:0x0210  */
        /* JADX WARN: Code duplicated, block: B:63:0x0216  */
        /* JADX WARN: Code duplicated, block: B:65:0x024d  */
        /* JADX WARN: Code duplicated, block: B:67:0x0255  */
        /* JADX WARN: Code duplicated, block: B:75:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x013f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x0136 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x0135 A[ADDED_TO_REGION, SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v12, types: [T, java.util.List] */
        /* JADX WARN: Type inference failed for: r4v10, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v7, types: [T, java.lang.Object] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01eb -> B:64:0x0248). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0216 -> B:64:0x0248). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x027b -> B:64:0x0248). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p314eo.AbstractC13430a
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            /*
                Method dump skipped, instruction units count: 648
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p421jl.C15002n.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: jl.n$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatVoiceFilePusher$ensureWorker$1$1", m71961f = "ChatVoiceFilePusher.kt", m71962l = {267, 268}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f81351h;

        /* JADX INFO: renamed from: i */
        public Object f81352i;

        /* JADX INFO: renamed from: j */
        public int f81353j;

        public e(InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0043  */
        /* JADX WARN: Code duplicated, block: B:18:0x004e  */
        /* JADX WARN: Code duplicated, block: B:21:0x0067  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
        
            if (r4.m77557w(r8, r7) == r0) goto L20;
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
            int i10 = this.f81353j;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                it = C15002n.f81328j.iterator();
                this.f81351h = it;
                this.f81352i = null;
                this.f81353j = 1;
                objMo7060b = it.mo7060b(this);
                if (objMo7060b != objM10689f) {
                    interfaceC1313i = it;
                    obj = objMo7060b;
                    if (!((Boolean) obj).booleanValue()) {
                        return C20221e0.f100007a;
                    }
                    b bVar = (b) interfaceC1313i.next();
                    C15002n c15002n = C15002n.f81319a;
                    this.f81351h = interfaceC1313i;
                    this.f81352i = C13441l.m71974a(bVar);
                    this.f81353j = 2;
                }
                return objM10689f;
            }
            if (i10 == 1) {
                interfaceC1313i = (InterfaceC1313i) this.f81351h;
                C20234p.m95621b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return C20221e0.f100007a;
                }
                b bVar2 = (b) interfaceC1313i.next();
                C15002n c15002n2 = C15002n.f81319a;
                this.f81351h = interfaceC1313i;
                this.f81352i = C13441l.m71974a(bVar2);
                this.f81353j = 2;
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                interfaceC1313i = (InterfaceC1313i) this.f81351h;
                C20234p.m95621b(obj);
            }
            it = interfaceC1313i;
            this.f81351h = it;
            this.f81352i = null;
            this.f81353j = 1;
            objMo7060b = it.mo7060b(this);
            if (objMo7060b != objM10689f) {
                interfaceC1313i = it;
                obj = objMo7060b;
                if (!((Boolean) obj).booleanValue()) {
                    return C20221e0.f100007a;
                }
                b bVar3 = (b) interfaceC1313i.next();
                C15002n c15002n3 = C15002n.f81319a;
                this.f81351h = interfaceC1313i;
                this.f81352i = C13441l.m71974a(bVar3);
                this.f81353j = 2;
            }
            return objM10689f;
        }
    }

    /* JADX INFO: renamed from: jl.n$f */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatVoiceFilePusher", m71961f = "ChatVoiceFilePusher.kt", m71962l = {BNMapObserver.EventMapView.EVENT_CLICKED_FAV_POI_LAYER, 279}, m71963m = "processOne")
    public static final class f extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f81354h;

        /* JADX INFO: renamed from: i */
        public Object f81355i;

        /* JADX INFO: renamed from: j */
        public Object f81356j;

        /* JADX INFO: renamed from: k */
        public /* synthetic */ Object f81357k;

        /* JADX INFO: renamed from: m */
        public int f81359m;

        public f(InterfaceC2014e<? super f> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f81357k = obj;
            this.f81359m |= Integer.MIN_VALUE;
            return C15002n.this.m77557w(null, this);
        }
    }

    /* JADX INFO: renamed from: jl.n$g */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatVoiceFilePusher", m71961f = "ChatVoiceFilePusher.kt", m71962l = {441}, m71963m = "pushOnce")
    public static final class g extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f81360h;

        /* JADX INFO: renamed from: i */
        public Object f81361i;

        /* JADX INFO: renamed from: j */
        public long f81362j;

        /* JADX INFO: renamed from: k */
        public long f81363k;

        /* JADX INFO: renamed from: l */
        public long f81364l;

        /* JADX INFO: renamed from: m */
        public /* synthetic */ Object f81365m;

        /* JADX INFO: renamed from: o */
        public int f81367o;

        public g(InterfaceC2014e<? super g> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f81365m = obj;
            this.f81367o |= Integer.MIN_VALUE;
            return C15002n.this.m77558x(null, null, 0L, 0L, this);
        }
    }

    /* JADX INFO: renamed from: jl.n$h */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatVoiceFilePusher$pushOnce$result$1", m71961f = "ChatVoiceFilePusher.kt", m71962l = {544}, m71963m = "invokeSuspend")
    public static final class h extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super a>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f81368h;

        /* JADX INFO: renamed from: i */
        public Object f81369i;

        /* JADX INFO: renamed from: j */
        public long f81370j;

        /* JADX INFO: renamed from: k */
        public long f81371k;

        /* JADX INFO: renamed from: l */
        public int f81372l;

        /* JADX INFO: renamed from: m */
        public int f81373m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ byte[] f81374n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ long f81375o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ long f81376p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ String f81377q;

        /* JADX INFO: renamed from: jl.n$h$a */
        public static final class a implements UpdateListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ long f81378a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ long f81379b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AtomicBoolean f81380c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ InterfaceC20867l<a> f81381d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f81382e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(long j10, long j11, AtomicBoolean atomicBoolean, InterfaceC20867l<? super a> interfaceC20867l, String str) {
                this.f81378a = j10;
                this.f81379b = j11;
                this.f81380c = atomicBoolean;
                this.f81381d = interfaceC20867l;
                this.f81382e = str;
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onResponseUpdateProgress(float f10) {
                C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a("语音推送进度: " + ((int) f10) + "%, voiceId=" + this.f81378a, new Object[0]);
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onResponseUpdateRequest(int i10) {
                C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a("语音推送设备应答: state=" + i10 + ", voiceId=" + this.f81378a + ", 距开推 " + (System.currentTimeMillis() - this.f81379b) + "ms", new Object[0]);
                if (i10 != 1) {
                    C15002n.f81319a.m77547l(this.f81378a);
                    h.m77568k(this.f81380c, this.f81381d, a.RETRYABLE_FAIL, "语音推送失败: 设备拒绝升级请求(state=" + i10 + "), voiceId=" + this.f81378a);
                }
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onReturnNewVersionInfo(int i10, String str, int i11) {
                C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a("语音升级请求已下发: type=" + i10 + ", size=" + i11 + ", voiceId=" + this.f81378a, new Object[0]);
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onUpdateCompleted() {
                C15002n.f81319a.m77552r(this.f81378a);
                h.m77568k(this.f81380c, this.f81381d, a.SUCCESS, "语音推送完成: voiceId=" + this.f81378a + ", 开推→完成耗时 " + (System.currentTimeMillis() - this.f81379b) + "ms, " + this.f81382e);
            }

            @Override // com.qix.library.sdk.UpdateListener
            public void onUpdateError() {
                C15002n.f81319a.m77547l(this.f81378a);
                h.m77568k(this.f81380c, this.f81381d, a.RETRYABLE_FAIL, "语音推送失败: onUpdateError, voiceId=" + this.f81378a + ", " + this.f81382e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(byte[] bArr, long j10, long j11, String str, InterfaceC2014e<? super h> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f81374n = bArr;
            this.f81375o = j10;
            this.f81376p = j11;
            this.f81377q = str;
        }

        /* JADX INFO: renamed from: k */
        public static final void m77568k(AtomicBoolean atomicBoolean, InterfaceC20867l<? super a> interfaceC20867l, a aVar, String str) {
            if (atomicBoolean.compareAndSet(false, true)) {
                C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a(str, new Object[0]);
                interfaceC20867l.mo75281h(aVar, null);
            }
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new h(this.f81374n, this.f81375o, this.f81376p, this.f81377q, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super a> interfaceC2014e) {
            return ((h) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f81373m;
            if (i10 != 0) {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                return obj;
            }
            C20234p.m95621b(obj);
            byte[] bArr = this.f81374n;
            long j10 = this.f81375o;
            long j11 = this.f81376p;
            String str = this.f81377q;
            this.f81368h = bArr;
            this.f81369i = str;
            this.f81370j = j10;
            this.f81371k = j11;
            this.f81372l = 0;
            this.f81373m = 1;
            C20876n c20876n = new C20876n(C2523b.m10686c(this), 1);
            c20876n.m97993G();
            UpdateManager.getInstance().init(new a(j10, j11, new AtomicBoolean(false), c20876n, str), false);
            UpdateManager.getInstance().startUpdate(bArr);
            Object objM97990A = c20876n.m97990A();
            if (objM97990A == C2524c.m10689f()) {
                C13437h.m71971c(this);
            }
            return objM97990A == objM10689f ? objM10689f : objM97990A;
        }
    }

    /* JADX INFO: renamed from: jl.n$i */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.chat.ChatVoiceFilePusher", m71961f = "ChatVoiceFilePusher.kt", m71962l = {359, 362, 373, 375, 377}, m71963m = "pushToWatchBlocking")
    public static final class i extends AbstractC13433d {

        /* JADX INFO: renamed from: h */
        public Object f81383h;

        /* JADX INFO: renamed from: i */
        public Object f81384i;

        /* JADX INFO: renamed from: j */
        public Object f81385j;

        /* JADX INFO: renamed from: k */
        public Object f81386k;

        /* JADX INFO: renamed from: l */
        public long f81387l;

        /* JADX INFO: renamed from: m */
        public long f81388m;

        /* JADX INFO: renamed from: n */
        public int f81389n;

        /* JADX INFO: renamed from: o */
        public int f81390o;

        /* JADX INFO: renamed from: p */
        public /* synthetic */ Object f81391p;

        /* JADX INFO: renamed from: r */
        public int f81393r;

        public i(InterfaceC2014e<? super i> interfaceC2014e) {
            super(interfaceC2014e);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) {
            this.f81391p = obj;
            this.f81393r |= Integer.MIN_VALUE;
            return C15002n.this.m77559y(null, 0L, 0, 0L, this);
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m77545o(C15002n c15002n, String str, long j10, int i10, String str2, boolean z10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        c15002n.m77549n(str, j10, i10, str2, z10);
    }

    /* JADX INFO: renamed from: k */
    public final byte[] m77546k(byte[] bArr, long j10, int i10) {
        byte[] bArr2 = new byte[27];
        bArr2[0] = PSSSigner.TRAILER_IMPLICIT;
        bArr2[1] = CommandCode.COMMAND_TEST_GET_USER_CONFIG;
        bArr2[2] = 14;
        bArr2[3] = (byte) i10;
        for (int i11 = 0; i11 < 8; i11++) {
            bArr2[i11 + 4] = (byte) (j10 >>> (i11 * 8));
        }
        for (int i12 = 0; i12 < 4; i12++) {
            bArr2[i12 + 13] = (byte) (bArr.length >>> (i12 * 8));
        }
        int iM77551q = m77551q(bArr);
        bArr2[25] = (byte) (iM77551q & 255);
        bArr2[26] = (byte) ((iM77551q >>> 8) & 255);
        return C20792l.m97633t(bArr2, bArr);
    }

    /* JADX INFO: renamed from: l */
    public final void m77547l(long j10) {
        f81321c = System.currentTimeMillis();
        long j11 = f81320b;
        long jMin = Math.min(((long) 2) * j11, 3000L);
        if (jMin != j11) {
            f81320b = jMin;
            C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80959n("恢复窗上调: " + j11 + "ms -> " + jMin + "ms(设备秒拒，自愈阈值爬升), voiceId=" + j10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m77548m(String str, long j10, int i10, String str2) {
        str.getClass();
        str2.getClass();
        m77545o(this, str, j10, i10, str2, false, 16, null);
    }

    /* JADX INFO: renamed from: n */
    public final void m77549n(String str, long j10, int i10, String str2, boolean z10) {
        str.getClass();
        str2.getClass();
        if (str.length() == 0 || !new File(str).exists()) {
            C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80954b("convertAndPush: 源文件不存在(" + str2 + "): " + str, new Object[0]);
            return;
        }
        m77555u();
        m77554t();
        b bVar = new b(str, j10, i10, str2, z10, 0L, 32, null);
        synchronized (f81323e) {
            long j11 = j10;
            while (true) {
                TreeMap<Long, b> treeMap = f81322d;
                if (treeMap.containsKey(Long.valueOf(j11))) {
                    j11++;
                } else {
                    treeMap.put(Long.valueOf(j11), bVar);
                    C20221e0 c20221e0 = C20221e0.f100007a;
                }
            }
        }
        f81325g.mo7021a(C20221e0.f100007a);
        C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a("convertAndPush: 已入暂存区(" + str2 + "): " + str + ", voiceId=" + j10 + ", pcm=" + z10, new Object[0]);
    }

    /* JADX INFO: renamed from: p */
    public final Object m77550p(String str, boolean z10, InterfaceC2014e<? super String> interfaceC2014e) {
        File file = new File(m77556v(), "voice_" + System.currentTimeMillis() + ".mp3");
        String[] strArr = z10 ? new String[]{"-y", "-f", "s16le", "-ar", "16000", "-ac", "1", "-i", str, "-ac", "1", "-ar", "16000", "-b:a", "16k", file.getAbsolutePath()} : new String[]{"-y", "-i", str, "-ac", "1", "-ar", "16000", "-b:a", "16k", file.getAbsolutePath()};
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        C18170g.f93269a.m88488e(strArr, new c(str, file, c20876n));
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A;
    }

    /* JADX INFO: renamed from: q */
    public final int m77551q(byte[] bArr) {
        int i10 = 65535;
        for (byte b10 : bArr) {
            int i11 = (((i10 << 8) | (i10 >>> 8)) & 65535) ^ (b10 & 255);
            int i12 = i11 ^ ((i11 & 255) >>> 4);
            int i13 = i12 ^ ((i12 << 12) & 65535);
            i10 = i13 ^ (((i13 & 255) << 5) & 65535);
        }
        return i10 & 65535;
    }

    /* JADX INFO: renamed from: r */
    public final void m77552r(long j10) {
        long j11 = f81320b;
        long jMax = Math.max(j11 - 200, 1100L);
        if (jMax != j11) {
            f81320b = jMax;
            C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a("恢复窗回落: " + j11 + "ms -> " + jMax + "ms, voiceId=" + j10, new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s */
    public final Object m77553s(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        long jCurrentTimeMillis = System.currentTimeMillis() - f81321c;
        if (f81321c <= 0 || jCurrentTimeMillis >= f81320b) {
            return C20221e0.f100007a;
        }
        long j11 = f81320b - jCurrentTimeMillis;
        C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a("语音推送间隔保护: 距上一条终局 " + jCurrentTimeMillis + "ms，冷却 " + j11 + "ms(窗=" + f81320b + "ms), voiceId=" + j10, new Object[0]);
        Object objM98062a = C20917x0.m98062a(j11, interfaceC2014e);
        return objM98062a == C2524c.m10689f() ? objM98062a : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: t */
    public final void m77554t() {
        if (f81326h) {
            return;
        }
        synchronized (this) {
            if (f81326h) {
                return;
            }
            f81326h = true;
            C20852i.m97865d(f81327i, null, null, new d(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m77555u() {
        if (f81329k) {
            return;
        }
        synchronized (this) {
            if (f81329k) {
                return;
            }
            f81329k = true;
            C20852i.m97865d(f81327i, null, null, new e(null), 3, null);
        }
    }

    /* JADX INFO: renamed from: v */
    public final File m77556v() {
        File file = new File(MyApp.f69527f.m66896a().getCacheDir(), "chat_voice");
        file.mkdirs();
        return file;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: w */
    public final Object m77557w(b bVar, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        f fVar;
        String str;
        if (interfaceC2014e instanceof f) {
            fVar = (f) interfaceC2014e;
            int i10 = fVar.f81359m;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f81359m = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC2014e);
            }
        } else {
            fVar = new f(interfaceC2014e);
        }
        f fVar2 = fVar;
        Object objM77550p = fVar2.f81357k;
        Object objM10689f = C2524c.m10689f();
        int i11 = fVar2.f81359m;
        if (i11 == 0) {
            C20234p.m95621b(objM77550p);
            String strM77565d = bVar.m77565d();
            boolean zM77564c = bVar.m77564c();
            fVar2.f81354h = bVar;
            fVar2.f81359m = 1;
            objM77550p = m77550p(strM77565d, zM77564c, fVar2);
            if (objM77550p != objM10689f) {
            }
            return objM10689f;
        }
        if (i11 == 1) {
            bVar = (b) fVar2.f81354h;
            C20234p.m95621b(objM77550p);
        } else {
            if (i11 != 2) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) fVar2.f81355i;
            C20234p.m95621b(objM77550p);
        }
        if (str != null) {
            try {
                C20233o.a aVar = C20233o.f100018b;
                C20233o.m95611b(C13431b.m71954a(new File(str).delete()));
            } catch (Throwable th2) {
                C20233o.a aVar2 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th2));
            }
        }
        return C20221e0.f100007a;
        String str2 = (String) objM77550p;
        String strM77565d2 = str2 == null ? bVar.m77565d() : str2;
        long jM77566e = bVar.m77566e();
        int iM77562a = bVar.m77562a();
        long jM77563b = bVar.m77563b();
        fVar2.f81354h = C13441l.m71974a(bVar);
        fVar2.f81355i = str2;
        fVar2.f81356j = C13441l.m71974a(strM77565d2);
        fVar2.f81359m = 2;
        if (m77559y(strM77565d2, jM77566e, iM77562a, jM77563b, fVar2) != objM10689f) {
            str = str2;
            if (str != null) {
                C20233o.a aVar3 = C20233o.f100018b;
                C20233o.m95611b(C13431b.m71954a(new File(str).delete()));
            }
            return C20221e0.f100007a;
        }
        return objM10689f;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX INFO: renamed from: x */
    public final Object m77558x(String str, byte[] bArr, long j10, long j11, InterfaceC2014e<? super a> interfaceC2014e) throws Throwable {
        g gVar;
        long j12;
        String str2;
        if (interfaceC2014e instanceof g) {
            gVar = (g) interfaceC2014e;
            int i10 = gVar.f81367o;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f81367o = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC2014e);
            }
        } else {
            gVar = new g(interfaceC2014e);
        }
        g gVar2 = gVar;
        Object objM97835e = gVar2.f81365m;
        Object objM10689f = C2524c.m10689f();
        int i11 = gVar2.f81367o;
        try {
            if (i11 == 0) {
                C20234p.m95621b(objM97835e);
                long jCurrentTimeMillis = System.currentTimeMillis();
                C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80953a("语音推送开始: voiceId=" + j10 + ", 距入队 " + (jCurrentTimeMillis - j11) + "ms, size=" + (bArr.length - 27), new Object[0]);
                h hVar = new h(bArr, j10, jCurrentTimeMillis, str, null);
                gVar2.f81360h = str;
                gVar2.f81361i = C13441l.m71974a(bArr);
                gVar2.f81362j = j10;
                gVar2.f81363k = j11;
                gVar2.f81364l = jCurrentTimeMillis;
                gVar2.f81367o = 1;
                objM97835e = C20841f3.m97835e(60000L, hVar, gVar2);
                if (objM97835e == objM10689f) {
                    return objM10689f;
                }
                j12 = j10;
                str2 = str;
            } else {
                if (i11 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j12 = gVar2.f81362j;
                str2 = (String) gVar2.f81360h;
                C20234p.m95621b(objM97835e);
            }
            a aVar = (a) objM97835e;
            if (aVar != null) {
                try {
                    C20233o.a aVar2 = C20233o.f100018b;
                    UpdateManager.getInstance().close();
                    C20233o.m95611b(C20221e0.f100007a);
                    return aVar;
                } catch (Throwable th2) {
                    C20233o.a aVar3 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th2));
                    return aVar;
                }
            }
            C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80959n("语音推送超时(60s): voiceId=" + j12 + ", " + str2, new Object[0]);
            a aVar4 = a.TIMEOUT;
            try {
                C20233o.a aVar5 = C20233o.f100018b;
                UpdateManager.getInstance().close();
                C20233o.m95611b(C20221e0.f100007a);
                return aVar4;
            } catch (Throwable th3) {
                C20233o.a aVar6 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th3));
                return aVar4;
            }
        } catch (Throwable th4) {
            try {
                C20233o.a aVar7 = C20233o.f100018b;
                UpdateManager.getInstance().close();
                C20233o.m95611b(C20221e0.f100007a);
                throw th4;
            } catch (Throwable th5) {
                C20233o.a aVar8 = C20233o.f100018b;
                C20233o.m95611b(C20234p.m95620a(th5));
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:84:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:92:0x02cc A[Catch: all -> 0x02be, TRY_LEAVE, TryCatch #8 {all -> 0x02be, blocks: (B:85:0x02b2, B:81:0x029d, B:90:0x02c5, B:92:0x02cc), top: B:126:0x02b2 }] */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0254, code lost:
    
        if (r1.m77553s(r6, r12) == r15) goto L83;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x01a5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:92:0x02cc, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02b2 -> B:58:0x01cd). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m77559y(String str, long j10, int i10, long j11, InterfaceC2014e<? super C20221e0> interfaceC2014e) throws Throwable {
        i iVar;
        Object objM95611b;
        byte[] bArrM77546k;
        byte[] bArr;
        long j12;
        long j13;
        String str2;
        byte[] bArr2;
        long j14;
        int i11;
        String str3;
        String str4;
        String str5;
        int i12;
        String str6;
        byte[] bArr3;
        byte[] bArr4;
        a aVar;
        long j15;
        int i13;
        long j16;
        char c10;
        int i14;
        long j17;
        long j18;
        a aVar2;
        String str7;
        Throwable th2;
        String str8;
        long j19;
        int i15;
        i iVar2;
        long j20;
        i iVar3;
        String str9;
        C15002n c15002n = this;
        String str10 = str;
        long j21 = j10;
        int i16 = i10;
        if (interfaceC2014e instanceof i) {
            iVar = (i) interfaceC2014e;
            int i17 = iVar.f81393r;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                iVar.f81393r = i17 - Integer.MIN_VALUE;
            } else {
                iVar = c15002n.new i(interfaceC2014e);
            }
        } else {
            iVar = c15002n.new i(interfaceC2014e);
        }
        i iVar4 = iVar;
        Object objM77558x = iVar4.f81391p;
        Object objM10689f = C2524c.m10689f();
        int i18 = iVar4.f81393r;
        String str11 = ", voiceId=";
        if (i18 == 0) {
            C20234p.m95621b(objM77558x);
            try {
                C20233o.a aVar3 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C15108l.m78117i(new File(str10)));
            } catch (Throwable th3) {
                C20233o.a aVar4 = C20233o.f100018b;
                objM95611b = C20233o.m95611b(C20234p.m95620a(th3));
            }
            byte[] bArr5 = (byte[]) (C20233o.m95616g(objM95611b) ? null : objM95611b);
            if (bArr5 == null || bArr5.length == 0) {
                C15836a.f84054a.m80962q("ChatVoiceFilePusher").mo80954b("语音推送放弃: 读取文件失败 " + str10 + str11 + j21, new Object[0]);
                return C20221e0.f100007a;
            }
            bArrM77546k = c15002n.m77546k(bArr5, j21, i16);
            iVar4.f81383h = str10;
            iVar4.f81384i = C13441l.m71974a(bArr5);
            iVar4.f81385j = bArrM77546k;
            iVar4.f81387l = j21;
            iVar4.f81389n = i16;
            iVar4.f81388m = j11;
            iVar4.f81393r = 1;
            if (c15002n.m77553s(j21, iVar4) != objM10689f) {
                bArr = bArr5;
                j12 = j11;
            }
            return objM10689f;
        }
        if (i18 != 1) {
            try {
                try {
                    if (i18 == 2) {
                        long j22 = iVar4.f81388m;
                        i11 = iVar4.f81389n;
                        long j23 = iVar4.f81387l;
                        byte[] bArr6 = (byte[]) iVar4.f81385j;
                        byte[] bArr7 = (byte[]) iVar4.f81384i;
                        str3 = (String) iVar4.f81383h;
                        C20234p.m95621b(objM77558x);
                        j13 = j22;
                        bArr2 = bArr6;
                        bArr = bArr7;
                        str2 = "ChatVoiceFilePusher";
                        j14 = j23;
                        if (!((Boolean) objM77558x).booleanValue()) {
                            C15836a.f84054a.m80962q(str2).mo80959n("升级通道排队超时，语音推送放弃: " + str3 + str11 + j14, new Object[0]);
                            return C20221e0.f100007a;
                        }
                        try {
                            aVar2 = a.RETRYABLE_FAIL;
                            j20 = j13;
                            i12 = 0;
                            if (aVar2 == a.RETRYABLE_FAIL || i12 > 2) {
                                str4 = str2;
                                str9 = str11;
                                if (aVar2 != a.SUCCESS) {
                                    C15836a.f84054a.m80962q(str4).mo80954b("语音推送最终失败(" + aVar2 + "): " + str3 + str9 + j14, new Object[0]);
                                }
                                f81321c = System.currentTimeMillis();
                                C20233o.a aVar5 = C20233o.f100018b;
                                UpdateManager.getInstance().close();
                                C20233o.m95611b(C20221e0.f100007a);
                                C17778z.f91519a.m86991c(str4);
                                return C20221e0.f100007a;
                            }
                            if (i12 > 0) {
                                try {
                                    try {
                                        C15836a.b bVarM80962q = C15836a.f84054a.m80962q(str2);
                                        StringBuilder sb2 = new StringBuilder();
                                        str5 = str2;
                                        sb2.append("语音推送第 ");
                                        sb2.append(i12);
                                        sb2.append(" 次重试: ");
                                        sb2.append(str3);
                                        sb2.append(str11);
                                        sb2.append(j14);
                                        str11 = str11;
                                        bVarM80962q.mo80959n(sb2.toString(), new Object[0]);
                                        iVar4.f81383h = str3;
                                        iVar4.f81384i = C13441l.m71974a(bArr);
                                        iVar4.f81385j = bArr2;
                                        iVar4.f81386k = C13441l.m71974a(aVar2);
                                        iVar4.f81387l = j14;
                                        iVar4.f81389n = i11;
                                        iVar4.f81388m = j20;
                                        iVar4.f81390o = i12;
                                        c10 = 3;
                                        iVar4.f81393r = 3;
                                        if (C20917x0.m98062a(800L, iVar4) != objM10689f) {
                                            i13 = i11;
                                            j15 = j14;
                                            aVar = aVar2;
                                            String str12 = str3;
                                            bArr4 = bArr2;
                                            j16 = j20;
                                            bArr3 = bArr;
                                            str6 = str12;
                                            iVar4.f81383h = str6;
                                            iVar4.f81384i = C13441l.m71974a(bArr3);
                                            iVar4.f81385j = bArr4;
                                            iVar4.f81386k = C13441l.m71974a(aVar);
                                            iVar4.f81387l = j15;
                                            iVar4.f81389n = i13;
                                            iVar4.f81388m = j16;
                                            iVar4.f81390o = i12;
                                            iVar4.f81393r = 4;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        th2 = th;
                                        str4 = str5;
                                        f81321c = System.currentTimeMillis();
                                        C20233o.a aVar6 = C20233o.f100018b;
                                        UpdateManager.getInstance().close();
                                        C20233o.m95611b(C20221e0.f100007a);
                                        C17778z.f91519a.m86991c(str4);
                                        throw th2;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    str5 = str2;
                                }
                            } else {
                                str5 = str2;
                                str11 = str11;
                                str7 = str3;
                                i14 = i11;
                                j17 = j14;
                                j18 = j20;
                                bArr3 = bArr;
                                iVar3 = iVar4;
                                iVar3.f81383h = str7;
                                iVar3.f81384i = C13441l.m71974a(bArr3);
                                iVar3.f81385j = bArr2;
                                iVar3.f81386k = C13441l.m71974a(aVar2);
                                iVar3.f81387l = j17;
                                iVar3.f81389n = i14;
                                iVar3.f81388m = j18;
                                iVar3.f81390o = i12;
                                iVar3.f81393r = 5;
                                str8 = str11;
                                str4 = str5;
                                objM77558x = c15002n.m77558x(str7, bArr2, j17, j18, iVar3);
                                if (objM77558x != objM10689f) {
                                    iVar2 = iVar3;
                                    bArr = bArr3;
                                    int i19 = i14;
                                    str3 = str7;
                                    i15 = i12;
                                    long j24 = j17;
                                    i11 = i19;
                                    j19 = j18;
                                    j14 = j24;
                                }
                            }
                            return objM10689f;
                        } catch (Throwable th6) {
                            th = th6;
                            str4 = str2;
                        }
                        th = th;
                        th2 = th;
                        f81321c = System.currentTimeMillis();
                        try {
                            C20233o.a aVar7 = C20233o.f100018b;
                            UpdateManager.getInstance().close();
                            C20233o.m95611b(C20221e0.f100007a);
                        } catch (Throwable th7) {
                            C20233o.a aVar8 = C20233o.f100018b;
                            C20233o.m95611b(C20234p.m95620a(th7));
                        }
                        C17778z.f91519a.m86991c(str4);
                        throw th2;
                    }
                    try {
                        if (i18 == 3) {
                            int i20 = iVar4.f81390o;
                            j16 = iVar4.f81388m;
                            i13 = iVar4.f81389n;
                            j15 = iVar4.f81387l;
                            aVar = (a) iVar4.f81386k;
                            bArr4 = (byte[]) iVar4.f81385j;
                            bArr3 = (byte[]) iVar4.f81384i;
                            str6 = (String) iVar4.f81383h;
                            C20234p.m95621b(objM77558x);
                            str5 = "ChatVoiceFilePusher";
                            i12 = i20;
                            c10 = 3;
                            iVar4.f81383h = str6;
                            iVar4.f81384i = C13441l.m71974a(bArr3);
                            iVar4.f81385j = bArr4;
                            iVar4.f81386k = C13441l.m71974a(aVar);
                            iVar4.f81387l = j15;
                            iVar4.f81389n = i13;
                            iVar4.f81388m = j16;
                            iVar4.f81390o = i12;
                            iVar4.f81393r = 4;
                        } else if (i18 == 4) {
                            int i21 = iVar4.f81390o;
                            j16 = iVar4.f81388m;
                            i13 = iVar4.f81389n;
                            j15 = iVar4.f81387l;
                            aVar = (a) iVar4.f81386k;
                            bArr4 = (byte[]) iVar4.f81385j;
                            bArr3 = (byte[]) iVar4.f81384i;
                            str6 = (String) iVar4.f81383h;
                            C20234p.m95621b(objM77558x);
                            str5 = "ChatVoiceFilePusher";
                            i12 = i21;
                            c10 = 3;
                            try {
                                byte[] bArr8 = bArr4;
                                i14 = i13;
                                long j25 = j16;
                                bArr2 = bArr8;
                                j17 = j15;
                                j18 = j25;
                                aVar2 = aVar;
                                str7 = str6;
                                iVar3 = iVar4;
                                iVar3.f81383h = str7;
                                iVar3.f81384i = C13441l.m71974a(bArr3);
                                iVar3.f81385j = bArr2;
                                iVar3.f81386k = C13441l.m71974a(aVar2);
                                iVar3.f81387l = j17;
                                iVar3.f81389n = i14;
                                iVar3.f81388m = j18;
                                iVar3.f81390o = i12;
                                iVar3.f81393r = 5;
                                str8 = str11;
                                str4 = str5;
                                objM77558x = c15002n.m77558x(str7, bArr2, j17, j18, iVar3);
                                if (objM77558x != objM10689f) {
                                    iVar2 = iVar3;
                                    bArr = bArr3;
                                    int i110 = i14;
                                    str3 = str7;
                                    i15 = i12;
                                    long j26 = j17;
                                    i11 = i110;
                                    j19 = j18;
                                    j14 = j26;
                                }
                                return objM10689f;
                            } catch (Throwable th8) {
                                th = th8;
                                str4 = str5;
                                th2 = th;
                            }
                        } else {
                            if (i18 != 5) {
                                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i15 = iVar4.f81390o;
                            long j27 = iVar4.f81388m;
                            int i22 = iVar4.f81389n;
                            long j28 = iVar4.f81387l;
                            byte[] bArr9 = (byte[]) iVar4.f81385j;
                            byte[] bArr10 = (byte[]) iVar4.f81384i;
                            String str13 = (String) iVar4.f81383h;
                            C20234p.m95621b(objM77558x);
                            bArr = bArr10;
                            str3 = str13;
                            iVar2 = iVar4;
                            str4 = "ChatVoiceFilePusher";
                            str8 = str11;
                            i11 = i22;
                            bArr2 = bArr9;
                            j14 = j28;
                            j19 = j27;
                        }
                    } catch (Throwable th9) {
                        th2 = th9;
                        str4 = "ChatVoiceFilePusher";
                    }
                    C20233o.a aVar9 = C20233o.f100018b;
                    UpdateManager.getInstance().close();
                    C20233o.m95611b(C20221e0.f100007a);
                } catch (Throwable th10) {
                    C20233o.a aVar10 = C20233o.f100018b;
                    C20233o.m95611b(C20234p.m95620a(th10));
                }
                aVar2 = (a) objM77558x;
                i12 = i15 + 1;
                j20 = j19;
                str11 = str8;
                str2 = str4;
                iVar4 = iVar2;
                c15002n = this;
                if (aVar2 == a.RETRYABLE_FAIL) {
                }
                str4 = str2;
                str9 = str11;
                if (aVar2 != a.SUCCESS) {
                    C15836a.f84054a.m80962q(str4).mo80954b("语音推送最终失败(" + aVar2 + "): " + str3 + str9 + j14, new Object[0]);
                }
                f81321c = System.currentTimeMillis();
                C17778z.f91519a.m86991c(str4);
                return C20221e0.f100007a;
            } catch (Throwable th11) {
                th = th11;
            }
        } else {
            long j29 = iVar4.f81388m;
            int i23 = iVar4.f81389n;
            long j30 = iVar4.f81387l;
            byte[] bArr11 = (byte[]) iVar4.f81385j;
            byte[] bArr12 = (byte[]) iVar4.f81384i;
            String str14 = (String) iVar4.f81383h;
            C20234p.m95621b(objM77558x);
            bArrM77546k = bArr11;
            bArr = bArr12;
            i16 = i23;
            j12 = j29;
            j21 = j30;
            str10 = str14;
        }
        C17778z c17778z = C17778z.f91519a;
        iVar4.f81383h = str10;
        iVar4.f81384i = C13441l.m71974a(bArr);
        iVar4.f81385j = bArrM77546k;
        iVar4.f81387l = j21;
        iVar4.f81389n = i16;
        iVar4.f81388m = j12;
        iVar4.f81393r = 2;
        j13 = j12;
        String str15 = str10;
        str2 = "ChatVoiceFilePusher";
        Object objM86989b = C17778z.m86989b(c17778z, "ChatVoiceFilePusher", 0, 0L, iVar4, 6, null);
        if (objM86989b != objM10689f) {
            long j31 = j21;
            bArr2 = bArrM77546k;
            objM77558x = objM86989b;
            j14 = j31;
            i11 = i16;
            str3 = str15;
            if (!((Boolean) objM77558x).booleanValue()) {
                C15836a.f84054a.m80962q(str2).mo80959n("升级通道排队超时，语音推送放弃: " + str3 + str11 + j14, new Object[0]);
                return C20221e0.f100007a;
            }
            aVar2 = a.RETRYABLE_FAIL;
            j20 = j13;
            i12 = 0;
            if (aVar2 == a.RETRYABLE_FAIL) {
            }
            str4 = str2;
            str9 = str11;
            if (aVar2 != a.SUCCESS) {
                C15836a.f84054a.m80962q(str4).mo80954b("语音推送最终失败(" + aVar2 + "): " + str3 + str9 + j14, new Object[0]);
            }
            f81321c = System.currentTimeMillis();
            C20233o.a aVar11 = C20233o.f100018b;
            UpdateManager.getInstance().close();
            C20233o.m95611b(C20221e0.f100007a);
            C17778z.f91519a.m86991c(str4);
            return C20221e0.f100007a;
        }
        return objM10689f;
    }

    /* JADX INFO: renamed from: z */
    public final void m77560z(long j10) {
        if (j10 <= 0) {
            return;
        }
        synchronized (f81323e) {
            try {
                LinkedHashMap<Long, Long> linkedHashMap = f81324f;
                if (!linkedHashMap.containsKey(Long.valueOf(j10))) {
                    linkedHashMap.put(Long.valueOf(j10), Long.valueOf(System.currentTimeMillis()));
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: jl.n$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f81335a;

        /* JADX INFO: renamed from: b */
        public final long f81336b;

        /* JADX INFO: renamed from: c */
        public final int f81337c;

        /* JADX INFO: renamed from: d */
        public final String f81338d;

        /* JADX INFO: renamed from: e */
        public final boolean f81339e;

        /* JADX INFO: renamed from: f */
        public final long f81340f;

        public /* synthetic */ b(String str, long j10, int i10, String str2, boolean z10, long j11, int i11, C15509j c15509j) {
            this(str, j10, i10, str2, z10, (i11 & 32) != 0 ? System.currentTimeMillis() : j11);
        }

        /* JADX INFO: renamed from: a */
        public final int m77562a() {
            return this.f81337c;
        }

        /* JADX INFO: renamed from: b */
        public final long m77563b() {
            return this.f81340f;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m77564c() {
            return this.f81339e;
        }

        /* JADX INFO: renamed from: d */
        public final String m77565d() {
            return this.f81335a;
        }

        /* JADX INFO: renamed from: e */
        public final long m77566e() {
            return this.f81336b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C15526s.m79938b(this.f81335a, bVar.f81335a) && this.f81336b == bVar.f81336b && this.f81337c == bVar.f81337c && C15526s.m79938b(this.f81338d, bVar.f81338d) && this.f81339e == bVar.f81339e && this.f81340f == bVar.f81340f;
        }

        public int hashCode() {
            return (((((((((this.f81335a.hashCode() * 31) + Long.hashCode(this.f81336b)) * 31) + Integer.hashCode(this.f81337c)) * 31) + this.f81338d.hashCode()) * 31) + Boolean.hashCode(this.f81339e)) * 31) + Long.hashCode(this.f81340f);
        }

        public String toString() {
            return "VoicePushTask(sourcePath=" + this.f81335a + ", voiceId=" + this.f81336b + ", chathelperType=" + this.f81337c + ", logTag=" + this.f81338d + ", sourceIsRawPcm=" + this.f81339e + ", enqueueAtMs=" + this.f81340f + ")";
        }

        public b(String str, long j10, int i10, String str2, boolean z10, long j11) {
            str.getClass();
            str2.getClass();
            this.f81335a = str;
            this.f81336b = j10;
            this.f81337c = i10;
            this.f81338d = str2;
            this.f81339e = z10;
            this.f81340f = j11;
        }
    }
}
