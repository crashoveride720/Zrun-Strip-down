package il;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import p467lq.C15836a;

/* JADX INFO: renamed from: il.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C14661p {

    /* JADX INFO: renamed from: a */
    public final d f80156a;

    /* JADX INFO: renamed from: b */
    public final c f80157b;

    /* JADX INFO: renamed from: c */
    public final ScheduledThreadPoolExecutor f80158c;

    /* JADX INFO: renamed from: d */
    public volatile C14646a f80159d;

    /* JADX INFO: renamed from: e */
    public b f80160e;

    /* JADX INFO: renamed from: f */
    public byte[] f80161f;

    /* JADX INFO: renamed from: h */
    public long f80163h;

    /* JADX INFO: renamed from: i */
    public ScheduledFuture<?> f80164i;

    /* JADX INFO: renamed from: j */
    public ScheduledFuture<?> f80165j;

    /* JADX INFO: renamed from: k */
    public ScheduledFuture<?> f80166k;

    /* JADX INFO: renamed from: l */
    public ScheduledFuture<?> f80167l;

    /* JADX INFO: renamed from: m */
    public ScheduledFuture<?> f80168m;

    /* JADX INFO: renamed from: n */
    public int f80169n;

    /* JADX INFO: renamed from: o */
    public int f80170o;

    /* JADX INFO: renamed from: p */
    public volatile int f80171p;

    /* JADX INFO: renamed from: q */
    public volatile int f80172q;

    /* JADX INFO: renamed from: r */
    public volatile int f80173r;

    /* JADX INFO: renamed from: s */
    public volatile int f80174s;

    /* JADX INFO: renamed from: t */
    public volatile int f80175t;

    /* JADX INFO: renamed from: u */
    public volatile int f80176u;

    /* JADX INFO: renamed from: v */
    public boolean f80177v;

    /* JADX INFO: renamed from: w */
    public volatile boolean f80178w;

    /* JADX INFO: renamed from: x */
    public int f80179x;

    /* JADX INFO: renamed from: g */
    public final Map<Long, a> f80162g = new HashMap();

    /* JADX INFO: renamed from: y */
    public long f80180y = -1;

    /* JADX INFO: renamed from: il.p$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f80181a;

        /* JADX INFO: renamed from: b */
        public final long f80182b;

        public a(int i10, long j10) {
            this.f80181a = i10;
            this.f80182b = j10;
        }
    }

    /* JADX INFO: renamed from: il.p$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long f80183a;

        /* JADX INFO: renamed from: b */
        public final byte[] f80184b;

        /* JADX INFO: renamed from: c */
        public final long f80185c;

        /* JADX INFO: renamed from: d */
        public final int f80186d;

        /* JADX INFO: renamed from: e */
        public final int f80187e;

        /* JADX INFO: renamed from: f */
        public final boolean f80188f;

        /* JADX INFO: renamed from: h */
        public int f80190h;

        /* JADX INFO: renamed from: i */
        public int f80191i;

        /* JADX INFO: renamed from: j */
        public int f80192j;

        /* JADX INFO: renamed from: k */
        public int f80193k;

        /* JADX INFO: renamed from: l */
        public boolean f80194l;

        /* JADX INFO: renamed from: m */
        public boolean f80195m;

        /* JADX INFO: renamed from: n */
        public boolean f80196n;

        /* JADX INFO: renamed from: g */
        public final long f80189g = System.currentTimeMillis();

        /* JADX INFO: renamed from: o */
        public long f80197o = -1;

        public b(long j10, byte[] bArr, long j11, int i10, int i11, boolean z10) {
            this.f80183a = j10;
            this.f80184b = bArr;
            this.f80185c = j11;
            this.f80186d = i10;
            this.f80187e = i11;
            this.f80188f = z10;
            this.f80190h = i10 > 0 ? 1 : 0;
            this.f80191i = i10;
        }
    }

    /* JADX INFO: renamed from: il.p$c */
    public interface c {
        /* JADX INFO: renamed from: b */
        void mo67391b(boolean z10);

        /* JADX INFO: renamed from: c */
        void mo67392c(boolean z10, C14646a c14646a);

        /* JADX INFO: renamed from: g */
        void mo67395g(long j10, String str);

        /* JADX INFO: renamed from: j */
        void mo67396j(long j10, int i10, long j11, long j12, double d10);
    }

    /* JADX INFO: renamed from: il.p$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        int mo67399a();

        /* JADX INFO: renamed from: b */
        int mo67400b(byte[] bArr);
    }

    public C14661p(d dVar, c cVar) {
        this.f80156a = dVar;
        this.f80157b = cVar;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: il.k
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C14661p.m76257d(runnable);
            }
        });
        this.f80158c = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
    }

    /* JADX INFO: renamed from: D */
    public static String m76253D(byte[] bArr) {
        if (bArr == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        int iMin = Math.min(bArr.length, 24);
        for (int i10 = 0; i10 < iMin; i10++) {
            sb2.append(String.format("%02X", Byte.valueOf(bArr[i10])));
        }
        if (bArr.length > iMin) {
            sb2.append("...");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Thread m76257d(Runnable runnable) {
        Thread thread = new Thread(runnable, "camera-fast-send");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: renamed from: w */
    public static int m76267w(int i10, int i11) {
        if (i10 <= 0) {
            return 0;
        }
        return ((i10 + i11) - 1) / i11;
    }

    /* JADX INFO: renamed from: A */
    public final void m76268A(String str) {
        b bVar = this.f80160e;
        if (bVar == null) {
            return;
        }
        C15836a.m80952d("CameraFastSession").mo80954b("帧失败 id=%s: %s", Long.valueOf(bVar.f80183a), str);
        m76303s();
        m76304t();
        m76306v();
        this.f80160e = null;
        this.f80157b.mo67395g(bVar.f80183a, str);
        m76295c0();
    }

    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final void m76278L(C14662q c14662q) {
        m76302r();
        switch (c14662q.f80198a) {
            case 129:
                this.f80159d = C14647b.m76250i(c14662q);
                m76305u();
                C15836a.m80952d("CameraFastSession").mo80956h("CAPABILITY: %s", this.f80159d);
                m76282P(true);
                break;
            case 130:
                m76285S(c14662q);
                break;
            case 131:
                m76289W(c14662q);
                break;
            case 132:
                m76284R(c14662q);
                break;
            case 133:
                m76288V(c14662q);
                break;
            case 134:
            case 135:
                m76286T(c14662q);
                break;
            case 136:
                C15836a.m80952d("CameraFastSession").mo80953a("LINK interval=%sms latency=%s timeout=%sms", Double.valueOf(((double) c14662q.f80202e) * 1.25d), Integer.valueOf(c14662q.f80203f), Long.valueOf(c14662q.f80204g * 10));
                break;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m76270C() {
        m76309z(new Runnable() { // from class: il.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f80143a.m76275I();
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public boolean m76271E() {
        return this.f80159d != null;
    }

    /* JADX INFO: renamed from: F */
    public final /* synthetic */ void m76272F(b bVar) {
        b bVar2 = this.f80160e;
        if (bVar2 != null && bVar2.f80183a == bVar.f80183a && bVar2.f80195m) {
            m76268A("ACCEPTED 超时");
        }
    }

    /* JADX INFO: renamed from: G */
    public final /* synthetic */ void m76273G() {
        this.f80167l = null;
        m76295c0();
    }

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ void m76274H(b bVar) {
        b bVar2 = this.f80160e;
        if (bVar2 == null || bVar2.f80183a != bVar.f80183a || bVar2.f80192j > 0) {
            return;
        }
        m76268A("CREDIT 等待超时");
    }

    /* JADX INFO: renamed from: I */
    public final /* synthetic */ void m76275I() {
        if (this.f80159d != null) {
            m76282P(true);
        } else {
            this.f80170o = 0;
            m76297e0();
        }
    }

    /* JADX INFO: renamed from: J */
    public final /* synthetic */ void m76276J(byte[] bArr) {
        if (this.f80159d == null || this.f80178w) {
            return;
        }
        if (!C14647b.m76252k(bArr)) {
            C15836a.m80952d("CameraFastSession").mo80959n("丢弃非法 JPEG，长度=%s", Integer.valueOf(bArr == null ? -1 : bArr.length));
        } else if (bArr.length > this.f80159d.f80130a) {
            C15836a.m80952d("CameraFastSession").mo80959n("JPEG 超过设备缓冲上限，丢弃: %s", Integer.valueOf(bArr.length));
        } else {
            this.f80161f = bArr;
            m76295c0();
        }
    }

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ void m76277K() {
        this.f80159d = null;
        m76307x();
    }

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ void m76279M(boolean z10) {
        C15836a.m80952d("CameraFastSession").mo80956h("FD05 订阅结果: %s", Boolean.valueOf(z10));
        this.f80157b.mo67391b(z10);
    }

    /* JADX INFO: renamed from: N */
    public final /* synthetic */ void m76280N() {
        if (this.f80177v && this.f80159d == null) {
            m76297e0();
        } else {
            m76295c0();
        }
    }

    /* JADX INFO: renamed from: O */
    public final /* synthetic */ void m76281O() {
        if (this.f80159d == null) {
            if (this.f80170o < 2) {
                C15836a.m80952d("CameraFastSession").mo80959n("HELLO 超时，重试", new Object[0]);
                m76297e0();
            } else {
                C15836a.m80952d("CameraFastSession").mo80954b("HELLO 两次均无 CAPABILITY，握手失败", new Object[0]);
                m76282P(false);
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m76282P(boolean z10) {
        String str;
        C14646a c14646a = this.f80159d;
        C15836a.b bVarM80952d = C15836a.m80952d("CameraFastSession");
        Boolean boolValueOf = Boolean.valueOf(z10);
        if (c14646a != null) {
            str = ", " + c14646a;
        } else {
            str = "";
        }
        bVarM80952d.mo80956h("握手结果: %s%s", boolValueOf, str);
        this.f80157b.mo67392c(z10, c14646a);
    }

    /* JADX INFO: renamed from: Q */
    public void m76283Q(final byte[] bArr) {
        m76309z(new Runnable() { // from class: il.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f80144a.m76276J(bArr);
            }
        });
    }

    /* JADX INFO: renamed from: R */
    public final void m76284R(C14662q c14662q) {
        b bVar = this.f80160e;
        if (bVar == null || c14662q.f80201d != bVar.f80183a) {
            return;
        }
        m76303s();
        this.f80176u++;
        this.f80169n = 0;
        m76306v();
        bVar.f80197o = c14662q.f80204g;
        this.f80162g.put(Long.valueOf(c14662q.f80201d), new a(bVar.f80184b.length, c14662q.f80204g));
        C15836a.m80952d("CameraFastSession").mo80956h("ACCEPTED id=%s bytes=%s deviceRx=%sms host=%sms nack=%s", Long.valueOf(c14662q.f80201d), Integer.valueOf(bVar.f80184b.length), Long.valueOf(c14662q.f80204g), Long.valueOf(System.currentTimeMillis() - bVar.f80189g), Integer.valueOf(bVar.f80193k));
        this.f80160e = null;
        m76295c0();
    }

    /* JADX INFO: renamed from: S */
    public final void m76285S(C14662q c14662q) {
        b bVar = this.f80160e;
        if (bVar == null || c14662q.f80201d != bVar.f80183a) {
            return;
        }
        this.f80174s++;
        if (bVar.f80196n && c14662q.f80204g == 0) {
            bVar.f80196n = false;
            return;
        }
        int i10 = c14662q.f80202e;
        if (i10 > 0) {
            bVar.f80192j += i10;
        }
        this.f80173r = bVar.f80192j;
        m76304t();
        m76295c0();
    }

    /* JADX INFO: renamed from: T */
    public final void m76286T(C14662q c14662q) {
        b bVar;
        C15836a.m80952d("CameraFastSession").mo80954b("设备 %s id=%s error=%s state=%s", c14662q.f80198a == 134 ? "BUSY" : "ERROR", Long.valueOf(c14662q.f80201d), C14662q.m76310a(c14662q.f80200c), Integer.valueOf(c14662q.f80199b));
        if ((c14662q.f80200c == 14 && this.f80178w) || (bVar = this.f80160e) == null || c14662q.f80201d != bVar.f80183a) {
            return;
        }
        m76268A("设备错误 " + C14662q.m76310a(c14662q.f80200c));
    }

    /* JADX INFO: renamed from: U */
    public void m76287U() {
        m76309z(new Runnable() { // from class: il.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f80146a.m76277K();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0078  */
    /* JADX INFO: renamed from: V */
    public final void m76288V(C14662q c14662q) {
        double d10;
        a aVarRemove = this.f80162g.remove(Long.valueOf(c14662q.f80201d));
        if (c14662q.f80202e != 0) {
            C15836a.m80952d("CameraFastSession").mo80959n("DISPLAYED 显示失败 id=%s result=%s", Long.valueOf(c14662q.f80201d), Integer.valueOf(c14662q.f80202e));
            this.f80157b.mo67395g(c14662q.f80201d, "display result=" + c14662q.f80202e);
            m76295c0();
            return;
        }
        this.f80179x++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f80180y < 0) {
            this.f80180y = jCurrentTimeMillis;
        }
        int i10 = this.f80179x;
        if (i10 >= 2) {
            long j10 = this.f80180y;
            if (jCurrentTimeMillis > j10) {
                d10 = (((double) i10) * 1000.0d) / (jCurrentTimeMillis - j10);
            } else {
                d10 = 0.0d;
            }
        } else {
            d10 = 0.0d;
        }
        double d11 = d10;
        int i11 = aVarRemove != null ? aVarRemove.f80181a : c14662q.f80203f;
        long j11 = aVarRemove != null ? aVarRemove.f80182b : -1L;
        C15836a.m80952d("CameraFastSession").mo80956h("DISPLAYED id=%s displayMs=%sms fps=%s", Long.valueOf(c14662q.f80201d), Long.valueOf(c14662q.f80204g), Double.valueOf(d11));
        this.f80157b.mo67396j(c14662q.f80201d, i11, j11, c14662q.f80204g, d11);
        m76295c0();
    }

    /* JADX INFO: renamed from: W */
    public final void m76289W(C14662q c14662q) {
        b bVar = this.f80160e;
        if (bVar == null || c14662q.f80201d != bVar.f80183a) {
            return;
        }
        bVar.f80193k++;
        this.f80175t++;
        if (bVar.f80193k > 2) {
            m76268A("NACK 超过 2 次，error=" + C14662q.m76310a(c14662q.f80200c));
        } else {
            bVar.f80190h = c14662q.f80202e;
            bVar.f80191i = (int) c14662q.f80204g;
            bVar.f80192j++;
            C15836a.m80952d("CameraFastSession").mo80959n("NACK id=%s 期望 seq=%s offset=%s retry=%s", Long.valueOf(c14662q.f80201d), Integer.valueOf(bVar.f80190h), Integer.valueOf(bVar.f80191i), Integer.valueOf(bVar.f80193k));
            m76304t();
            m76295c0();
        }
    }

    /* JADX INFO: renamed from: X */
    public void m76290X(byte[] bArr) {
        final C14662q c14662qM76251j = C14647b.m76251j(bArr);
        if (c14662qM76251j == null) {
            C15836a.m80952d("CameraFastSession").mo80959n("FD05 通知解析失败，长度=%s hex=%s", Integer.valueOf(bArr == null ? -1 : bArr.length), m76253D(bArr));
        } else {
            m76309z(new Runnable() { // from class: il.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80139a.m76278L(c14662qM76251j);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m76291Y(final boolean z10) {
        m76309z(new Runnable() { // from class: il.i
            @Override // java.lang.Runnable
            public final void run() {
                this.f80148a.m76279M(z10);
            }
        });
    }

    /* JADX INFO: renamed from: Z */
    public final void m76292Z() {
        this.f80168m = null;
        b bVar = this.f80160e;
        if (bVar == null || this.f80178w) {
            return;
        }
        this.f80169n++;
        C15836a.m80952d("CameraFastSession").mo80954b("帧停滞看门狗触发 id=%s seq=%s offset=%s/%s，第 %s 次恢复", Long.valueOf(bVar.f80183a), Integer.valueOf(bVar.f80190h), Integer.valueOf(bVar.f80191i), Integer.valueOf(bVar.f80184b.length), Integer.valueOf(this.f80169n));
        if (this.f80169n > 3) {
            C15836a.m80952d("CameraFastSession").mo80954b("连续 %s 次停滞未恢复，放弃会话", 3);
            this.f80160e = null;
            m76307x();
            this.f80159d = null;
            m76282P(false);
            return;
        }
        int iMo67400b = this.f80156a.mo67400b(C14647b.m76242a());
        for (int i10 = 0; iMo67400b == 1 && i10 < 5; i10++) {
            try {
                Thread.sleep(10L);
                iMo67400b = this.f80156a.mo67400b(C14647b.m76242a());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        C15836a.m80952d("CameraFastSession").mo80959n("停滞恢复：ABORT 发送%s，重新握手", iMo67400b == 0 ? "成功" : "失败 result=" + iMo67400b);
        m76307x();
        this.f80159d = null;
        this.f80170o = 0;
        m76297e0();
    }

    /* JADX INFO: renamed from: a0 */
    public void m76293a0() {
        m76309z(new Runnable() { // from class: il.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f80150a.m76280N();
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public final void m76294b0() {
        if (this.f80161f != null && this.f80162g.size() < 2) {
            if (this.f80161f.length <= 20480 || this.f80162g.isEmpty()) {
                byte[] bArr = this.f80161f;
                this.f80161f = null;
                long j10 = this.f80163h + 1;
                this.f80163h = j10;
                if (j10 == 0 || j10 > 4294967295L) {
                    this.f80163h = 1L;
                }
                long j11 = this.f80163h;
                long jM76244c = C14647b.m76244c(bArr);
                C14646a c14646a = this.f80159d;
                int iMin = Math.min(c14646a.f80131b, this.f80156a.mo67399a());
                int iMin2 = Math.min(c14646a.f80132c, iMin - 23);
                if (iMin2 <= 0) {
                    C15836a.m80952d("CameraFastSession").mo80954b("无有效 DATA 载荷，mtu=%s capPayload=%s", Integer.valueOf(iMin), Integer.valueOf(c14646a.f80132c));
                    this.f80157b.mo67395g(j11, "no valid payload");
                    return;
                }
                int iMin3 = c14646a.f80134e ? Math.min(bArr.length, iMin - 29) : 0;
                b bVar = new b(j11, bArr, jM76244c, iMin3, iMin2, iMin3 > 0 && c14646a.f80135f);
                if (c14646a.f80133d) {
                    bVar.f80192j = Math.min(64 - (iMin3 > 0 ? 1 : 0), ((iMin3 > 0 ? 1 : 0) + m76267w(bArr.length - iMin3, iMin2)) - (iMin3 > 0 ? 1 : 0));
                    bVar.f80196n = true;
                }
                this.f80160e = bVar;
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    public final void m76295c0() {
        if (this.f80159d == null || this.f80178w) {
            return;
        }
        if (this.f80160e == null) {
            m76294b0();
            if (this.f80160e == null) {
                return;
            }
        }
        b bVar = this.f80160e;
        if (!bVar.f80194l) {
            int iMo67400b = this.f80156a.mo67400b(C14647b.m76246e(bVar.f80183a, bVar.f80184b, bVar.f80185c, bVar.f80186d));
            if (iMo67400b == 0) {
                bVar.f80194l = true;
                C15836a.m80952d("CameraFastSession").mo80953a("FRAME_BEGIN id=%s len=%s inline=%s payload=%s fastBegin=%s autoEnd=%s", Long.valueOf(bVar.f80183a), Integer.valueOf(bVar.f80184b.length), Integer.valueOf(bVar.f80186d), Integer.valueOf(bVar.f80187e), Boolean.valueOf(this.f80159d.f80133d), Boolean.valueOf(bVar.f80188f));
                m76302r();
                return;
            } else if (iMo67400b == 2) {
                m76268A("FRAME_BEGIN 写入致命错误");
                return;
            } else {
                this.f80171p++;
                m76300p();
                return;
            }
        }
        if (bVar.f80191i >= bVar.f80184b.length) {
            if (bVar.f80195m) {
                return;
            }
            if (bVar.f80188f) {
                bVar.f80195m = true;
                m76299o(bVar);
                m76302r();
                return;
            }
            int iMo67400b2 = this.f80156a.mo67400b(C14647b.m76247f(bVar.f80183a));
            if (iMo67400b2 == 0) {
                bVar.f80195m = true;
                m76299o(bVar);
                m76302r();
                return;
            } else if (iMo67400b2 == 2) {
                m76268A("FRAME_END 写入致命错误");
                return;
            } else {
                m76300p();
                return;
            }
        }
        if (bVar.f80192j <= 0) {
            m76301q(bVar);
            return;
        }
        m76304t();
        int iMin = Math.min(bVar.f80187e, bVar.f80184b.length - bVar.f80191i);
        int iMo67400b3 = this.f80156a.mo67400b(C14647b.m76245d(bVar.f80190h, bVar.f80191i, bVar.f80184b, iMin));
        if (iMo67400b3 != 0) {
            if (iMo67400b3 == 1) {
                m76300p();
                return;
            } else {
                m76268A("DATA 写入致命错误");
                return;
            }
        }
        bVar.f80192j--;
        bVar.f80190h++;
        bVar.f80191i += iMin;
        this.f80172q++;
        this.f80173r = bVar.f80192j;
        m76302r();
    }

    /* JADX INFO: renamed from: d0 */
    public final ScheduledFuture<?> m76296d0(Runnable runnable, long j10) {
        if (this.f80158c.isShutdown()) {
            return null;
        }
        return this.f80158c.schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m76297e0() {
        this.f80170o++;
        C15836a.m80952d("CameraFastSession").mo80953a("发送 HELLO（第 %s 次）", Integer.valueOf(this.f80170o));
        int iMo67400b = this.f80156a.mo67400b(C14647b.m76249h());
        if (iMo67400b == 1) {
            this.f80177v = true;
            return;
        }
        this.f80177v = false;
        if (iMo67400b == 2) {
            m76282P(false);
        } else {
            this.f80164i = m76296d0(new Runnable() { // from class: il.o
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80155a.m76281O();
                }
            }, 800L);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m76298n() {
        this.f80178w = true;
        int iMo67400b = this.f80156a.mo67400b(C14647b.m76242a());
        for (int i10 = 0; iMo67400b == 1 && i10 < 5; i10++) {
            try {
                Thread.sleep(10L);
                iMo67400b = this.f80156a.mo67400b(C14647b.m76242a());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        C15836a.m80952d("CameraFastSession").mo80956h("ABORT 发送%s", iMo67400b == 0 ? "成功" : "失败 result=" + iMo67400b);
        m76309z(new Runnable() { // from class: il.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f80147a.m76307x();
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final void m76299o(final b bVar) {
        m76303s();
        this.f80165j = m76296d0(new Runnable() { // from class: il.l
            @Override // java.lang.Runnable
            public final void run() {
                this.f80151a.m76272F(bVar);
            }
        }, 3000L);
    }

    /* JADX INFO: renamed from: p */
    public final void m76300p() {
        ScheduledFuture<?> scheduledFuture = this.f80167l;
        if (scheduledFuture == null || scheduledFuture.isDone()) {
            this.f80167l = m76296d0(new Runnable() { // from class: il.m
                @Override // java.lang.Runnable
                public final void run() {
                    this.f80153a.m76273G();
                }
            }, 30L);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m76301q(final b bVar) {
        if (this.f80166k != null) {
            return;
        }
        this.f80166k = m76296d0(new Runnable() { // from class: il.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f80141a.m76274H(bVar);
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: r */
    public final void m76302r() {
        if (this.f80160e == null || this.f80178w) {
            return;
        }
        m76306v();
        this.f80168m = m76296d0(new Runnable() { // from class: il.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f80154a.m76292Z();
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: s */
    public final void m76303s() {
        ScheduledFuture<?> scheduledFuture = this.f80165j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f80165j = null;
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m76304t() {
        ScheduledFuture<?> scheduledFuture = this.f80166k;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f80166k = null;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m76305u() {
        ScheduledFuture<?> scheduledFuture = this.f80164i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f80164i = null;
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m76306v() {
        ScheduledFuture<?> scheduledFuture = this.f80168m;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f80168m = null;
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m76307x() {
        this.f80160e = null;
        this.f80161f = null;
        this.f80162g.clear();
        m76305u();
        m76303s();
        m76304t();
        m76306v();
        ScheduledFuture<?> scheduledFuture = this.f80167l;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.f80167l = null;
        }
    }

    /* JADX INFO: renamed from: y */
    public void m76308y() {
        this.f80158c.shutdownNow();
    }

    /* JADX INFO: renamed from: z */
    public final void m76309z(Runnable runnable) {
        if (this.f80158c.isShutdown()) {
            return;
        }
        this.f80158c.execute(runnable);
    }
}
