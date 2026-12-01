package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import android.util.SparseArray;
import com.artillery.ctc.uitls.MemoryConstants;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import p614rp.C18246q0;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ra */
/* JADX INFO: loaded from: classes4.dex */
public final class C9408ra implements InterfaceC8809b6 {

    /* JADX INFO: renamed from: r0 */
    public static final byte[] f55411r0;

    /* JADX INFO: renamed from: s0 */
    public static final byte[] f55412s0;

    /* JADX INFO: renamed from: t0 */
    public static final byte[] f55413t0;

    /* JADX INFO: renamed from: u0 */
    public static final byte[] f55414u0;

    /* JADX INFO: renamed from: v0 */
    public static final UUID f55415v0;

    /* JADX INFO: renamed from: w0 */
    public static final Map f55416w0;

    /* JADX INFO: renamed from: A */
    public C9333pa f55417A;

    /* JADX INFO: renamed from: B */
    public boolean f55418B;

    /* JADX INFO: renamed from: C */
    public int f55419C;

    /* JADX INFO: renamed from: D */
    public long f55420D;

    /* JADX INFO: renamed from: E */
    public final SparseArray f55421E;

    /* JADX INFO: renamed from: F */
    public boolean f55422F;

    /* JADX INFO: renamed from: G */
    public long f55423G;

    /* JADX INFO: renamed from: H */
    public int f55424H;

    /* JADX INFO: renamed from: I */
    public long f55425I;

    /* JADX INFO: renamed from: J */
    public long f55426J;

    /* JADX INFO: renamed from: K */
    public int f55427K;

    /* JADX INFO: renamed from: L */
    public boolean f55428L;

    /* JADX INFO: renamed from: M */
    public long f55429M;

    /* JADX INFO: renamed from: N */
    public long f55430N;

    /* JADX INFO: renamed from: O */
    public long f55431O;

    /* JADX INFO: renamed from: P */
    public boolean f55432P;

    /* JADX INFO: renamed from: Q */
    public long f55433Q;

    /* JADX INFO: renamed from: R */
    public boolean f55434R;

    /* JADX INFO: renamed from: S */
    public long f55435S;

    /* JADX INFO: renamed from: T */
    public boolean f55436T;

    /* JADX INFO: renamed from: U */
    public int f55437U;

    /* JADX INFO: renamed from: V */
    public long f55438V;

    /* JADX INFO: renamed from: W */
    public long f55439W;

    /* JADX INFO: renamed from: X */
    public int f55440X;

    /* JADX INFO: renamed from: Y */
    public int f55441Y;

    /* JADX INFO: renamed from: Z */
    public int[] f55442Z;

    /* JADX INFO: renamed from: a */
    public final C9483ta f55443a;

    /* JADX INFO: renamed from: a0 */
    public int f55444a0;

    /* JADX INFO: renamed from: b */
    public final SparseArray f55445b;

    /* JADX INFO: renamed from: b0 */
    public int f55446b0;

    /* JADX INFO: renamed from: c */
    public final LongSparseArray f55447c;

    /* JADX INFO: renamed from: c0 */
    public int f55448c0;

    /* JADX INFO: renamed from: d */
    public final boolean f55449d;

    /* JADX INFO: renamed from: d0 */
    public int f55450d0;

    /* JADX INFO: renamed from: e */
    public final boolean f55451e;

    /* JADX INFO: renamed from: e0 */
    public boolean f55452e0;

    /* JADX INFO: renamed from: f */
    public final boolean f55453f;

    /* JADX INFO: renamed from: f0 */
    public long f55454f0;

    /* JADX INFO: renamed from: g */
    public final InterfaceC9709zd f55455g;

    /* JADX INFO: renamed from: g0 */
    public int f55456g0;

    /* JADX INFO: renamed from: h */
    public final rq2 f55457h;

    /* JADX INFO: renamed from: h0 */
    public int f55458h0;

    /* JADX INFO: renamed from: i */
    public final rq2 f55459i;

    /* JADX INFO: renamed from: i0 */
    public int f55460i0;

    /* JADX INFO: renamed from: j */
    public final rq2 f55461j;

    /* JADX INFO: renamed from: j0 */
    public boolean f55462j0;

    /* JADX INFO: renamed from: k */
    public final rq2 f55463k;

    /* JADX INFO: renamed from: k0 */
    public boolean f55464k0;

    /* JADX INFO: renamed from: l */
    public final rq2 f55465l;

    /* JADX INFO: renamed from: l0 */
    public boolean f55466l0;

    /* JADX INFO: renamed from: m */
    public final rq2 f55467m;

    /* JADX INFO: renamed from: m0 */
    public int f55468m0;

    /* JADX INFO: renamed from: n */
    public final rq2 f55469n;

    /* JADX INFO: renamed from: n0 */
    public byte f55470n0;

    /* JADX INFO: renamed from: o */
    public final rq2 f55471o;

    /* JADX INFO: renamed from: o0 */
    public boolean f55472o0;

    /* JADX INFO: renamed from: p */
    public final rq2 f55473p;

    /* JADX INFO: renamed from: p0 */
    public InterfaceC8919e6 f55474p0;

    /* JADX INFO: renamed from: q */
    public final rq2 f55475q;

    /* JADX INFO: renamed from: q0 */
    public final C9074ia f55476q0;

    /* JADX INFO: renamed from: r */
    public ByteBuffer f55477r;

    /* JADX INFO: renamed from: s */
    public long f55478s;

    /* JADX INFO: renamed from: t */
    public long f55479t;

    /* JADX INFO: renamed from: u */
    public long f55480u;

    /* JADX INFO: renamed from: v */
    public long f55481v;

    /* JADX INFO: renamed from: w */
    public long f55482w;

    /* JADX INFO: renamed from: x */
    public boolean f55483x;

    /* JADX INFO: renamed from: y */
    public boolean f55484y;

    /* JADX INFO: renamed from: z */
    public C9146ka f55485z;

    static {
        int i10 = C9221ma.f52508a;
        f55411r0 = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_SPORT_DATA, 62, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        String str = m93.f52494a;
        f55412s0 = "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text".getBytes(StandardCharsets.UTF_8);
        f55413t0 = new byte[]{68, 105, CommandCode.COMMAND_RET_BIND, 108, 111, 103, 117, 101, 58, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        f55414u0 = new byte[]{87, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_SEND_SOS_CONTACTS, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_SPORT_DATA, 62, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
        f55415v0 = new UUID(72057594037932032L, -9223371306706625679L);
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f55416w0 = Collections.unmodifiableMap(map);
    }

    public C9408ra(C9074ia c9074ia, int i10, InterfaceC9709zd interfaceC9709zd) {
        this.f55479t = -1L;
        this.f55480u = -9223372036854775807L;
        this.f55481v = -9223372036854775807L;
        this.f55482w = -9223372036854775807L;
        this.f55423G = -9223372036854775807L;
        this.f55424H = -1;
        this.f55425I = -1L;
        this.f55426J = -1L;
        this.f55427K = -1;
        this.f55429M = -1L;
        this.f55430N = -1L;
        this.f55431O = -1L;
        this.f55433Q = -1L;
        this.f55435S = -9223372036854775807L;
        this.f55476q0 = c9074ia;
        c9074ia.m50660a(new C9184la(this, null));
        this.f55455g = interfaceC9709zd;
        this.f55421E = new SparseArray();
        this.f55449d = 1 == ((i10 & 1) ^ 1);
        this.f55453f = (i10 & 2) == 0;
        this.f55451e = true;
        this.f55443a = new C9483ta();
        this.f55447c = new LongSparseArray();
        this.f55445b = new SparseArray();
        this.f55461j = new rq2(4);
        this.f55463k = new rq2(ByteBuffer.allocate(4).putInt(-1).array());
        this.f55465l = new rq2(4);
        this.f55457h = new rq2(g54.f48158a);
        this.f55459i = new rq2(4);
        this.f55467m = new rq2();
        this.f55469n = new rq2();
        this.f55471o = new rq2(8);
        this.f55473p = new rq2();
        this.f55475q = new rq2();
        this.f55442Z = new int[1];
        this.f55484y = true;
    }

    /* JADX INFO: renamed from: B */
    public static byte[] m55007B(long j10, String str, long j11) {
        g64.m49630a(j10 != -9223372036854775807L);
        Locale locale = Locale.US;
        int i10 = (int) (j10 / 3600000000L);
        Integer numValueOf = Integer.valueOf(i10);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        Integer numValueOf2 = Integer.valueOf(i11);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        String str2 = String.format(locale, str, numValueOf, numValueOf2, Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11)));
        String str3 = m93.f52494a;
        return str2.getBytes(StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: g */
    public static int[] m55008g(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        int length = iArr.length;
        return length >= i10 ? iArr : new int[Math.max(length + length, i10)];
    }

    /* JADX INFO: renamed from: t */
    private final void m55012t(int i10) throws C8896dj {
        if (this.f55485z != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 35);
        sb2.append("Element ");
        sb2.append(i10);
        sb2.append(" must be in an EditionEntry");
        throw C8896dj.m48237b(sb2.toString(), null);
    }

    /* JADX INFO: renamed from: A */
    public final void m55013A(InterfaceC8845c6 interfaceC8845c6, byte[] bArr, int i10) throws IOException {
        int length = bArr.length;
        int i11 = length + i10;
        rq2 rq2Var = this.f55469n;
        if (rq2Var.m55240I() < i11) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11 + i10);
            rq2Var.m55232A(bArrCopyOf, bArrCopyOf.length);
        } else {
            System.arraycopy(bArr, 0, rq2Var.m55239H(), 0, length);
        }
        interfaceC8845c6.mo47650X0(rq2Var.m55239H(), length, i10);
        rq2Var.m55238G(0);
        rq2Var.m55236E(i11);
    }

    /* JADX INFO: renamed from: C */
    public final int m55014C(InterfaceC8845c6 interfaceC8845c6, InterfaceC9293o7 interfaceC9293o7, int i10) throws IOException {
        rq2 rq2Var = this.f55467m;
        int iM55234C = rq2Var.m55234C();
        if (iM55234C <= 0) {
            return interfaceC9293o7.mo49522d(interfaceC8845c6, i10, false);
        }
        int iMin = Math.min(i10, iM55234C);
        interfaceC9293o7.mo49521a(rq2Var, iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: G0 */
    public final void mo46836G0() {
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: a */
    public final void mo46837a(long j10, long j11) {
        this.f55435S = -9223372036854775807L;
        int i10 = 0;
        this.f55437U = 0;
        this.f55476q0.m50661b();
        this.f55443a.m56057a();
        m55029z();
        this.f55422F = false;
        this.f55423G = -9223372036854775807L;
        this.f55424H = -1;
        this.f55425I = -1L;
        this.f55426J = -1L;
        if (!this.f55418B) {
            this.f55421E.clear();
        }
        while (true) {
            SparseArray sparseArray = this.f55445b;
            if (i10 >= sparseArray.size()) {
                return;
            }
            C9330p7 c9330p7 = ((C9333pa) sparseArray.valueAt(i10)).f54321W;
            if (c9330p7 != null) {
                c9330p7.m54125a();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m55015b(long j10) throws C8896dj {
        long j11 = this.f55480u;
        if (j11 != -9223372036854775807L) {
            return m93.m52702W(j10, j11, 1000L, RoundingMode.DOWN);
        }
        throw C8896dj.m48237b("Can't scale timecode prior to timecodeScale being set.", null);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: c */
    public final boolean mo46838c(InterfaceC8845c6 interfaceC8845c6) throws IOException {
        return new C9445sa().m55601a(interfaceC8845c6);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: d */
    public final int mo46839d(InterfaceC8845c6 interfaceC8845c6, C8810b7 c8810b7) throws IOException {
        int i10 = 0;
        this.f55436T = false;
        while (!this.f55436T) {
            boolean zM50662c = this.f55476q0.m50662c(interfaceC8845c6);
            if (zM50662c) {
                long jMo47644O0 = interfaceC8845c6.mo47644O0();
                if (this.f55432P) {
                    this.f55433Q = jMo47644O0;
                    c8810b7.f44327a = this.f55431O;
                    this.f55432P = false;
                    return 1;
                }
                if (this.f55434R) {
                    long j10 = this.f55433Q;
                    if (j10 != -1) {
                        c8810b7.f44327a = j10;
                        this.f55433Q = -1L;
                        return 1;
                    }
                }
                long jMo47644O1 = interfaceC8845c6.mo47644O0();
                if (this.f55428L) {
                    this.f55430N = jMo47644O1;
                    c8810b7.f44327a = this.f55429M;
                    this.f55428L = false;
                    return 1;
                }
                if (this.f55418B) {
                    long j11 = this.f55430N;
                    if (j11 != -1) {
                        c8810b7.f44327a = j11;
                        this.f55430N = -1L;
                        return 1;
                    }
                }
            }
            if (!zM50662c) {
                while (true) {
                    SparseArray sparseArray = this.f55445b;
                    if (i10 >= sparseArray.size()) {
                        return -1;
                    }
                    C9333pa c9333pa = (C9333pa) sparseArray.valueAt(i10);
                    c9333pa.m54194d();
                    C9330p7 c9330p7 = c9333pa.f54321W;
                    if (c9330p7 != null) {
                        c9330p7.m54128d(c9333pa.f54332d0, c9333pa.f54342l);
                    }
                    i10++;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8809b6
    /* JADX INFO: renamed from: f */
    public final void mo46841f(InterfaceC8919e6 interfaceC8919e6) {
        if (this.f55453f) {
            interfaceC8919e6 = new C8853ce(interfaceC8919e6, this.f55455g);
        }
        this.f55474p0 = interfaceC8919e6;
    }

    /* JADX INFO: renamed from: h */
    public final void m55016h() {
        if (!this.f55484y) {
            return;
        }
        if (this.f55431O != -1 && !this.f55434R) {
            return;
        }
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f55445b;
            if (i10 >= sparseArray.size()) {
                InterfaceC8919e6 interfaceC8919e6 = this.f55474p0;
                interfaceC8919e6.getClass();
                interfaceC8919e6.mo46051w();
                this.f55484y = false;
                return;
            }
            if (((C9333pa) sparseArray.valueAt(i10)).f54322X) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m55017i(C9333pa c9333pa) {
        c9333pa.m54193c(this.f55447c);
        c9333pa.m54192b(this.f55421E, this.f55482w, this.f55479t, this.f55478s);
    }

    /* JADX INFO: renamed from: j */
    public final void m55018j(int i10, long j10, long j11) throws C8896dj {
        InterfaceC8919e6 interfaceC8919e6 = this.f55474p0;
        interfaceC8919e6.getClass();
        if (i10 == 128) {
            m55012t(i10);
            this.f55485z.f51266h = null;
            m55012t(i10);
            this.f55485z.f51267i = null;
            return;
        }
        if (i10 == 160) {
            this.f55452e0 = false;
            this.f55454f0 = 0L;
            return;
        }
        if (i10 == 174) {
            C9333pa c9333pa = new C9333pa();
            this.f55417A = c9333pa;
            c9333pa.f54325a = this.f55483x;
            return;
        }
        if (i10 == 187) {
            if (this.f55418B) {
                return;
            }
            m55025v(i10);
            this.f55423G = -9223372036854775807L;
            return;
        }
        if (i10 == 19899) {
            this.f55419C = -1;
            this.f55420D = -1L;
            return;
        }
        if (i10 == 20533) {
            m55024u(i10);
            this.f55417A.f54340j = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f55479t;
            if (j12 != -1 && j12 != j10) {
                throw C8896dj.m48237b("Multiple Segment elements not supported", null);
            }
            this.f55479t = j10;
            this.f55478s = j11;
            return;
        }
        if (i10 == 475249515) {
            if (this.f55418B) {
                return;
            }
            this.f55422F = true;
            return;
        }
        if (i10 != 524531317) {
            if (i10 == 182) {
                this.f55485z = new C9146ka();
                return;
            }
            if (i10 == 183 && !this.f55418B) {
                m55025v(i10);
                this.f55424H = -1;
                this.f55425I = -1L;
                this.f55426J = -1L;
                return;
            }
            return;
        }
        if (this.f55431O != -1 && !this.f55434R) {
            this.f55432P = true;
        }
        if (this.f55418B) {
            return;
        }
        if (this.f55449d && this.f55429M != -1) {
            this.f55428L = true;
        } else {
            interfaceC8919e6.mo46053z(new C8884d7(this.f55482w, 0L));
            this.f55418B = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:264:0x03ac  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: k */
    public final void m55019k(int i10) throws C8896dj {
        String str;
        int i11;
        int i12;
        this.f55474p0.getClass();
        if (i10 == 128) {
            C9146ka c9146ka = this.f55485z;
            c9146ka.getClass();
            if (c9146ka.f51264f != null || (str = c9146ka.f51266h) == null) {
                return;
            }
            c9146ka.f51264f = str;
            String str2 = c9146ka.f51267i;
            if (str2 != null) {
                c9146ka.f51265g = str2;
                return;
            }
            return;
        }
        int i13 = 0;
        if (i10 == 160) {
            if (this.f55437U == 2) {
                C9333pa c9333pa = (C9333pa) this.f55445b.get(this.f55444a0);
                c9333pa.m54194d();
                if (this.f55454f0 > 0 && "A_OPUS".equals(c9333pa.f54329c)) {
                    rq2 rq2Var = this.f55475q;
                    byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f55454f0).array();
                    rq2Var.m55232A(bArrArray, bArrArray.length);
                }
                int i14 = 0;
                for (int i15 = 0; i15 < this.f55441Y; i15++) {
                    i14 += this.f55442Z[i15];
                }
                int i16 = 0;
                while (i16 < this.f55441Y) {
                    long j10 = this.f55438V + ((long) ((c9333pa.f54337g * i16) / 1000));
                    int i17 = this.f55448c0;
                    if (i16 == 0) {
                        if (!this.f55452e0) {
                            i17 |= 1;
                        }
                        i11 = 0;
                    } else {
                        i11 = i16;
                    }
                    int i18 = this.f55442Z[i11];
                    int i19 = i14 - i18;
                    m55026w(c9333pa, j10, i17, i18, i19);
                    i16 = i11 + 1;
                    i14 = i19;
                }
                this.f55437U = 0;
                return;
            }
            return;
        }
        if (i10 == 174) {
            C9333pa c9333pa2 = this.f55417A;
            c9333pa2.getClass();
            String str3 = c9333pa2.f54329c;
            if (str3 == null) {
                throw C8896dj.m48237b("CodecId is missing in TrackEntry element", null);
            }
            switch (str3.hashCode()) {
                case -2095576542:
                    if (str3.equals("V_MPEG4/ISO/AP")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -2095575984:
                    if (str3.equals("V_MPEG4/ISO/SP")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -1985379776:
                    if (str3.equals("A_MS/ACM")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -1784763192:
                    if (str3.equals("A_TRUEHD")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -1730367663:
                    if (str3.equals("A_VORBIS")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -1482641358:
                    if (str3.equals("A_MPEG/L2")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -1482641357:
                    if (str3.equals("A_MPEG/L3")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -1373388978:
                    if (str3.equals("V_MS/VFW/FOURCC")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -933872740:
                    if (str3.equals("S_DVBSUB")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -538363189:
                    if (str3.equals("V_MPEG4/ISO/ASP")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -538363109:
                    if (str3.equals("V_MPEG4/ISO/AVC")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -425012669:
                    if (str3.equals("S_VOBSUB")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case -356037306:
                    if (str3.equals("A_DTS/LOSSLESS")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 62923557:
                    if (str3.equals("A_AAC")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 62923603:
                    if (str3.equals("A_AC3")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 62927045:
                    if (str3.equals("A_DTS")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 82318131:
                    if (str3.equals("V_AV1")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 82338133:
                    if (str3.equals("V_VP8")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 82338134:
                    if (str3.equals("V_VP9")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 99146302:
                    if (str3.equals("S_HDMV/PGS")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 444813526:
                    if (str3.equals("V_THEORA")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 542569478:
                    if (str3.equals("A_DTS/EXPRESS")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 635596514:
                    if (str3.equals("A_PCM/FLOAT/IEEE")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 725948237:
                    if (str3.equals("A_PCM/INT/BIG")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 725957860:
                    if (str3.equals("A_PCM/INT/LIT")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 738597099:
                    if (str3.equals("S_TEXT/ASS")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 738614379:
                    if (str3.equals("S_TEXT/SSA")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 855502857:
                    if (str3.equals("V_MPEGH/ISO/HEVC")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 1045209816:
                    if (str3.equals("S_TEXT/WEBVTT")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 1422270023:
                    if (str3.equals("S_TEXT/UTF8")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 1809237540:
                    if (str3.equals("V_MPEG2")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 1950640843:
                    if (str3.equals("A_ALAC")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 1950749482:
                    if (str3.equals("A_EAC3")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 1950789798:
                    if (str3.equals("A_FLAC")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
                case 1951062397:
                    if (str3.equals("A_OPUS")) {
                        c9333pa2.m54191a(c9333pa2.f54331d);
                        c9333pa2.f54332d0 = this.f55474p0.mo46052y(c9333pa2.f54331d, c9333pa2.f54335f);
                        this.f55445b.put(c9333pa2.f54331d, c9333pa2);
                    }
                    break;
            }
            this.f55417A = null;
            return;
        }
        if (i10 != 17849) {
            if (i10 == 19899) {
                int i20 = this.f55419C;
                if (i20 != -1) {
                    long j11 = this.f55420D;
                    if (j11 != -1) {
                        if (i20 == 475249515) {
                            this.f55429M = j11;
                            return;
                        } else {
                            if (i20 == 374648427) {
                                this.f55431O = j11;
                                return;
                            }
                            return;
                        }
                    }
                }
                throw C8896dj.m48237b("Mandatory element SeekID or SeekPosition not found", null);
            }
            if (i10 == 25152) {
                m55024u(i10);
                C9333pa c9333pa3 = this.f55417A;
                if (c9333pa3.f54340j) {
                    if (c9333pa3.f54342l == null) {
                        throw C8896dj.m48237b("Encrypted Track found but ContentEncKeyID was not found", null);
                    }
                    c9333pa3.f54344n = new zzq(null, new zzp(wj3.f59131a, null, "video/webm", this.f55417A.f54342l.f52468b));
                    return;
                }
                return;
            }
            if (i10 == 28032) {
                m55024u(i10);
                C9333pa c9333pa4 = this.f55417A;
                if (c9333pa4.f54340j && c9333pa4.f54341k != null) {
                    throw C8896dj.m48237b("Combining encryption and compression is not supported", null);
                }
                return;
            }
            if (i10 == 357149030) {
                if (this.f55480u == -9223372036854775807L) {
                    this.f55480u = 1000000L;
                }
                long j12 = this.f55481v;
                if (j12 != -9223372036854775807L) {
                    this.f55482w = m55015b(j12);
                    return;
                }
                return;
            }
            if (i10 == 374648427) {
                SparseArray sparseArray = this.f55445b;
                if (sparseArray.size() == 0) {
                    throw C8896dj.m48237b("No valid tracks were found", null);
                }
                boolean z10 = !this.f55449d || this.f55429M == -1 || this.f55418B;
                int i21 = -1;
                int i22 = -1;
                int i23 = -1;
                int i24 = -1;
                for (int i25 = 0; i25 < sparseArray.size(); i25++) {
                    C9333pa c9333pa5 = (C9333pa) sparseArray.valueAt(i25);
                    int i26 = c9333pa5.f54335f;
                    if (i26 == 2) {
                        if (c9333pa5.f54328b0) {
                            i21 = c9333pa5.f54331d;
                        }
                        if (i22 == -1) {
                            i22 = c9333pa5.f54331d;
                        }
                    } else if (i26 == 1) {
                        if (c9333pa5.f54328b0) {
                            i23 = c9333pa5.f54331d;
                        }
                        if (i24 == -1) {
                            i24 = c9333pa5.f54331d;
                        }
                    }
                    if (z10 && !c9333pa5.f54322X) {
                        m55017i(c9333pa5);
                        c9333pa5.m54194d();
                        InterfaceC9293o7 interfaceC9293o7 = c9333pa5.f54332d0;
                        lv5 lv5Var = c9333pa5.f54334e0;
                        lv5Var.getClass();
                        interfaceC9293o7.mo47478b(lv5Var);
                    }
                }
                if (i21 != -1) {
                    this.f55427K = i21;
                } else if (i22 != -1) {
                    this.f55427K = i22;
                } else if (i23 != -1) {
                    this.f55427K = i23;
                } else if (i24 != -1) {
                    this.f55427K = i24;
                } else {
                    this.f55427K = sparseArray.size() > 0 ? ((C9333pa) sparseArray.valueAt(0)).f54331d : -1;
                }
                this.f55434R = true;
                if (z10) {
                    m55016h();
                    return;
                }
                return;
            }
            if (i10 != 475249515) {
                if (i10 == 182) {
                    C9146ka c9146ka2 = this.f55485z;
                    c9146ka2.getClass();
                    long j13 = c9146ka2.f51259a;
                    if (j13 != 0) {
                        this.f55447c.put(j13, c9146ka2);
                    }
                    this.f55485z = null;
                    return;
                }
                if (i10 == 183 && !this.f55418B) {
                    m55025v(i10);
                    if (this.f55423G == -9223372036854775807L || (i12 = this.f55424H) == -1 || this.f55425I == -1) {
                        return;
                    }
                    SparseArray sparseArray2 = this.f55421E;
                    List arrayList = (List) sparseArray2.get(i12);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        sparseArray2.put(this.f55424H, arrayList);
                    }
                    arrayList.add(new C9259na(this.f55423G, this.f55479t + this.f55425I, this.f55426J, null));
                    return;
                }
                return;
            }
            if (this.f55418B) {
                return;
            }
            int i27 = 0;
            while (true) {
                SparseArray sparseArray3 = this.f55421E;
                if (i27 < sparseArray3.size()) {
                    if (!((List) sparseArray3.valueAt(i27)).isEmpty()) {
                        if (this.f55482w != -9223372036854775807L) {
                            for (int i28 = 0; i28 < sparseArray3.size(); i28++) {
                                Collections.sort((List) sparseArray3.valueAt(i28));
                            }
                            this.f55474p0.mo46053z(new C9296oa(sparseArray3, this.f55482w, this.f55427K, this.f55479t, this.f55478s));
                            break;
                        }
                        break;
                    }
                    i27++;
                }
                this.f55474p0.mo46053z(new C8884d7(this.f55482w, 0L));
                break;
            }
            this.f55418B = true;
            this.f55422F = false;
            while (true) {
                SparseArray sparseArray4 = this.f55445b;
                if (i13 >= sparseArray4.size()) {
                    m55016h();
                    return;
                }
                C9333pa c9333pa6 = (C9333pa) sparseArray4.valueAt(i13);
                if (!c9333pa6.f54322X) {
                    m55017i(c9333pa6);
                    c9333pa6.m54194d();
                    InterfaceC9293o7 interfaceC9293o8 = c9333pa6.f54332d0;
                    lv5 lv5Var2 = c9333pa6.f54334e0;
                    lv5Var2.getClass();
                    interfaceC9293o8.mo47478b(lv5Var2);
                }
                i13++;
            }
        } else {
            while (true) {
                SparseArray sparseArray5 = this.f55445b;
                if (i13 >= sparseArray5.size()) {
                    return;
                }
                m55017i((C9333pa) sparseArray5.valueAt(i13));
                i13++;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m55020l(int i10, long j10) throws C8896dj {
        boolean z10;
        if (i10 == 136) {
            z10 = j10 == 1;
            m55024u(i10);
            this.f55417A.f54328b0 = z10;
            return;
        }
        if (i10 == 137) {
            m55012t(i10);
            this.f55485z.f51263e = j10;
            return;
        }
        if (i10 == 145) {
            m55012t(i10);
            this.f55485z.f51260b = j10;
            return;
        }
        if (i10 == 146) {
            m55012t(i10);
            this.f55485z.f51261c = j10;
            return;
        }
        if (i10 == 240) {
            if (this.f55418B) {
                return;
            }
            m55025v(i10);
            if (this.f55426J == -1) {
                this.f55426J = j10;
                return;
            }
            return;
        }
        if (i10 == 241) {
            if (this.f55418B) {
                return;
            }
            m55025v(i10);
            if (this.f55425I == -1) {
                this.f55425I = j10;
                return;
            }
            return;
        }
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 35);
            sb2.append("ContentEncodingOrder ");
            sb2.append(j10);
            sb2.append(" not supported");
            throw C8896dj.m48237b(sb2.toString(), null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            StringBuilder sb3 = new StringBuilder(String.valueOf(j10).length() + 35);
            sb3.append("ContentEncodingScope ");
            sb3.append(j10);
            sb3.append(" not supported");
            throw C8896dj.m48237b(sb3.toString(), null);
        }
        if (i10 == 29636) {
            m55012t(i10);
            this.f55485z.f51259a = j10;
            return;
        }
        if (i10 == 29637) {
            m55024u(i10);
            this.f55417A.f54333e = j10;
            return;
        }
        switch (i10) {
            case 131:
                int i11 = (int) j10;
                if (i11 == 1) {
                    m55024u(i10);
                    this.f55417A.f54335f = 2;
                    return;
                }
                if (i11 == 2) {
                    m55024u(i10);
                    this.f55417A.f54335f = 1;
                    return;
                } else if (i11 == 17) {
                    m55024u(i10);
                    this.f55417A.f54335f = 3;
                    return;
                } else if (i11 != 33) {
                    m55024u(i10);
                    this.f55417A.f54335f = -1;
                    return;
                } else {
                    m55024u(i10);
                    this.f55417A.f54335f = 5;
                    return;
                }
            case 152:
                z10 = j10 == 1;
                m55012t(i10);
                this.f55485z.f51262d = z10;
                return;
            case 155:
                this.f55439W = m55015b(j10);
                return;
            case 159:
                m55024u(i10);
                this.f55417A.f54315Q = (int) j10;
                return;
            case 176:
                m55024u(i10);
                this.f55417A.f54345o = (int) j10;
                return;
            case 179:
                if (this.f55418B) {
                    return;
                }
                m55025v(i10);
                this.f55423G = m55015b(j10);
                return;
            case 186:
                m55024u(i10);
                this.f55417A.f54346p = (int) j10;
                return;
            case 215:
                m55024u(i10);
                this.f55417A.f54331d = (int) j10;
                return;
            case 231:
                this.f55435S = m55015b(j10);
                return;
            case 238:
                this.f55450d0 = (int) j10;
                return;
            case 247:
                if (this.f55418B) {
                    return;
                }
                m55025v(i10);
                this.f55424H = (int) j10;
                return;
            case 251:
                this.f55452e0 = true;
                return;
            case 16871:
                m55024u(i10);
                this.f55417A.m54196f((int) j10);
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(String.valueOf(j10).length() + 30);
                sb4.append("ContentCompAlgo ");
                sb4.append(j10);
                sb4.append(" not supported");
                throw C8896dj.m48237b(sb4.toString(), null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    StringBuilder sb5 = new StringBuilder(String.valueOf(j10).length() + 33);
                    sb5.append("DocTypeReadVersion ");
                    sb5.append(j10);
                    sb5.append(" not supported");
                    throw C8896dj.m48237b(sb5.toString(), null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(String.valueOf(j10).length() + 30);
                sb6.append("EBMLReadVersion ");
                sb6.append(j10);
                sb6.append(" not supported");
                throw C8896dj.m48237b(sb6.toString(), null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(String.valueOf(j10).length() + 29);
                sb7.append("ContentEncAlgo ");
                sb7.append(j10);
                sb7.append(" not supported");
                throw C8896dj.m48237b(sb7.toString(), null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                StringBuilder sb8 = new StringBuilder(String.valueOf(j10).length() + 36);
                sb8.append("AESSettingsCipherMode ");
                sb8.append(j10);
                sb8.append(" not supported");
                throw C8896dj.m48237b(sb8.toString(), null);
            case 21420:
                this.f55420D = j10 + this.f55479t;
                return;
            case 21432:
                int i12 = (int) j10;
                m55024u(i10);
                if (i12 == 0) {
                    this.f55417A.f54356z = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f55417A.f54356z = 2;
                    return;
                } else if (i12 == 3) {
                    this.f55417A.f54356z = 1;
                    return;
                } else {
                    if (i12 != 15) {
                        return;
                    }
                    this.f55417A.f54356z = 3;
                    return;
                }
            case 21680:
                m55024u(i10);
                this.f55417A.f54348r = (int) j10;
                return;
            case 21682:
                m55024u(i10);
                this.f55417A.f54350t = (int) j10;
                return;
            case 21690:
                m55024u(i10);
                this.f55417A.f54349s = (int) j10;
                return;
            case 21930:
                z10 = j10 == 1;
                m55024u(i10);
                this.f55417A.f54326a0 = z10;
                return;
            case 21938:
                m55024u(i10);
                this.f55417A.f54347q = (int) j10;
                return;
            case 21998:
                m55024u(i10);
                this.f55417A.f54338h = (int) j10;
                return;
            case 22186:
                m55024u(i10);
                this.f55417A.f54319U = j10;
                return;
            case 22203:
                m55024u(i10);
                this.f55417A.f54320V = j10;
                return;
            case 25188:
                m55024u(i10);
                this.f55417A.f54316R = (int) j10;
                return;
            case 30114:
                this.f55454f0 = j10;
                return;
            case 30321:
                int i13 = (int) j10;
                m55024u(i10);
                if (i13 == 0) {
                    this.f55417A.f54351u = 0;
                    return;
                }
                if (i13 == 1) {
                    this.f55417A.f54351u = 1;
                    return;
                } else if (i13 == 2) {
                    this.f55417A.f54351u = 2;
                    return;
                } else {
                    if (i13 != 3) {
                        return;
                    }
                    this.f55417A.f54351u = 3;
                    return;
                }
            case 2352003:
                m55024u(i10);
                this.f55417A.f54337g = (int) j10;
                return;
            case 2807729:
                this.f55480u = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        int i14 = (int) j10;
                        m55024u(i10);
                        if (i14 == 1) {
                            this.f55417A.f54301C = 2;
                            return;
                        } else {
                            if (i14 != 2) {
                                return;
                            }
                            this.f55417A.f54301C = 1;
                            return;
                        }
                    case 21946:
                        m55024u(i10);
                        int iM58065c = y15.m58065c((int) j10);
                        if (iM58065c != -1) {
                            this.f55417A.f54300B = iM58065c;
                            return;
                        }
                        return;
                    case 21947:
                        m55024u(i10);
                        int iM58064b = y15.m58064b((int) j10);
                        if (iM58064b != -1) {
                            this.f55417A.f54299A = iM58064b;
                            return;
                        }
                        return;
                    case 21948:
                        m55024u(i10);
                        this.f55417A.f54302D = (int) j10;
                        return;
                    case 21949:
                        m55024u(i10);
                        this.f55417A.f54303E = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m55021m(int i10, double d10) throws C8896dj {
        if (i10 == 181) {
            m55024u(i10);
            this.f55417A.f54318T = (int) d10;
            return;
        }
        if (i10 == 17545) {
            this.f55481v = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                m55024u(i10);
                this.f55417A.f54304F = (float) d10;
                break;
            case 21970:
                m55024u(i10);
                this.f55417A.f54305G = (float) d10;
                break;
            case 21971:
                m55024u(i10);
                this.f55417A.f54306H = (float) d10;
                break;
            case 21972:
                m55024u(i10);
                this.f55417A.f54307I = (float) d10;
                break;
            case 21973:
                m55024u(i10);
                this.f55417A.f54308J = (float) d10;
                break;
            case 21974:
                m55024u(i10);
                this.f55417A.f54309K = (float) d10;
                break;
            case 21975:
                m55024u(i10);
                this.f55417A.f54310L = (float) d10;
                break;
            case 21976:
                m55024u(i10);
                this.f55417A.f54311M = (float) d10;
                break;
            case 21977:
                m55024u(i10);
                this.f55417A.f54312N = (float) d10;
                break;
            case 21978:
                m55024u(i10);
                this.f55417A.f54313O = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        m55024u(i10);
                        this.f55417A.f54352v = (float) d10;
                        break;
                    case 30324:
                        m55024u(i10);
                        this.f55417A.f54353w = (float) d10;
                        break;
                    case 30325:
                        m55024u(i10);
                        this.f55417A.f54354x = (float) d10;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m55022n(int i10, String str) throws C8896dj {
        if (i10 == 133) {
            m55012t(i10);
            this.f55485z.f51266h = str;
            return;
        }
        if (i10 == 134) {
            m55024u(i10);
            this.f55417A.f54329c = str;
            return;
        }
        if (i10 == 17026) {
            if ("webm".equals(str) || "matroska".equals(str)) {
                this.f55483x = Objects.equals(str, "webm");
                return;
            }
            StringBuilder sb2 = new StringBuilder(str.length() + 22);
            sb2.append("DocType ");
            sb2.append(str);
            sb2.append(" not supported");
            throw C8896dj.m48237b(sb2.toString(), null);
        }
        if (i10 == 17276) {
            m55012t(i10);
            this.f55485z.f51267i = str;
        } else if (i10 == 21358) {
            m55024u(i10);
            this.f55417A.f54327b = str;
        } else {
            if (i10 != 2274716) {
                return;
            }
            m55024u(i10);
            this.f55417A.m54197g(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:118:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:119:0x02cd A[PHI: r1
      0x02cd: PHI (r1v14 int) = (r1v0 int), (r1v20 int) binds: [B:113:0x02ba, B:118:0x02cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:120:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d4  */
    /* JADX INFO: renamed from: o */
    public final void m55023o(int i10, int i11, InterfaceC8845c6 interfaceC8845c6) throws IOException {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j10;
        int i19;
        int i20;
        int[] iArr;
        int i21;
        int i22;
        int i23;
        int i24 = i10;
        int i25 = 2;
        int i26 = 1;
        int i27 = 0;
        if (i24 != 161 && i24 != 163) {
            if (i24 == 165) {
                if (this.f55437U != 2) {
                    return;
                }
                C9333pa c9333pa = (C9333pa) this.f55445b.get(this.f55444a0);
                if (this.f55450d0 != 4 || !"V_VP9".equals(c9333pa.f54329c)) {
                    interfaceC8845c6.mo47654c(i11);
                    return;
                }
                rq2 rq2Var = this.f55475q;
                rq2Var.m55279z(i11);
                interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, i11);
                if (this.f55451e || !bs1.m47259j(rq2Var.m55239H(), i11)) {
                    return;
                }
                rq2Var.m55279z(0);
                return;
            }
            if (i24 == 16877) {
                m55024u(i10);
                C9333pa c9333pa2 = this.f55417A;
                if (c9333pa2.m54195e() != 1685485123 && c9333pa2.m54195e() != 1685480259) {
                    interfaceC8845c6.mo47654c(i11);
                    return;
                }
                byte[] bArr = new byte[i11];
                c9333pa2.f54314P = bArr;
                interfaceC8845c6.mo47650X0(bArr, 0, i11);
                return;
            }
            if (i24 == 16981) {
                m55024u(i10);
                byte[] bArr2 = new byte[i11];
                this.f55417A.f54341k = bArr2;
                interfaceC8845c6.mo47650X0(bArr2, 0, i11);
                return;
            }
            if (i24 == 18402) {
                byte[] bArr3 = new byte[i11];
                interfaceC8845c6.mo47650X0(bArr3, 0, i11);
                m55024u(i10);
                this.f55417A.f54342l = new C9218m7(1, bArr3, 0, 0);
                return;
            }
            if (i24 == 21419) {
                rq2 rq2Var2 = this.f55465l;
                Arrays.fill(rq2Var2.m55239H(), (byte) 0);
                interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 4 - i11, i11);
                rq2Var2.m55238G(0);
                this.f55419C = (int) rq2Var2.m55256Y();
                return;
            }
            if (i24 == 25506) {
                m55024u(i10);
                byte[] bArr4 = new byte[i11];
                this.f55417A.f54343m = bArr4;
                interfaceC8845c6.mo47650X0(bArr4, 0, i11);
                return;
            }
            if (i24 != 30322) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i24).length() + 15);
                sb2.append("Unexpected id: ");
                sb2.append(i24);
                throw C8896dj.m48237b(sb2.toString(), null);
            }
            m55024u(i10);
            byte[] bArr5 = new byte[i11];
            this.f55417A.f54355y = bArr5;
            interfaceC8845c6.mo47650X0(bArr5, 0, i11);
            return;
        }
        int i28 = 8;
        if (this.f55437U == 0) {
            C9483ta c9483ta = this.f55443a;
            this.f55444a0 = (int) c9483ta.m56058b(interfaceC8845c6, false, true, 8);
            this.f55446b0 = c9483ta.m56059c();
            this.f55439W = -9223372036854775807L;
            this.f55437U = 1;
            this.f55461j.m55279z(0);
        }
        C9333pa c9333pa3 = (C9333pa) this.f55445b.get(this.f55444a0);
        if (c9333pa3 == null) {
            interfaceC8845c6.mo47654c(i11 - this.f55446b0);
            this.f55437U = 0;
            return;
        }
        c9333pa3.m54194d();
        if (this.f55437U == 1) {
            m55027x(interfaceC8845c6, 3);
            rq2 rq2Var3 = this.f55461j;
            int i29 = (rq2Var3.m55239H()[2] & 6) >> 1;
            if (i29 == 0) {
                this.f55441Y = 1;
                int[] iArrM55008g = m55008g(this.f55442Z, 1);
                this.f55442Z = iArrM55008g;
                iArrM55008g[0] = (i11 - this.f55446b0) - 3;
            } else {
                m55027x(interfaceC8845c6, 4);
                int i30 = (rq2Var3.m55239H()[3] & 255) + 1;
                this.f55441Y = i30;
                int[] iArrM55008g2 = m55008g(this.f55442Z, i30);
                this.f55442Z = iArrM55008g2;
                if (i29 == 2) {
                    int i31 = (i11 - this.f55446b0) - 4;
                    int i32 = this.f55441Y;
                    Arrays.fill(iArrM55008g2, 0, i32, i31 / i32);
                } else {
                    if (i29 == 1) {
                        int i33 = 0;
                        int i34 = 0;
                        int i35 = 4;
                        while (true) {
                            i20 = this.f55441Y - 1;
                            iArr = this.f55442Z;
                            if (i33 >= i20) {
                                break;
                            }
                            iArr[i33] = 0;
                            while (true) {
                                i21 = i35 + 1;
                                m55027x(interfaceC8845c6, i21);
                                int i36 = rq2Var3.m55239H()[i35] & 255;
                                int[] iArr2 = this.f55442Z;
                                i22 = iArr2[i33] + i36;
                                iArr2[i33] = i22;
                                if (i36 != 255) {
                                    break;
                                } else {
                                    i35 = i21;
                                }
                            }
                            i34 += i22;
                            i33++;
                            i35 = i21;
                        }
                        iArr[i20] = ((i11 - this.f55446b0) - i35) - i34;
                    } else {
                        if (i29 != 3) {
                            throw C8896dj.m48237b("Unexpected lacing value: 2", null);
                        }
                        int i37 = 0;
                        int i38 = 0;
                        int i39 = 4;
                        while (true) {
                            int i40 = this.f55441Y - 1;
                            i13 = i27;
                            int[] iArr3 = this.f55442Z;
                            if (i37 >= i40) {
                                i14 = i25;
                                i15 = i26;
                                iArr3[i40] = ((i11 - this.f55446b0) - i39) - i38;
                                break;
                            }
                            iArr3[i37] = i13;
                            int i41 = i39 + 1;
                            m55027x(interfaceC8845c6, i41);
                            if (rq2Var3.m55239H()[i39] == 0) {
                                throw C8896dj.m48237b("No valid varint length mask found", null);
                            }
                            int i42 = i13;
                            while (true) {
                                if (i42 >= i28) {
                                    i16 = i25;
                                    i17 = i26;
                                    i18 = i28;
                                    j10 = 0;
                                    i19 = i41;
                                    break;
                                }
                                i18 = i28;
                                int i43 = i26 << (7 - i42);
                                if ((rq2Var3.m55239H()[i39] & i43) != 0) {
                                    int i44 = i41 + i42;
                                    m55027x(interfaceC8845c6, i44);
                                    int i45 = i39 + 1;
                                    int i46 = rq2Var3.m55239H()[i39] & 255 & (~i43);
                                    int i47 = i25;
                                    j10 = i46;
                                    i16 = i47;
                                    int i48 = i45;
                                    while (i48 < i44) {
                                        j10 = (j10 << i18) | ((long) (rq2Var3.m55239H()[i48] & 255));
                                        i26 = i26;
                                        i48++;
                                        i44 = i44;
                                    }
                                    i17 = i26;
                                    i19 = i44;
                                    if (i37 <= 0) {
                                        break;
                                    }
                                    j10 -= (1 << ((i42 * 7) + 6)) - 1;
                                    break;
                                }
                                i42++;
                                i28 = i18;
                            }
                            if (j10 < -2147483648L || j10 > 2147483647L) {
                                throw C8896dj.m48237b("EBML lacing sample size out of range.", null);
                            }
                            int[] iArr4 = this.f55442Z;
                            int i49 = (int) j10;
                            if (i37 != 0) {
                                i49 += iArr4[i37 - 1];
                            }
                            iArr4[i37] = i49;
                            i38 += i49;
                            i37++;
                            i27 = i13;
                            i25 = i16;
                            i28 = i18;
                            i26 = i17;
                            i39 = i19;
                        }
                    }
                    this.f55438V = this.f55435S + m55015b((rq2Var3.m55239H()[i13] << 8) | (rq2Var3.m55239H()[i15] & 255));
                    if (c9333pa3.f54335f == i15) {
                        i23 = 1;
                    } else if (i24 == 163) {
                        i23 = i13;
                    } else if ((rq2Var3.m55239H()[i14] & 128) == 128) {
                        i24 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
                        i23 = 1;
                    } else {
                        i23 = i13;
                        i24 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
                    }
                    this.f55448c0 = i23;
                    this.f55437U = i14;
                    this.f55440X = i13;
                    i12 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
                }
            }
            i14 = 2;
            i15 = 1;
            i13 = 0;
            this.f55438V = this.f55435S + m55015b((rq2Var3.m55239H()[i13] << 8) | (rq2Var3.m55239H()[i15] & 255));
            if (c9333pa3.f54335f == i15) {
                i23 = 1;
            } else if (i24 == 163) {
                i23 = i13;
            } else if ((rq2Var3.m55239H()[i14] & 128) == 128) {
                i24 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
                i23 = 1;
            } else {
                i23 = i13;
                i24 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
            }
            this.f55448c0 = i23;
            this.f55437U = i14;
            this.f55440X = i13;
            i12 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
        } else {
            i12 = 163;
        }
        if (i24 == i12) {
            while (true) {
                int i50 = this.f55440X;
                if (i50 >= this.f55441Y) {
                    this.f55437U = 0;
                    return;
                }
                int iM55028y = m55028y(interfaceC8845c6, c9333pa3, this.f55442Z[i50], false);
                C9333pa c9333pa4 = c9333pa3;
                m55026w(c9333pa4, this.f55438V + ((long) ((this.f55440X * c9333pa3.f54337g) / 1000)), this.f55448c0, iM55028y, 0);
                this.f55440X++;
                c9333pa3 = c9333pa4;
            }
        } else {
            while (true) {
                int i51 = this.f55440X;
                if (i51 >= this.f55441Y) {
                    return;
                }
                int[] iArr5 = this.f55442Z;
                iArr5[i51] = m55028y(interfaceC8845c6, c9333pa3, iArr5[i51], true);
                this.f55440X++;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m55024u(int i10) throws C8896dj {
        if (this.f55417A != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 32);
        sb2.append("Element ");
        sb2.append(i10);
        sb2.append(" must be in a TrackEntry");
        throw C8896dj.m48237b(sb2.toString(), null);
    }

    /* JADX INFO: renamed from: v */
    public final void m55025v(int i10) throws C8896dj {
        if (this.f55422F) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 26);
        sb2.append("Element ");
        sb2.append(i10);
        sb2.append(" must be in a Cues");
        throw C8896dj.m48237b(sb2.toString(), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[LOOP:0: B:36:0x00ad->B:41:0x00bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0092, code lost:
    
        if (r2.equals("S_TEXT/SSA") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
    
        if (r2.equals("S_TEXT/ASS") != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009b, code lost:
    
        r2 = m55007B(r11, "%01d:%02d:%02d:%02d", 10000);
        r3 = 21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m55026w(C9333pa c9333pa, long j10, int i10, int i11, int i12) {
        byte[] bArrM55007B;
        int i13;
        int iM55237F;
        int iM55235D;
        C9330p7 c9330p7 = c9333pa.f54321W;
        if (c9330p7 != null) {
            c9330p7.m54127c(c9333pa.f54332d0, j10, i10, i11, i12, c9333pa.f54342l);
        } else {
            String str = c9333pa.f54329c;
            if ("S_TEXT/UTF8".equals(str) || "S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str) || "S_TEXT/WEBVTT".equals(str)) {
                if (this.f55441Y > 1) {
                    t82.m56035c("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f55439W;
                    if (j11 != -9223372036854775807L) {
                        rq2 rq2Var = this.f55469n;
                        byte[] bArrM55239H = rq2Var.m55239H();
                        switch (str.hashCode()) {
                            case 738597099:
                                break;
                            case 738614379:
                                break;
                            case 1045209816:
                                if (str.equals("S_TEXT/WEBVTT")) {
                                    bArrM55007B = m55007B(j11, "%02d:%02d:%02d.%03d", 1000L);
                                    i13 = 25;
                                    System.arraycopy(bArrM55007B, 0, bArrM55239H, i13, bArrM55007B.length);
                                    for (iM55237F = rq2Var.m55237F(); iM55237F < rq2Var.m55235D(); iM55237F++) {
                                        if (rq2Var.m55239H()[iM55237F] == 0) {
                                            rq2Var.m55236E(iM55237F);
                                            c9333pa.f54332d0.mo49521a(rq2Var, rq2Var.m55235D());
                                            iM55235D = i11 + rq2Var.m55235D();
                                        }
                                        break;
                                    }
                                    c9333pa.f54332d0.mo49521a(rq2Var, rq2Var.m55235D());
                                    iM55235D = i11 + rq2Var.m55235D();
                                }
                                C18246q0.m88765a();
                                break;
                            case 1422270023:
                                if (str.equals("S_TEXT/UTF8")) {
                                    bArrM55007B = m55007B(j11, "%02d:%02d:%02d,%03d", 1000L);
                                    i13 = 19;
                                    System.arraycopy(bArrM55007B, 0, bArrM55239H, i13, bArrM55007B.length);
                                    while (iM55237F < rq2Var.m55235D()) {
                                        if (rq2Var.m55239H()[iM55237F] == 0) {
                                            rq2Var.m55236E(iM55237F);
                                            c9333pa.f54332d0.mo49521a(rq2Var, rq2Var.m55235D());
                                            iM55235D = i11 + rq2Var.m55235D();
                                        }
                                        break;
                                    }
                                    c9333pa.f54332d0.mo49521a(rq2Var, rq2Var.m55235D());
                                    iM55235D = i11 + rq2Var.m55235D();
                                }
                                C18246q0.m88765a();
                                break;
                            default:
                                C18246q0.m88765a();
                                break;
                        }
                    }
                    t82.m56035c("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                }
                iM55235D = i11;
            } else {
                iM55235D = i11;
            }
            if ((i10 & 268435456) != 0) {
                int i14 = this.f55441Y;
                rq2 rq2Var2 = this.f55475q;
                if (i14 > 1) {
                    rq2Var2.m55279z(0);
                } else {
                    int iM55235D2 = rq2Var2.m55235D();
                    c9333pa.f54332d0.mo47480f(rq2Var2, iM55235D2, 2);
                    iM55235D += iM55235D2;
                }
            }
            c9333pa.f54332d0.mo47479e(j10, i10, iM55235D, i12, c9333pa.f54342l);
        }
        this.f55436T = true;
    }

    /* JADX INFO: renamed from: x */
    public final void m55027x(InterfaceC8845c6 interfaceC8845c6, int i10) throws IOException {
        rq2 rq2Var = this.f55461j;
        if (rq2Var.m55235D() >= i10) {
            return;
        }
        if (rq2Var.m55240I() < i10) {
            int iM55240I = rq2Var.m55240I();
            rq2Var.m55233B(Math.max(iM55240I + iM55240I, i10));
        }
        interfaceC8845c6.mo47650X0(rq2Var.m55239H(), rq2Var.m55235D(), i10 - rq2Var.m55235D());
        rq2Var.m55236E(i10);
    }

    /* JADX INFO: renamed from: y */
    public final int m55028y(InterfaceC8845c6 interfaceC8845c6, C9333pa c9333pa, int i10, boolean z10) throws IOException {
        int i11;
        String str = c9333pa.f54329c;
        if ("S_TEXT/UTF8".equals(str)) {
            m55013A(interfaceC8845c6, f55411r0, i10);
            int i12 = this.f55458h0;
            m55029z();
            return i12;
        }
        if ("S_TEXT/ASS".equals(str) || "S_TEXT/SSA".equals(str)) {
            m55013A(interfaceC8845c6, f55413t0, i10);
            int i13 = this.f55458h0;
            m55029z();
            return i13;
        }
        if ("S_TEXT/WEBVTT".equals(str)) {
            m55013A(interfaceC8845c6, f55414u0, i10);
            int i14 = this.f55458h0;
            m55029z();
            return i14;
        }
        if (c9333pa.f54322X) {
            lv5 lv5Var = c9333pa.f54334e0;
            lv5Var.getClass();
            lv5 lv5VarM46036i = C8771a6.m46036i(interfaceC8845c6, i10, lv5Var);
            c9333pa.f54334e0 = lv5VarM46036i;
            c9333pa.f54332d0.mo47478b(lv5VarM46036i);
            c9333pa.f54322X = false;
            m55016h();
        }
        InterfaceC9293o7 interfaceC9293o7 = c9333pa.f54332d0;
        if (!this.f55462j0) {
            if (c9333pa.f54340j) {
                this.f55448c0 &= -1073741825;
                if (!this.f55464k0) {
                    rq2 rq2Var = this.f55461j;
                    interfaceC8845c6.mo47650X0(rq2Var.m55239H(), 0, 1);
                    this.f55456g0++;
                    if ((rq2Var.m55239H()[0] & 128) == 128) {
                        throw C8896dj.m48237b("Extension bit is set in signal byte", null);
                    }
                    this.f55470n0 = rq2Var.m55239H()[0];
                    this.f55464k0 = true;
                }
                byte b10 = this.f55470n0;
                if ((b10 & 1) == 1) {
                    int i15 = b10 & 2;
                    this.f55448c0 |= MemoryConstants.f12967GB;
                    if (!this.f55472o0) {
                        rq2 rq2Var2 = this.f55471o;
                        interfaceC8845c6.mo47650X0(rq2Var2.m55239H(), 0, 8);
                        this.f55456g0 += 8;
                        this.f55472o0 = true;
                        rq2 rq2Var3 = this.f55461j;
                        rq2Var3.m55239H()[0] = (byte) ((i15 != 2 ? 0 : 128) | 8);
                        rq2Var3.m55238G(0);
                        interfaceC9293o7.mo47480f(rq2Var3, 1, 1);
                        this.f55458h0++;
                        rq2Var2.m55238G(0);
                        interfaceC9293o7.mo47480f(rq2Var2, 8, 1);
                        this.f55458h0 += 8;
                    }
                    if (i15 == 2) {
                        if (!this.f55466l0) {
                            rq2 rq2Var4 = this.f55461j;
                            interfaceC8845c6.mo47650X0(rq2Var4.m55239H(), 0, 1);
                            this.f55456g0++;
                            rq2Var4.m55238G(0);
                            this.f55468m0 = rq2Var4.m55249R();
                            this.f55466l0 = true;
                        }
                        int i16 = this.f55468m0 * 4;
                        rq2 rq2Var5 = this.f55461j;
                        rq2Var5.m55279z(i16);
                        interfaceC8845c6.mo47650X0(rq2Var5.m55239H(), 0, i16);
                        this.f55456g0 += i16;
                        int i17 = (this.f55468m0 >> 1) + 1;
                        int i18 = (i17 * 6) + 2;
                        ByteBuffer byteBuffer = this.f55477r;
                        if (byteBuffer == null || byteBuffer.capacity() < i18) {
                            this.f55477r = ByteBuffer.allocate(i18);
                        }
                        this.f55477r.position(0);
                        this.f55477r.putShort((short) i17);
                        int i19 = 0;
                        int i20 = 0;
                        while (true) {
                            i11 = this.f55468m0;
                            if (i19 >= i11) {
                                break;
                            }
                            int iM55264h = rq2Var5.m55264h();
                            int i21 = iM55264h - i20;
                            int i22 = i19 % 2;
                            ByteBuffer byteBuffer2 = this.f55477r;
                            if (i22 == 0) {
                                byteBuffer2.putShort((short) i21);
                            } else {
                                byteBuffer2.putInt(i21);
                            }
                            i19++;
                            i20 = iM55264h;
                        }
                        int i23 = (i10 - this.f55456g0) - i20;
                        int i24 = i11 & 1;
                        ByteBuffer byteBuffer3 = this.f55477r;
                        if (i24 == 1) {
                            byteBuffer3.putInt(i23);
                        } else {
                            byteBuffer3.putShort((short) i23);
                            this.f55477r.putInt(0);
                        }
                        rq2 rq2Var6 = this.f55473p;
                        rq2Var6.m55232A(this.f55477r.array(), i18);
                        interfaceC9293o7.mo47480f(rq2Var6, i18, 1);
                        this.f55458h0 += i18;
                    }
                }
            } else {
                byte[] bArr = c9333pa.f54341k;
                if (bArr != null) {
                    this.f55467m.m55232A(bArr, bArr.length);
                }
            }
            if (!"A_OPUS".equals(c9333pa.f54329c) ? c9333pa.f54338h > 0 : z10) {
                this.f55448c0 |= 268435456;
                this.f55475q.m55279z(0);
                int iM55235D = (this.f55467m.m55235D() + i10) - this.f55456g0;
                rq2 rq2Var7 = this.f55461j;
                rq2Var7.m55279z(4);
                rq2Var7.m55239H()[0] = (byte) ((iM55235D >> 24) & 255);
                rq2Var7.m55239H()[1] = (byte) ((iM55235D >> 16) & 255);
                rq2Var7.m55239H()[2] = (byte) ((iM55235D >> 8) & 255);
                rq2Var7.m55239H()[3] = (byte) (iM55235D & 255);
                interfaceC9293o7.mo47480f(rq2Var7, 4, 2);
                this.f55458h0 += 4;
            }
            this.f55462j0 = true;
        }
        rq2 rq2Var8 = this.f55467m;
        int iM55235D2 = i10 + rq2Var8.m55235D();
        String str2 = c9333pa.f54329c;
        if (!"V_MPEG4/ISO/AVC".equals(str2) && !"V_MPEGH/ISO/HEVC".equals(str2)) {
            if (c9333pa.f54321W != null) {
                g64.m49637h(rq2Var8.m55235D() == 0);
                c9333pa.f54321W.m54126b(interfaceC8845c6);
            }
            while (true) {
                int i25 = this.f55456g0;
                if (i25 >= iM55235D2) {
                    break;
                }
                int iM55014C = m55014C(interfaceC8845c6, interfaceC9293o7, iM55235D2 - i25);
                this.f55456g0 += iM55014C;
                this.f55458h0 += iM55014C;
            }
        } else {
            rq2 rq2Var9 = this.f55459i;
            byte[] bArrM55239H = rq2Var9.m55239H();
            bArrM55239H[0] = 0;
            bArrM55239H[1] = 0;
            bArrM55239H[2] = 0;
            int i26 = c9333pa.f54336f0;
            int i27 = 4 - i26;
            while (this.f55456g0 < iM55235D2) {
                int i28 = this.f55460i0;
                if (i28 == 0) {
                    int iMin = Math.min(i26, rq2Var8.m55234C());
                    interfaceC8845c6.mo47650X0(bArrM55239H, i27 + iMin, i26 - iMin);
                    if (iMin > 0) {
                        rq2Var8.m55243L(bArrM55239H, i27, iMin);
                    }
                    this.f55456g0 += i26;
                    rq2Var9.m55238G(0);
                    this.f55460i0 = rq2Var9.m55264h();
                    rq2 rq2Var10 = this.f55457h;
                    rq2Var10.m55238G(0);
                    interfaceC9293o7.mo49521a(rq2Var10, 4);
                    this.f55458h0 += 4;
                } else {
                    int iM55014C2 = m55014C(interfaceC8845c6, interfaceC9293o7, i28);
                    this.f55456g0 += iM55014C2;
                    this.f55458h0 += iM55014C2;
                    this.f55460i0 -= iM55014C2;
                }
            }
        }
        if ("A_VORBIS".equals(c9333pa.f54329c)) {
            rq2 rq2Var11 = this.f55463k;
            rq2Var11.m55238G(0);
            interfaceC9293o7.mo49521a(rq2Var11, 4);
            this.f55458h0 += 4;
        }
        int i29 = this.f55458h0;
        m55029z();
        return i29;
    }

    /* JADX INFO: renamed from: z */
    public final void m55029z() {
        this.f55456g0 = 0;
        this.f55458h0 = 0;
        this.f55460i0 = 0;
        this.f55462j0 = false;
        this.f55464k0 = false;
        this.f55466l0 = false;
        this.f55468m0 = 0;
        this.f55470n0 = (byte) 0;
        this.f55472o0 = false;
        this.f55467m.m55279z(0);
    }

    @Deprecated
    public C9408ra() {
        this(new C9074ia(), 2, InterfaceC9709zd.f61001a);
    }

    public C9408ra(InterfaceC9709zd interfaceC9709zd, int i10) {
        this(new C9074ia(), 0, interfaceC9709zd);
    }
}
