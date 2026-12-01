package p771z2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import com.baidu.platform.comapi.map.NodeType;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import kg.AbstractC15379l1;
import kg.AbstractC15407z;
import p004a3.InterfaceC0122z;
import p025b3.C1486h;
import p025b3.C1501o0;
import p025b3.InterfaceC1496m;
import p273d3.AbstractC12952a0;
import p273d3.C12987s;
import p321f3.C13499a0;
import p321f3.C13556x;
import p321f3.InterfaceC13505c0;
import p567q2.AbstractC17569k0;
import p567q2.C17555d0;
import p567q2.C17557e0;
import p567q2.C17562h;
import p567q2.C17577o0;
import p567q2.C17587t0;
import p567q2.C17590w;
import p567q2.InterfaceC17561g0;
import p631t2.C18598a;
import p631t2.C18600b;
import p631t2.C18601b0;
import p631t2.C18643w0;
import p671v2.C19178b0;
import p671v2.C19194r;
import p671v2.C19196t;
import p671v2.C19197u;
import p671v2.C19198v;
import p745y2.C20434j;
import p745y2.C20471p0;

/* JADX INFO: renamed from: z2.w3 */
/* JADX INFO: loaded from: classes.dex */
public final class C21052w3 implements InterfaceC20943b, InterfaceC21057x3.a {

    /* JADX INFO: renamed from: A */
    public int f102346A;

    /* JADX INFO: renamed from: B */
    public boolean f102347B;

    /* JADX INFO: renamed from: a */
    public final Context f102348a;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21057x3 f102350c;

    /* JADX INFO: renamed from: d */
    public final PlaybackSession f102351d;

    /* JADX INFO: renamed from: j */
    public String f102357j;

    /* JADX INFO: renamed from: k */
    public PlaybackMetrics.Builder f102358k;

    /* JADX INFO: renamed from: l */
    public int f102359l;

    /* JADX INFO: renamed from: o */
    public C17557e0 f102362o;

    /* JADX INFO: renamed from: p */
    public b f102363p;

    /* JADX INFO: renamed from: q */
    public b f102364q;

    /* JADX INFO: renamed from: r */
    public b f102365r;

    /* JADX INFO: renamed from: s */
    public C1072a f102366s;

    /* JADX INFO: renamed from: t */
    public C1072a f102367t;

    /* JADX INFO: renamed from: u */
    public C1072a f102368u;

    /* JADX INFO: renamed from: v */
    public boolean f102369v;

    /* JADX INFO: renamed from: w */
    public int f102370w;

    /* JADX INFO: renamed from: x */
    public boolean f102371x;

    /* JADX INFO: renamed from: y */
    public int f102372y;

    /* JADX INFO: renamed from: z */
    public int f102373z;

    /* JADX INFO: renamed from: b */
    public final Executor f102349b = C18600b.m90022a();

    /* JADX INFO: renamed from: f */
    public final AbstractC17569k0.c f102353f = new AbstractC17569k0.c();

    /* JADX INFO: renamed from: g */
    public final AbstractC17569k0.b f102354g = new AbstractC17569k0.b();

    /* JADX INFO: renamed from: i */
    public final HashMap<String, Long> f102356i = new HashMap<>();

    /* JADX INFO: renamed from: h */
    public final HashMap<String, Long> f102355h = new HashMap<>();

    /* JADX INFO: renamed from: e */
    public final long f102352e = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: m */
    public int f102360m = 0;

    /* JADX INFO: renamed from: n */
    public int f102361n = 0;

    /* JADX INFO: renamed from: z2.w3$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f102374a;

        /* JADX INFO: renamed from: b */
        public final int f102375b;

        public a(int i10, int i11) {
            this.f102374a = i10;
            this.f102375b = i11;
        }
    }

    /* JADX INFO: renamed from: z2.w3$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C1072a f102376a;

        /* JADX INFO: renamed from: b */
        public final int f102377b;

        /* JADX INFO: renamed from: c */
        public final String f102378c;

        public b(C1072a c1072a, int i10, String str) {
            this.f102376a = c1072a;
            this.f102377b = i10;
            this.f102378c = str;
        }
    }

    public C21052w3(Context context, PlaybackSession playbackSession) {
        this.f102348a = context.getApplicationContext();
        this.f102351d = playbackSession;
        C21015p1 c21015p1 = new C21015p1();
        this.f102350c = c21015p1;
        c21015p1.mo98343e(this);
    }

    /* JADX INFO: renamed from: A0 */
    public static C21052w3 m98380A0(Context context) {
        MediaMetricsManager mediaMetricsManagerM98243a = C21002m3.m98243a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM98243a == null) {
            return null;
        }
        return new C21052w3(context, mediaMetricsManagerM98243a.createPlaybackSession());
    }

    @SuppressLint({"SwitchIntDef"})
    /* JADX INFO: renamed from: C0 */
    public static int m98381C0(int i10) {
        switch (C18643w0.m90390U(i10)) {
            case NodeType.E_TRAFFIC_UGC /* 6002 */:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public static DrmInitData m98382D0(AbstractC15407z<C17577o0.a> abstractC15407z) {
        DrmInitData drmInitData;
        AbstractC15379l1<C17577o0.a> it = abstractC15407z.iterator();
        while (it.hasNext()) {
            C17577o0.a next = it.next();
            for (int i10 = 0; i10 < next.f89693a; i10++) {
                if (next.m85827d(i10) && (drmInitData = next.m85824a(i10).f4708s) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public static int m98383E0(DrmInitData drmInitData) {
        for (int i10 = 0; i10 < drmInitData.schemeDataCount; i10++) {
            UUID uuid = drmInitData.get(i10).uuid;
            if (uuid.equals(C17562h.f89474d)) {
                return 3;
            }
            if (uuid.equals(C17562h.f89475e)) {
                return 2;
            }
            if (uuid.equals(C17562h.f89473c)) {
                return 6;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: F0 */
    public static a m98384F0(C17557e0 c17557e0, Context context, boolean z10) {
        int i10;
        boolean z11;
        if (c17557e0.f89436a == 1001) {
            return new a(20, 0);
        }
        if (c17557e0 instanceof C20471p0) {
            C20471p0 c20471p0 = (C20471p0) c17557e0;
            z11 = c20471p0.f100844j == 1;
            i10 = c20471p0.f100848n;
        } else {
            i10 = 0;
            z11 = false;
        }
        Throwable th2 = (Throwable) C18598a.m90016e(c17557e0.getCause());
        if (!(th2 instanceof IOException)) {
            if (z11 && (i10 == 0 || i10 == 1)) {
                return new a(35, 0);
            }
            if (z11 && i10 == 3) {
                return new a(15, 0);
            }
            if (z11 && i10 == 2) {
                return new a(23, 0);
            }
            if (th2 instanceof AbstractC12952a0.c) {
                return new a(13, C18643w0.m90392V(((AbstractC12952a0.c) th2).f73360d));
            }
            if (th2 instanceof C12987s) {
                return new a(14, ((C12987s) th2).f73451c);
            }
            if (th2 instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th2 instanceof InterfaceC0122z.c) {
                return new a(17, ((InterfaceC0122z.c) th2).f484a);
            }
            if (th2 instanceof InterfaceC0122z.f) {
                return new a(18, ((InterfaceC0122z.f) th2).f489a);
            }
            if (!(th2 instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th2).getErrorCode();
            return new a(m98381C0(errorCode), errorCode);
        }
        if (th2 instanceof C19198v) {
            return new a(5, ((C19198v) th2).f97090d);
        }
        if ((th2 instanceof C19197u) || (th2 instanceof C17555d0)) {
            return new a(z10 ? 10 : 11, 0);
        }
        boolean z12 = th2 instanceof C19196t;
        if (z12 || (th2 instanceof C19178b0.a)) {
            if (C18601b0.m90027e(context).m90030g() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th2.getCause();
            if (cause instanceof UnknownHostException) {
                return new a(6, 0);
            }
            if (cause instanceof SocketTimeoutException) {
                return new a(7, 0);
            }
            return (z12 && ((C19196t) th2).f97088c == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (c17557e0.f89436a == 1002) {
            return new a(21, 0);
        }
        if (!(th2 instanceof InterfaceC1496m.a)) {
            if (!(th2 instanceof C19194r.a) || !(th2.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) C18598a.m90016e(th2.getCause())).getCause();
            return ((cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th3 = (Throwable) C18598a.m90016e(th2.getCause());
        if (th3 instanceof MediaDrm.MediaDrmStateException) {
            int iM90392V = C18643w0.m90392V(((MediaDrm.MediaDrmStateException) th3).getDiagnosticInfo());
            return new a(m98381C0(iM90392V), iM90392V);
        }
        if (th3 instanceof MediaDrmResetException) {
            return new a(27, 0);
        }
        if (th3 instanceof NotProvisionedException) {
            return new a(24, 0);
        }
        if (th3 instanceof DeniedByServerException) {
            return new a(29, 0);
        }
        if (th3 instanceof C1501o0) {
            return new a(23, 0);
        }
        return th3 instanceof C1486h.e ? new a(28, 0) : new a(30, 0);
    }

    /* JADX INFO: renamed from: G0 */
    public static Pair<String, String> m98385G0(String str) {
        String[] strArrM90404a1 = C18643w0.m90404a1(str, "-");
        return Pair.create(strArrM90404a1[0], strArrM90404a1.length >= 2 ? strArrM90404a1[1] : null);
    }

    /* JADX INFO: renamed from: I0 */
    public static int m98386I0(Context context) {
        switch (C18601b0.m90027e(context).m90030g()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    /* JADX INFO: renamed from: J0 */
    public static int m98387J0(C17590w c17590w) {
        C17590w.h hVar = c17590w.f89736b;
        if (hVar == null) {
            return 0;
        }
        int iM90445r0 = C18643w0.m90445r0(hVar.f89831a, hVar.f89832b);
        if (iM90445r0 == 0) {
            return 3;
        }
        if (iM90445r0 != 1) {
            return iM90445r0 != 2 ? 1 : 4;
        }
        return 5;
    }

    /* JADX INFO: renamed from: K0 */
    public static int m98388K0(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 1 : 4;
        }
        return 3;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m98394B0() {
        PlaybackMetrics.Builder builder = this.f102358k;
        if (builder != null && this.f102347B) {
            builder.setAudioUnderrunCount(this.f102346A);
            this.f102358k.setVideoFramesDropped(this.f102372y);
            this.f102358k.setVideoFramesPlayed(this.f102373z);
            Long l10 = this.f102355h.get(this.f102357j);
            this.f102358k.setNetworkTransferDurationMillis(l10 == null ? 0L : l10.longValue());
            Long l11 = this.f102356i.get(this.f102357j);
            this.f102358k.setNetworkBytesRead(l11 == null ? 0L : l11.longValue());
            this.f102358k.setStreamSource((l11 == null || l11.longValue() <= 0) ? 0 : 1);
            final PlaybackMetrics playbackMetricsBuild = this.f102358k.build();
            this.f102349b.execute(new Runnable() { // from class: z2.u3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f102333a.f102351d.reportPlaybackMetrics(playbackMetricsBuild);
                }
            });
        }
        this.f102358k = null;
        this.f102357j = null;
        this.f102346A = 0;
        this.f102372y = 0;
        this.f102373z = 0;
        this.f102366s = null;
        this.f102367t = null;
        this.f102368u = null;
        this.f102347B = false;
    }

    @Override // p771z2.InterfaceC21057x3.a
    /* JADX INFO: renamed from: E */
    public void mo98395E(InterfaceC20943b.a aVar, String str, String str2) {
    }

    /* JADX INFO: renamed from: H0 */
    public LogSessionId m98396H0() {
        return this.f102351d.getSessionId();
    }

    @Override // p771z2.InterfaceC20943b
    /* JADX INFO: renamed from: J */
    public void mo98156J(InterfaceC20943b.a aVar, C17587t0 c17587t0) {
        b bVar = this.f102363p;
        if (bVar != null) {
            C1072a c1072a = bVar.f102376a;
            if (c1072a.f4712w == -1) {
                this.f102363p = new b(c1072a.m5405b().m5453D0(c17587t0.f89717a).m5472h0(c17587t0.f89718b).m5454P(), bVar.f102377b, bVar.f102378c);
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final void m98397L0(InterfaceC20943b.b bVar) {
        for (int i10 = 0; i10 < bVar.m98219d(); i10++) {
            int iM98217b = bVar.m98217b(i10);
            InterfaceC20943b.a aVarM98218c = bVar.m98218c(iM98217b);
            if (iM98217b == 0) {
                this.f102350c.mo98342d(aVarM98218c);
            } else {
                InterfaceC21057x3 interfaceC21057x3 = this.f102350c;
                if (iM98217b == 11) {
                    interfaceC21057x3.mo98340b(aVarM98218c, this.f102359l);
                } else {
                    interfaceC21057x3.mo98345g(aVarM98218c);
                }
            }
        }
    }

    /* JADX INFO: renamed from: M0 */
    public final void m98398M0(long j10) {
        int iM98386I0 = m98386I0(this.f102348a);
        if (iM98386I0 != this.f102361n) {
            this.f102361n = iM98386I0;
            final NetworkEvent networkEventBuild = C20946b2.m98220a().setNetworkType(iM98386I0).setTimeSinceCreatedMillis(j10 - this.f102352e).build();
            this.f102349b.execute(new Runnable() { // from class: z2.s3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f102317a.f102351d.reportNetworkEvent(networkEventBuild);
                }
            });
        }
    }

    /* JADX INFO: renamed from: N0 */
    public final void m98399N0(long j10) {
        C17557e0 c17557e0 = this.f102362o;
        if (c17557e0 == null) {
            return;
        }
        a aVarM98384F0 = m98384F0(c17557e0, this.f102348a, this.f102370w == 4);
        final PlaybackErrorEvent playbackErrorEventBuild = C21056x2.m98414a().setTimeSinceCreatedMillis(j10 - this.f102352e).setErrorCode(aVarM98384F0.f102374a).setSubErrorCode(aVarM98384F0.f102375b).setException(c17557e0).build();
        this.f102349b.execute(new Runnable() { // from class: z2.t3
            @Override // java.lang.Runnable
            public final void run() {
                this.f102327a.f102351d.reportPlaybackErrorEvent(playbackErrorEventBuild);
            }
        });
        this.f102347B = true;
        this.f102362o = null;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m98400O0(InterfaceC17561g0 interfaceC17561g0, InterfaceC20943b.b bVar, long j10) {
        if (interfaceC17561g0.getPlaybackState() != 2) {
            this.f102369v = false;
        }
        if (interfaceC17561g0.mo85671d() == null) {
            this.f102371x = false;
        } else if (bVar.m98216a(10)) {
            this.f102371x = true;
        }
        int iM98408W0 = m98408W0(interfaceC17561g0);
        if (this.f102360m != iM98408W0) {
            this.f102360m = iM98408W0;
            this.f102347B = true;
            final PlaybackStateEvent playbackStateEventBuild = C20982i3.m98235a().setState(this.f102360m).setTimeSinceCreatedMillis(j10 - this.f102352e).build();
            this.f102349b.execute(new Runnable() { // from class: z2.v3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f102339a.f102351d.reportPlaybackStateEvent(playbackStateEventBuild);
                }
            });
        }
    }

    @Override // p771z2.InterfaceC20943b
    /* JADX INFO: renamed from: P */
    public void mo98162P(InterfaceC20943b.a aVar, C13556x c13556x, C13499a0 c13499a0, IOException iOException, boolean z10) {
        this.f102370w = c13499a0.f75563a;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m98401P0(InterfaceC17561g0 interfaceC17561g0, InterfaceC20943b.b bVar, long j10) {
        if (bVar.m98216a(2)) {
            C17577o0 c17577o0Mo85665B = interfaceC17561g0.mo85665B();
            boolean zM85823b = c17577o0Mo85665B.m85823b(2);
            boolean zM85823b2 = c17577o0Mo85665B.m85823b(1);
            boolean zM85823b3 = c17577o0Mo85665B.m85823b(3);
            if (zM85823b || zM85823b2 || zM85823b3) {
                if (!zM85823b) {
                    m98406U0(j10, null, 0);
                }
                if (!zM85823b2) {
                    m98402Q0(j10, null, 0);
                }
                if (!zM85823b3) {
                    m98404S0(j10, null, 0);
                }
            }
        }
        if (m98412z0(this.f102363p)) {
            b bVar2 = this.f102363p;
            C1072a c1072a = bVar2.f102376a;
            if (c1072a.f4712w != -1) {
                m98406U0(j10, c1072a, bVar2.f102377b);
                this.f102363p = null;
            }
        }
        if (m98412z0(this.f102364q)) {
            b bVar3 = this.f102364q;
            m98402Q0(j10, bVar3.f102376a, bVar3.f102377b);
            this.f102364q = null;
        }
        if (m98412z0(this.f102365r)) {
            b bVar4 = this.f102365r;
            m98404S0(j10, bVar4.f102376a, bVar4.f102377b);
            this.f102365r = null;
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m98402Q0(long j10, C1072a c1072a, int i10) {
        if (Objects.equals(this.f102367t, c1072a)) {
            return;
        }
        if (this.f102367t == null && i10 == 0) {
            i10 = 1;
        }
        this.f102367t = c1072a;
        m98407V0(0, j10, c1072a, i10);
    }

    /* JADX INFO: renamed from: R0 */
    public final void m98403R0(InterfaceC17561g0 interfaceC17561g0, InterfaceC20943b.b bVar) {
        DrmInitData drmInitDataM98382D0;
        if (bVar.m98216a(0)) {
            InterfaceC20943b.a aVarM98218c = bVar.m98218c(0);
            if (this.f102358k != null) {
                m98405T0(aVarM98218c.f102164b, aVarM98218c.f102166d);
            }
        }
        if (bVar.m98216a(2) && this.f102358k != null && (drmInitDataM98382D0 = m98382D0(interfaceC17561g0.mo85665B().m85822a())) != null) {
            C20976h2.m98232a(C18643w0.m90423h(this.f102358k)).setDrmType(m98383E0(drmInitDataM98382D0));
        }
        if (bVar.m98216a(1011)) {
            this.f102346A++;
        }
    }

    /* JADX INFO: renamed from: S0 */
    public final void m98404S0(long j10, C1072a c1072a, int i10) {
        if (Objects.equals(this.f102368u, c1072a)) {
            return;
        }
        if (this.f102368u == null && i10 == 0) {
            i10 = 1;
        }
        this.f102368u = c1072a;
        m98407V0(2, j10, c1072a, i10);
    }

    /* JADX INFO: renamed from: T0 */
    public final void m98405T0(AbstractC17569k0 abstractC17569k0, InterfaceC13505c0.b bVar) {
        int iMo72297b;
        PlaybackMetrics.Builder builder = this.f102358k;
        if (bVar == null || (iMo72297b = abstractC17569k0.mo72297b(bVar.f75577a)) == -1) {
            return;
        }
        abstractC17569k0.m85732f(iMo72297b, this.f102354g);
        abstractC17569k0.m85735n(this.f102354g.f89516c, this.f102353f);
        builder.setStreamType(m98387J0(this.f102353f.f89539c));
        AbstractC17569k0.c cVar = this.f102353f;
        if (cVar.f89549m != -9223372036854775807L && !cVar.f89547k && !cVar.f89545i && !cVar.m85763f()) {
            builder.setMediaDurationMillis(this.f102353f.m85761d());
        }
        builder.setPlaybackType(this.f102353f.m85763f() ? 2 : 1);
        this.f102347B = true;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m98406U0(long j10, C1072a c1072a, int i10) {
        if (Objects.equals(this.f102366s, c1072a)) {
            return;
        }
        if (this.f102366s == null && i10 == 0) {
            i10 = 1;
        }
        this.f102366s = c1072a;
        m98407V0(1, j10, c1072a, i10);
    }

    /* JADX INFO: renamed from: V0 */
    public final void m98407V0(int i10, long j10, C1072a c1072a, int i11) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = C21020q1.m98365a(i10).setTimeSinceCreatedMillis(j10 - this.f102352e);
        if (c1072a != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(m98388K0(i11));
            String str = c1072a.f4703n;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c1072a.f4704o;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c1072a.f4700k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = c1072a.f4699j;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = c1072a.f4711v;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = c1072a.f4712w;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = c1072a.f4679G;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = c1072a.f4680H;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = c1072a.f4693d;
            if (str4 != null) {
                Pair<String, String> pairM98385G0 = m98385G0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairM98385G0.first);
                Object obj = pairM98385G0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f10 = c1072a.f4715z;
            if (f10 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f10);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f102347B = true;
        final TrackChangeEvent trackChangeEventBuild = timeSinceCreatedMillis.build();
        this.f102349b.execute(new Runnable() { // from class: z2.r3
            @Override // java.lang.Runnable
            public final void run() {
                this.f102313a.f102351d.reportTrackChangeEvent(trackChangeEventBuild);
            }
        });
    }

    /* JADX INFO: renamed from: W0 */
    public final int m98408W0(InterfaceC17561g0 interfaceC17561g0) {
        int playbackState = interfaceC17561g0.getPlaybackState();
        if (this.f102369v) {
            return 5;
        }
        if (this.f102371x) {
            return 13;
        }
        if (playbackState == 4) {
            return 11;
        }
        if (playbackState == 2) {
            int i10 = this.f102360m;
            if (i10 == 0 || i10 == 2 || i10 == 12) {
                return 2;
            }
            if (interfaceC17561g0.mo85677n()) {
                return interfaceC17561g0.mo85675l() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (playbackState == 3) {
            if (interfaceC17561g0.mo85677n()) {
                return interfaceC17561g0.mo85675l() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (playbackState != 1 || this.f102360m == 0) {
            return this.f102360m;
        }
        return 12;
    }

    @Override // p771z2.InterfaceC21057x3.a
    /* JADX INFO: renamed from: a */
    public void mo98409a(InterfaceC20943b.a aVar, String str, boolean z10) {
        InterfaceC13505c0.b bVar = aVar.f102166d;
        if ((bVar == null || !bVar.m72295b()) && str.equals(this.f102357j)) {
            m98394B0();
        }
        this.f102355h.remove(str);
        this.f102356i.remove(str);
    }

    @Override // p771z2.InterfaceC20943b
    /* JADX INFO: renamed from: b */
    public void mo98174b(InterfaceC20943b.a aVar, InterfaceC17561g0.e eVar, InterfaceC17561g0.e eVar2, int i10) {
        if (i10 == 1) {
            this.f102369v = true;
        }
        this.f102359l = i10;
    }

    @Override // p771z2.InterfaceC20943b
    /* JADX INFO: renamed from: c0 */
    public void mo98177c0(InterfaceC20943b.a aVar, C20434j c20434j) {
        this.f102372y += c20434j.f100695g;
        this.f102373z += c20434j.f100693e;
    }

    @Override // p771z2.InterfaceC20943b
    /* JADX INFO: renamed from: d */
    public void mo98178d(InterfaceC20943b.a aVar, int i10, long j10, long j11) {
        InterfaceC13505c0.b bVar = aVar.f102166d;
        if (bVar != null) {
            String strMo98341c = this.f102350c.mo98341c(aVar.f102164b, (InterfaceC13505c0.b) C18598a.m90016e(bVar));
            Long l10 = this.f102356i.get(strMo98341c);
            Long l11 = this.f102355h.get(strMo98341c);
            this.f102356i.put(strMo98341c, Long.valueOf((l10 == null ? 0L : l10.longValue()) + j10));
            this.f102355h.put(strMo98341c, Long.valueOf((l11 != null ? l11.longValue() : 0L) + ((long) i10)));
        }
    }

    @Override // p771z2.InterfaceC20943b
    /* JADX INFO: renamed from: d0 */
    public void mo98179d0(InterfaceC20943b.a aVar, C13499a0 c13499a0) {
        if (aVar.f102166d == null) {
            return;
        }
        b bVar = new b((C1072a) C18598a.m90016e(c13499a0.f75565c), c13499a0.f75566d, this.f102350c.mo98341c(aVar.f102164b, (InterfaceC13505c0.b) C18598a.m90016e(aVar.f102166d)));
        int i10 = c13499a0.f75564b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f102364q = bVar;
                return;
            } else if (i10 != 2) {
                if (i10 != 3) {
                    return;
                }
                this.f102365r = bVar;
                return;
            }
        }
        this.f102363p = bVar;
    }

    @Override // p771z2.InterfaceC20943b
    /* JADX INFO: renamed from: g0 */
    public void mo98185g0(InterfaceC20943b.a aVar, C17557e0 c17557e0) {
        this.f102362o = c17557e0;
    }

    @Override // p771z2.InterfaceC21057x3.a
    /* JADX INFO: renamed from: i */
    public void mo98410i(InterfaceC20943b.a aVar, String str) {
    }

    @Override // p771z2.InterfaceC20943b
    /* JADX INFO: renamed from: t0 */
    public void mo98210t0(InterfaceC17561g0 interfaceC17561g0, InterfaceC20943b.b bVar) {
        if (bVar.m98219d() == 0) {
            return;
        }
        m98397L0(bVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m98403R0(interfaceC17561g0, bVar);
        m98399N0(jElapsedRealtime);
        m98401P0(interfaceC17561g0, bVar, jElapsedRealtime);
        m98398M0(jElapsedRealtime);
        m98400O0(interfaceC17561g0, bVar, jElapsedRealtime);
        if (bVar.m98216a(1028)) {
            this.f102350c.mo98344f(bVar.m98218c(1028));
        }
    }

    @Override // p771z2.InterfaceC21057x3.a
    /* JADX INFO: renamed from: v */
    public void mo98411v(InterfaceC20943b.a aVar, String str) {
        InterfaceC13505c0.b bVar = aVar.f102166d;
        if (bVar == null || !bVar.m72295b()) {
            m98394B0();
            this.f102357j = str;
            this.f102358k = C21001m2.m98242a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.8.0");
            m98405T0(aVar.f102164b, aVar.f102166d);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m98412z0(b bVar) {
        return bVar != null && bVar.f102378c.equals(this.f102350c.mo98339a());
    }
}
