package md;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.UIMsg;
import com.google.android.exoplayer2.video.DummySurface;
import com.umeng.analytics.pro.C11759a0;
import java.nio.ByteBuffer;
import java.util.List;
import kg.AbstractC15407z;
import p413jc.AbstractC14829o;
import p413jc.C14827m;
import p413jc.C14828n;
import p413jc.C14836v;
import p413jc.InterfaceC14826l;
import p413jc.InterfaceC14831q;
import p456ld.C15678a;
import p456ld.C15699k0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15713v;
import p456ld.C15714w;
import p640tb.C18822o1;
import p640tb.C18827p1;
import p640tb.C18835r;
import p640tb.InterfaceC18754a3;
import p701wb.C19690e;
import p701wb.C19692g;
import p701wb.C19694i;

/* JADX INFO: renamed from: md.h */
/* JADX INFO: loaded from: classes3.dex */
public class C15959h extends AbstractC14829o {

    /* JADX INFO: renamed from: C1 */
    public static final int[] f84524C1 = {ScreenUtil.DEFAULT_HEIGHT, FeatureCodes.ADVANCE_BEAUTY, 1440, 1280, 960, 854, ScreenUtil.SCREEN_SIZE_Y_LARGE, UIMsg.MsgDefine.MSG_NETWORK_CHANNEL, 480};

    /* JADX INFO: renamed from: D1 */
    public static boolean f84525D1;

    /* JADX INFO: renamed from: E1 */
    public static boolean f84526E1;

    /* JADX INFO: renamed from: A1 */
    public b f84527A1;

    /* JADX INFO: renamed from: B1 */
    public InterfaceC15962k f84528B1;

    /* JADX INFO: renamed from: G0 */
    public final Context f84529G0;

    /* JADX INFO: renamed from: H0 */
    public final C15964m f84530H0;

    /* JADX INFO: renamed from: I0 */
    public final InterfaceC15975x.a f84531I0;

    /* JADX INFO: renamed from: J0 */
    public final long f84532J0;

    /* JADX INFO: renamed from: K0 */
    public final int f84533K0;

    /* JADX INFO: renamed from: L0 */
    public final boolean f84534L0;

    /* JADX INFO: renamed from: M0 */
    public a f84535M0;

    /* JADX INFO: renamed from: N0 */
    public boolean f84536N0;

    /* JADX INFO: renamed from: O0 */
    public boolean f84537O0;

    /* JADX INFO: renamed from: P0 */
    public Surface f84538P0;

    /* JADX INFO: renamed from: Q0 */
    public DummySurface f84539Q0;

    /* JADX INFO: renamed from: R0 */
    public boolean f84540R0;

    /* JADX INFO: renamed from: S0 */
    public int f84541S0;

    /* JADX INFO: renamed from: T0 */
    public boolean f84542T0;

    /* JADX INFO: renamed from: U0 */
    public boolean f84543U0;

    /* JADX INFO: renamed from: V0 */
    public boolean f84544V0;

    /* JADX INFO: renamed from: W0 */
    public long f84545W0;

    /* JADX INFO: renamed from: X0 */
    public long f84546X0;

    /* JADX INFO: renamed from: Y0 */
    public long f84547Y0;

    /* JADX INFO: renamed from: Z0 */
    public int f84548Z0;

    /* JADX INFO: renamed from: a1 */
    public int f84549a1;

    /* JADX INFO: renamed from: b1 */
    public int f84550b1;

    /* JADX INFO: renamed from: g1 */
    public long f84551g1;

    /* JADX INFO: renamed from: p1 */
    public long f84552p1;

    /* JADX INFO: renamed from: r1 */
    public long f84553r1;

    /* JADX INFO: renamed from: s1 */
    public int f84554s1;

    /* JADX INFO: renamed from: t1 */
    public int f84555t1;

    /* JADX INFO: renamed from: u1 */
    public int f84556u1;

    /* JADX INFO: renamed from: v1 */
    public int f84557v1;

    /* JADX INFO: renamed from: w1 */
    public float f84558w1;

    /* JADX INFO: renamed from: x1 */
    public C15977z f84559x1;

    /* JADX INFO: renamed from: y1 */
    public boolean f84560y1;

    /* JADX INFO: renamed from: z1 */
    public int f84561z1;

    /* JADX INFO: renamed from: md.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f84562a;

        /* JADX INFO: renamed from: b */
        public final int f84563b;

        /* JADX INFO: renamed from: c */
        public final int f84564c;

        public a(int i10, int i11, int i12) {
            this.f84562a = i10;
            this.f84563b = i11;
            this.f84564c = i12;
        }
    }

    /* JADX INFO: renamed from: md.h$b */
    public final class b implements InterfaceC14826l.c, Handler.Callback {

        /* JADX INFO: renamed from: a */
        public final Handler f84565a;

        public b(InterfaceC14826l interfaceC14826l) {
            Handler handlerM80658v = C15703m0.m80658v(this);
            this.f84565a = handlerM80658v;
            interfaceC14826l.mo76853a(this, handlerM80658v);
        }

        @Override // p413jc.InterfaceC14826l.c
        /* JADX INFO: renamed from: a */
        public void mo76926a(InterfaceC14826l interfaceC14826l, long j10, long j11) {
            if (C15703m0.f83822a >= 30) {
                m81527b(j10);
            } else {
                this.f84565a.sendMessageAtFrontOfQueue(Message.obtain(this.f84565a, 0, (int) (j10 >> 32), (int) j10));
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m81527b(long j10) {
            C15959h c15959h = C15959h.this;
            if (this != c15959h.f84527A1) {
                return;
            }
            if (j10 == Long.MAX_VALUE) {
                c15959h.m81509V1();
                return;
            }
            try {
                c15959h.m81508U1(j10);
            } catch (C18835r e10) {
                C15959h.this.m77011k1(e10);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m81527b(C15703m0.m80596K0(message.arg1, message.arg2));
            return true;
        }
    }

    public C15959h(Context context, InterfaceC14826l.b bVar, InterfaceC14831q interfaceC14831q, long j10, boolean z10, Handler handler, InterfaceC15975x interfaceC15975x, int i10, float f10) {
        super(2, bVar, interfaceC14831q, z10, f10);
        this.f84532J0 = j10;
        this.f84533K0 = i10;
        Context applicationContext = context.getApplicationContext();
        this.f84529G0 = applicationContext;
        this.f84530H0 = new C15964m(applicationContext);
        this.f84531I0 = new InterfaceC15975x.a(handler, interfaceC15975x);
        this.f84534L0 = m81486B1();
        this.f84546X0 = -9223372036854775807L;
        this.f84555t1 = -1;
        this.f84556u1 = -1;
        this.f84558w1 = -1.0f;
        this.f84541S0 = 1;
        this.f84561z1 = 0;
        m81525y1();
    }

    /* JADX INFO: renamed from: A1 */
    public static void m81485A1(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i10);
    }

    /* JADX INFO: renamed from: B1 */
    public static boolean m81486B1() {
        return "NVIDIA".equals(C15703m0.f83824c);
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: D1 */
    public static boolean m81487D1() {
        /*
            Method dump skipped, instruction units count: 3062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: md.C15959h.m81487D1():boolean");
    }

    /* JADX INFO: renamed from: E1 */
    private static int m81488E1(C14828n c14828n, C18822o1 c18822o1) {
        int iM80638l;
        int iIntValue;
        int i10 = c18822o1.f95619q;
        int i11 = c18822o1.f95620r;
        if (i10 == -1 || i11 == -1) {
            return -1;
        }
        String str = c18822o1.f95614l;
        if ("video/dolby-vision".equals(str)) {
            Pair<Integer, Integer> pairM77075q = C14836v.m77075q(c18822o1);
            str = (pairM77075q == null || !((iIntValue = ((Integer) pairM77075q.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.getClass();
        int i12 = 4;
        switch (str) {
            case "video/3gpp":
            case "video/mp4v-es":
            case "video/x-vnd.on2.vp8":
                iM80638l = i10 * i11;
                i12 = 2;
                return (iM80638l * 3) / (i12 * 2);
            case "video/hevc":
            case "video/x-vnd.on2.vp9":
                iM80638l = i10 * i11;
                return (iM80638l * 3) / (i12 * 2);
            case "video/avc":
                String str2 = C15703m0.f83825d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(C15703m0.f83824c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && c14828n.f80794g)))) {
                    return -1;
                }
                iM80638l = C15703m0.m80638l(i10, 16) * C15703m0.m80638l(i11, 16) * 256;
                i12 = 2;
                return (iM80638l * 3) / (i12 * 2);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: F1 */
    public static Point m81489F1(C14828n c14828n, C18822o1 c18822o1) {
        int i10 = c18822o1.f95620r;
        int i11 = c18822o1.f95619q;
        boolean z10 = i10 > i11;
        int i12 = z10 ? i10 : i11;
        if (z10) {
            i10 = i11;
        }
        float f10 = i10 / i12;
        for (int i13 : f84524C1) {
            int i14 = (int) (i13 * f10);
            if (i13 <= i12 || i14 <= i10) {
                break;
            }
            if (C15703m0.f83822a >= 21) {
                int i15 = z10 ? i14 : i13;
                if (!z10) {
                    i13 = i14;
                }
                Point pointM76943b = c14828n.m76943b(i15, i13);
                if (c14828n.m76953u(pointM76943b.x, pointM76943b.y, c18822o1.f95621s)) {
                    return pointM76943b;
                }
            } else {
                try {
                    int iM80638l = C15703m0.m80638l(i13, 16) * 16;
                    int iM80638l2 = C15703m0.m80638l(i14, 16) * 16;
                    if (iM80638l * iM80638l2 <= C14836v.m77054J()) {
                        int i16 = z10 ? iM80638l2 : iM80638l;
                        if (!z10) {
                            iM80638l = iM80638l2;
                        }
                        return new Point(i16, iM80638l);
                    }
                } catch (C14836v.c unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: H1 */
    public static List<C14828n> m81490H1(InterfaceC14831q interfaceC14831q, C18822o1 c18822o1, boolean z10, boolean z11) throws C14836v.c {
        String str = c18822o1.f95614l;
        if (str == null) {
            return AbstractC15407z.m79719C();
        }
        List<C14828n> listMo77043a = interfaceC14831q.mo77043a(str, z10, z11);
        String strM77071m = C14836v.m77071m(c18822o1);
        if (strM77071m == null) {
            return AbstractC15407z.m79735w(listMo77043a);
        }
        return AbstractC15407z.m79731s().m79745k(listMo77043a).m79745k(interfaceC14831q.mo77043a(strM77071m, z10, z11)).m79747m();
    }

    /* JADX INFO: renamed from: I1 */
    public static int m81491I1(C14828n c14828n, C18822o1 c18822o1) {
        if (c18822o1.f95615m == -1) {
            return m81488E1(c14828n, c18822o1);
        }
        int size = c18822o1.f95616n.size();
        int length = 0;
        for (int i10 = 0; i10 < size; i10++) {
            length += c18822o1.f95616n.get(i10).length;
        }
        return c18822o1.f95615m + length;
    }

    /* JADX INFO: renamed from: K1 */
    public static boolean m81492K1(long j10) {
        return j10 < -30000;
    }

    /* JADX INFO: renamed from: L1 */
    public static boolean m81493L1(long j10) {
        return j10 < -500000;
    }

    /* JADX INFO: renamed from: Z1 */
    public static void m81494Z1(InterfaceC14826l interfaceC14826l, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        interfaceC14826l.mo76856d(bundle);
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: A0 */
    public List<C14828n> mo76968A0(InterfaceC14831q interfaceC14831q, C18822o1 c18822o1, boolean z10) throws C14836v.c {
        return C14836v.m77079u(m81490H1(interfaceC14831q, c18822o1, z10, this.f84560y1), c18822o1);
    }

    @Override // p413jc.AbstractC14829o
    @TargetApi(17)
    /* JADX INFO: renamed from: C0 */
    public InterfaceC14826l.a mo76970C0(C14828n c14828n, C18822o1 c18822o1, MediaCrypto mediaCrypto, float f10) {
        DummySurface dummySurface = this.f84539Q0;
        if (dummySurface != null && dummySurface.secure != c14828n.f80794g) {
            m81510W1();
        }
        String str = c14828n.f80790c;
        a aVarM81498G1 = m81498G1(c14828n, c18822o1, m91085L());
        this.f84535M0 = aVarM81498G1;
        MediaFormat mediaFormatM81499J1 = m81499J1(c18822o1, str, aVarM81498G1, f10, this.f84534L0, this.f84560y1 ? this.f84561z1 : 0);
        if (this.f84538P0 == null) {
            if (!m81519g2(c14828n)) {
                C11759a0.m64510a();
                return null;
            }
            if (this.f84539Q0 == null) {
                this.f84539Q0 = DummySurface.newInstanceV17(this.f84529G0, c14828n.f80794g);
            }
            this.f84538P0 = this.f84539Q0;
        }
        return InterfaceC14826l.a.m76925b(c14828n, mediaFormatM81499J1, c18822o1, this.f84538P0, mediaCrypto);
    }

    /* JADX INFO: renamed from: C1 */
    public void m81497C1(InterfaceC14826l interfaceC14826l, int i10, long j10) {
        C15699k0.m80559a("dropVideoBuffer");
        interfaceC14826l.mo76865m(i10, false);
        C15699k0.m80561c();
        m81521i2(0, 1);
    }

    @Override // p413jc.AbstractC14829o
    @TargetApi(29)
    /* JADX INFO: renamed from: F0 */
    public void mo76973F0(C19692g c19692g) throws C18835r {
        if (this.f84537O0) {
            ByteBuffer byteBuffer = (ByteBuffer) C15678a.m80393e(c19692g.f98374f);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 == -75 && s10 == 60 && s11 == 1 && b11 == 4 && b12 == 0) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    m81494Z1(m77032v0(), bArr);
                }
            }
        }
    }

    /* JADX INFO: renamed from: G1 */
    public a m81498G1(C14828n c14828n, C18822o1 c18822o1, C18822o1[] c18822o1Arr) {
        int iM81488E1;
        int iMax = c18822o1.f95619q;
        int iMax2 = c18822o1.f95620r;
        int iM81491I1 = m81491I1(c14828n, c18822o1);
        if (c18822o1Arr.length == 1) {
            if (iM81491I1 != -1 && (iM81488E1 = m81488E1(c14828n, c18822o1)) != -1) {
                iM81491I1 = Math.min((int) (iM81491I1 * 1.5f), iM81488E1);
            }
            return new a(iMax, iMax2, iM81491I1);
        }
        int length = c18822o1Arr.length;
        boolean z10 = false;
        for (int i10 = 0; i10 < length; i10++) {
            C18822o1 c18822o1M91448E = c18822o1Arr[i10];
            if (c18822o1.f95626x != null && c18822o1M91448E.f95626x == null) {
                c18822o1M91448E = c18822o1M91448E.m91414b().m91453J(c18822o1.f95626x).m91448E();
            }
            if (c14828n.m76944e(c18822o1, c18822o1M91448E).f98384d != 0) {
                int i11 = c18822o1M91448E.f95619q;
                z10 |= i11 == -1 || c18822o1M91448E.f95620r == -1;
                iMax = Math.max(iMax, i11);
                iMax2 = Math.max(iMax2, c18822o1M91448E.f95620r);
                iM81491I1 = Math.max(iM81491I1, m81491I1(c14828n, c18822o1M91448E));
            }
        }
        if (z10) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Resolutions unknown. Codec max resolution: ");
            sb2.append(iMax);
            sb2.append("x");
            sb2.append(iMax2);
            C15710s.m80717i("MediaCodecVideoRenderer", sb2.toString());
            Point pointM81489F1 = m81489F1(c14828n, c18822o1);
            if (pointM81489F1 != null) {
                iMax = Math.max(iMax, pointM81489F1.x);
                iMax2 = Math.max(iMax2, pointM81489F1.y);
                iM81491I1 = Math.max(iM81491I1, m81488E1(c14828n, c18822o1.m91414b().m91479j0(iMax).m91460Q(iMax2).m91448E()));
                StringBuilder sb3 = new StringBuilder(57);
                sb3.append("Codec max resolution adjusted to: ");
                sb3.append(iMax);
                sb3.append("x");
                sb3.append(iMax2);
                C15710s.m80717i("MediaCodecVideoRenderer", sb3.toString());
            }
        }
        return new a(iMax, iMax2, iM81491I1);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    /* JADX INFO: renamed from: J1 */
    public MediaFormat m81499J1(C18822o1 c18822o1, String str, a aVar, float f10, boolean z10, int i10) {
        Pair<Integer, Integer> pairM77075q;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", c18822o1.f95619q);
        mediaFormat.setInteger("height", c18822o1.f95620r);
        C15713v.m80727e(mediaFormat, c18822o1.f95616n);
        C15713v.m80725c(mediaFormat, "frame-rate", c18822o1.f95621s);
        C15713v.m80726d(mediaFormat, "rotation-degrees", c18822o1.f95622t);
        C15713v.m80724b(mediaFormat, c18822o1.f95626x);
        if ("video/dolby-vision".equals(c18822o1.f95614l) && (pairM77075q = C14836v.m77075q(c18822o1)) != null) {
            C15713v.m80726d(mediaFormat, "profile", ((Integer) pairM77075q.first).intValue());
        }
        mediaFormat.setInteger("max-width", aVar.f84562a);
        mediaFormat.setInteger("max-height", aVar.f84563b);
        C15713v.m80726d(mediaFormat, "max-input-size", aVar.f84564c);
        if (C15703m0.f83822a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            m81485A1(mediaFormat, i10);
        }
        return mediaFormat;
    }

    /* JADX INFO: renamed from: M1 */
    public boolean m81500M1(long j10, boolean z10) throws C18835r {
        int iM91089W = m91089W(j10);
        if (iM91089W == 0) {
            return false;
        }
        C19690e c19690e = this.f80803B0;
        if (z10) {
            c19690e.f98361d += iM91089W;
            c19690e.f98363f += this.f84550b1;
        } else {
            c19690e.f98367j++;
            m81521i2(iM91089W, this.f84550b1);
        }
        m77025s0();
        return true;
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: N */
    public void mo45227N() {
        m81525y1();
        m81524x1();
        this.f84540R0 = false;
        this.f84527A1 = null;
        try {
            super.mo45227N();
        } finally {
            this.f84531I0.m81584m(this.f80803B0);
        }
    }

    /* JADX INFO: renamed from: N1 */
    public final void m81501N1() {
        if (this.f84548Z0 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f84531I0.m81585n(this.f84548Z0, jElapsedRealtime - this.f84547Y0);
            this.f84548Z0 = 0;
            this.f84547Y0 = jElapsedRealtime;
        }
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: O */
    public void mo76979O(boolean z10, boolean z11) throws C18835r {
        super.mo76979O(z10, z11);
        boolean z12 = m91081H().f95280a;
        C15678a.m80394f((z12 && this.f84561z1 == 0) ? false : true);
        if (this.f84560y1 != z12) {
            this.f84560y1 = z12;
            m77001c1();
        }
        this.f84531I0.m81586o(this.f80803B0);
        this.f84543U0 = z11;
        this.f84544V0 = false;
    }

    /* JADX INFO: renamed from: O1 */
    public void m81502O1() {
        this.f84544V0 = true;
        if (this.f84542T0) {
            return;
        }
        this.f84542T0 = true;
        this.f84531I0.m81588q(this.f84538P0);
        this.f84540R0 = true;
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: P */
    public void mo45228P(long j10, boolean z10) throws C18835r {
        super.mo45228P(j10, z10);
        m81524x1();
        this.f84530H0.m81541j();
        this.f84551g1 = -9223372036854775807L;
        this.f84545W0 = -9223372036854775807L;
        this.f84549a1 = 0;
        if (z10) {
            m81513a2();
        } else {
            this.f84546X0 = -9223372036854775807L;
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: P0 */
    public void mo76981P0(Exception exc) {
        C15710s.m80712d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f84531I0.m81590s(exc);
    }

    /* JADX INFO: renamed from: P1 */
    public final void m81503P1() {
        int i10 = this.f84554s1;
        if (i10 != 0) {
            this.f84531I0.m81589r(this.f84553r1, i10);
            this.f84553r1 = 0L;
            this.f84554s1 = 0;
        }
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    @TargetApi(17)
    /* JADX INFO: renamed from: Q */
    public void mo76982Q() {
        try {
            super.mo76982Q();
        } finally {
            if (this.f84539Q0 != null) {
                m81510W1();
            }
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: Q0 */
    public void mo76983Q0(String str, InterfaceC14826l.a aVar, long j10, long j11) {
        this.f84531I0.m81582k(str, j10, j11);
        this.f84536N0 = m81526z1(str);
        this.f84537O0 = ((C14828n) C15678a.m80393e(m77034w0())).m76950n();
        if (C15703m0.f83822a < 23 || !this.f84560y1) {
            return;
        }
        this.f84527A1 = new b((InterfaceC14826l) C15678a.m80393e(m77032v0()));
    }

    /* JADX INFO: renamed from: Q1 */
    public final void m81504Q1() {
        int i10 = this.f84555t1;
        if (i10 == -1 && this.f84556u1 == -1) {
            return;
        }
        C15977z c15977z = this.f84559x1;
        if (c15977z != null && c15977z.f84641a == i10 && c15977z.f84642b == this.f84556u1 && c15977z.f84643c == this.f84557v1 && c15977z.f84644d == this.f84558w1) {
            return;
        }
        C15977z c15977z2 = new C15977z(this.f84555t1, this.f84556u1, this.f84557v1, this.f84558w1);
        this.f84559x1 = c15977z2;
        this.f84531I0.m81591t(c15977z2);
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: R */
    public void mo76984R() {
        super.mo76984R();
        this.f84548Z0 = 0;
        this.f84547Y0 = SystemClock.elapsedRealtime();
        this.f84552p1 = SystemClock.elapsedRealtime() * 1000;
        this.f84553r1 = 0L;
        this.f84554s1 = 0;
        this.f84530H0.m81542k();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: R0 */
    public void mo76985R0(String str) {
        this.f84531I0.m81583l(str);
    }

    /* JADX INFO: renamed from: R1 */
    public final void m81505R1() {
        if (this.f84540R0) {
            this.f84531I0.m81588q(this.f84538P0);
        }
    }

    @Override // p413jc.AbstractC14829o, p640tb.AbstractC18775f
    /* JADX INFO: renamed from: S */
    public void mo76986S() {
        this.f84546X0 = -9223372036854775807L;
        m81501N1();
        m81503P1();
        this.f84530H0.m81543l();
        super.mo76986S();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: S0 */
    public C19694i mo76987S0(C18827p1 c18827p1) throws C18835r {
        C19694i c19694iMo76987S0 = super.mo76987S0(c18827p1);
        this.f84531I0.m81587p(c18827p1.f95686b, c19694iMo76987S0);
        return c19694iMo76987S0;
    }

    /* JADX INFO: renamed from: S1 */
    public final void m81506S1() {
        C15977z c15977z = this.f84559x1;
        if (c15977z != null) {
            this.f84531I0.m81591t(c15977z);
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: T0 */
    public void mo76988T0(C18822o1 c18822o1, MediaFormat mediaFormat) {
        InterfaceC14826l interfaceC14826lM77032v0 = m77032v0();
        if (interfaceC14826lM77032v0 != null) {
            interfaceC14826lM77032v0.mo76857e(this.f84541S0);
        }
        if (this.f84560y1) {
            this.f84555t1 = c18822o1.f95619q;
            this.f84556u1 = c18822o1.f95620r;
        } else {
            C15678a.m80393e(mediaFormat);
            boolean z10 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            this.f84555t1 = z10 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            this.f84556u1 = z10 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        }
        float f10 = c18822o1.f95623u;
        this.f84558w1 = f10;
        int i10 = C15703m0.f83822a;
        int i11 = c18822o1.f95622t;
        if (i10 < 21) {
            this.f84557v1 = i11;
        } else if (i11 == 90 || i11 == 270) {
            int i12 = this.f84555t1;
            this.f84555t1 = this.f84556u1;
            this.f84556u1 = i12;
            this.f84558w1 = 1.0f / f10;
        }
        this.f84530H0.m81538g(c18822o1.f95621s);
    }

    /* JADX INFO: renamed from: T1 */
    public final void m81507T1(long j10, long j11, C18822o1 c18822o1) {
        InterfaceC15962k interfaceC15962k = this.f84528B1;
        if (interfaceC15962k != null) {
            interfaceC15962k.mo81530g(j10, j11, c18822o1, m77037z0());
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: U0 */
    public void mo76989U0(long j10) {
        super.mo76989U0(j10);
        if (this.f84560y1) {
            return;
        }
        this.f84550b1--;
    }

    /* JADX INFO: renamed from: U1 */
    public void m81508U1(long j10) throws C18835r {
        m77030u1(j10);
        m81504Q1();
        this.f80803B0.f98362e++;
        m81502O1();
        mo76989U0(j10);
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: V0 */
    public void mo76990V0() {
        super.mo76990V0();
        m81524x1();
    }

    /* JADX INFO: renamed from: V1 */
    public final void m81509V1() {
        m77009j1();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: W0 */
    public void mo76991W0(C19692g c19692g) throws C18835r {
        boolean z10 = this.f84560y1;
        if (!z10) {
            this.f84550b1++;
        }
        if (C15703m0.f83822a >= 23 || !z10) {
            return;
        }
        m81508U1(c19692g.f98373e);
    }

    /* JADX INFO: renamed from: W1 */
    public final void m81510W1() {
        Surface surface = this.f84538P0;
        DummySurface dummySurface = this.f84539Q0;
        if (surface == dummySurface) {
            this.f84538P0 = null;
        }
        dummySurface.release();
        this.f84539Q0 = null;
    }

    /* JADX INFO: renamed from: X1 */
    public void m81511X1(InterfaceC14826l interfaceC14826l, int i10, long j10) {
        m81504Q1();
        C15699k0.m80559a("releaseOutputBuffer");
        interfaceC14826l.mo76865m(i10, true);
        C15699k0.m80561c();
        this.f84552p1 = SystemClock.elapsedRealtime() * 1000;
        this.f80803B0.f98362e++;
        this.f84549a1 = 0;
        m81502O1();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: Y0 */
    public boolean mo76995Y0(long j10, long j11, InterfaceC14826l interfaceC14826l, ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, C18822o1 c18822o1) throws C18835r {
        boolean z12;
        boolean z13;
        C15959h c15959h;
        C15678a.m80393e(interfaceC14826l);
        if (this.f84545W0 == -9223372036854775807L) {
            this.f84545W0 = j10;
        }
        if (j12 != this.f84551g1) {
            this.f84530H0.m81539h(j12);
            this.f84551g1 = j12;
        }
        long jM76971D0 = m76971D0();
        long j13 = j12 - jM76971D0;
        if (z10 && !z11) {
            m81520h2(interfaceC14826l, i10, j13);
            return true;
        }
        double dM76972E0 = m76972E0();
        boolean z14 = getState() == 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        long j14 = (long) ((j12 - j10) / dM76972E0);
        if (z14) {
            j14 -= jElapsedRealtime - j11;
        }
        if (this.f84538P0 == this.f84539Q0) {
            if (!m81492K1(j14)) {
                return false;
            }
            m81520h2(interfaceC14826l, i10, j13);
            m81522j2(j14);
            return true;
        }
        long j15 = jElapsedRealtime - this.f84552p1;
        if (this.f84544V0 ? this.f84542T0 : !(z14 || this.f84543U0)) {
            z12 = true;
            z13 = false;
        } else {
            z12 = true;
            z13 = true;
        }
        if (this.f84546X0 == -9223372036854775807L && j10 >= jM76971D0 && (z13 || (z14 && m81518f2(j14, j15)))) {
            long jNanoTime = System.nanoTime();
            m81507T1(j13, jNanoTime, c18822o1);
            if (C15703m0.f83822a >= 21) {
                m81512Y1(interfaceC14826l, i10, j13, jNanoTime);
                c15959h = this;
            } else {
                c15959h = this;
                c15959h.m81511X1(interfaceC14826l, i10, j13);
            }
            c15959h.m81522j2(j14);
            return z12;
        }
        if (z14 && j10 != this.f84545W0) {
            long jNanoTime2 = System.nanoTime();
            long jM81536b = this.f84530H0.m81536b((j14 * 1000) + jNanoTime2);
            long j16 = (jM81536b - jNanoTime2) / 1000;
            boolean z15 = this.f84546X0 != -9223372036854775807L ? z12 : false;
            if (m81516d2(j16, j11, z11) && m81500M1(j10, z15)) {
                return false;
            }
            if (m81517e2(j16, j11, z11)) {
                if (z15) {
                    m81520h2(interfaceC14826l, i10, j13);
                } else {
                    m81497C1(interfaceC14826l, i10, j13);
                }
                m81522j2(j16);
                return z12;
            }
            if (C15703m0.f83822a >= 21) {
                if (j16 < 50000) {
                    m81507T1(j13, jM81536b, c18822o1);
                    m81512Y1(interfaceC14826l, i10, j13, jM81536b);
                    m81522j2(j16);
                    return z12;
                }
            } else if (j16 < 30000) {
                if (j16 > 11000) {
                    try {
                        Thread.sleep((j16 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                m81507T1(j13, jM81536b, c18822o1);
                m81511X1(interfaceC14826l, i10, j13);
                m81522j2(j16);
                return z12;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Y1 */
    public void m81512Y1(InterfaceC14826l interfaceC14826l, int i10, long j10, long j11) {
        m81504Q1();
        C15699k0.m80559a("releaseOutputBuffer");
        interfaceC14826l.mo76862j(i10, j11);
        C15699k0.m80561c();
        this.f84552p1 = SystemClock.elapsedRealtime() * 1000;
        this.f80803B0.f98362e++;
        this.f84549a1 = 0;
        m81502O1();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: Z */
    public C19694i mo76996Z(C14828n c14828n, C18822o1 c18822o1, C18822o1 c18822o2) {
        C19694i c19694iM76944e = c14828n.m76944e(c18822o1, c18822o2);
        int i10 = c19694iM76944e.f98385e;
        int i11 = c18822o2.f95619q;
        a aVar = this.f84535M0;
        if (i11 > aVar.f84562a || c18822o2.f95620r > aVar.f84563b) {
            i10 |= 256;
        }
        if (m81491I1(c14828n, c18822o2) > this.f84535M0.f84564c) {
            i10 |= 64;
        }
        int i12 = i10;
        return new C19694i(c14828n.f80788a, c18822o1, c18822o2, i12 != 0 ? 0 : c19694iM76944e.f98384d, i12);
    }

    /* JADX INFO: renamed from: a2 */
    public final void m81513a2() {
        this.f84546X0 = this.f84532J0 > 0 ? SystemClock.elapsedRealtime() + this.f84532J0 : -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [md.m] */
    /* JADX WARN: Type inference failed for: r4v0, types: [jc.o, md.h, tb.f] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.exoplayer2.video.DummySurface] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b2 */
    public final void m81514b2(Object obj) throws C18835r {
        ?? NewInstanceV17 = obj instanceof Surface ? (Surface) obj : 0;
        if (NewInstanceV17 == 0) {
            DummySurface dummySurface = this.f84539Q0;
            if (dummySurface != null) {
                NewInstanceV17 = dummySurface;
            } else {
                C14828n c14828nM77034w0 = m77034w0();
                if (c14828nM77034w0 != null && m81519g2(c14828nM77034w0)) {
                    NewInstanceV17 = DummySurface.newInstanceV17(this.f84529G0, c14828nM77034w0.f80794g);
                    this.f84539Q0 = NewInstanceV17;
                }
            }
        }
        if (this.f84538P0 == NewInstanceV17) {
            if (NewInstanceV17 == 0 || NewInstanceV17 == this.f84539Q0) {
                return;
            }
            m81506S1();
            m81505R1();
            return;
        }
        this.f84538P0 = NewInstanceV17;
        this.f84530H0.m81544m(NewInstanceV17);
        this.f84540R0 = false;
        int state = getState();
        InterfaceC14826l interfaceC14826lM77032v0 = m77032v0();
        if (interfaceC14826lM77032v0 != null) {
            if (C15703m0.f83822a < 23 || NewInstanceV17 == 0 || this.f84536N0) {
                m77001c1();
                m76978N0();
            } else {
                m81515c2(interfaceC14826lM77032v0, NewInstanceV17);
            }
        }
        if (NewInstanceV17 == 0 || NewInstanceV17 == this.f84539Q0) {
            m81525y1();
            m81524x1();
            return;
        }
        m81506S1();
        m81524x1();
        if (state == 2) {
            m81513a2();
        }
    }

    @Override // p413jc.AbstractC14829o, p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: c */
    public boolean mo45237c() {
        DummySurface dummySurface;
        if (super.mo45237c() && (this.f84542T0 || (((dummySurface = this.f84539Q0) != null && this.f84538P0 == dummySurface) || m77032v0() == null || this.f84560y1))) {
            this.f84546X0 = -9223372036854775807L;
            return true;
        }
        if (this.f84546X0 == -9223372036854775807L) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f84546X0) {
            return true;
        }
        this.f84546X0 = -9223372036854775807L;
        return false;
    }

    /* JADX INFO: renamed from: c2 */
    public void m81515c2(InterfaceC14826l interfaceC14826l, Surface surface) {
        interfaceC14826l.mo76859g(surface);
    }

    /* JADX INFO: renamed from: d2 */
    public boolean m81516d2(long j10, long j11, boolean z10) {
        return m81493L1(j10) && !z10;
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: e1 */
    public void mo77003e1() {
        super.mo77003e1();
        this.f84550b1 = 0;
    }

    /* JADX INFO: renamed from: e2 */
    public boolean m81517e2(long j10, long j11, boolean z10) {
        return m81492K1(j10) && !z10;
    }

    /* JADX INFO: renamed from: f2 */
    public boolean m81518f2(long j10, long j11) {
        return m81492K1(j10) && j11 > 100000;
    }

    /* JADX INFO: renamed from: g2 */
    public final boolean m81519g2(C14828n c14828n) {
        if (C15703m0.f83822a < 23 || this.f84560y1 || m81526z1(c14828n.f80788a)) {
            return false;
        }
        return !c14828n.f80794g || DummySurface.isSecureSupported(this.f84529G0);
    }

    @Override // p640tb.InterfaceC18872z2, p640tb.InterfaceC18754a3
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    /* JADX INFO: renamed from: h2 */
    public void m81520h2(InterfaceC14826l interfaceC14826l, int i10, long j10) {
        C15699k0.m80559a("skipVideoBuffer");
        interfaceC14826l.mo76865m(i10, false);
        C15699k0.m80561c();
        this.f80803B0.f98363f++;
    }

    /* JADX INFO: renamed from: i2 */
    public void m81521i2(int i10, int i11) {
        C19690e c19690e = this.f80803B0;
        c19690e.f98365h += i10;
        int i12 = i10 + i11;
        c19690e.f98364g += i12;
        this.f84548Z0 += i12;
        int i13 = this.f84549a1 + i12;
        this.f84549a1 = i13;
        c19690e.f98366i = Math.max(i13, c19690e.f98366i);
        int i14 = this.f84533K0;
        if (i14 <= 0 || this.f84548Z0 < i14) {
            return;
        }
        m81501N1();
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: j0 */
    public C14827m mo77008j0(Throwable th2, C14828n c14828n) {
        return new C15958g(th2, c14828n, this.f84538P0);
    }

    /* JADX INFO: renamed from: j2 */
    public void m81522j2(long j10) {
        this.f80803B0.m94185a(j10);
        this.f84553r1 += j10;
        this.f84554s1++;
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: n1 */
    public boolean mo77017n1(C14828n c14828n) {
        return this.f84538P0 != null || m81519g2(c14828n);
    }

    @Override // p640tb.AbstractC18775f, p640tb.C18852u2.b
    /* JADX INFO: renamed from: p */
    public void mo81523p(int i10, Object obj) throws C18835r {
        if (i10 == 1) {
            m81514b2(obj);
            return;
        }
        if (i10 == 7) {
            this.f84528B1 = (InterfaceC15962k) obj;
            return;
        }
        if (i10 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f84561z1 != iIntValue) {
                this.f84561z1 = iIntValue;
                if (this.f84560y1) {
                    m77001c1();
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 4) {
            if (i10 != 5) {
                super.mo81523p(i10, obj);
                return;
            } else {
                this.f84530H0.m81546o(((Integer) obj).intValue());
                return;
            }
        }
        this.f84541S0 = ((Integer) obj).intValue();
        InterfaceC14826l interfaceC14826lM77032v0 = m77032v0();
        if (interfaceC14826lM77032v0 != null) {
            interfaceC14826lM77032v0.mo76857e(this.f84541S0);
        }
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: q1 */
    public int mo77023q1(InterfaceC14831q interfaceC14831q, C18822o1 c18822o1) throws C14836v.c {
        boolean z10;
        int i10 = 0;
        if (!C15714w.m80742o(c18822o1.f95614l)) {
            return InterfaceC18754a3.m90928o(0);
        }
        boolean z11 = c18822o1.f95617o != null;
        List<C14828n> listM81490H1 = m81490H1(interfaceC14831q, c18822o1, z11, false);
        if (z11 && listM81490H1.isEmpty()) {
            listM81490H1 = m81490H1(interfaceC14831q, c18822o1, false, false);
        }
        if (listM81490H1.isEmpty()) {
            return InterfaceC18754a3.m90928o(1);
        }
        if (!AbstractC14829o.m76967r1(c18822o1)) {
            return InterfaceC18754a3.m90928o(2);
        }
        C14828n c14828n = listM81490H1.get(0);
        boolean zM76949m = c14828n.m76949m(c18822o1);
        if (!zM76949m) {
            int i11 = 1;
            while (true) {
                if (i11 >= listM81490H1.size()) {
                    z10 = true;
                    break;
                }
                C14828n c14828n2 = listM81490H1.get(i11);
                if (c14828n2.m76949m(c18822o1)) {
                    z10 = false;
                    zM76949m = true;
                    c14828n = c14828n2;
                    break;
                }
                i11++;
            }
        } else {
            z10 = true;
            break;
        }
        int i12 = zM76949m ? 4 : 3;
        int i13 = c14828n.m76952p(c18822o1) ? 16 : 8;
        int i14 = c14828n.f80795h ? 64 : 0;
        int i15 = z10 ? 128 : 0;
        if (zM76949m) {
            List<C14828n> listM81490H2 = m81490H1(interfaceC14831q, c18822o1, z11, true);
            if (!listM81490H2.isEmpty()) {
                C14828n c14828n3 = C14836v.m77079u(listM81490H2, c18822o1).get(0);
                if (c14828n3.m76949m(c18822o1) && c14828n3.m76952p(c18822o1)) {
                    i10 = 32;
                }
            }
        }
        return InterfaceC18754a3.m90925l(i12, i13, i10, i14, i15);
    }

    @Override // p413jc.AbstractC14829o, p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: v */
    public void mo77031v(float f10, float f11) throws C18835r {
        super.mo77031v(f10, f11);
        this.f84530H0.m81540i(f10);
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: x0 */
    public boolean mo77035x0() {
        return this.f84560y1 && C15703m0.f83822a < 23;
    }

    /* JADX INFO: renamed from: x1 */
    public final void m81524x1() {
        InterfaceC14826l interfaceC14826lM77032v0;
        this.f84542T0 = false;
        if (C15703m0.f83822a < 23 || !this.f84560y1 || (interfaceC14826lM77032v0 = m77032v0()) == null) {
            return;
        }
        this.f84527A1 = new b(interfaceC14826lM77032v0);
    }

    @Override // p413jc.AbstractC14829o
    /* JADX INFO: renamed from: y0 */
    public float mo77036y0(float f10, C18822o1 c18822o1, C18822o1[] c18822o1Arr) {
        float fMax = -1.0f;
        for (C18822o1 c18822o2 : c18822o1Arr) {
            float f11 = c18822o2.f95621s;
            if (f11 != -1.0f) {
                fMax = Math.max(fMax, f11);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f10;
    }

    /* JADX INFO: renamed from: y1 */
    public final void m81525y1() {
        this.f84559x1 = null;
    }

    /* JADX INFO: renamed from: z1 */
    public boolean m81526z1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C15959h.class) {
            try {
                if (!f84525D1) {
                    f84526E1 = m81487D1();
                    f84525D1 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f84526E1;
    }

    public C15959h(Context context, InterfaceC14826l.b bVar, InterfaceC14831q interfaceC14831q, long j10, boolean z10, Handler handler, InterfaceC15975x interfaceC15975x, int i10) {
        this(context, bVar, interfaceC14831q, j10, z10, handler, interfaceC15975x, i10, 30.0f);
    }
}
