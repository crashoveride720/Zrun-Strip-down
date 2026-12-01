package p428k3;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.C1072a;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import com.baidu.entity.p068pb.PoiResult;
import com.baidu.navisdk.p159ui.routeguide.model.RGLaneInfoModel;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.baidu.platform.comapi.map.NodeType;
import com.p259uc.crashsdk.export.ExitType;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.umeng.analytics.pro.C11759a0;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;
import kg.AbstractC15407z;
import okhttp3.internal.p524ws.WebSocketProtocol;
import p273d3.AbstractC12952a0;
import p273d3.C12980o0;
import p273d3.C12987s;
import p273d3.C12988t;
import p273d3.InterfaceC12960e0;
import p273d3.InterfaceC12983q;
import p321f3.InterfaceC13505c0;
import p518og.C16853q;
import p567q2.AbstractC17569k0;
import p567q2.C17549a0;
import p567q2.C17587t0;
import p567q2.InterfaceC17574n;
import p567q2.InterfaceC17583r0;
import p614rp.C18248r0;
import p631t2.C18598a;
import p631t2.C18617j0;
import p631t2.C18633r0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.C18647z;
import p692w2.C19652f;
import p745y2.C20391b4;
import p745y2.C20434j;
import p745y2.C20440k;
import p745y2.C20471p0;
import p745y2.C20507v2;
import p745y2.InterfaceC20513w3;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: k3.k */
/* JADX INFO: loaded from: classes.dex */
public class C15211k extends AbstractC12952a0 implements C15226w.b {

    /* JADX INFO: renamed from: P1 */
    public static final int[] f82080P1 = {ScreenUtil.DEFAULT_HEIGHT, FeatureCodes.ADVANCE_BEAUTY, 1440, 1280, 960, 854, ScreenUtil.SCREEN_SIZE_Y_LARGE, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 480};

    /* JADX INFO: renamed from: Q1 */
    public static boolean f82081Q1;

    /* JADX INFO: renamed from: R1 */
    public static boolean f82082R1;

    /* JADX INFO: renamed from: A1 */
    public boolean f82083A1;

    /* JADX INFO: renamed from: B1 */
    public long f82084B1;

    /* JADX INFO: renamed from: C1 */
    public int f82085C1;

    /* JADX INFO: renamed from: D1 */
    public long f82086D1;

    /* JADX INFO: renamed from: E1 */
    public C17587t0 f82087E1;

    /* JADX INFO: renamed from: F1 */
    public C17587t0 f82088F1;

    /* JADX INFO: renamed from: G1 */
    public int f82089G1;

    /* JADX INFO: renamed from: H1 */
    public boolean f82090H1;

    /* JADX INFO: renamed from: I1 */
    public int f82091I1;

    /* JADX INFO: renamed from: J0 */
    public final Context f82092J0;

    /* JADX INFO: renamed from: J1 */
    public f f82093J1;

    /* JADX INFO: renamed from: K0 */
    public final boolean f82094K0;

    /* JADX INFO: renamed from: K1 */
    public InterfaceC15225v f82095K1;

    /* JADX INFO: renamed from: L0 */
    public final InterfaceC15214l0.a f82096L0;

    /* JADX INFO: renamed from: L1 */
    public long f82097L1;

    /* JADX INFO: renamed from: M0 */
    public final int f82098M0;

    /* JADX INFO: renamed from: M1 */
    public long f82099M1;

    /* JADX INFO: renamed from: N0 */
    public final boolean f82100N0;

    /* JADX INFO: renamed from: N1 */
    public boolean f82101N1;

    /* JADX INFO: renamed from: O0 */
    public final C15226w f82102O0;

    /* JADX INFO: renamed from: O1 */
    public int f82103O1;

    /* JADX INFO: renamed from: P0 */
    public final C15226w.a f82104P0;

    /* JADX INFO: renamed from: Q0 */
    public final C15191a f82105Q0;

    /* JADX INFO: renamed from: R0 */
    public final long f82106R0;

    /* JADX INFO: renamed from: S0 */
    public final C15227x f82107S0;

    /* JADX INFO: renamed from: T0 */
    public final PriorityQueue<Long> f82108T0;

    /* JADX INFO: renamed from: U0 */
    public final boolean f82109U0;

    /* JADX INFO: renamed from: V0 */
    public e f82110V0;

    /* JADX INFO: renamed from: W0 */
    public boolean f82111W0;

    /* JADX INFO: renamed from: X0 */
    public boolean f82112X0;

    /* JADX INFO: renamed from: Y0 */
    public InterfaceC15216m0 f82113Y0;

    /* JADX INFO: renamed from: Z0 */
    public boolean f82114Z0;

    /* JADX INFO: renamed from: a1 */
    public int f82115a1;

    /* JADX INFO: renamed from: b1 */
    public List<InterfaceC17574n> f82116b1;

    /* JADX INFO: renamed from: g1 */
    public Surface f82117g1;

    /* JADX INFO: renamed from: p1 */
    public PlaceholderSurface f82118p1;

    /* JADX INFO: renamed from: r1 */
    public C18617j0 f82119r1;

    /* JADX INFO: renamed from: s1 */
    public boolean f82120s1;

    /* JADX INFO: renamed from: t1 */
    public int f82121t1;

    /* JADX INFO: renamed from: u1 */
    public int f82122u1;

    /* JADX INFO: renamed from: v1 */
    public long f82123v1;

    /* JADX INFO: renamed from: w1 */
    public int f82124w1;

    /* JADX INFO: renamed from: x1 */
    public int f82125x1;

    /* JADX INFO: renamed from: y1 */
    public int f82126y1;

    /* JADX INFO: renamed from: z1 */
    public C20391b4 f82127z1;

    /* JADX INFO: renamed from: k3.k$a */
    public class a implements InterfaceC15216m0.a {
        public a() {
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: a */
        public void mo78580a(InterfaceC15216m0.c cVar) {
            C15211k c15211k = C15211k.this;
            c15211k.m69904Q1(c15211k.m96421R(cVar, cVar.f82158a, ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE));
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: c */
        public void mo78581c(C17587t0 c17587t0) {
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: f */
        public void mo78582f() {
            if (C15211k.this.f82117g1 != null) {
                C15211k.this.m78550T2();
            }
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: i */
        public void mo78583i() {
            if (C15211k.this.f82117g1 != null) {
                C15211k.this.m78569o3(0, 1);
            }
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: j */
        public void mo78584j() {
            InterfaceC20513w3.a aVarM69919b1 = C15211k.this.m69919b1();
            if (aVarM69919b1 != null) {
                aVarM69919b1.mo96783a();
            }
        }
    }

    /* JADX INFO: renamed from: k3.k$b */
    public class b implements InterfaceC15216m0.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC12983q f82129a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f82130b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f82131c;

        public b(InterfaceC12983q interfaceC12983q, int i10, long j10) {
            this.f82129a = interfaceC12983q;
            this.f82130b = i10;
            this.f82131c = j10;
        }

        @Override // p428k3.InterfaceC15216m0.b
        /* JADX INFO: renamed from: a */
        public void mo78585a() {
            C15211k.this.m78568l3(this.f82129a, this.f82130b, this.f82131c);
        }

        @Override // p428k3.InterfaceC15216m0.b
        public void render(long j10) {
            C15211k.this.m78555Y2(this.f82129a, this.f82130b, this.f82131c, j10);
        }
    }

    /* JADX INFO: renamed from: k3.k$c */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static boolean m78586a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null && display.isHdr()) {
                for (int i10 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                    if (i10 == 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: k3.k$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final Context f82133a;

        /* JADX INFO: renamed from: b */
        public boolean f82134b;

        /* JADX INFO: renamed from: d */
        public InterfaceC12983q.b f82136d;

        /* JADX INFO: renamed from: e */
        public long f82137e;

        /* JADX INFO: renamed from: f */
        public boolean f82138f;

        /* JADX INFO: renamed from: g */
        public Handler f82139g;

        /* JADX INFO: renamed from: h */
        public InterfaceC15214l0 f82140h;

        /* JADX INFO: renamed from: i */
        public int f82141i;

        /* JADX INFO: renamed from: k */
        public InterfaceC15216m0 f82143k;

        /* JADX INFO: renamed from: l */
        public boolean f82144l;

        /* JADX INFO: renamed from: n */
        public boolean f82146n;

        /* JADX INFO: renamed from: c */
        public InterfaceC12960e0 f82135c = InterfaceC12960e0.f73381a;

        /* JADX INFO: renamed from: j */
        public float f82142j = 30.0f;

        /* JADX INFO: renamed from: m */
        public long f82145m = -9223372036854775807L;

        public d(Context context) {
            this.f82133a = context;
            this.f82136d = InterfaceC12983q.b.m70078a(context);
        }

        /* JADX INFO: renamed from: n */
        public C15211k m78600n() {
            C18598a.m90018g(!this.f82134b);
            Handler handler = this.f82139g;
            C18598a.m90018g((handler == null && this.f82140h == null) || !(handler == null || this.f82140h == null));
            this.f82134b = true;
            return new C15211k(this);
        }

        /* JADX INFO: renamed from: o */
        public d m78601o(boolean z10) {
            this.f82146n = z10;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public d m78602p(long j10) {
            this.f82145m = j10;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public d m78603q(boolean z10) {
            this.f82144l = z10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public d m78604r(long j10) {
            this.f82137e = j10;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public d m78605s(InterfaceC12983q.b bVar) {
            this.f82136d = bVar;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public d m78606t(boolean z10) {
            this.f82138f = z10;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public d m78607u(Handler handler) {
            this.f82139g = handler;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public d m78608v(InterfaceC15214l0 interfaceC15214l0) {
            this.f82140h = interfaceC15214l0;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public d m78609w(int i10) {
            this.f82141i = i10;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public d m78610x(InterfaceC12960e0 interfaceC12960e0) {
            this.f82135c = interfaceC12960e0;
            return this;
        }
    }

    /* JADX INFO: renamed from: k3.k$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final int f82147a;

        /* JADX INFO: renamed from: b */
        public final int f82148b;

        /* JADX INFO: renamed from: c */
        public final int f82149c;

        public e(int i10, int i11, int i12) {
            this.f82147a = i10;
            this.f82148b = i11;
            this.f82149c = i12;
        }
    }

    /* JADX INFO: renamed from: k3.k$f */
    public final class f implements InterfaceC12983q.d, Handler.Callback {

        /* JADX INFO: renamed from: a */
        public final Handler f82150a;

        public f(InterfaceC12983q interfaceC12983q) {
            Handler handlerM90460z = C18643w0.m90460z(this);
            this.f82150a = handlerM90460z;
            interfaceC12983q.mo69973q(this, handlerM90460z);
        }

        @Override // p273d3.InterfaceC12983q.d
        /* JADX INFO: renamed from: a */
        public void mo70079a(InterfaceC12983q interfaceC12983q, long j10, long j11) {
            if (Build.VERSION.SDK_INT >= 30) {
                m78611b(j10);
            } else {
                this.f82150a.sendMessageAtFrontOfQueue(Message.obtain(this.f82150a, 0, (int) (j10 >> 32), (int) j10));
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m78611b(long j10) {
            C15211k c15211k = C15211k.this;
            if (this != c15211k.f82093J1 || c15211k.m69896N0() == null) {
                return;
            }
            C15211k c15211k2 = C15211k.this;
            if (j10 == Long.MAX_VALUE) {
                c15211k2.m78552V2();
                return;
            }
            try {
                c15211k2.m78551U2(j10);
            } catch (C20471p0 e10) {
                C15211k.this.m69904Q1(e10);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m78611b(C18643w0.m90419f1(message.arg1, message.arg2));
            return true;
        }
    }

    public C15211k(d dVar) {
        super(2, dVar.f82136d, dVar.f82135c, dVar.f82138f, dVar.f82142j);
        Context applicationContext = dVar.f82133a.getApplicationContext();
        this.f82092J0 = applicationContext;
        this.f82098M0 = dVar.f82141i;
        this.f82113Y0 = dVar.f82143k;
        this.f82096L0 = new InterfaceC15214l0.a(dVar.f82139g, dVar.f82140h);
        this.f82094K0 = this.f82113Y0 == null;
        this.f82102O0 = new C15226w(applicationContext, this, dVar.f82137e);
        this.f82104P0 = new C15226w.a();
        this.f82100N0 = m78526u2();
        this.f82119r1 = C18617j0.f94461c;
        this.f82121t1 = 1;
        this.f82122u1 = 0;
        this.f82087E1 = C17587t0.f89713e;
        this.f82091I1 = 0;
        this.f82088F1 = null;
        this.f82089G1 = -1000;
        this.f82097L1 = -9223372036854775807L;
        this.f82099M1 = -9223372036854775807L;
        this.f82105Q0 = dVar.f82144l ? new C15191a() : null;
        this.f82108T0 = new PriorityQueue<>();
        if (dVar.f82145m != -9223372036854775807L) {
            this.f82106R0 = -dVar.f82145m;
            this.f82107S0 = new C15227x(1.0f);
        } else {
            this.f82106R0 = -9223372036854775807L;
            this.f82107S0 = null;
        }
        this.f82109U0 = dVar.f82146n;
        this.f82127z1 = null;
    }

    /* JADX INFO: renamed from: B2 */
    public static List<C12988t> m78511B2(Context context, InterfaceC12960e0 interfaceC12960e0, C1072a c1072a, boolean z10, boolean z11) throws C12980o0.c {
        String str = c1072a.f4704o;
        if (str == null) {
            return AbstractC15407z.m79719C();
        }
        if ("video/dolby-vision".equals(str) && !c.m78586a(context)) {
            List<C12988t> listM70051h = C12980o0.m70051h(interfaceC12960e0, c1072a, z10, z11);
            if (!listM70051h.isEmpty()) {
                return listM70051h;
            }
        }
        return C12980o0.m70057n(interfaceC12960e0, c1072a, z10, z11);
    }

    /* JADX INFO: renamed from: C2 */
    public static int m78512C2(C12988t c12988t, C1072a c1072a) {
        if (c1072a.f4705p == -1) {
            return m78528y2(c12988t, c1072a);
        }
        int size = c1072a.f4707r.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += c1072a.f4707r.get(i10).length;
        }
        return c1072a.f4705p + length;
    }

    /* JADX INFO: renamed from: D2 */
    public static int m78513D2(int i10, int i11) {
        return (i10 * 3) / (i11 * 2);
    }

    /* JADX INFO: renamed from: a3 */
    public static void m78514a3(InterfaceC12983q interfaceC12983q, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        interfaceC12983q.mo69960d(bundle);
    }

    /* JADX INFO: renamed from: m3 */
    public static int m78522m3(Context context, InterfaceC12960e0 interfaceC12960e0, C1072a c1072a) throws C12980o0.c {
        boolean z10;
        int i10 = 0;
        if (!C17549a0.m85626o(c1072a.f4704o)) {
            return InterfaceC20518x3.m96837o(0);
        }
        boolean z11 = c1072a.f4708s != null;
        List<C12988t> listM78511B2 = m78511B2(context, interfaceC12960e0, c1072a, z11, false);
        if (z11 && listM78511B2.isEmpty()) {
            listM78511B2 = m78511B2(context, interfaceC12960e0, c1072a, false, false);
        }
        if (listM78511B2.isEmpty()) {
            return InterfaceC20518x3.m96837o(1);
        }
        if (!AbstractC12952a0.m69865b2(c1072a)) {
            return InterfaceC20518x3.m96837o(2);
        }
        C12988t c12988t = listM78511B2.get(0);
        boolean zM70107p = c12988t.m70107p(c1072a);
        if (!zM70107p) {
            int i11 = 1;
            while (true) {
                if (i11 >= listM78511B2.size()) {
                    z10 = true;
                    break;
                }
                C12988t c12988t2 = listM78511B2.get(i11);
                if (c12988t2.m70107p(c1072a)) {
                    z10 = false;
                    zM70107p = true;
                    c12988t = c12988t2;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            break;
        }
        int i12 = zM70107p ? 4 : 3;
        int i13 = c12988t.m70110s(c1072a) ? 16 : 8;
        int i14 = c12988t.f73459h ? 64 : 0;
        int i15 = z10 ? 128 : 0;
        if ("video/dolby-vision".equals(c1072a.f4704o) && !c.m78586a(context)) {
            i15 = 256;
        }
        if (zM70107p) {
            List<C12988t> listM78511B3 = m78511B2(context, interfaceC12960e0, c1072a, z11, true);
            if (!listM78511B3.isEmpty()) {
                C12988t c12988t3 = C12980o0.m70058o(listM78511B3, c1072a).get(0);
                if (c12988t3.m70107p(c1072a) && c12988t3.m70110s(c1072a)) {
                    i10 = 32;
                }
            }
        }
        return InterfaceC20518x3.m96834l(i12, i13, i10, i14, i15);
    }

    /* JADX INFO: renamed from: n3 */
    private void m78524n3() {
        InterfaceC12983q interfaceC12983qM69896N0 = m69896N0();
        if (interfaceC12983qM69896N0 != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.f82089G1));
            interfaceC12983qM69896N0.mo69960d(bundle);
        }
    }

    /* JADX INFO: renamed from: u2 */
    public static boolean m78526u2() {
        return "NVIDIA".equals(Build.MANUFACTURER);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: w2 */
    public static boolean m78527w2() {
        int i10 = Build.VERSION.SDK_INT;
        byte b10 = 7;
        if (i10 <= 28) {
            String str = Build.DEVICE;
            str.getClass();
            switch (str) {
                case "dangal":
                case "dangalFHD":
                case "dangalUHD":
                case "oneday":
                case "aquaman":
                case "magnolia":
                case "once":
                case "machuca":
                    return true;
            }
        }
        if (i10 <= 27 && "HWEML".equals(Build.DEVICE)) {
            return true;
        }
        String str2 = Build.MODEL;
        str2.getClass();
        switch (str2) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                if (i10 <= 26) {
                    String str3 = Build.DEVICE;
                    str3.getClass();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b10 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b10 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b10 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b10 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b10 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b10 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b10 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            if (!str3.equals("PGN528")) {
                                b10 = -1;
                            }
                            break;
                        case -1936688066:
                            b10 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b10 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b10 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b10 = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b10 = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b10 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b10 = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b10 = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b10 = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b10 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b10 = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b10 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b10 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b10 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b10 = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b10 = !str3.equals("Slate_Pro") ? (byte) -1 : BTConstants.NOTIFY_TYPE_XMLY;
                            break;
                        case -1052835013:
                            b10 = !str3.equals("namath") ? (byte) -1 : BTConstants.NOTIFY_TYPE_MEITUAN;
                            break;
                        case -993250464:
                            b10 = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            b10 = !str3.equals("A10-70L") ? (byte) -1 : (byte) 26;
                            break;
                        case -965403638:
                            b10 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b10 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b10 = !str3.equals("tcl_eu") ? (byte) -1 : CommandCode.COMMAND_SET_TEMP_DETECT;
                            break;
                        case -842500323:
                            b10 = !str3.equals("nicklaus_f") ? (byte) -1 : CommandCode.COMMAND_SET_SPORT_MODE;
                            break;
                        case -821392978:
                            b10 = !str3.equals("A7000-a") ? (byte) -1 : BTConstants.NOTIFY_TYPE_OTHER;
                            break;
                        case -797483286:
                            b10 = !str3.equals("SVP-DTV15") ? (byte) -1 : CommandCode.COMMAND_SET_REAL_SYNCH;
                            break;
                        case -794946968:
                            b10 = !str3.equals("watson") ? (byte) -1 : CommandCode.COMMAND_RET_SYNCH_STATE;
                            break;
                        case -788334647:
                            b10 = !str3.equals("whyred") ? (byte) -1 : CommandCode.COMMAND_RET_STEP_DATA;
                            break;
                        case -782144577:
                            b10 = !str3.equals("OnePlus5T") ? (byte) -1 : CommandCode.COMMAND_RET_SLEEP_DATA;
                            break;
                        case -575125681:
                            b10 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : CommandCode.COMMAND_RET_HR_DATA;
                            break;
                        case -521118391:
                            b10 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : CommandCode.COMMAND_RET_PRESSURE_DATA;
                            break;
                        case -430914369:
                            b10 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : CommandCode.COMMAND_RET_OXYGEN_DATA;
                            break;
                        case -290434366:
                            b10 = !str3.equals("taido_row") ? (byte) -1 : CommandCode.COMMAND_RET_BATTERY_DATA;
                            break;
                        case -282781963:
                            b10 = !str3.equals("BLACK-1X") ? (byte) -1 : CommandCode.COMMAND_RET_FIRMWA_DATA;
                            break;
                        case -277133239:
                            b10 = !str3.equals("Z12_PRO") ? (byte) -1 : CommandCode.COMMAND_REQ_DATA;
                            break;
                        case -173639913:
                            b10 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : CommandCode.COMMAND_SEND_HEALTH_DETECT;
                            break;
                        case -56598463:
                            b10 = !str3.equals("woods_fn") ? (byte) -1 : CommandCode.COMMAND_SEND_WEATHER;
                            break;
                        case 2126:
                            b10 = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b10 = !str3.equals("Q5") ? (byte) -1 : CommandCode.COMMAND_REQ_SPORT_DATA;
                            break;
                        case 2715:
                            b10 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b10 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b10 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b10 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b10 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b10 = !str3.equals("M04") ? (byte) -1 : CommandCode.COMMAND_REQ_TEMP_TEST;
                            break;
                        case 75739:
                            b10 = !str3.equals("M5c") ? (byte) -1 : CommandCode.COMMAND_SET_ALIPAY_INFO;
                            break;
                        case 76779:
                            b10 = !str3.equals("MX6") ? (byte) -1 : CommandCode.COMMAND_SET_PAYMENT_INFO;
                            break;
                        case 78669:
                            b10 = !str3.equals("P85") ? (byte) -1 : CommandCode.COMMAND_RET_BS_DATA;
                            break;
                        case 79305:
                            b10 = !str3.equals("PLE") ? (byte) -1 : CommandCode.COMMAND_RET_UA_DATA;
                            break;
                        case 80618:
                            b10 = !str3.equals("QX1") ? (byte) -1 : CommandCode.COMMAND_RET_BF_DATA;
                            break;
                        case 88274:
                            b10 = !str3.equals("Z80") ? (byte) -1 : (byte) 57;
                            break;
                        case 98846:
                            b10 = !str3.equals("cv1") ? (byte) -1 : (byte) 58;
                            break;
                        case 98848:
                            b10 = !str3.equals("cv3") ? (byte) -1 : (byte) 59;
                            break;
                        case 99329:
                            b10 = !str3.equals("deb") ? (byte) -1 : (byte) 60;
                            break;
                        case 101481:
                            b10 = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b10 = !str3.equals("1601") ? (byte) -1 : (byte) 62;
                            break;
                        case 1514184:
                            b10 = !str3.equals("1713") ? (byte) -1 : (byte) 63;
                            break;
                        case 1514185:
                            b10 = !str3.equals("1714") ? (byte) -1 : CommandCode.COMMAND_SET_NOTIFY;
                            break;
                        case 2133089:
                            b10 = !str3.equals("F01H") ? (byte) -1 : CommandCode.COMMAND_SEND_NOTIFY;
                            break;
                        case 2133091:
                            b10 = !str3.equals("F01J") ? (byte) -1 : CommandCode.COMMAND_GET_NOTIFY_TYPE;
                            break;
                        case 2133120:
                            b10 = !str3.equals("F02H") ? (byte) -1 : CommandCode.COMMAND_GET_NOTIFY_STATE;
                            break;
                        case 2133151:
                            b10 = !str3.equals("F03H") ? (byte) -1 : (byte) 68;
                            break;
                        case 2133182:
                            b10 = !str3.equals("F04H") ? (byte) -1 : CommandCode.COMMAND_SEND_STOCK_CONTENT;
                            break;
                        case 2133184:
                            b10 = !str3.equals("F04J") ? (byte) -1 : CommandCode.COMMAND_SEND_NEWS_CONTENT;
                            break;
                        case 2436959:
                            b10 = !str3.equals("P681") ? (byte) -1 : CommandCode.COMMAND_QUERY_QR_CODE;
                            break;
                        case 2463773:
                            b10 = !str3.equals("Q350") ? (byte) -1 : CommandCode.COMMAND_BIND_QR_CODE;
                            break;
                        case 2464648:
                            b10 = !str3.equals("Q427") ? (byte) -1 : CommandCode.COMMAND_GET_VIDEO_DIAL_INFO;
                            break;
                        case 2689555:
                            b10 = !str3.equals("XE2X") ? (byte) -1 : CommandCode.COMMAND_GET_VIDEO_ALTITUDE;
                            break;
                        case 3154429:
                            b10 = !str3.equals("fugu") ? (byte) -1 : CommandCode.COMMAND_MASSIVE_DIAL_INFO;
                            break;
                        case 3284551:
                            b10 = !str3.equals("kate") ? (byte) -1 : CommandCode.COMMAND_OPERATE_MASSIVE_DIAL;
                            break;
                        case 3351335:
                            b10 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b10 = !str3.equals("p212") ? (byte) -1 : (byte) 78;
                            break;
                        case 41325051:
                            b10 = !str3.equals("MEIZU_M5") ? (byte) -1 : (byte) 79;
                            break;
                        case 51349633:
                            b10 = !str3.equals("601LV") ? (byte) -1 : CommandCode.COMMAND_SEND_CONTACTS;
                            break;
                        case 51350594:
                            b10 = !str3.equals("602LV") ? (byte) -1 : (byte) 81;
                            break;
                        case 55178625:
                            b10 = !str3.equals("Aura_Note_2") ? (byte) -1 : CommandCode.COMMAND_GET_CONTACTS;
                            break;
                        case 61542055:
                            b10 = !str3.equals("A1601") ? (byte) -1 : CommandCode.COMMAND_SHAVE_SWITCH;
                            break;
                        case 65355429:
                            b10 = !str3.equals("E5643") ? (byte) -1 : CommandCode.COMMAND_SEND_SOS_CONTACTS;
                            break;
                        case 66214468:
                            b10 = !str3.equals("F3111") ? (byte) -1 : CommandCode.COMMAND_GET_SOS_MAX_COUNT;
                            break;
                        case 66214470:
                            b10 = !str3.equals("F3113") ? (byte) -1 : CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH;
                            break;
                        case 66214473:
                            b10 = !str3.equals("F3116") ? (byte) -1 : (byte) 87;
                            break;
                        case 66215429:
                            b10 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b10 = !str3.equals("F3213") ? (byte) -1 : (byte) 89;
                            break;
                        case 66215433:
                            b10 = !str3.equals("F3215") ? (byte) -1 : (byte) 90;
                            break;
                        case 66216390:
                            b10 = !str3.equals("F3311") ? (byte) -1 : (byte) 91;
                            break;
                        case 76402249:
                            b10 = !str3.equals("PRO7S") ? (byte) -1 : (byte) 92;
                            break;
                        case 76404105:
                            b10 = !str3.equals("Q4260") ? (byte) -1 : (byte) 93;
                            break;
                        case 76404911:
                            b10 = !str3.equals("Q4310") ? (byte) -1 : (byte) 94;
                            break;
                        case 80963634:
                            b10 = !str3.equals("V23GB") ? (byte) -1 : (byte) 95;
                            break;
                        case 82882791:
                            b10 = !str3.equals("X3_HK") ? (byte) -1 : CommandCode.COMMAND_REQ_BIND;
                            break;
                        case 98715550:
                            b10 = !str3.equals("i9031") ? (byte) -1 : CommandCode.COMMAND_RET_BIND;
                            break;
                        case 101370885:
                            b10 = !str3.equals("l5460") ? (byte) -1 : CommandCode.COMMAND_REQ_UNBIND;
                            break;
                        case 102844228:
                            b10 = !str3.equals("le_x6") ? (byte) -1 : (byte) 99;
                            break;
                        case 165221241:
                            b10 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b10 = !str3.equals("CPY83_I00") ? (byte) -1 : (byte) 101;
                            break;
                        case 245388979:
                            b10 = !str3.equals("marino_f") ? (byte) -1 : (byte) 102;
                            break;
                        case 287431619:
                            b10 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b10 = !str3.equals("A7010a48") ? (byte) -1 : (byte) 104;
                            break;
                        case 308517133:
                            b10 = !str3.equals("A7020a48") ? (byte) -1 : (byte) 105;
                            break;
                        case 316215098:
                            b10 = !str3.equals("TB3-730F") ? (byte) -1 : (byte) 106;
                            break;
                        case 316215116:
                            b10 = !str3.equals("TB3-730X") ? (byte) -1 : (byte) 107;
                            break;
                        case 316246811:
                            b10 = !str3.equals("TB3-850F") ? (byte) -1 : (byte) 108;
                            break;
                        case 316246818:
                            b10 = !str3.equals("TB3-850M") ? (byte) -1 : (byte) 109;
                            break;
                        case 407160593:
                            b10 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 110;
                            break;
                        case 507412548:
                            b10 = !str3.equals("QM16XE_U") ? (byte) -1 : (byte) 111;
                            break;
                        case 793982701:
                            b10 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO;
                            break;
                        case 794038622:
                            b10 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : CommandCode.COMMAND_WECHAT_MSG_APP_RSP_INFO;
                            break;
                        case 794040393:
                            b10 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO;
                            break;
                        case 835649806:
                            b10 = !str3.equals("manning") ? (byte) -1 : CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO;
                            break;
                        case 917340916:
                            b10 = !str3.equals("A7000plus") ? (byte) -1 : CommandCode.COMMAND_WECHAT_MSG_DEVICE_SEND_INFO_STATE;
                            break;
                        case 958008161:
                            b10 = !str3.equals("j2xlteins") ? (byte) -1 : (byte) 117;
                            break;
                        case 1060579533:
                            b10 = !str3.equals("panell_d") ? (byte) -1 : (byte) 118;
                            break;
                        case 1150207623:
                            b10 = !str3.equals("LS-5017") ? (byte) -1 : (byte) 119;
                            break;
                        case 1176899427:
                            b10 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b10 = !str3.equals("hwALE-H") ? (byte) -1 : (byte) 121;
                            break;
                        case 1306947716:
                            b10 = !str3.equals("EverStar_S") ? (byte) -1 : (byte) 122;
                            break;
                        case 1349174697:
                            b10 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : (byte) 123;
                            break;
                        case 1522194893:
                            b10 = !str3.equals("woods_f") ? (byte) -1 : (byte) 124;
                            break;
                        case 1691543273:
                            b10 = !str3.equals("CPH1609") ? (byte) -1 : (byte) 125;
                            break;
                        case 1691544261:
                            b10 = !str3.equals("CPH1715") ? (byte) -1 : (byte) 126;
                            break;
                        case 1709443163:
                            b10 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b10 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b10 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b10 = !str3.equals("Infinix-X572") ? (byte) -1 : CommandCode.COMMAND_CON_MUSIC;
                            break;
                        case 2006372676:
                            b10 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : CommandCode.COMMAND_CON_CALL;
                            break;
                        case 2019281702:
                            b10 = !str3.equals("DM-01K") ? (byte) -1 : CommandCode.COMMAND_CON_UPGRADE;
                            break;
                        case 2029784656:
                            b10 = !str3.equals("HWBLN-H") ? (byte) -1 : CommandCode.COMMAND_CON_MAPS;
                            break;
                        case 2030379515:
                            b10 = !str3.equals("HWCAM-H") ? (byte) -1 : CommandCode.COMMAND_CONRQ_GeoInfo;
                            break;
                        case 2033393791:
                            b10 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : CommandCode.COMMAND_CON_SendFileSt;
                            break;
                        case 2047190025:
                            b10 = !str3.equals("ELUGA_Note") ? (byte) -1 : CommandCode.COMMAND_CON_TRANSLATOR;
                            break;
                        case 2047252157:
                            b10 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b10 = !str3.equals("HWVNS-H") ? (byte) -1 : CommandCode.COMMAND_SET_BOOT_ANI;
                            break;
                        case 2048855701:
                            b10 = !str3.equals("HWWAS-H") ? (byte) -1 : CommandCode.COMMAND_RET_PAY_AUTH_STATUS;
                            break;
                        default:
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        default:
                            str2.getClass();
                            if (!str2.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case PoiResult.Contents.THIRD_PARTY_FIELD_NUMBER /* 72 */:
                        case PoiResult.Contents.HEAD_RESULT_MSG_FIELD_NUMBER /* 73 */:
                        case PoiResult.Contents.HW_BROWSE_RECORDS_FIELD_NUMBER /* 74 */:
                        case PoiResult.Contents.BAR_BUTTON_FIELD_NUMBER /* 75 */:
                        case PoiResult.Contents.TRAVEL_BUTTON_FIELD_NUMBER /* 76 */:
                        case PoiResult.Contents.CARD_TYPE_FIELD_NUMBER /* 77 */:
                        case PoiResult.Contents.ADVERTISE_INFO_FIELD_NUMBER /* 78 */:
                        case PoiResult.Contents.FOUR_STATE_SWITCH_FIELD_NUMBER /* 79 */:
                        case PoiResult.Contents.ADS_DATA_FIELD_NUMBER /* 80 */:
                        case 81:
                        case PoiResult.Contents.FAV_NUM_FIELD_NUMBER /* 82 */:
                        case 83:
                        case PoiResult.Contents.FAV_BUBBLE_FIELD_NUMBER /* 84 */:
                        case PoiResult.Contents.GUILD_BUTTON_FIELD_NUMBER /* 85 */:
                        case PoiResult.Contents.BOUND_FIELD_NUMBER /* 86 */:
                        case 87:
                        case PoiResult.Contents.GROUP_TYPE_FIELD_NUMBER /* 88 */:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case ExitType.UNEXP_FOREGROUND_CRASH /* 97 */:
                        case ExitType.UNEXP_BACKGROUND_CRASH /* 98 */:
                        case RGLaneInfoModel.DEFAULT_ERROR_ID /* 99 */:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case 109:
                        case 110:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case 115:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case UMErrorCode.E_UM_BE_NOT_MAINPROCESS /* 120 */:
                        case UMErrorCode.E_UM_BE_EMPTY_URL_PATH /* 121 */:
                        case UMErrorCode.E_UM_BE_ERROR_WORK_MODE /* 122 */:
                        case 123:
                        case 124:
                        case 125:
                        case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        case 127:
                        case 128:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 133:
                        case 134:
                        case 135:
                        case 136:
                        case 137:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX INFO: renamed from: y2 */
    public static int m78528y2(C12988t c12988t, C1072a c1072a) {
        int i10 = c1072a.f4711v;
        int i11 = c1072a.f4712w;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        String str = (String) C18598a.m90016e(c1072a.f4704o);
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> pairM70053j = C12980o0.m70053j(c1072a);
            if (pairM70053j == null) {
                str = "video/hevc";
            } else {
                int iIntValue = ((Integer) pairM70053j.first).intValue();
                if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                    str = "video/avc";
                } else if (iIntValue == 1024) {
                    str = "video/av01";
                } else {
                    str = "video/hevc";
                }
            }
        }
        str.getClass();
        switch (str) {
            case "video/3gpp":
            case "video/av01":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                return m78513D2(i10 * i11, 2);
            case "video/hevc":
                return Math.max(BmLocated.ALIGN_BOTTOM, m78513D2(i10 * i11, 2));
            case "video/avc":
                String str2 = Build.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Build.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && c12988t.f73458g)))) {
                    return -1;
                }
                return m78513D2(C18643w0.m90428j(i10, 16) * C18643w0.m90428j(i11, 16) * 256, 2);
            case "video/x-vnd.on2.vp9":
                return m78513D2(i10 * i11, 4);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: z2 */
    public static Point m78529z2(C12988t c12988t, C1072a c1072a) {
        int i10 = c1072a.f4712w;
        int i11 = c1072a.f4711v;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : f82080P1) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            int i15 = z10 ? i14 : i13;
            if (!z10) {
                i13 = i14;
            }
            Point pointM70097c = c12988t.m70097c(i15, i13);
            float f11 = c1072a.f4715z;
            if (pointM70097c != null && c12988t.m70111v(pointM70097c.x, pointM70097c.y, f11)) {
                return pointM70097c;
            }
        }
        return null;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: A0 */
    public C12987s mo69872A0(Throwable th2, C12988t c12988t) {
        return new C15209j(th2, c12988t, this.f82117g1);
    }

    /* JADX INFO: renamed from: A2 */
    public e m78530A2(C12988t c12988t, C1072a c1072a, C1072a[] c1072aArr) {
        int iM78528y2;
        int iMax = c1072a.f4711v;
        int iMax2 = c1072a.f4712w;
        int iM78512C2 = m78512C2(c12988t, c1072a);
        if (c1072aArr.length == 1) {
            if (iM78512C2 != -1 && (iM78528y2 = m78528y2(c12988t, c1072a)) != -1) {
                iM78512C2 = Math.min((int) (iM78512C2 * 1.5f), iM78528y2);
            }
            return new e(iMax, iMax2, iM78512C2);
        }
        int length = c1072aArr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            C1072a c1072aM5454P = c1072aArr[i10];
            if (c1072a.f4677E != null && c1072aM5454P.f4677E == null) {
                c1072aM5454P = c1072aM5454P.m5405b().m5460V(c1072a.f4677E).m5454P();
            }
            if (c12988t.m70098e(c1072a, c1072aM5454P).f100711d != 0) {
                int i11 = c1072aM5454P.f4711v;
                z10 |= i11 == -1 || c1072aM5454P.f4712w == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, c1072aM5454P.f4712w);
                iM78512C2 = Math.max(iM78512C2, m78512C2(c12988t, c1072aM5454P));
            }
        }
        if (z10) {
            C18642w.m90344i("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointM78529z2 = m78529z2(c12988t, c1072a);
            if (pointM78529z2 != null) {
                iMax = Math.max(iMax, pointM78529z2.x);
                iMax2 = Math.max(iMax2, pointM78529z2.y);
                iM78512C2 = Math.max(iM78512C2, m78528y2(c12988t, c1072a.m5405b().m5453D0(iMax).m5472h0(iMax2).m5454P()));
                C18642w.m90344i("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new e(iMax, iMax2, iM78512C2);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: B1 */
    public boolean mo621B1(long j10, long j11, InterfaceC12983q interfaceC12983q, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C1072a c1072a) throws C20471p0 {
        C18598a.m90016e(interfaceC12983q);
        long jM69915Y0 = j12 - m69915Y0();
        m78571p3(j12);
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            if (!z10 || z11) {
                return interfaceC15216m0.mo78480m(j12, new b(interfaceC12983q, i10, jM69915Y0));
            }
            m78568l3(interfaceC12983q, i10, jM69915Y0);
            return true;
        }
        int iM78716c = this.f82102O0.m78716c(j12, j10, j11, m69917Z0(), z10, z11, this.f82104P0);
        C15227x c15227x = this.f82107S0;
        if (c15227x != null && iM78716c != 5 && iM78716c != 4) {
            c15227x.m78740b(j12, this.f82104P0.m78736f());
        }
        if (iM78716c == 0) {
            long jNanoTime = m96423T().nanoTime();
            m78549S2(jM69915Y0, jNanoTime, c1072a);
            m78555Y2(interfaceC12983q, i10, jM69915Y0, jNanoTime);
            m78575r3(this.f82104P0.m78736f());
            return true;
        }
        if (iM78716c == 1) {
            m78553W2((InterfaceC12983q) C18598a.m90020i(interfaceC12983q), i10, jM69915Y0, c1072a);
            return true;
        }
        if (iM78716c == 2) {
            m78578v2(interfaceC12983q, i10, jM69915Y0);
            m78575r3(this.f82104P0.m78736f());
            return true;
        }
        if (iM78716c == 3) {
            m78568l3(interfaceC12983q, i10, jM69915Y0);
            m78575r3(this.f82104P0.m78736f());
            return true;
        }
        if (iM78716c == 4 || iM78716c == 5) {
            return false;
        }
        C18248r0.m88772a(String.valueOf(iM78716c));
        return false;
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: E */
    public void mo78531E() {
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 == null) {
            this.f82102O0.m78714a();
            return;
        }
        int i10 = this.f82115a1;
        if (i10 == 0 || i10 == 1) {
            this.f82115a1 = 0;
        } else {
            interfaceC15216m0.mo78487t();
        }
    }

    @SuppressLint({"InlinedApi"})
    /* JADX INFO: renamed from: E2 */
    public MediaFormat m78532E2(C1072a c1072a, String str, e eVar, float f10, boolean z10, int i10) {
        Pair<Integer, Integer> pairM70053j;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", c1072a.f4711v);
        mediaFormat.setInteger("height", c1072a.f4712w);
        C18647z.m90497u(mediaFormat, c1072a.f4707r);
        C18647z.m90491o(mediaFormat, "frame-rate", c1072a.f4715z);
        C18647z.m90492p(mediaFormat, "rotation-degrees", c1072a.f4673A);
        C18647z.m90490n(mediaFormat, c1072a.f4677E);
        if ("video/dolby-vision".equals(c1072a.f4704o) && (pairM70053j = C12980o0.m70053j(c1072a)) != null) {
            C18647z.m90492p(mediaFormat, "profile", ((Integer) pairM70053j.first).intValue());
        }
        mediaFormat.setInteger("max-width", eVar.f82147a);
        mediaFormat.setInteger("max-height", eVar.f82148b);
        C18647z.m90492p(mediaFormat, "max-input-size", eVar.f82149c);
        mediaFormat.setInteger("priority", 0);
        if (f10 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f10);
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i10);
        }
        if (Build.VERSION.SDK_INT >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f82089G1));
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: F2 */
    public final Surface m78533F2(C12988t c12988t) {
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            return interfaceC15216m0.mo78474d();
        }
        Surface surface = this.f82117g1;
        if (surface != null) {
            return surface;
        }
        if (m78566j3(c12988t)) {
            return null;
        }
        C18598a.m90018g(m78567k3(c12988t));
        PlaceholderSurface placeholderSurface = this.f82118p1;
        if (placeholderSurface != null && placeholderSurface.secure != c12988t.f73458g) {
            m78554X2();
        }
        if (this.f82118p1 == null) {
            this.f82118p1 = PlaceholderSurface.newInstance(this.f82092J0, c12988t.f73458g);
        }
        return this.f82118p1;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: G1 */
    public void mo623G1() {
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            interfaceC15216m0.mo78476g();
        }
    }

    /* JADX INFO: renamed from: G2 */
    public final boolean m78534G2(C12988t c12988t) {
        if (this.f82113Y0 != null) {
            return true;
        }
        Surface surface = this.f82117g1;
        return (surface != null && surface.isValid()) || m78566j3(c12988t) || m78567k3(c12988t);
    }

    /* JADX INFO: renamed from: H2 */
    public final boolean m78535H2(C19652f c19652f) {
        return c19652f.f98247f < m96427X();
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: I1 */
    public void mo69887I1() {
        super.mo69887I1();
        this.f82108T0.clear();
        this.f82126y1 = 0;
        this.f82103O1 = 0;
        this.f82083A1 = false;
        C15191a c15191a = this.f82105Q0;
        if (c15191a != null) {
            c15191a.m78445c();
        }
    }

    /* JADX INFO: renamed from: I2 */
    public final boolean m78536I2(C19652f c19652f) {
        if (mo96436i() || c19652f.m94047o() || this.f82099M1 == -9223372036854775807L) {
            return true;
        }
        return this.f82099M1 - (c19652f.f98247f - m69915Y0()) <= 100000;
    }

    @Override // p428k3.C15226w.b
    /* JADX INFO: renamed from: J */
    public boolean mo78537J(long j10, long j11) {
        return m78564h3(j10, j11);
    }

    /* JADX INFO: renamed from: J2 */
    public boolean m78538J2(long j10, boolean z10) throws C20471p0 {
        int iM96443q0 = m96443q0(j10);
        if (iM96443q0 == 0) {
            return false;
        }
        C20434j c20434j = this.f73290A0;
        if (z10) {
            int i10 = c20434j.f100692d + iM96443q0;
            c20434j.f100692d = i10;
            c20434j.f100694f += this.f82126y1;
            c20434j.f100692d = i10 + this.f82108T0.size();
        } else {
            c20434j.f100698j++;
            m78569o3(iM96443q0 + this.f82108T0.size(), this.f82126y1);
        }
        m69890K0();
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            interfaceC15216m0.mo78493z(false);
        }
        return true;
    }

    @Override // p428k3.C15226w.b
    /* JADX INFO: renamed from: K */
    public boolean mo78539K(long j10, long j11, long j12, boolean z10, boolean z11) throws C20471p0 {
        if (this.f82113Y0 != null && this.f82094K0) {
            j11 -= m78579x2();
        }
        return m78562f3(j10, j12, z10) && m78538J2(j11, z11);
    }

    /* JADX INFO: renamed from: K2 */
    public final void m78540K2() {
        if (this.f82124w1 > 0) {
            long jMo90077a = m96423T().mo90077a();
            this.f82096L0.m78635n(this.f82124w1, jMo90077a - this.f82123v1);
            this.f82124w1 = 0;
            this.f82123v1 = jMo90077a;
        }
    }

    /* JADX INFO: renamed from: L2 */
    public final void m78541L2() {
        if (!this.f82102O0.m78720g() || this.f82117g1 == null) {
            return;
        }
        m78550T2();
    }

    /* JADX INFO: renamed from: M2 */
    public final void m78542M2() {
        int i10 = this.f82085C1;
        if (i10 != 0) {
            this.f82096L0.m78639r(this.f82084B1, i10);
            this.f82084B1 = 0L;
            this.f82085C1 = 0;
        }
    }

    /* JADX INFO: renamed from: N2 */
    public final void m78543N2(C17587t0 c17587t0) {
        if (c17587t0.equals(C17587t0.f89713e) || c17587t0.equals(this.f82088F1)) {
            return;
        }
        this.f82088F1 = c17587t0;
        this.f82096L0.m78641t(c17587t0);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: O0 */
    public int mo69899O0(C19652f c19652f) {
        C20391b4 c20391b4;
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.f82109U0 || (((c20391b4 = this.f82127z1) != null && c20391b4.f100493h) || this.f82090H1)) && m78535H2(c19652f) && !m78536I2(c19652f)) ? 32 : 0;
        }
        return 0;
    }

    /* JADX INFO: renamed from: O2 */
    public final void m78544O2() {
        Surface surface = this.f82117g1;
        if (surface == null || !this.f82120s1) {
            return;
        }
        this.f82096L0.m78638q(surface);
    }

    /* JADX INFO: renamed from: P2 */
    public final void m78545P2() {
        C17587t0 c17587t0 = this.f82088F1;
        if (c17587t0 != null) {
            this.f82096L0.m78641t(c17587t0);
        }
    }

    @Override // p428k3.C15226w.b
    /* JADX INFO: renamed from: Q */
    public boolean mo78546Q(long j10, long j11, boolean z10) {
        return m78563g3(j10, j11, z10);
    }

    /* JADX INFO: renamed from: Q2 */
    public final void m78547Q2(MediaFormat mediaFormat) {
        if (this.f82113Y0 == null || C18643w0.m90459y0(this.f82092J0)) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: R0 */
    public boolean mo69905R0() {
        return false;
    }

    /* JADX INFO: renamed from: R2 */
    public final void m78548R2() {
        InterfaceC12983q interfaceC12983qM69896N0;
        if (!this.f82090H1 || (interfaceC12983qM69896N0 = m69896N0()) == null) {
            return;
        }
        this.f82093J1 = new f(interfaceC12983qM69896N0);
        if (Build.VERSION.SDK_INT >= 33) {
            Bundle bundle = new Bundle();
            bundle.putInt("tunnel-peek", 1);
            interfaceC12983qM69896N0.mo69960d(bundle);
        }
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: S0 */
    public float mo624S0(float f10, C1072a c1072a, C1072a[] c1072aArr) {
        C12988t c12988tM69901P0;
        float fMax = -1.0f;
        for (C1072a c1072a2 : c1072aArr) {
            float f11 = c1072a2.f4715z;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        float f12 = fMax == -1.0f ? -1.0f : fMax * f10;
        if (this.f82127z1 == null || (c12988tM69901P0 = m69901P0()) == null) {
            return f12;
        }
        float fM70100g = c12988tM69901P0.m70100g(c1072a.f4711v, c1072a.f4712w);
        return f12 != -1.0f ? Math.max(f12, fM70100g) : fM70100g;
    }

    /* JADX INFO: renamed from: S2 */
    public final void m78549S2(long j10, long j11, C1072a c1072a) {
        InterfaceC15225v interfaceC15225v = this.f82095K1;
        if (interfaceC15225v != null) {
            interfaceC15225v.mo78463g(j10, j11, c1072a, m69908T0());
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: T1 */
    public boolean mo69909T1(C19652f c19652f) {
        boolean z10;
        ByteBuffer byteBuffer;
        boolean z11 = false;
        if (m78536I2(c19652f)) {
            return false;
        }
        boolean zM78535H2 = m78535H2(c19652f);
        C15227x c15227x = this.f82107S0;
        if (c15227x != null) {
            long jM78741c = c15227x.m78741c(c19652f.f98247f);
            if (jM78741c == -9223372036854775807L || jM78741c >= this.f82106R0) {
                z10 = false;
            } else {
                z10 = true;
            }
        } else {
            z10 = false;
        }
        if ((!zM78535H2 && !z10) || c19652f.m94043h()) {
            return false;
        }
        if (!c19652f.m94048q()) {
            if (this.f82105Q0 != null && ((C12988t) C18598a.m90016e(m69901P0())).f73453b.equals("video/av01") && (byteBuffer = c19652f.f98245d) != null) {
                boolean z12 = zM78535H2 || this.f82103O1 <= 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                byteBufferAsReadOnlyBuffer.flip();
                int iM78446d = this.f82105Q0.m78446d(byteBufferAsReadOnlyBuffer, z12);
                if (iM78446d == 0) {
                    c19652f.mo9047f();
                } else if (iM78446d != byteBufferAsReadOnlyBuffer.limit() && ((e) C18598a.m90016e(this.f82110V0)).f82149c + iM78446d < byteBufferAsReadOnlyBuffer.capacity() && !c19652f.m94059v()) {
                    ((ByteBuffer) C18598a.m90016e(c19652f.f98245d)).position(iM78446d);
                }
            }
            if (z11) {
                if (zM78535H2) {
                    this.f73290A0.f100692d++;
                    return z11;
                }
                this.f82108T0.add(Long.valueOf(c19652f.f98247f));
                this.f82103O1++;
            }
            return z11;
        }
        c19652f.mo9047f();
        z11 = true;
        if (z11) {
            if (zM78535H2) {
                this.f73290A0.f100692d++;
                return z11;
            }
            this.f82108T0.add(Long.valueOf(c19652f.f98247f));
            this.f82103O1++;
        }
        return z11;
    }

    /* JADX INFO: renamed from: T2 */
    public final void m78550T2() {
        this.f82096L0.m78638q(this.f82117g1);
        this.f82120s1 = true;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: U0 */
    public List<C12988t> mo625U0(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a, boolean z10) throws C12980o0.c {
        return C12980o0.m70058o(m78511B2(this.f82092J0, interfaceC12960e0, c1072a, z10, this.f82090H1), c1072a);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: U1 */
    public final boolean mo69910U1() {
        C1072a c1072aM69903Q0 = m69903Q0();
        C20391b4 c20391b4 = this.f82127z1;
        if (c20391b4 == null) {
            return super.mo69910U1();
        }
        if (!c20391b4.f100491f || this.f82083A1 || this.f82090H1) {
            return true;
        }
        return (c1072aM69903Q0 != null && c1072aM69903Q0.f4706q > 0) || m69923e1() || m69912W0() != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: U2 */
    public void m78551U2(long j10) throws C20471p0 {
        m69926f2(j10);
        m78543N2(this.f82087E1);
        this.f73290A0.f100693e++;
        m78541L2();
        mo69941w1(j10);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: V1 */
    public boolean mo69911V1(C12988t c12988t) {
        return m78534G2(c12988t);
    }

    /* JADX INFO: renamed from: V2 */
    public final void m78552V2() {
        m69902P1();
    }

    /* JADX INFO: renamed from: W2 */
    public final void m78553W2(InterfaceC12983q interfaceC12983q, int i10, long j10, C1072a c1072a) {
        C15211k c15211k;
        long jM78737g = this.f82104P0.m78737g();
        long jM78736f = this.f82104P0.m78736f();
        if (m78565i3() && jM78737g == this.f82086D1) {
            m78568l3(interfaceC12983q, i10, j10);
            c15211k = this;
        } else {
            c15211k = this;
            c15211k.m78549S2(j10, jM78737g, c1072a);
            c15211k.m78556Z2(interfaceC12983q, i10, j10, jM78737g);
            jM78737g = jM78737g;
        }
        m78575r3(jM78736f);
        c15211k.f82086D1 = jM78737g;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: X0 */
    public InterfaceC12983q.a mo627X0(C12988t c12988t, C1072a c1072a, MediaCrypto mediaCrypto, float f10) {
        String str = c12988t.f73454c;
        e eVarM78530A2 = m78530A2(c12988t, c1072a, m96429Z());
        this.f82110V0 = eVarM78530A2;
        MediaFormat mediaFormatM78532E2 = m78532E2(c1072a, str, eVarM78530A2, f10, this.f82100N0, this.f82090H1 ? this.f82091I1 : 0);
        Surface surfaceM78533F2 = m78533F2(c12988t);
        m78547Q2(mediaFormatM78532E2);
        return InterfaceC12983q.a.m70077b(c12988t, mediaFormatM78532E2, c1072a, surfaceM78533F2, mediaCrypto);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: X1 */
    public final boolean mo69914X1() {
        C12988t c12988tM69901P0 = m69901P0();
        if (this.f82113Y0 == null || c12988tM69901P0 == null || !(c12988tM69901P0.f73452a.equals("c2.mtk.avc.decoder") || c12988tM69901P0.f73452a.equals("c2.mtk.hevc.decoder"))) {
            return super.mo69914X1();
        }
        return true;
    }

    /* JADX INFO: renamed from: X2 */
    public final void m78554X2() {
        PlaceholderSurface placeholderSurface = this.f82118p1;
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.f82118p1 = null;
        }
    }

    /* JADX INFO: renamed from: Y2 */
    public final void m78555Y2(InterfaceC12983q interfaceC12983q, int i10, long j10, long j11) {
        m78556Z2(interfaceC12983q, i10, j10, j11);
    }

    /* JADX INFO: renamed from: Z2 */
    public void m78556Z2(InterfaceC12983q interfaceC12983q, int i10, long j10, long j11) {
        C18633r0.m90317a("releaseOutputBuffer");
        interfaceC12983q.mo69966j(i10, j11);
        C18633r0.m90318b();
        this.f73290A0.f100693e++;
        this.f82125x1 = 0;
        if (this.f82113Y0 == null) {
            m78543N2(this.f82087E1);
            m78541L2();
        }
    }

    @Override // p273d3.AbstractC12952a0, p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: a */
    public boolean mo629a() {
        if (!super.mo629a()) {
            return false;
        }
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        return interfaceC15216m0 == null || interfaceC15216m0.mo78473a();
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: a2 */
    public int mo630a2(InterfaceC12960e0 interfaceC12960e0, C1072a c1072a) throws C12980o0.c {
        return m78522m3(this.f82092J0, interfaceC12960e0, c1072a);
    }

    /* JADX INFO: renamed from: b3 */
    public final void m78557b3(Object obj) throws C20471p0 {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.f82117g1 == surface) {
            if (surface != null) {
                m78545P2();
                m78544O2();
                return;
            }
            return;
        }
        this.f82117g1 = surface;
        if (this.f82113Y0 == null) {
            this.f82102O0.m78728o(surface);
        }
        this.f82120s1 = false;
        int state = getState();
        InterfaceC12983q interfaceC12983qM69896N0 = m69896N0();
        if (interfaceC12983qM69896N0 != null && this.f82113Y0 == null) {
            C12988t c12988t = (C12988t) C18598a.m90016e(m69901P0());
            if (!m78534G2(c12988t) || this.f82111W0) {
                m69882F1();
                m69933n1();
            } else {
                m78558c3(interfaceC12983qM69896N0, m78533F2(c12988t));
            }
        }
        if (surface != null) {
            m78545P2();
        } else {
            this.f82088F1 = null;
            InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
            if (interfaceC15216m0 != null) {
                interfaceC15216m0.mo78492y();
            }
        }
        if (state == 2) {
            InterfaceC15216m0 interfaceC15216m1 = this.f82113Y0;
            if (interfaceC15216m1 != null) {
                interfaceC15216m1.mo78472A(true);
            } else {
                this.f82102O0.m78718e(true);
            }
        }
        m78548R2();
    }

    @Override // p273d3.AbstractC12952a0, p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: c */
    public boolean mo631c() {
        boolean zMo631c = super.mo631c();
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            return interfaceC15216m0.mo78484q(zMo631c);
        }
        if (zMo631c && (m69896N0() == null || this.f82090H1)) {
            return true;
        }
        return this.f82102O0.m78717d(zMo631c);
    }

    @Override // p273d3.AbstractC12952a0
    @TargetApi(29)
    /* JADX INFO: renamed from: c1 */
    public void mo632c1(C19652f c19652f) throws C20471p0 {
        if (this.f82112X0) {
            ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c19652f.f98248g);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4) {
                    if (b12 == 0 || b12 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        m78514a3((InterfaceC12983q) C18598a.m90016e(m69896N0()), bArr);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c3 */
    public final void m78558c3(InterfaceC12983q interfaceC12983q, Surface surface) {
        if (surface != null) {
            m78559d3(interfaceC12983q, surface);
        } else if (Build.VERSION.SDK_INT >= 35) {
            m78577t2(interfaceC12983q);
        } else {
            C11759a0.m64510a();
        }
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: d0 */
    public void mo633d0() {
        this.f82088F1 = null;
        this.f82099M1 = -9223372036854775807L;
        m78548R2();
        this.f82120s1 = false;
        this.f82093J1 = null;
        this.f82083A1 = true;
        try {
            super.mo633d0();
        } finally {
            this.f82096L0.m78634m(this.f73290A0);
            this.f82096L0.m78641t(C17587t0.f89713e);
        }
    }

    /* JADX INFO: renamed from: d3 */
    public void m78559d3(InterfaceC12983q interfaceC12983q, Surface surface) {
        interfaceC12983q.mo69963g(surface);
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: e0 */
    public void mo635e0(boolean z10, boolean z11) throws C20471p0 {
        super.mo635e0(z10, z11);
        boolean z12 = m96424U().f101126b;
        C18598a.m90018g((z12 && this.f82091I1 == 0) ? false : true);
        if (this.f82090H1 != z12) {
            this.f82090H1 = z12;
            m69882F1();
        }
        this.f82096L0.m78636o(this.f73290A0);
        if (!this.f82114Z0) {
            if (this.f82116b1 != null && this.f82113Y0 == null) {
                C15218o c15218oM78576s2 = m78576s2(this.f82092J0, this.f82102O0);
                c15218oM78576s2.m78686X(1);
                this.f82113Y0 = c15218oM78576s2.m78673K(0);
            }
            this.f82114Z0 = true;
        }
        if (this.f82113Y0 == null) {
            this.f82102O0.m78726m(m96423T());
            this.f82102O0.m78723j(!z11 ? 1 : 0);
        } else {
            m78574r2();
            this.f82115a1 = !z11 ? 1 : 0;
            m69884H0();
        }
    }

    /* JADX INFO: renamed from: e3 */
    public void m78560e3(List<InterfaceC17574n> list) {
        if (list.equals(InterfaceC17583r0.f89706a)) {
            InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
            if (interfaceC15216m0 == null || !interfaceC15216m0.isInitialized()) {
                return;
            }
            this.f82113Y0.mo78475e();
            return;
        }
        this.f82116b1 = list;
        InterfaceC15216m0 interfaceC15216m1 = this.f82113Y0;
        if (interfaceC15216m1 != null) {
            interfaceC15216m1.mo78482o(list);
        }
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: f0 */
    public void mo78561f0() {
        super.mo78561f0();
    }

    /* JADX INFO: renamed from: f3 */
    public boolean m78562f3(long j10, long j11, boolean z10) {
        return j10 < -500000 && !z10;
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: g0 */
    public void mo636g0(long j10, boolean z10) throws C20471p0 {
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null && !z10) {
            interfaceC15216m0.mo78493z(true);
        }
        super.mo636g0(j10, z10);
        if (this.f82113Y0 == null) {
            this.f82102O0.m78724k();
        }
        C15227x c15227x = this.f82107S0;
        if (c15227x != null) {
            c15227x.m78742d();
        }
        if (z10) {
            InterfaceC15216m0 interfaceC15216m1 = this.f82113Y0;
            if (interfaceC15216m1 != null) {
                interfaceC15216m1.mo78472A(false);
            } else {
                this.f82102O0.m78718e(false);
            }
        }
        m78548R2();
        this.f82125x1 = 0;
    }

    /* JADX INFO: renamed from: g3 */
    public boolean m78563g3(long j10, long j11, boolean z10) {
        return j10 < -30000 && !z10;
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // p273d3.AbstractC12952a0, p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: h */
    public void mo9056h(long j10, long j11) throws C20471p0 {
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            try {
                interfaceC15216m0.mo78477h(j10, j11);
            } catch (InterfaceC15216m0.c e10) {
                throw m96421R(e10, e10.f82158a, ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE);
            }
        }
        super.mo9056h(j10, j11);
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: h0 */
    public void mo637h0() {
        super.mo637h0();
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 == null || !this.f82094K0) {
            return;
        }
        interfaceC15216m0.release();
    }

    /* JADX INFO: renamed from: h3 */
    public boolean m78564h3(long j10, long j11) {
        return j10 < -30000 && j11 > 100000;
    }

    /* JADX INFO: renamed from: i3 */
    public boolean m78565i3() {
        return true;
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: j0 */
    public void mo638j0() {
        try {
            super.mo638j0();
        } finally {
            this.f82114Z0 = false;
            this.f82097L1 = -9223372036854775807L;
            m78554X2();
        }
    }

    /* JADX INFO: renamed from: j3 */
    public boolean m78566j3(C12988t c12988t) {
        return Build.VERSION.SDK_INT >= 35 && c12988t.f73462k;
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: k0 */
    public void mo639k0() {
        super.mo639k0();
        this.f82124w1 = 0;
        this.f82123v1 = m96423T().mo90077a();
        this.f82084B1 = 0L;
        this.f82085C1 = 0;
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            interfaceC15216m0.mo78489v();
        } else {
            this.f82102O0.m78721h();
        }
    }

    /* JADX INFO: renamed from: k3 */
    public boolean m78567k3(C12988t c12988t) {
        if (this.f82090H1 || m78572q2(c12988t.f73452a)) {
            return false;
        }
        return !c12988t.f73458g || PlaceholderSurface.isSecureSupported(this.f82092J0);
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: l0 */
    public void mo640l0() {
        m78540K2();
        m78542M2();
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            interfaceC15216m0.mo78488u();
        } else {
            this.f82102O0.m78722i();
        }
        C15227x c15227x = this.f82107S0;
        if (c15227x != null) {
            c15227x.m78742d();
        }
        super.mo640l0();
    }

    /* JADX INFO: renamed from: l3 */
    public void m78568l3(InterfaceC12983q interfaceC12983q, int i10, long j10) {
        C18633r0.m90317a("skipVideoBuffer");
        interfaceC12983q.mo69969m(i10, false);
        C18633r0.m90318b();
        this.f73290A0.f100694f++;
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i
    /* JADX INFO: renamed from: m0 */
    public void mo9057m0(C1072a[] c1072aArr, long j10, long j11, InterfaceC13505c0.b bVar) throws C20471p0 {
        super.mo9057m0(c1072aArr, j10, j11, bVar);
        m78573q3(bVar);
        C15227x c15227x = this.f82107S0;
        if (c15227x != null) {
            c15227x.m78742d();
        }
    }

    /* JADX INFO: renamed from: o3 */
    public void m78569o3(int i10, int i11) {
        C20434j c20434j = this.f73290A0;
        c20434j.f100696h += i10;
        int i12 = i10 + i11;
        c20434j.f100695g += i12;
        this.f82124w1 += i12;
        int i13 = this.f82125x1 + i12;
        this.f82125x1 = i13;
        c20434j.f100697i = Math.max(i13, c20434j.f100697i);
        int i14 = this.f82098M0;
        if (i14 <= 0 || this.f82124w1 < i14) {
            return;
        }
        m78540K2();
    }

    @Override // p273d3.AbstractC12952a0, p745y2.AbstractC20428i, p745y2.C20503u3.b
    /* JADX INFO: renamed from: p */
    public void mo641p(int i10, Object obj) throws C20471p0 {
        if (i10 == 1) {
            m78557b3(obj);
            return;
        }
        if (i10 == 7) {
            InterfaceC15225v interfaceC15225v = (InterfaceC15225v) C18598a.m90016e(obj);
            this.f82095K1 = interfaceC15225v;
            InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
            if (interfaceC15216m0 != null) {
                interfaceC15216m0.mo78485r(interfaceC15225v);
                return;
            }
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) C18598a.m90016e(obj)).intValue();
            if (this.f82091I1 != iIntValue) {
                this.f82091I1 = iIntValue;
                if (this.f82090H1) {
                    m69882F1();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 == 4) {
            this.f82121t1 = ((Integer) C18598a.m90016e(obj)).intValue();
            InterfaceC12983q interfaceC12983qM69896N0 = m69896N0();
            if (interfaceC12983qM69896N0 != null) {
                interfaceC12983qM69896N0.mo69961e(this.f82121t1);
                return;
            }
            return;
        }
        if (i10 == 5) {
            int iIntValue2 = ((Integer) C18598a.m90016e(obj)).intValue();
            this.f82122u1 = iIntValue2;
            InterfaceC15216m0 interfaceC15216m1 = this.f82113Y0;
            if (interfaceC15216m1 != null) {
                interfaceC15216m1.mo78490w(iIntValue2);
                return;
            } else {
                this.f82102O0.m78725l(iIntValue2);
                return;
            }
        }
        if (i10 == 13) {
            m78560e3((List) C18598a.m90016e(obj));
            return;
        }
        if (i10 == 14) {
            C18617j0 c18617j0 = (C18617j0) C18598a.m90016e(obj);
            if (c18617j0.m90172b() == 0 || c18617j0.m90171a() == 0) {
                return;
            }
            this.f82119r1 = c18617j0;
            InterfaceC15216m0 interfaceC15216m2 = this.f82113Y0;
            if (interfaceC15216m2 != null) {
                interfaceC15216m2.mo78481n((Surface) C18598a.m90020i(this.f82117g1), c18617j0);
                return;
            }
            return;
        }
        switch (i10) {
            case 16:
                this.f82089G1 = ((Integer) C18598a.m90016e(obj)).intValue();
                m78524n3();
                break;
            case 17:
                Surface surface = this.f82117g1;
                m78557b3(null);
                ((C15211k) C18598a.m90016e(obj)).mo641p(1, surface);
                break;
            case 18:
                C20391b4 c20391b4 = this.f82127z1;
                boolean z10 = c20391b4 != null && c20391b4.f100489d;
                C20391b4 c20391b5 = (C20391b4) obj;
                this.f82127z1 = c20391b5;
                if (z10 != (c20391b5 != null && c20391b5.f100489d)) {
                    m69920c2();
                }
                break;
            default:
                super.mo641p(i10, obj);
                break;
        }
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: p1 */
    public boolean mo69935p1(C1072a c1072a) throws C20471p0 {
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 == null || interfaceC15216m0.isInitialized()) {
            return true;
        }
        try {
            return this.f82113Y0.mo78486s(c1072a);
        } catch (InterfaceC15216m0.c e10) {
            throw m96421R(e10, c1072a, NodeType.E_PARTICLE);
        }
    }

    /* JADX INFO: renamed from: p2 */
    public void m78570p2(InterfaceC15216m0 interfaceC15216m0, int i10, C1072a c1072a, int i11) {
        List<InterfaceC17574n> listM79719C = this.f82116b1;
        if (listM79719C == null) {
            listM79719C = AbstractC15407z.m79719C();
        }
        interfaceC15216m0.mo78478k(i10, c1072a, m69917Z0(), i11, listM79719C);
    }

    /* JADX INFO: renamed from: p3 */
    public final void m78571p3(long j10) {
        int i10 = 0;
        while (true) {
            Long lPeek = this.f82108T0.peek();
            if (lPeek == null || lPeek.longValue() >= j10) {
                break;
            }
            i10++;
            this.f82108T0.poll();
        }
        m78569o3(i10, 0);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: q1 */
    public void mo643q1(Exception exc) {
        C18642w.m90340e("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f82096L0.m78640s(exc);
    }

    /* JADX INFO: renamed from: q2 */
    public boolean m78572q2(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C15211k.class) {
            try {
                if (!f82081Q1) {
                    f82082R1 = m78527w2();
                    f82081Q1 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f82082R1;
    }

    /* JADX INFO: renamed from: q3 */
    public final void m78573q3(InterfaceC13505c0.b bVar) {
        AbstractC17569k0 abstractC17569k0M96431b0 = m96431b0();
        if (abstractC17569k0M96431b0.m85736q()) {
            this.f82099M1 = -9223372036854775807L;
        } else {
            this.f82099M1 = abstractC17569k0M96431b0.mo72528h(((InterfaceC13505c0.b) C18598a.m90016e(bVar)).f75577a, new AbstractC17569k0.b()).m85747j();
        }
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: r1 */
    public void mo644r1(String str, InterfaceC12983q.a aVar, long j10, long j11) {
        this.f82096L0.m78632k(str, j10, j11);
        this.f82111W0 = m78572q2(str);
        this.f82112X0 = ((C12988t) C18598a.m90016e(m69901P0())).m70108q();
        m78548R2();
    }

    /* JADX INFO: renamed from: r2 */
    public final void m78574r2() {
        this.f82113Y0.mo78483p(new a(), C16853q.m84205a());
        InterfaceC15225v interfaceC15225v = this.f82095K1;
        if (interfaceC15225v != null) {
            this.f82113Y0.mo78485r(interfaceC15225v);
        }
        if (this.f82117g1 != null && !this.f82119r1.equals(C18617j0.f94461c)) {
            this.f82113Y0.mo78481n(this.f82117g1, this.f82119r1);
        }
        this.f82113Y0.mo78490w(this.f82122u1);
        this.f82113Y0.mo78491x(m69918a1());
        List<InterfaceC17574n> list = this.f82116b1;
        if (list != null) {
            this.f82113Y0.mo78482o(list);
        }
    }

    /* JADX INFO: renamed from: r3 */
    public void m78575r3(long j10) {
        this.f73290A0.m96449a(j10);
        this.f82084B1 += j10;
        this.f82085C1++;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: s1 */
    public void mo646s1(String str) {
        this.f82096L0.m78633l(str);
    }

    /* JADX INFO: renamed from: s2 */
    public C15218o m78576s2(Context context, C15226w c15226w) {
        return new C15218o.b(context, c15226w).m78704h(true).m78703g(m96423T()).m78702f();
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: t1 */
    public C20440k mo647t1(C20507v2 c20507v2) throws C20471p0 {
        C20440k c20440kMo647t1 = super.mo647t1(c20507v2);
        this.f82096L0.m78637p((C1072a) C18598a.m90016e(c20507v2.f101089b), c20440kMo647t1);
        C15227x c15227x = this.f82107S0;
        if (c15227x != null) {
            c15227x.m78742d();
        }
        return c20440kMo647t1;
    }

    /* JADX INFO: renamed from: t2 */
    public void m78577t2(InterfaceC12983q interfaceC12983q) {
        interfaceC12983q.mo69971o();
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: u0 */
    public C20440k mo650u0(C12988t c12988t, C1072a c1072a, C1072a c1072a2) {
        C20440k c20440kM70098e = c12988t.m70098e(c1072a, c1072a2);
        int i10 = c20440kM70098e.f100712e;
        e eVar = (e) C18598a.m90016e(this.f82110V0);
        if (c1072a2.f4711v > eVar.f82147a || c1072a2.f4712w > eVar.f82148b) {
            i10 |= 256;
        }
        if (m78512C2(c12988t, c1072a2) > eVar.f82149c) {
            i10 |= 64;
        }
        int i11 = i10;
        return new C20440k(c12988t.f73452a, c1072a, c1072a2, i11 != 0 ? 0 : c20440kM70098e.f100711d, i11);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: u1 */
    public void mo651u1(C1072a c1072a, MediaFormat mediaFormat) {
        int integer;
        int i10;
        InterfaceC12983q interfaceC12983qM69896N0 = m69896N0();
        if (interfaceC12983qM69896N0 != null) {
            interfaceC12983qM69896N0.mo69961e(this.f82121t1);
        }
        if (this.f82090H1) {
            i10 = c1072a.f4711v;
            integer = c1072a.f4712w;
        } else {
            C18598a.m90016e(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i10 = integer2;
        }
        float f10 = c1072a.f4674B;
        int i11 = c1072a.f4673A;
        if (i11 == 90 || i11 == 270) {
            f10 = 1.0f / f10;
            int i12 = integer;
            integer = i10;
            i10 = i12;
        }
        this.f82087E1 = new C17587t0(i10, integer, f10);
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 == null || !this.f82101N1) {
            this.f82102O0.m78727n(c1072a.f4715z);
        } else {
            m78570p2(interfaceC15216m0, 1, c1072a.m5405b().m5453D0(i10).m5472h0(integer).m5485u0(f10).m5454P(), this.f82115a1);
            this.f82115a1 = 2;
        }
        this.f82101N1 = false;
    }

    @Override // p273d3.AbstractC12952a0, p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: v */
    public void mo69938v(float f10, float f11) throws C20471p0 {
        super.mo69938v(f10, f11);
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            interfaceC15216m0.mo78491x(f10);
        } else {
            this.f82102O0.m78729p(f10);
        }
        C15227x c15227x = this.f82107S0;
        if (c15227x != null) {
            c15227x.m78743e(f10);
        }
    }

    /* JADX INFO: renamed from: v2 */
    public void m78578v2(InterfaceC12983q interfaceC12983q, int i10, long j10) {
        C18633r0.m90317a("dropVideoBuffer");
        interfaceC12983q.mo69969m(i10, false);
        C18633r0.m90318b();
        m78569o3(0, 1);
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: w1 */
    public void mo69941w1(long j10) {
        super.mo69941w1(j10);
        if (this.f82090H1) {
            return;
        }
        this.f82126y1--;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: x1 */
    public void mo656x1() {
        super.mo656x1();
        InterfaceC15216m0 interfaceC15216m0 = this.f82113Y0;
        if (interfaceC15216m0 != null) {
            interfaceC15216m0.mo78476g();
            if (this.f82097L1 == -9223372036854775807L) {
                this.f82097L1 = m69917Z0();
            }
            this.f82113Y0.mo78479l(m78579x2());
        } else {
            this.f82102O0.m78723j(2);
        }
        this.f82101N1 = true;
        m78548R2();
    }

    /* JADX INFO: renamed from: x2 */
    public long m78579x2() {
        return -this.f82097L1;
    }

    @Override // p273d3.AbstractC12952a0
    /* JADX INFO: renamed from: y1 */
    public void mo69942y1(C19652f c19652f) throws C20471p0 {
        ByteBuffer byteBuffer;
        if (this.f82105Q0 != null && ((C12988t) C18598a.m90016e(m69901P0())).f73453b.equals("video/av01") && (byteBuffer = c19652f.f98245d) != null) {
            this.f82105Q0.m78444b(byteBuffer);
        }
        this.f82103O1 = 0;
        int iMo69899O0 = mo69899O0(c19652f);
        if ((Build.VERSION.SDK_INT < 34 || (iMo69899O0 & 32) == 0) && !this.f82090H1) {
            this.f82126y1++;
        }
    }
}
