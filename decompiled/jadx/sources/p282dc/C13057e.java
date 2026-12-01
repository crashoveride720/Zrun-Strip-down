package p282dc;

import android.util.Pair;
import android.util.SparseArray;
import com.artillery.ctc.uitls.MemoryConstants;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kg.AbstractC15407z;
import md.C15952a;
import md.C15954c;
import md.C15955d;
import md.C15957f;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15711t;
import p456ld.C15714w;
import p456ld.C15715x;
import p614rp.C18246q0;
import p640tb.C18795j;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19284a;
import p754yb.C20584c;
import p754yb.C20603v;
import p754yb.C20607z;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: dc.e */
/* JADX INFO: loaded from: classes3.dex */
public class C13057e implements InterfaceC20589h {

    /* JADX INFO: renamed from: b0 */
    public static final InterfaceC20594m f73555b0 = new InterfaceC20594m() { // from class: dc.d
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C13057e.m70277b();
        }
    };

    /* JADX INFO: renamed from: c0 */
    public static final byte[] f73556c0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_SPORT_DATA, 62, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: d0 */
    public static final byte[] f73557d0 = C15703m0.m80631h0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: e0 */
    public static final byte[] f73558e0 = {68, 105, CommandCode.COMMAND_RET_BIND, 108, 111, 103, 117, 101, 58, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: f0 */
    public static final byte[] f73559f0 = {87, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_SEND_SOS_CONTACTS, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_SPORT_DATA, 62, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: g0 */
    public static final UUID f73560g0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: h0 */
    public static final Map<String, Integer> f73561h0;

    /* JADX INFO: renamed from: A */
    public long f73562A;

    /* JADX INFO: renamed from: B */
    public long f73563B;

    /* JADX INFO: renamed from: C */
    public C15711t f73564C;

    /* JADX INFO: renamed from: D */
    public C15711t f73565D;

    /* JADX INFO: renamed from: E */
    public boolean f73566E;

    /* JADX INFO: renamed from: F */
    public boolean f73567F;

    /* JADX INFO: renamed from: G */
    public int f73568G;

    /* JADX INFO: renamed from: H */
    public long f73569H;

    /* JADX INFO: renamed from: I */
    public long f73570I;

    /* JADX INFO: renamed from: J */
    public int f73571J;

    /* JADX INFO: renamed from: K */
    public int f73572K;

    /* JADX INFO: renamed from: L */
    public int[] f73573L;

    /* JADX INFO: renamed from: M */
    public int f73574M;

    /* JADX INFO: renamed from: N */
    public int f73575N;

    /* JADX INFO: renamed from: O */
    public int f73576O;

    /* JADX INFO: renamed from: P */
    public int f73577P;

    /* JADX INFO: renamed from: Q */
    public boolean f73578Q;

    /* JADX INFO: renamed from: R */
    public int f73579R;

    /* JADX INFO: renamed from: S */
    public int f73580S;

    /* JADX INFO: renamed from: T */
    public int f73581T;

    /* JADX INFO: renamed from: U */
    public boolean f73582U;

    /* JADX INFO: renamed from: V */
    public boolean f73583V;

    /* JADX INFO: renamed from: W */
    public boolean f73584W;

    /* JADX INFO: renamed from: X */
    public int f73585X;

    /* JADX INFO: renamed from: Y */
    public byte f73586Y;

    /* JADX INFO: renamed from: Z */
    public boolean f73587Z;

    /* JADX INFO: renamed from: a */
    public final InterfaceC13055c f73588a;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC20591j f73589a0;

    /* JADX INFO: renamed from: b */
    public final C13059g f73590b;

    /* JADX INFO: renamed from: c */
    public final SparseArray<c> f73591c;

    /* JADX INFO: renamed from: d */
    public final boolean f73592d;

    /* JADX INFO: renamed from: e */
    public final C15681b0 f73593e;

    /* JADX INFO: renamed from: f */
    public final C15681b0 f73594f;

    /* JADX INFO: renamed from: g */
    public final C15681b0 f73595g;

    /* JADX INFO: renamed from: h */
    public final C15681b0 f73596h;

    /* JADX INFO: renamed from: i */
    public final C15681b0 f73597i;

    /* JADX INFO: renamed from: j */
    public final C15681b0 f73598j;

    /* JADX INFO: renamed from: k */
    public final C15681b0 f73599k;

    /* JADX INFO: renamed from: l */
    public final C15681b0 f73600l;

    /* JADX INFO: renamed from: m */
    public final C15681b0 f73601m;

    /* JADX INFO: renamed from: n */
    public final C15681b0 f73602n;

    /* JADX INFO: renamed from: o */
    public ByteBuffer f73603o;

    /* JADX INFO: renamed from: p */
    public long f73604p;

    /* JADX INFO: renamed from: q */
    public long f73605q;

    /* JADX INFO: renamed from: r */
    public long f73606r;

    /* JADX INFO: renamed from: s */
    public long f73607s;

    /* JADX INFO: renamed from: t */
    public long f73608t;

    /* JADX INFO: renamed from: u */
    public c f73609u;

    /* JADX INFO: renamed from: v */
    public boolean f73610v;

    /* JADX INFO: renamed from: w */
    public int f73611w;

    /* JADX INFO: renamed from: x */
    public long f73612x;

    /* JADX INFO: renamed from: y */
    public boolean f73613y;

    /* JADX INFO: renamed from: z */
    public long f73614z;

    /* JADX INFO: renamed from: dc.e$b */
    public final class b implements InterfaceC13054b {
        public b() {
        }

        @Override // p282dc.InterfaceC13054b
        /* JADX INFO: renamed from: a */
        public void mo70268a(int i10) throws C18798j2 {
            C13057e.this.m70300o(i10);
        }

        @Override // p282dc.InterfaceC13054b
        /* JADX INFO: renamed from: b */
        public void mo70269b(int i10, double d10) throws C18798j2 {
            C13057e.this.m70302r(i10, d10);
        }

        @Override // p282dc.InterfaceC13054b
        /* JADX INFO: renamed from: c */
        public void mo70270c(int i10, long j10) throws C18798j2 {
            C13057e.this.m70307x(i10, j10);
        }

        @Override // p282dc.InterfaceC13054b
        /* JADX INFO: renamed from: d */
        public int mo70271d(int i10) {
            return C13057e.this.m70304u(i10);
        }

        @Override // p282dc.InterfaceC13054b
        /* JADX INFO: renamed from: e */
        public boolean mo70272e(int i10) {
            return C13057e.this.m70308z(i10);
        }

        @Override // p282dc.InterfaceC13054b
        /* JADX INFO: renamed from: f */
        public void mo70273f(int i10, String str) throws C18798j2 {
            C13057e.this.m70290G(i10, str);
        }

        @Override // p282dc.InterfaceC13054b
        /* JADX INFO: renamed from: g */
        public void mo70274g(int i10, long j10, long j11) throws C18798j2 {
            C13057e.this.m70289F(i10, j10, j11);
        }

        @Override // p282dc.InterfaceC13054b
        /* JADX INFO: renamed from: h */
        public void mo70275h(int i10, int i11, InterfaceC20590i interfaceC20590i) throws IOException {
            C13057e.this.m70297l(i10, i11, interfaceC20590i);
        }
    }

    /* JADX INFO: renamed from: dc.e$c */
    public static final class c {

        /* JADX INFO: renamed from: N */
        public byte[] f73629N;

        /* JADX INFO: renamed from: T */
        public C20607z f73635T;

        /* JADX INFO: renamed from: U */
        public boolean f73636U;

        /* JADX INFO: renamed from: X */
        public InterfaceC20606y f73639X;

        /* JADX INFO: renamed from: Y */
        public int f73640Y;

        /* JADX INFO: renamed from: a */
        public String f73641a;

        /* JADX INFO: renamed from: b */
        public String f73642b;

        /* JADX INFO: renamed from: c */
        public int f73643c;

        /* JADX INFO: renamed from: d */
        public int f73644d;

        /* JADX INFO: renamed from: e */
        public int f73645e;

        /* JADX INFO: renamed from: f */
        public int f73646f;

        /* JADX INFO: renamed from: g */
        public int f73647g;

        /* JADX INFO: renamed from: h */
        public boolean f73648h;

        /* JADX INFO: renamed from: i */
        public byte[] f73649i;

        /* JADX INFO: renamed from: j */
        public InterfaceC20606y.a f73650j;

        /* JADX INFO: renamed from: k */
        public byte[] f73651k;

        /* JADX INFO: renamed from: l */
        public DrmInitData f73652l;

        /* JADX INFO: renamed from: m */
        public int f73653m = -1;

        /* JADX INFO: renamed from: n */
        public int f73654n = -1;

        /* JADX INFO: renamed from: o */
        public int f73655o = -1;

        /* JADX INFO: renamed from: p */
        public int f73656p = -1;

        /* JADX INFO: renamed from: q */
        public int f73657q = 0;

        /* JADX INFO: renamed from: r */
        public int f73658r = -1;

        /* JADX INFO: renamed from: s */
        public float f73659s = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: t */
        public float f73660t = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: u */
        public float f73661u = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: v */
        public byte[] f73662v = null;

        /* JADX INFO: renamed from: w */
        public int f73663w = -1;

        /* JADX INFO: renamed from: x */
        public boolean f73664x = false;

        /* JADX INFO: renamed from: y */
        public int f73665y = -1;

        /* JADX INFO: renamed from: z */
        public int f73666z = -1;

        /* JADX INFO: renamed from: A */
        public int f73616A = -1;

        /* JADX INFO: renamed from: B */
        public int f73617B = 1000;

        /* JADX INFO: renamed from: C */
        public int f73618C = 200;

        /* JADX INFO: renamed from: D */
        public float f73619D = -1.0f;

        /* JADX INFO: renamed from: E */
        public float f73620E = -1.0f;

        /* JADX INFO: renamed from: F */
        public float f73621F = -1.0f;

        /* JADX INFO: renamed from: G */
        public float f73622G = -1.0f;

        /* JADX INFO: renamed from: H */
        public float f73623H = -1.0f;

        /* JADX INFO: renamed from: I */
        public float f73624I = -1.0f;

        /* JADX INFO: renamed from: J */
        public float f73625J = -1.0f;

        /* JADX INFO: renamed from: K */
        public float f73626K = -1.0f;

        /* JADX INFO: renamed from: L */
        public float f73627L = -1.0f;

        /* JADX INFO: renamed from: M */
        public float f73628M = -1.0f;

        /* JADX INFO: renamed from: O */
        public int f73630O = 1;

        /* JADX INFO: renamed from: P */
        public int f73631P = -1;

        /* JADX INFO: renamed from: Q */
        public int f73632Q = 8000;

        /* JADX INFO: renamed from: R */
        public long f73633R = 0;

        /* JADX INFO: renamed from: S */
        public long f73634S = 0;

        /* JADX INFO: renamed from: V */
        public boolean f73637V = true;

        /* JADX INFO: renamed from: W */
        public String f73638W = "eng";

        /* JADX INFO: renamed from: j */
        public static Pair<String, List<byte[]>> m70313j(C15681b0 c15681b0) throws C18798j2 {
            try {
                c15681b0.m80435Q(16);
                long jM80455t = c15681b0.m80455t();
                if (jM80455t == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jM80455t == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jM80455t != 826496599) {
                    C15710s.m80717i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrM80439d = c15681b0.m80439d();
                for (int iM80440e = c15681b0.m80440e() + 20; iM80440e < bArrM80439d.length - 4; iM80440e++) {
                    if (bArrM80439d[iM80440e] == 0 && bArrM80439d[iM80440e + 1] == 0 && bArrM80439d[iM80440e + 2] == 1 && bArrM80439d[iM80440e + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrM80439d, iM80440e, bArrM80439d.length)));
                    }
                }
                throw C18798j2.m91184a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C18798j2.m91184a("Error parsing FourCC private data", null);
            }
        }

        /* JADX INFO: renamed from: k */
        public static boolean m70314k(C15681b0 c15681b0) throws C18798j2 {
            try {
                int iM80457v = c15681b0.m80457v();
                if (iM80457v == 1) {
                    return true;
                }
                if (iM80457v == 65534) {
                    c15681b0.m80434P(24);
                    if (c15681b0.m80458w() == C13057e.f73560g0.getMostSignificantBits() && c15681b0.m80458w() == C13057e.f73560g0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C18798j2.m91184a("Error parsing MS/ACM codec private", null);
            }
        }

        /* JADX INFO: renamed from: l */
        public static List<byte[]> m70315l(byte[] bArr) throws C18798j2 {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw C18798j2.m91184a("Error parsing vorbis codec private", null);
                }
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    i10 = bArr[i13];
                    if ((i10 & 255) != 255) {
                        break;
                    }
                    i12 += 255;
                    i13++;
                }
                int i14 = i13 + 1;
                int i15 = i12 + (i10 & 255);
                int i16 = 0;
                while (true) {
                    i11 = bArr[i14];
                    if ((i11 & 255) != 255) {
                        break;
                    }
                    i16 += 255;
                    i14++;
                }
                int i17 = i14 + 1;
                int i18 = i16 + (i11 & 255);
                if (bArr[i17] != 1) {
                    throw C18798j2.m91184a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw C18798j2.m91184a("Error parsing vorbis codec private", null);
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw C18798j2.m91184a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C18798j2.m91184a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m70316e() {
            C15678a.m80393e(this.f73639X);
        }

        /* JADX INFO: renamed from: f */
        public final byte[] m70317f(String str) throws C18798j2 {
            byte[] bArr = this.f73651k;
            if (bArr != null) {
                return bArr;
            }
            String strValueOf = String.valueOf(str);
            throw C18798j2.m91184a(strValueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(strValueOf) : new String("Missing CodecPrivate for codec "), null);
        }

        /* JADX INFO: renamed from: g */
        public final byte[] m70318g() {
            if (this.f73619D == -1.0f || this.f73620E == -1.0f || this.f73621F == -1.0f || this.f73622G == -1.0f || this.f73623H == -1.0f || this.f73624I == -1.0f || this.f73625J == -1.0f || this.f73626K == -1.0f || this.f73627L == -1.0f || this.f73628M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f73619D * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f73620E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f73621F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f73622G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f73623H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f73624I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f73625J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f73626K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f73627L + 0.5f));
            byteBufferOrder.putShort((short) (this.f73628M + 0.5f));
            byteBufferOrder.putShort((short) this.f73617B);
            byteBufferOrder.putShort((short) this.f73618C);
            return bArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:210:0x0431  */
        /* JADX WARN: Code duplicated, block: B:215:0x0448  */
        /* JADX WARN: Code duplicated, block: B:216:0x044a  */
        /* JADX WARN: Code duplicated, block: B:219:0x0457  */
        /* JADX WARN: Code duplicated, block: B:220:0x0469  */
        /* JADX WARN: Code duplicated, block: B:222:0x046f  */
        /* JADX WARN: Code duplicated, block: B:224:0x0473  */
        /* JADX WARN: Code duplicated, block: B:226:0x0478  */
        /* JADX WARN: Code duplicated, block: B:229:0x0480  */
        /* JADX WARN: Code duplicated, block: B:231:0x0485  */
        /* JADX WARN: Code duplicated, block: B:234:0x048a  */
        /* JADX WARN: Code duplicated, block: B:237:0x0498  */
        /* JADX WARN: Code duplicated, block: B:240:0x049e  */
        /* JADX WARN: Code duplicated, block: B:243:0x04b1  */
        /* JADX WARN: Code duplicated, block: B:248:0x04d1  */
        /* JADX WARN: Code duplicated, block: B:254:0x04ea  */
        /* JADX WARN: Code duplicated, block: B:255:0x04ec  */
        /* JADX WARN: Code duplicated, block: B:257:0x04f6  */
        /* JADX WARN: Code duplicated, block: B:258:0x04f9  */
        /* JADX WARN: Code duplicated, block: B:260:0x0503  */
        /* JADX WARN: Code duplicated, block: B:266:0x051b  */
        /* JADX WARN: Code duplicated, block: B:268:0x0542  */
        /* JADX WARN: Code duplicated, block: B:270:0x0548  */
        /* JADX WARN: Code duplicated, block: B:286:0x0573  */
        /* JADX WARN: Code duplicated, block: B:4:0x0015  */
        /* JADX INFO: renamed from: h */
        public void m70319h(InterfaceC20591j interfaceC20591j, int i10) throws C18798j2 {
            byte b10;
            List<byte[]> listSingletonList;
            String str;
            int i11;
            int i12;
            List<byte[]> list;
            String str2;
            int iM80612W;
            byte[] bArr;
            String str3;
            int i13;
            C18822o1.b bVar;
            int i14;
            int iIntValue;
            int i15;
            float f10;
            int i16;
            int i17;
            int i18;
            C15955d c15955dM81469a;
            String str4 = this.f73642b;
            str4.getClass();
            switch (str4) {
                case "V_MPEG4/ISO/AP":
                    b10 = 0;
                    break;
                case "V_MPEG4/ISO/SP":
                    b10 = 1;
                    break;
                case "A_MS/ACM":
                    b10 = 2;
                    break;
                case "A_TRUEHD":
                    b10 = 3;
                    break;
                case "A_VORBIS":
                    b10 = 4;
                    break;
                case "A_MPEG/L2":
                    b10 = 5;
                    break;
                case "A_MPEG/L3":
                    b10 = 6;
                    break;
                case "V_MS/VFW/FOURCC":
                    b10 = 7;
                    break;
                case "S_DVBSUB":
                    b10 = 8;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b10 = 9;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b10 = 10;
                    break;
                case "S_VOBSUB":
                    b10 = 11;
                    break;
                case "A_DTS/LOSSLESS":
                    b10 = 12;
                    break;
                case "A_AAC":
                    b10 = 13;
                    break;
                case "A_AC3":
                    b10 = 14;
                    break;
                case "A_DTS":
                    b10 = 15;
                    break;
                case "V_AV1":
                    b10 = 16;
                    break;
                case "V_VP8":
                    b10 = 17;
                    break;
                case "V_VP9":
                    b10 = 18;
                    break;
                case "S_HDMV/PGS":
                    b10 = 19;
                    break;
                case "V_THEORA":
                    b10 = 20;
                    break;
                case "A_DTS/EXPRESS":
                    b10 = 21;
                    break;
                case "A_PCM/FLOAT/IEEE":
                    b10 = 22;
                    break;
                case "A_PCM/INT/BIG":
                    b10 = BTConstants.NOTIFY_TYPE_XMLY;
                    break;
                case "A_PCM/INT/LIT":
                    b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                    break;
                case "S_TEXT/ASS":
                    b10 = 25;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b10 = 26;
                    break;
                case "S_TEXT/WEBVTT":
                    b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                    break;
                case "S_TEXT/UTF8":
                    b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                    break;
                case "V_MPEG2":
                    b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                    break;
                case "A_EAC3":
                    b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                    break;
                case "A_FLAC":
                    b10 = BTConstants.NOTIFY_TYPE_OTHER;
                    break;
                case "A_OPUS":
                    b10 = 32;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            String str5 = "audio/raw";
            switch (b10) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr2 = this.f73651k;
                    listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                    str5 = "video/mp4v-es";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null && (c15955dM81469a = C15955d.m81469a(new C15681b0(bArr))) != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z10 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i19 = i13 | (z10 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    } else if (C15714w.m80742o(str3)) {
                        if (this.f73657q == 0) {
                            i17 = this.f73655o;
                            iIntValue = -1;
                            if (i17 == -1) {
                                i17 = this.f73653m;
                            }
                            this.f73655o = i17;
                            i18 = this.f73656p;
                            if (i18 == -1) {
                                i18 = this.f73654n;
                            }
                            this.f73656p = i18;
                        } else {
                            iIntValue = -1;
                        }
                        i15 = this.f73655o;
                        if (i15 != iIntValue || (i16 = this.f73656p) == iIntValue) {
                            f10 = -1.0f;
                        } else {
                            f10 = (this.f73654n * i15) / (this.f73653m * i16);
                        }
                        C15954c c15954c = this.f73664x ? new C15954c(this.f73665y, this.f73616A, this.f73666z, m70318g()) : null;
                        if (this.f73641a != null && C13057e.f73561h0.containsKey(this.f73641a)) {
                            iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                        }
                        if (this.f73658r == 0 && Float.compare(this.f73659s, LlmConfig.TEMPERATURE_MIN) == 0 && Float.compare(this.f73660t, LlmConfig.TEMPERATURE_MIN) == 0) {
                            if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                iIntValue = 0;
                            } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                iIntValue = 90;
                            } else if (Float.compare(this.f73660t, -180.0f) != 0 || Float.compare(this.f73660t, 180.0f) == 0) {
                                iIntValue = 180;
                            } else if (Float.compare(this.f73660t, -90.0f) == 0) {
                                iIntValue = 270;
                            }
                        }
                        bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                        i14 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw C18798j2.m91184a("Unexpected MIME type.", null);
                        }
                        i14 = 3;
                    }
                    if (this.f73641a != null && !C13057e.f73561h0.containsKey(this.f73641a)) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i19).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l;
                    interfaceC20606yMo9215l.mo88149e(c18822o1M91448E);
                    return;
                case 2:
                    if (m70314k(new C15681b0(m70317f(this.f73642b)))) {
                        int iM80612W2 = C15703m0.m80612W(this.f73631P);
                        if (iM80612W2 == 0) {
                            int i20 = this.f73631P;
                            StringBuilder sb2 = new StringBuilder("audio/x-unknown".length() + 60);
                            sb2.append("Unsupported PCM bit depth: ");
                            sb2.append(i20);
                            sb2.append(". Setting mimeType to audio/x-unknown");
                            C15710s.m80717i("MatroskaExtractor", sb2.toString());
                        } else {
                            i11 = iM80612W2;
                            listSingletonList = null;
                            str = null;
                            i12 = -1;
                        }
                        bArr = this.f73629N;
                        if (bArr != null) {
                            str = c15955dM81469a.f84501c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z11 = this.f73637V;
                        if (this.f73636U) {
                            i13 = 2;
                        } else {
                            i13 = 0;
                        }
                        int i110 = i13 | (z11 ? 1 : 0);
                        bVar = new C18822o1.b();
                        if (C15714w.m80739l(str3)) {
                            if (C15714w.m80742o(str3)) {
                                if (this.f73657q == 0) {
                                    i17 = this.f73655o;
                                    iIntValue = -1;
                                    if (i17 == -1) {
                                        i17 = this.f73653m;
                                    }
                                    this.f73655o = i17;
                                    i18 = this.f73656p;
                                    if (i18 == -1) {
                                        i18 = this.f73654n;
                                    }
                                    this.f73656p = i18;
                                } else {
                                    iIntValue = -1;
                                }
                                i15 = this.f73655o;
                                if (i15 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f73664x) {
                                }
                                if (this.f73641a != null) {
                                    iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                                }
                                if (this.f73658r == 0) {
                                    if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                                i14 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i14 = 3;
                            }
                            break;
                        } else {
                            bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                            i14 = 1;
                        }
                        if (this.f73641a != null) {
                            bVar.m91464U(this.f73641a);
                        }
                        C18822o1 c18822o1M91448E2 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i110).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                        InterfaceC20606y interfaceC20606yMo9215l2 = interfaceC20591j.mo9215l(this.f73643c, i14);
                        this.f73639X = interfaceC20606yMo9215l2;
                        interfaceC20606yMo9215l2.mo88149e(c18822o1M91448E2);
                        return;
                    }
                    C15710s.m80717i("MatroskaExtractor", "audio/x-unknown".length() != 0 ? "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown") : new String("Non-PCM MS/ACM is unsupported. Setting mimeType to "));
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z12 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111 = i13 | (z12 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E3 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i111).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l3 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l3;
                    interfaceC20606yMo9215l3.mo88149e(c18822o1M91448E3);
                    return;
                case 3:
                    this.f73635T = new C20607z();
                    str5 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z13 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i112 = i13 | (z13 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E4 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i112).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l4 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l4;
                    interfaceC20606yMo9215l4.mo88149e(c18822o1M91448E4);
                    return;
                case 4:
                    listSingletonList = m70315l(m70317f(this.f73642b));
                    str5 = "audio/vorbis";
                    i12 = 8192;
                    str = null;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z14 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i113 = i13 | (z14 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E5 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i113).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l5 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l5;
                    interfaceC20606yMo9215l5.mo88149e(c18822o1M91448E5);
                    return;
                case 5:
                    str5 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i12 = 4096;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z15 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i114 = i13 | (z15 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E6 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i114).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l6 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l6;
                    interfaceC20606yMo9215l6.mo88149e(c18822o1M91448E6);
                    return;
                case 6:
                    str5 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i12 = 4096;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z16 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i115 = i13 | (z16 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E7 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i115).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l7 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l7;
                    interfaceC20606yMo9215l7.mo88149e(c18822o1M91448E7);
                    return;
                case 7:
                    Pair<String, List<byte[]>> pairM70313j = m70313j(new C15681b0(m70317f(this.f73642b)));
                    str5 = (String) pairM70313j.first;
                    listSingletonList = (List) pairM70313j.second;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z17 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i116 = i13 | (z17 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E8 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i116).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l8 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l8;
                    interfaceC20606yMo9215l8.mo88149e(c18822o1M91448E8);
                    return;
                case 8:
                    byte[] bArr3 = new byte[4];
                    System.arraycopy(m70317f(this.f73642b), 0, bArr3, 0, 4);
                    listSingletonList = AbstractC15407z.m79720D(bArr3);
                    str = null;
                    str5 = "application/dvbsubs";
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z18 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i117 = i13 | (z18 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E9 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i117).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l9 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l9;
                    interfaceC20606yMo9215l9.mo88149e(c18822o1M91448E9);
                    return;
                case 10:
                    C15952a c15952aM81464b = C15952a.m81464b(new C15681b0(m70317f(this.f73642b)));
                    list = c15952aM81464b.f84487a;
                    this.f73640Y = c15952aM81464b.f84488b;
                    str2 = c15952aM81464b.f84492f;
                    str5 = "video/avc";
                    List<byte[]> list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z19 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i118 = i13 | (z19 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E10 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i118).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l10 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l10;
                    interfaceC20606yMo9215l10.mo88149e(c18822o1M91448E10);
                    return;
                case 11:
                    listSingletonList = AbstractC15407z.m79720D(m70317f(this.f73642b));
                    str = null;
                    str5 = "application/vobsub";
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z110 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i119 = i13 | (z110 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E11 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i119).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l11 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l11;
                    interfaceC20606yMo9215l11.mo88149e(c18822o1M91448E11);
                    return;
                case 12:
                    str5 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1110 = i13 | (z111 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E12 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1110).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l12 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l12;
                    interfaceC20606yMo9215l12.mo88149e(c18822o1M91448E12);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(m70317f(this.f73642b));
                    C19284a.b bVarM93142e = C19284a.m93142e(this.f73651k);
                    this.f73632Q = bVarM93142e.f97414a;
                    this.f73630O = bVarM93142e.f97415b;
                    str = bVarM93142e.f97416c;
                    str5 = "audio/mp4a-latm";
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z112 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1111 = i13 | (z112 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E13 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1111).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l13 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l13;
                    interfaceC20606yMo9215l13.mo88149e(c18822o1M91448E13);
                    return;
                case 14:
                    str5 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z113 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1112 = i13 | (z113 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E14 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1112).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l14 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l14;
                    interfaceC20606yMo9215l14.mo88149e(c18822o1M91448E14);
                    return;
                case 15:
                case 21:
                    str5 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z114 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1113 = i13 | (z114 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E15 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1113).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l15 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l15;
                    interfaceC20606yMo9215l15.mo88149e(c18822o1M91448E15);
                    return;
                case 16:
                    str5 = "video/av01";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z115 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1114 = i13 | (z115 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E16 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1114).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l16 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l16;
                    interfaceC20606yMo9215l16.mo88149e(c18822o1M91448E16);
                    return;
                case 17:
                    str5 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z116 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1115 = i13 | (z116 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E17 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1115).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l17 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l17;
                    interfaceC20606yMo9215l17.mo88149e(c18822o1M91448E17);
                    return;
                case 18:
                    str5 = "video/x-vnd.on2.vp9";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z117 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1116 = i13 | (z117 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E18 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1116).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l18 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l18;
                    interfaceC20606yMo9215l18.mo88149e(c18822o1M91448E18);
                    return;
                case 19:
                    listSingletonList = null;
                    str = null;
                    str5 = "application/pgs";
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z118 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1117 = i13 | (z118 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E19 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1117).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l19 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l19;
                    interfaceC20606yMo9215l19.mo88149e(c18822o1M91448E19);
                    return;
                case 20:
                    str5 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z119 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1118 = i13 | (z119 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E110 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1118).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l110 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l110;
                    interfaceC20606yMo9215l110.mo88149e(c18822o1M91448E110);
                    return;
                case 22:
                    int i21 = this.f73631P;
                    if (i21 == 32) {
                        listSingletonList = null;
                        str = null;
                        i12 = -1;
                        i11 = 4;
                    } else {
                        StringBuilder sb3 = new StringBuilder("audio/x-unknown".length() + 75);
                        sb3.append("Unsupported floating point PCM bit depth: ");
                        sb3.append(i21);
                        sb3.append(". Setting mimeType to audio/x-unknown");
                        C15710s.m80717i("MatroskaExtractor", sb3.toString());
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i12 = -1;
                        i11 = -1;
                    }
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1119 = i13 | (z1110 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E111 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i1119).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l111 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l111;
                    interfaceC20606yMo9215l111.mo88149e(c18822o1M91448E111);
                    return;
                case 23:
                    int i22 = this.f73631P;
                    if (i22 == 8) {
                        listSingletonList = null;
                        str = null;
                        i11 = 3;
                    } else {
                        if (i22 != 16) {
                            StringBuilder sb4 = new StringBuilder("audio/x-unknown".length() + 71);
                            sb4.append("Unsupported big endian PCM bit depth: ");
                            sb4.append(i22);
                            sb4.append(". Setting mimeType to audio/x-unknown");
                            C15710s.m80717i("MatroskaExtractor", sb4.toString());
                            listSingletonList = null;
                            str = null;
                            str5 = "audio/x-unknown";
                            i12 = -1;
                            i11 = -1;
                            bArr = this.f73629N;
                            if (bArr != null) {
                                str = c15955dM81469a.f84501c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z1111 = this.f73637V;
                            if (this.f73636U) {
                                i13 = 2;
                            } else {
                                i13 = 0;
                            }
                            int i11110 = i13 | (z1111 ? 1 : 0);
                            bVar = new C18822o1.b();
                            if (C15714w.m80739l(str3)) {
                                if (C15714w.m80742o(str3)) {
                                    if (this.f73657q == 0) {
                                        i17 = this.f73655o;
                                        iIntValue = -1;
                                        if (i17 == -1) {
                                            i17 = this.f73653m;
                                        }
                                        this.f73655o = i17;
                                        i18 = this.f73656p;
                                        if (i18 == -1) {
                                            i18 = this.f73654n;
                                        }
                                        this.f73656p = i18;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i15 = this.f73655o;
                                    if (i15 != iIntValue) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (this.f73664x) {
                                    }
                                    if (this.f73641a != null) {
                                        iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                                    }
                                    if (this.f73658r == 0) {
                                        if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                            iIntValue = 0;
                                        } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                            iIntValue = 90;
                                        } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                            iIntValue = 180;
                                        } else {
                                            iIntValue = 180;
                                        }
                                    }
                                    bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                                    i14 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i14 = 3;
                                }
                                break;
                            } else {
                                bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                                i14 = 1;
                            }
                            if (this.f73641a != null) {
                                bVar.m91464U(this.f73641a);
                            }
                            C18822o1 c18822o1M91448E112 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11110).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                            InterfaceC20606y interfaceC20606yMo9215l112 = interfaceC20591j.mo9215l(this.f73643c, i14);
                            this.f73639X = interfaceC20606yMo9215l112;
                            interfaceC20606yMo9215l112.mo88149e(c18822o1M91448E112);
                            return;
                        }
                        iM80612W = 268435456;
                        i11 = iM80612W;
                        listSingletonList = null;
                        str = null;
                    }
                    i12 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1112 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11111 = i13 | (z1112 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E113 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11111).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l113 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l113;
                    interfaceC20606yMo9215l113.mo88149e(c18822o1M91448E113);
                    return;
                case 24:
                    iM80612W = C15703m0.m80612W(this.f73631P);
                    if (iM80612W == 0) {
                        int i23 = this.f73631P;
                        StringBuilder sb5 = new StringBuilder("audio/x-unknown".length() + 74);
                        sb5.append("Unsupported little endian PCM bit depth: ");
                        sb5.append(i23);
                        sb5.append(". Setting mimeType to audio/x-unknown");
                        C15710s.m80717i("MatroskaExtractor", sb5.toString());
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i12 = -1;
                        i11 = -1;
                        bArr = this.f73629N;
                        if (bArr != null) {
                            str = c15955dM81469a.f84501c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z1113 = this.f73637V;
                        if (this.f73636U) {
                            i13 = 2;
                        } else {
                            i13 = 0;
                        }
                        int i11112 = i13 | (z1113 ? 1 : 0);
                        bVar = new C18822o1.b();
                        if (C15714w.m80739l(str3)) {
                            if (C15714w.m80742o(str3)) {
                                if (this.f73657q == 0) {
                                    i17 = this.f73655o;
                                    iIntValue = -1;
                                    if (i17 == -1) {
                                        i17 = this.f73653m;
                                    }
                                    this.f73655o = i17;
                                    i18 = this.f73656p;
                                    if (i18 == -1) {
                                        i18 = this.f73654n;
                                    }
                                    this.f73656p = i18;
                                } else {
                                    iIntValue = -1;
                                }
                                i15 = this.f73655o;
                                if (i15 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f73664x) {
                                }
                                if (this.f73641a != null) {
                                    iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                                }
                                if (this.f73658r == 0) {
                                    if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                                i14 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i14 = 3;
                            }
                            break;
                        } else {
                            bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                            i14 = 1;
                        }
                        if (this.f73641a != null) {
                            bVar.m91464U(this.f73641a);
                        }
                        C18822o1 c18822o1M91448E114 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11112).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                        InterfaceC20606y interfaceC20606yMo9215l114 = interfaceC20591j.mo9215l(this.f73643c, i14);
                        this.f73639X = interfaceC20606yMo9215l114;
                        interfaceC20606yMo9215l114.mo88149e(c18822o1M91448E114);
                        return;
                    }
                    i11 = iM80612W;
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1114 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11113 = i13 | (z1114 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E115 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11113).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l115 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l115;
                    interfaceC20606yMo9215l115.mo88149e(c18822o1M91448E115);
                    return;
                case 25:
                    listSingletonList = AbstractC15407z.m79721E(C13057e.f73557d0, m70317f(this.f73642b));
                    str = null;
                    str5 = "text/x-ssa";
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1115 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11114 = i13 | (z1115 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E116 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11114).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l116 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l116;
                    interfaceC20606yMo9215l116.mo88149e(c18822o1M91448E116);
                    return;
                case 26:
                    C15957f c15957fM81484a = C15957f.m81484a(new C15681b0(m70317f(this.f73642b)));
                    list = c15957fM81484a.f84516a;
                    this.f73640Y = c15957fM81484a.f84517b;
                    str2 = c15957fM81484a.f84521f;
                    str5 = "video/hevc";
                    List<byte[]> list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1116 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11115 = i13 | (z1116 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E117 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11115).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l117 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l117;
                    interfaceC20606yMo9215l117.mo88149e(c18822o1M91448E117);
                    return;
                case 27:
                    str5 = "text/vtt";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1117 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11116 = i13 | (z1117 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E118 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11116).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l118 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l118;
                    interfaceC20606yMo9215l118.mo88149e(c18822o1M91448E118);
                    return;
                case 28:
                    str5 = "application/x-subrip";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1118 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11117 = i13 | (z1118 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E119 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11117).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l119 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l119;
                    interfaceC20606yMo9215l119.mo88149e(c18822o1M91448E119);
                    return;
                case 29:
                    str5 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1119 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11118 = i13 | (z1119 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E1110 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11118).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l1110 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l1110;
                    interfaceC20606yMo9215l1110.mo88149e(c18822o1M91448E1110);
                    return;
                case 30:
                    str5 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11110 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11119 = i13 | (z11110 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E1111 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i11119).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l1111 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l1111;
                    interfaceC20606yMo9215l1111.mo88149e(c18822o1M91448E1111);
                    return;
                case 31:
                    listSingletonList = Collections.singletonList(m70317f(this.f73642b));
                    str5 = "audio/flac";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11111 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111110 = i13 | (z11111 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E1112 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i111110).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l1112 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l1112;
                    interfaceC20606yMo9215l1112.mo88149e(c18822o1M91448E1112);
                    return;
                case 32:
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(m70317f(this.f73642b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f73633R).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f73634S).array());
                    str5 = "audio/opus";
                    i12 = 5760;
                    str = null;
                    i11 = -1;
                    bArr = this.f73629N;
                    if (bArr != null) {
                        str = c15955dM81469a.f84501c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11112 = this.f73637V;
                    if (this.f73636U) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111111 = i13 | (z11112 ? 1 : 0);
                    bVar = new C18822o1.b();
                    if (C15714w.m80739l(str3)) {
                        if (C15714w.m80742o(str3)) {
                            if (this.f73657q == 0) {
                                i17 = this.f73655o;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f73653m;
                                }
                                this.f73655o = i17;
                                i18 = this.f73656p;
                                if (i18 == -1) {
                                    i18 = this.f73654n;
                                }
                                this.f73656p = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f73655o;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f73664x) {
                            }
                            if (this.f73641a != null) {
                                iIntValue = ((Integer) C13057e.f73561h0.get(this.f73641a)).intValue();
                            }
                            if (this.f73658r == 0) {
                                if (Float.compare(this.f73661u, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f73660t, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f73660t, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m91479j0(this.f73653m).m91460Q(this.f73654n).m91470a0(f10).m91473d0(iIntValue).m91471b0(this.f73662v).m91477h0(this.f73663w).m91453J(c15954c);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m91451H(this.f73630O).m91475f0(this.f73632Q).m91468Y(i11);
                        i14 = 1;
                    }
                    if (this.f73641a != null) {
                        bVar.m91464U(this.f73641a);
                    }
                    C18822o1 c18822o1M91448E1113 = bVar.m91461R(i10).m91474e0(str3).m91466W(i12).m91465V(this.f73638W).m91476g0(i111111).m91463T(listSingletonList).m91452I(str).m91456M(this.f73652l).m91448E();
                    InterfaceC20606y interfaceC20606yMo9215l1113 = interfaceC20591j.mo9215l(this.f73643c, i14);
                    this.f73639X = interfaceC20606yMo9215l1113;
                    interfaceC20606yMo9215l1113.mo88149e(c18822o1M91448E1113);
                    return;
                default:
                    throw C18798j2.m91184a("Unrecognized codec identifier.", null);
            }
        }

        /* JADX INFO: renamed from: i */
        public void m70320i() {
            C20607z c20607z = this.f73635T;
            if (c20607z != null) {
                c20607z.m97152a(this.f73639X, this.f73650j);
            }
        }

        /* JADX INFO: renamed from: m */
        public void m70321m() {
            C20607z c20607z = this.f73635T;
            if (c20607z != null) {
                c20607z.m97153b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f73561h0 = Collections.unmodifiableMap(map);
    }

    public C13057e(InterfaceC13055c interfaceC13055c, int i10) {
        this.f73605q = -1L;
        this.f73606r = -9223372036854775807L;
        this.f73607s = -9223372036854775807L;
        this.f73608t = -9223372036854775807L;
        this.f73614z = -1L;
        this.f73562A = -1L;
        this.f73563B = -9223372036854775807L;
        this.f73588a = interfaceC13055c;
        interfaceC13055c.mo70262b(new b());
        this.f73592d = (i10 & 1) == 0;
        this.f73590b = new C13059g();
        this.f73591c = new SparseArray<>();
        this.f73595g = new C15681b0(4);
        this.f73596h = new C15681b0(ByteBuffer.allocate(4).putInt(-1).array());
        this.f73597i = new C15681b0(4);
        this.f73593e = new C15681b0(C15715x.f83880a);
        this.f73594f = new C15681b0(4);
        this.f73598j = new C15681b0();
        this.f73599k = new C15681b0();
        this.f73600l = new C15681b0(8);
        this.f73601m = new C15681b0();
        this.f73602n = new C15681b0();
        this.f73573L = new int[1];
    }

    /* JADX INFO: renamed from: E */
    public static void m70276E(String str, long j10, byte[] bArr) {
        byte[] bArrM70283s;
        int i10;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
                bArrM70283s = m70283s(j10, "%01d:%02d:%02d:%02d", 10000L);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrM70283s = m70283s(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrM70283s = m70283s(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                C18246q0.m88765a();
                return;
        }
        System.arraycopy(bArrM70283s, 0, bArr, i10, bArrM70283s.length);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20589h[] m70277b() {
        return new InterfaceC20589h[]{new C13057e()};
    }

    /* JADX INFO: renamed from: k */
    private void m70281k() {
        C15678a.m80396h(this.f73589a0);
    }

    /* JADX INFO: renamed from: p */
    public static int[] m70282p(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    /* JADX INFO: renamed from: s */
    public static byte[] m70283s(long j10, String str, long j11) {
        C15678a.m80389a(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) (i10 * 3600)) * 1000000);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) (i11 * 60)) * 1000000);
        int i12 = (int) (j13 / 1000000);
        return C15703m0.m80631h0(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: y */
    public static boolean m70284y(String str) {
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b10 = 0;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b10 = 1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b10 = 2;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b10 = 3;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b10 = 4;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b10 = 5;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b10 = 6;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b10 = 7;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b10 = 8;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b10 = 9;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b10 = 10;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b10 = 11;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b10 = 12;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b10 = 13;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b10 = 14;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b10 = 15;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    b10 = 16;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b10 = 17;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b10 = 18;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b10 = 19;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b10 = 20;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b10 = 21;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    b10 = 22;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b10 = BTConstants.NOTIFY_TYPE_XMLY;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b10 = BTConstants.NOTIFY_TYPE_MEITUAN;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b10 = 25;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b10 = 26;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b10 = BTConstants.NOTIFY_TYPE_OTHER;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b10 = CommandCode.COMMAND_SET_REAL_SYNCH;
                }
                break;
        }
        switch (b10) {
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
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m70285A(C20603v c20603v, long j10) {
        if (this.f73613y) {
            this.f73562A = j10;
            c20603v.f101369a = this.f73614z;
            this.f73613y = false;
            return true;
        }
        if (this.f73610v) {
            long j11 = this.f73562A;
            if (j11 != -1) {
                c20603v.f101369a = j11;
                this.f73562A = -1L;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    public final void m70286B(InterfaceC20590i interfaceC20590i, int i10) throws IOException {
        if (this.f73595g.m80441f() >= i10) {
            return;
        }
        if (this.f73595g.m80437b() < i10) {
            C15681b0 c15681b0 = this.f73595g;
            c15681b0.m80438c(Math.max(c15681b0.m80437b() * 2, i10));
        }
        interfaceC20590i.readFully(this.f73595g.m80439d(), this.f73595g.m80441f(), i10 - this.f73595g.m80441f());
        this.f73595g.m80433O(i10);
    }

    /* JADX INFO: renamed from: C */
    public final void m70287C() {
        this.f73579R = 0;
        this.f73580S = 0;
        this.f73581T = 0;
        this.f73582U = false;
        this.f73583V = false;
        this.f73584W = false;
        this.f73585X = 0;
        this.f73586Y = (byte) 0;
        this.f73587Z = false;
        this.f73598j.m80430L(0);
    }

    /* JADX INFO: renamed from: D */
    public final long m70288D(long j10) throws C18798j2 {
        long j11 = this.f73606r;
        if (j11 != -9223372036854775807L) {
            return C15703m0.m80582D0(j10, j11, 1000L);
        }
        throw C18798j2.m91184a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX INFO: renamed from: F */
    public void m70289F(int i10, long j10, long j11) throws C18798j2 {
        m70281k();
        if (i10 == 160) {
            this.f73578Q = false;
            return;
        }
        if (i10 == 174) {
            this.f73609u = new c();
            return;
        }
        if (i10 == 187) {
            this.f73566E = false;
            return;
        }
        if (i10 == 19899) {
            this.f73611w = -1;
            this.f73612x = -1L;
            return;
        }
        if (i10 == 20533) {
            m70303t(i10).f73648h = true;
            return;
        }
        if (i10 == 21968) {
            m70303t(i10).f73664x = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f73605q;
            if (j12 != -1 && j12 != j10) {
                throw C18798j2.m91184a("Multiple Segment elements not supported", null);
            }
            this.f73605q = j10;
            this.f73604p = j11;
            return;
        }
        if (i10 == 475249515) {
            this.f73564C = new C15711t();
            this.f73565D = new C15711t();
        } else if (i10 == 524531317 && !this.f73610v) {
            if (this.f73592d && this.f73614z != -1) {
                this.f73613y = true;
            } else {
                this.f73589a0.mo9216u(new InterfaceC20604w.b(this.f73608t));
                this.f73610v = true;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public void m70290G(int i10, String str) throws C18798j2 {
        if (i10 == 134) {
            m70303t(i10).f73642b = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                m70303t(i10).f73641a = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                m70303t(i10).f73638W = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 22);
        sb2.append("DocType ");
        sb2.append(str);
        sb2.append(" not supported");
        throw C18798j2.m91184a(sb2.toString(), null);
    }

    /* JADX INFO: renamed from: H */
    public final int m70291H(InterfaceC20590i interfaceC20590i, c cVar, int i10) throws IOException {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f73642b)) {
            m70292I(interfaceC20590i, f73556c0, i10);
            return m70301q();
        }
        if ("S_TEXT/ASS".equals(cVar.f73642b)) {
            m70292I(interfaceC20590i, f73558e0, i10);
            return m70301q();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f73642b)) {
            m70292I(interfaceC20590i, f73559f0, i10);
            return m70301q();
        }
        InterfaceC20606y interfaceC20606y = cVar.f73639X;
        if (!this.f73582U) {
            if (cVar.f73648h) {
                this.f73576O &= -1073741825;
                if (!this.f73583V) {
                    interfaceC20590i.readFully(this.f73595g.m80439d(), 0, 1);
                    this.f73579R++;
                    if ((this.f73595g.m80439d()[0] & 128) == 128) {
                        throw C18798j2.m91184a("Extension bit is set in signal byte", null);
                    }
                    this.f73586Y = this.f73595g.m80439d()[0];
                    this.f73583V = true;
                }
                byte b10 = this.f73586Y;
                if ((b10 & 1) == 1) {
                    boolean z10 = (b10 & 2) == 2;
                    this.f73576O |= MemoryConstants.f12967GB;
                    if (!this.f73587Z) {
                        interfaceC20590i.readFully(this.f73600l.m80439d(), 0, 8);
                        this.f73579R += 8;
                        this.f73587Z = true;
                        this.f73595g.m80439d()[0] = (byte) ((z10 ? 128 : 0) | 8);
                        this.f73595g.m80434P(0);
                        interfaceC20606y.mo88148d(this.f73595g, 1, 1);
                        this.f73580S++;
                        this.f73600l.m80434P(0);
                        interfaceC20606y.mo88148d(this.f73600l, 8, 1);
                        this.f73580S += 8;
                    }
                    if (z10) {
                        if (!this.f73584W) {
                            interfaceC20590i.readFully(this.f73595g.m80439d(), 0, 1);
                            this.f73579R++;
                            this.f73595g.m80434P(0);
                            this.f73585X = this.f73595g.m80422D();
                            this.f73584W = true;
                        }
                        int i12 = this.f73585X * 4;
                        this.f73595g.m80430L(i12);
                        interfaceC20590i.readFully(this.f73595g.m80439d(), 0, i12);
                        this.f73579R += i12;
                        short s10 = (short) ((this.f73585X / 2) + 1);
                        int i13 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f73603o;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f73603o = ByteBuffer.allocate(i13);
                        }
                        this.f73603o.position(0);
                        this.f73603o.putShort(s10);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.f73585X;
                            if (i14 >= i11) {
                                break;
                            }
                            int iM80426H = this.f73595g.m80426H();
                            int i16 = i14 % 2;
                            ByteBuffer byteBuffer2 = this.f73603o;
                            if (i16 == 0) {
                                byteBuffer2.putShort((short) (iM80426H - i15));
                            } else {
                                byteBuffer2.putInt(iM80426H - i15);
                            }
                            i14++;
                            i15 = iM80426H;
                        }
                        int i17 = (i10 - this.f73579R) - i15;
                        int i18 = i11 % 2;
                        ByteBuffer byteBuffer3 = this.f73603o;
                        if (i18 == 1) {
                            byteBuffer3.putInt(i17);
                        } else {
                            byteBuffer3.putShort((short) i17);
                            this.f73603o.putInt(0);
                        }
                        this.f73601m.m80432N(this.f73603o.array(), i13);
                        interfaceC20606y.mo88148d(this.f73601m, i13, 1);
                        this.f73580S += i13;
                    }
                }
            } else {
                byte[] bArr = cVar.f73649i;
                if (bArr != null) {
                    this.f73598j.m80432N(bArr, bArr.length);
                }
            }
            if (cVar.f73646f > 0) {
                this.f73576O |= 268435456;
                this.f73602n.m80430L(0);
                this.f73595g.m80430L(4);
                this.f73595g.m80439d()[0] = (byte) ((i10 >> 24) & 255);
                this.f73595g.m80439d()[1] = (byte) ((i10 >> 16) & 255);
                this.f73595g.m80439d()[2] = (byte) ((i10 >> 8) & 255);
                this.f73595g.m80439d()[3] = (byte) (i10 & 255);
                interfaceC20606y.mo88148d(this.f73595g, 4, 2);
                this.f73580S += 4;
            }
            this.f73582U = true;
        }
        int iM80441f = i10 + this.f73598j.m80441f();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f73642b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f73642b)) {
            if (cVar.f73635T != null) {
                C15678a.m80394f(this.f73598j.m80441f() == 0);
                cVar.f73635T.m97155d(interfaceC20590i);
            }
            while (true) {
                int i19 = this.f73579R;
                if (i19 >= iM80441f) {
                    break;
                }
                int iM70293J = m70293J(interfaceC20590i, interfaceC20606y, iM80441f - i19);
                this.f73579R += iM70293J;
                this.f73580S += iM70293J;
            }
        } else {
            byte[] bArrM80439d = this.f73594f.m80439d();
            bArrM80439d[0] = 0;
            bArrM80439d[1] = 0;
            bArrM80439d[2] = 0;
            int i20 = cVar.f73640Y;
            int i21 = 4 - i20;
            while (this.f73579R < iM80441f) {
                int i22 = this.f73581T;
                if (i22 == 0) {
                    m70294K(interfaceC20590i, bArrM80439d, i21, i20);
                    this.f73579R += i20;
                    this.f73594f.m80434P(0);
                    this.f73581T = this.f73594f.m80426H();
                    this.f73593e.m80434P(0);
                    interfaceC20606y.m97150a(this.f73593e, 4);
                    this.f73580S += 4;
                } else {
                    int iM70293J2 = m70293J(interfaceC20590i, interfaceC20606y, i22);
                    this.f73579R += iM70293J2;
                    this.f73580S += iM70293J2;
                    this.f73581T -= iM70293J2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f73642b)) {
            this.f73596h.m80434P(0);
            interfaceC20606y.m97150a(this.f73596h, 4);
            this.f73580S += 4;
        }
        return m70301q();
    }

    /* JADX INFO: renamed from: I */
    public final void m70292I(InterfaceC20590i interfaceC20590i, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        int iM80437b = this.f73599k.m80437b();
        C15681b0 c15681b0 = this.f73599k;
        if (iM80437b < length) {
            c15681b0.m80431M(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, c15681b0.m80439d(), 0, bArr.length);
        }
        interfaceC20590i.readFully(this.f73599k.m80439d(), bArr.length, i10);
        this.f73599k.m80434P(0);
        this.f73599k.m80433O(length);
    }

    /* JADX INFO: renamed from: J */
    public final int m70293J(InterfaceC20590i interfaceC20590i, InterfaceC20606y interfaceC20606y, int i10) throws IOException {
        int iM80436a = this.f73598j.m80436a();
        if (iM80436a <= 0) {
            return interfaceC20606y.m97151f(interfaceC20590i, i10, false);
        }
        int iMin = Math.min(i10, iM80436a);
        interfaceC20606y.m97150a(this.f73598j, iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: K */
    public final void m70294K(InterfaceC20590i interfaceC20590i, byte[] bArr, int i10, int i11) throws IOException {
        int iMin = Math.min(i11, this.f73598j.m80436a());
        interfaceC20590i.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f73598j.m80445j(bArr, i10, iMin);
        }
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        this.f73563B = -9223372036854775807L;
        this.f73568G = 0;
        this.f73588a.reset();
        this.f73590b.m70328e();
        m70287C();
        for (int i10 = 0; i10 < this.f73591c.size(); i10++) {
            this.f73591c.valueAt(i10).m70321m();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m70295f(int i10) throws C18798j2 {
        if (this.f73564C == null || this.f73565D == null) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Element ");
            sb2.append(i10);
            sb2.append(" must be in a Cues");
            throw C18798j2.m91184a(sb2.toString(), null);
        }
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public final void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f73589a0 = interfaceC20591j;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public final int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        this.f73567F = false;
        boolean zMo70261a = true;
        while (zMo70261a && !this.f73567F) {
            zMo70261a = this.f73588a.mo70261a(interfaceC20590i);
            if (zMo70261a && m70285A(c20603v, interfaceC20590i.getPosition())) {
                return 1;
            }
        }
        if (zMo70261a) {
            return 0;
        }
        for (int i10 = 0; i10 < this.f73591c.size(); i10++) {
            c cVarValueAt = this.f73591c.valueAt(i10);
            cVarValueAt.m70316e();
            cVarValueAt.m70320i();
        }
        return -1;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public final boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        return new C13058f().m70323b(interfaceC20590i);
    }

    /* JADX INFO: renamed from: j */
    public final void m70296j(int i10) throws C18798j2 {
        if (this.f73609u != null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(43);
        sb2.append("Element ");
        sb2.append(i10);
        sb2.append(" must be in a TrackEntry");
        throw C18798j2.m91184a(sb2.toString(), null);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0291  */
    /* JADX INFO: renamed from: l */
    public void m70297l(int i10, int i11, InterfaceC20590i interfaceC20590i) throws IOException {
        int i12;
        int i13;
        int i14;
        long j10;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        int i18;
        InterfaceC20590i interfaceC20590i2 = interfaceC20590i;
        int i19 = 0;
        int i20 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.f73568G != 2) {
                    return;
                }
                m70306w(this.f73591c.get(this.f73574M), this.f73577P, interfaceC20590i2, i11);
                return;
            }
            if (i10 == 16877) {
                m70305v(m70303t(i10), interfaceC20590i2, i11);
                return;
            }
            if (i10 == 16981) {
                m70296j(i10);
                byte[] bArr = new byte[i11];
                this.f73609u.f73649i = bArr;
                interfaceC20590i2.readFully(bArr, 0, i11);
                return;
            }
            if (i10 == 18402) {
                byte[] bArr2 = new byte[i11];
                interfaceC20590i2.readFully(bArr2, 0, i11);
                m70303t(i10).f73650j = new InterfaceC20606y.a(1, bArr2, 0, 0);
                return;
            }
            if (i10 == 21419) {
                Arrays.fill(this.f73597i.m80439d(), (byte) 0);
                interfaceC20590i2.readFully(this.f73597i.m80439d(), 4 - i11, i11);
                this.f73597i.m80434P(0);
                this.f73611w = (int) this.f73597i.m80424F();
                return;
            }
            if (i10 == 25506) {
                m70296j(i10);
                byte[] bArr3 = new byte[i11];
                this.f73609u.f73651k = bArr3;
                interfaceC20590i2.readFully(bArr3, 0, i11);
                return;
            }
            if (i10 != 30322) {
                StringBuilder sb2 = new StringBuilder(26);
                sb2.append("Unexpected id: ");
                sb2.append(i10);
                throw C18798j2.m91184a(sb2.toString(), null);
            }
            m70296j(i10);
            byte[] bArr4 = new byte[i11];
            this.f73609u.f73662v = bArr4;
            interfaceC20590i2.readFully(bArr4, 0, i11);
            return;
        }
        int i21 = 8;
        if (this.f73568G == 0) {
            this.f73574M = (int) this.f73590b.m70327d(interfaceC20590i2, false, true, 8);
            this.f73575N = this.f73590b.m70326b();
            this.f73570I = -9223372036854775807L;
            this.f73568G = 1;
            this.f73595g.m80430L(0);
        }
        c cVar = this.f73591c.get(this.f73574M);
        if (cVar == null) {
            interfaceC20590i2.mo97094i(i11 - this.f73575N);
            this.f73568G = 0;
            return;
        }
        cVar.m70316e();
        if (this.f73568G == 1) {
            m70286B(interfaceC20590i2, 3);
            int i22 = (this.f73595g.m80439d()[2] & 6) >> 1;
            if (i22 == 0) {
                this.f73572K = 1;
                int[] iArrM70282p = m70282p(this.f73573L, 1);
                this.f73573L = iArrM70282p;
                iArrM70282p[0] = (i11 - this.f73575N) - 3;
            } else {
                m70286B(interfaceC20590i2, 4);
                int i23 = (this.f73595g.m80439d()[3] & 255) + 1;
                this.f73572K = i23;
                int[] iArrM70282p2 = m70282p(this.f73573L, i23);
                this.f73573L = iArrM70282p2;
                if (i22 == 2) {
                    int i24 = (i11 - this.f73575N) - 4;
                    int i25 = this.f73572K;
                    Arrays.fill(iArrM70282p2, 0, i25, i24 / i25);
                } else if (i22 == 1) {
                    int i26 = 0;
                    int i27 = 0;
                    int i28 = 4;
                    while (true) {
                        i15 = this.f73572K;
                        int i29 = i15 - 1;
                        i13 = i20;
                        iArr = this.f73573L;
                        if (i26 >= i29) {
                            break;
                        }
                        iArr[i26] = 0;
                        while (true) {
                            i16 = i28 + 1;
                            m70286B(interfaceC20590i2, i16);
                            int i30 = this.f73595g.m80439d()[i28] & 255;
                            int[] iArr2 = this.f73573L;
                            i17 = iArr2[i26] + i30;
                            iArr2[i26] = i17;
                            if (i30 != 255) {
                                break;
                            } else {
                                i28 = i16;
                            }
                        }
                        i27 += i17;
                        i26++;
                        i28 = i16;
                        i20 = i13;
                    }
                    iArr[i15 - 1] = ((i11 - this.f73575N) - i28) - i27;
                } else {
                    i13 = 1;
                    if (i22 != 3) {
                        StringBuilder sb3 = new StringBuilder(36);
                        sb3.append("Unexpected lacing value: ");
                        sb3.append(i22);
                        throw C18798j2.m91184a(sb3.toString(), null);
                    }
                    int i31 = 0;
                    int i32 = 0;
                    int i33 = 4;
                    while (true) {
                        int i34 = this.f73572K;
                        int i35 = i34 - 1;
                        i19 = i19;
                        int[] iArr3 = this.f73573L;
                        if (i31 >= i35) {
                            iArr3[i34 - 1] = ((i11 - this.f73575N) - i33) - i32;
                            break;
                        }
                        iArr3[i31] = i19;
                        int i36 = i33 + 1;
                        m70286B(interfaceC20590i2, i36);
                        if (this.f73595g.m80439d()[i33] == 0) {
                            throw C18798j2.m91184a("No valid varint length mask found", null);
                        }
                        int i37 = i19;
                        while (true) {
                            if (i37 >= i21) {
                                i14 = i21;
                                j10 = 0;
                                break;
                            }
                            int i38 = 1 << (7 - i37);
                            i14 = i21;
                            if ((this.f73595g.m80439d()[i33] & i38) != 0) {
                                i36 += i37;
                                m70286B(interfaceC20590i2, i36);
                                int i39 = i33 + 1;
                                j10 = this.f73595g.m80439d()[i33] & 255 & (~i38);
                                for (int i40 = i39; i40 < i36; i40++) {
                                    j10 = (j10 << i14) | ((long) (this.f73595g.m80439d()[i40] & 255));
                                }
                                if (i31 <= 0) {
                                    break;
                                }
                                j10 -= (1 << ((i37 * 7) + 6)) - 1;
                                break;
                            }
                            i37++;
                            interfaceC20590i2 = interfaceC20590i;
                            i21 = i14;
                        }
                        if (j10 < -2147483648L || j10 > 2147483647L) {
                            throw C18798j2.m91184a("EBML lacing sample size out of range.", null);
                        }
                        int i41 = (int) j10;
                        int[] iArr4 = this.f73573L;
                        if (i31 != 0) {
                            i41 += iArr4[i31 - 1];
                        }
                        iArr4[i31] = i41;
                        i32 += i41;
                        i31++;
                        interfaceC20590i2 = interfaceC20590i;
                        i33 = i36;
                        i19 = i19;
                        i21 = i14;
                    }
                }
                this.f73569H = this.f73563B + m70288D((this.f73595g.m80439d()[i19] << 8) | (this.f73595g.m80439d()[i13] & 255));
                if (cVar.f73644d != 2 || (i10 == 163 && (this.f73595g.m80439d()[2] & 128) == 128)) {
                    i18 = i13;
                } else {
                    i18 = i19;
                }
                this.f73576O = i18;
                this.f73568G = 2;
                this.f73571J = i19;
                i12 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
            }
            i13 = 1;
            this.f73569H = this.f73563B + m70288D((this.f73595g.m80439d()[i19] << 8) | (this.f73595g.m80439d()[i13] & 255));
            if (cVar.f73644d != 2) {
                i18 = i13;
            } else {
                i18 = i13;
            }
            this.f73576O = i18;
            this.f73568G = 2;
            this.f73571J = i19;
            i12 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
        } else {
            i12 = 163;
        }
        if (i10 == i12) {
            while (true) {
                int i42 = this.f73571J;
                if (i42 >= this.f73572K) {
                    this.f73568G = 0;
                    return;
                }
                int iM70291H = m70291H(interfaceC20590i, cVar, this.f73573L[i42]);
                c cVar2 = cVar;
                m70299n(cVar2, this.f73569H + ((long) ((this.f73571J * cVar.f73645e) / 1000)), this.f73576O, iM70291H, 0);
                this.f73571J++;
                cVar = cVar2;
            }
        } else {
            while (true) {
                int i43 = this.f73571J;
                if (i43 >= this.f73572K) {
                    return;
                }
                int[] iArr5 = this.f73573L;
                iArr5[i43] = m70291H(interfaceC20590i, cVar, iArr5[i43]);
                this.f73571J++;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC20604w m70298m(C15711t c15711t, C15711t c15711t2) {
        int i10;
        if (this.f73605q == -1 || this.f73608t == -9223372036854775807L || c15711t == null || c15711t.m80721c() == 0 || c15711t2 == null || c15711t2.m80721c() != c15711t.m80721c()) {
            return new InterfaceC20604w.b(this.f73608t);
        }
        int iM80721c = c15711t.m80721c();
        int[] iArrCopyOf = new int[iM80721c];
        long[] jArrCopyOf = new long[iM80721c];
        long[] jArrCopyOf2 = new long[iM80721c];
        long[] jArrCopyOf3 = new long[iM80721c];
        int i11 = 0;
        for (int i12 = 0; i12 < iM80721c; i12++) {
            jArrCopyOf3[i12] = c15711t.m80720b(i12);
            jArrCopyOf[i12] = this.f73605q + c15711t2.m80720b(i12);
        }
        while (true) {
            i10 = iM80721c - 1;
            if (i11 >= i10) {
                break;
            }
            int i13 = i11 + 1;
            iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
            jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
            i11 = i13;
        }
        iArrCopyOf[i10] = (int) ((this.f73605q + this.f73604p) - jArrCopyOf[i10]);
        long j10 = this.f73608t - jArrCopyOf3[i10];
        jArrCopyOf2[i10] = j10;
        if (j10 <= 0) {
            StringBuilder sb2 = new StringBuilder(72);
            sb2.append("Discarding last cue point with unexpected duration: ");
            sb2.append(j10);
            C15710s.m80717i("MatroskaExtractor", sb2.toString());
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i10);
        }
        return new C20584c(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    /* JADX INFO: renamed from: n */
    public final void m70299n(c cVar, long j10, int i10, int i11, int i12) {
        int iM80441f;
        int i13;
        int i14;
        C20607z c20607z = cVar.f73635T;
        if (c20607z != null) {
            c20607z.m97154c(cVar.f73639X, j10, i10, i11, i12, cVar.f73650j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f73642b) || "S_TEXT/ASS".equals(cVar.f73642b) || "S_TEXT/WEBVTT".equals(cVar.f73642b)) {
                if (this.f73572K > 1) {
                    C15710s.m80717i("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f73570I;
                    if (j11 == -9223372036854775807L) {
                        C15710s.m80717i("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        m70276E(cVar.f73642b, j11, this.f73599k.m80439d());
                        for (int iM80440e = this.f73599k.m80440e(); iM80440e < this.f73599k.m80441f(); iM80440e++) {
                            if (this.f73599k.m80439d()[iM80440e] == 0) {
                                this.f73599k.m80433O(iM80440e);
                                break;
                            }
                        }
                        InterfaceC20606y interfaceC20606y = cVar.f73639X;
                        C15681b0 c15681b0 = this.f73599k;
                        interfaceC20606y.m97150a(c15681b0, c15681b0.m80441f());
                        iM80441f = i11 + this.f73599k.m80441f();
                    }
                }
                iM80441f = i11;
            } else {
                iM80441f = i11;
            }
            if ((i10 & 268435456) == 0) {
                i13 = i10;
                i14 = iM80441f;
            } else if (this.f73572K > 1) {
                i14 = iM80441f;
                i13 = i10 & (-268435457);
            } else {
                int iM80441f2 = this.f73602n.m80441f();
                cVar.f73639X.mo88148d(this.f73602n, iM80441f2, 2);
                iM80441f += iM80441f2;
                i13 = i10;
                i14 = iM80441f;
            }
            cVar.f73639X.mo88146b(j10, i13, i14, i12, cVar.f73650j);
        }
        this.f73567F = true;
    }

    /* JADX INFO: renamed from: o */
    public void m70300o(int i10) throws C18798j2 {
        m70281k();
        if (i10 == 160) {
            if (this.f73568G != 2) {
                return;
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.f73572K; i12++) {
                i11 += this.f73573L[i12];
            }
            c cVar = this.f73591c.get(this.f73574M);
            cVar.m70316e();
            int i13 = 0;
            while (i13 < this.f73572K) {
                long j10 = this.f73569H + ((long) ((cVar.f73645e * i13) / 1000));
                int i14 = this.f73576O;
                if (i13 == 0 && !this.f73578Q) {
                    i14 |= 1;
                }
                int i15 = this.f73573L[i13];
                int i16 = i11 - i15;
                m70299n(cVar, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.f73568G = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) C15678a.m80396h(this.f73609u);
            String str = cVar2.f73642b;
            if (str == null) {
                throw C18798j2.m91184a("CodecId is missing in TrackEntry element", null);
            }
            if (m70284y(str)) {
                cVar2.m70319h(this.f73589a0, cVar2.f73643c);
                this.f73591c.put(cVar2.f73643c, cVar2);
            }
            this.f73609u = null;
            return;
        }
        if (i10 == 19899) {
            int i17 = this.f73611w;
            if (i17 != -1) {
                long j11 = this.f73612x;
                if (j11 != -1) {
                    if (i17 == 475249515) {
                        this.f73614z = j11;
                        return;
                    }
                    return;
                }
            }
            throw C18798j2.m91184a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            m70296j(i10);
            c cVar3 = this.f73609u;
            if (cVar3.f73648h) {
                if (cVar3.f73650j == null) {
                    throw C18798j2.m91184a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f73652l = new DrmInitData(new DrmInitData.SchemeData(C18795j.f95409a, "video/webm", this.f73609u.f73650j.f101378b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            m70296j(i10);
            c cVar4 = this.f73609u;
            if (cVar4.f73648h && cVar4.f73649i != null) {
                throw C18798j2.m91184a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f73606r == -9223372036854775807L) {
                this.f73606r = 1000000L;
            }
            long j12 = this.f73607s;
            if (j12 != -9223372036854775807L) {
                this.f73608t = m70288D(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f73591c.size() == 0) {
                throw C18798j2.m91184a("No valid tracks were found", null);
            }
            this.f73589a0.mo9214j();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f73610v) {
                this.f73589a0.mo9216u(m70298m(this.f73564C, this.f73565D));
                this.f73610v = true;
            }
            this.f73564C = null;
            this.f73565D = null;
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m70301q() {
        int i10 = this.f73580S;
        m70287C();
        return i10;
    }

    /* JADX INFO: renamed from: r */
    public void m70302r(int i10, double d10) throws C18798j2 {
        if (i10 == 181) {
            m70303t(i10).f73632Q = (int) d10;
            return;
        }
        if (i10 == 17545) {
            this.f73607s = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                m70303t(i10).f73619D = (float) d10;
                break;
            case 21970:
                m70303t(i10).f73620E = (float) d10;
                break;
            case 21971:
                m70303t(i10).f73621F = (float) d10;
                break;
            case 21972:
                m70303t(i10).f73622G = (float) d10;
                break;
            case 21973:
                m70303t(i10).f73623H = (float) d10;
                break;
            case 21974:
                m70303t(i10).f73624I = (float) d10;
                break;
            case 21975:
                m70303t(i10).f73625J = (float) d10;
                break;
            case 21976:
                m70303t(i10).f73626K = (float) d10;
                break;
            case 21977:
                m70303t(i10).f73627L = (float) d10;
                break;
            case 21978:
                m70303t(i10).f73628M = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        m70303t(i10).f73659s = (float) d10;
                        break;
                    case 30324:
                        m70303t(i10).f73660t = (float) d10;
                        break;
                    case 30325:
                        m70303t(i10).f73661u = (float) d10;
                        break;
                }
                break;
        }
    }

    @Override // p754yb.InterfaceC20589h
    public final void release() {
    }

    /* JADX INFO: renamed from: t */
    public c m70303t(int i10) throws C18798j2 {
        m70296j(i10);
        return this.f73609u;
    }

    /* JADX INFO: renamed from: u */
    public int m70304u(int i10) {
        switch (i10) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case Command.CMD_SPORTS_INFO_STATUS_SYNC /* 166 */:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP /* 163 */:
            case Command.CMD_HEALTH_SETTING /* 165 */:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: v */
    public void m70305v(c cVar, InterfaceC20590i interfaceC20590i, int i10) throws IOException {
        if (cVar.f73647g != 1685485123 && cVar.f73647g != 1685480259) {
            interfaceC20590i.mo97094i(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.f73629N = bArr;
        interfaceC20590i.readFully(bArr, 0, i10);
    }

    /* JADX INFO: renamed from: w */
    public void m70306w(c cVar, int i10, InterfaceC20590i interfaceC20590i, int i11) throws IOException {
        if (i10 != 4 || !"V_VP9".equals(cVar.f73642b)) {
            interfaceC20590i.mo97094i(i11);
        } else {
            this.f73602n.m80430L(i11);
            interfaceC20590i.readFully(this.f73602n.m80439d(), 0, i11);
        }
    }

    /* JADX INFO: renamed from: x */
    public void m70307x(int i10, long j10) throws C18798j2 {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingOrder ");
            sb2.append(j10);
            sb2.append(" not supported");
            throw C18798j2.m91184a(sb2.toString(), null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            StringBuilder sb3 = new StringBuilder(55);
            sb3.append("ContentEncodingScope ");
            sb3.append(j10);
            sb3.append(" not supported");
            throw C18798j2.m91184a(sb3.toString(), null);
        }
        switch (i10) {
            case 131:
                m70303t(i10).f73644d = (int) j10;
                return;
            case 136:
                m70303t(i10).f73637V = j10 == 1;
                return;
            case 155:
                this.f73570I = m70288D(j10);
                return;
            case 159:
                m70303t(i10).f73630O = (int) j10;
                return;
            case 176:
                m70303t(i10).f73653m = (int) j10;
                return;
            case 179:
                m70295f(i10);
                this.f73564C.m80719a(m70288D(j10));
                return;
            case 186:
                m70303t(i10).f73654n = (int) j10;
                return;
            case 215:
                m70303t(i10).f73643c = (int) j10;
                return;
            case 231:
                this.f73563B = m70288D(j10);
                return;
            case 238:
                this.f73577P = (int) j10;
                return;
            case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                if (this.f73566E) {
                    return;
                }
                m70295f(i10);
                this.f73565D.m80719a(j10);
                this.f73566E = true;
                return;
            case 251:
                this.f73578Q = true;
                return;
            case 16871:
                m70303t(i10).f73647g = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                StringBuilder sb4 = new StringBuilder(50);
                sb4.append("ContentCompAlgo ");
                sb4.append(j10);
                sb4.append(" not supported");
                throw C18798j2.m91184a(sb4.toString(), null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    StringBuilder sb5 = new StringBuilder(53);
                    sb5.append("DocTypeReadVersion ");
                    sb5.append(j10);
                    sb5.append(" not supported");
                    throw C18798j2.m91184a(sb5.toString(), null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                StringBuilder sb6 = new StringBuilder(50);
                sb6.append("EBMLReadVersion ");
                sb6.append(j10);
                sb6.append(" not supported");
                throw C18798j2.m91184a(sb6.toString(), null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                StringBuilder sb7 = new StringBuilder(49);
                sb7.append("ContentEncAlgo ");
                sb7.append(j10);
                sb7.append(" not supported");
                throw C18798j2.m91184a(sb7.toString(), null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                StringBuilder sb8 = new StringBuilder(56);
                sb8.append("AESSettingsCipherMode ");
                sb8.append(j10);
                sb8.append(" not supported");
                throw C18798j2.m91184a(sb8.toString(), null);
            case 21420:
                this.f73612x = j10 + this.f73605q;
                return;
            case 21432:
                int i11 = (int) j10;
                m70296j(i10);
                if (i11 == 0) {
                    this.f73609u.f73663w = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f73609u.f73663w = 2;
                    return;
                } else if (i11 == 3) {
                    this.f73609u.f73663w = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f73609u.f73663w = 3;
                    return;
                }
            case 21680:
                m70303t(i10).f73655o = (int) j10;
                return;
            case 21682:
                m70303t(i10).f73657q = (int) j10;
                return;
            case 21690:
                m70303t(i10).f73656p = (int) j10;
                return;
            case 21930:
                m70303t(i10).f73636U = j10 == 1;
                return;
            case 21998:
                m70303t(i10).f73646f = (int) j10;
                return;
            case 22186:
                m70303t(i10).f73633R = j10;
                return;
            case 22203:
                m70303t(i10).f73634S = j10;
                return;
            case 25188:
                m70303t(i10).f73631P = (int) j10;
                return;
            case 30321:
                m70296j(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f73609u.f73658r = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f73609u.f73658r = 1;
                    return;
                } else if (i12 == 2) {
                    this.f73609u.f73658r = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f73609u.f73658r = 3;
                    return;
                }
            case 2352003:
                m70303t(i10).f73645e = (int) j10;
                return;
            case 2807729:
                this.f73606r = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        m70296j(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f73609u.f73616A = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f73609u.f73616A = 1;
                            return;
                        }
                    case 21946:
                        m70296j(i10);
                        int iM81467c = C15954c.m81467c((int) j10);
                        if (iM81467c != -1) {
                            this.f73609u.f73666z = iM81467c;
                            return;
                        }
                        return;
                    case 21947:
                        m70296j(i10);
                        this.f73609u.f73664x = true;
                        int iM81466b = C15954c.m81466b((int) j10);
                        if (iM81466b != -1) {
                            this.f73609u.f73665y = iM81466b;
                            return;
                        }
                        return;
                    case 21948:
                        m70303t(i10).f73617B = (int) j10;
                        return;
                    case 21949:
                        m70303t(i10).f73618C = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX INFO: renamed from: z */
    public boolean m70308z(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    public C13057e(int i10) {
        this(new C13053a(), i10);
    }

    public C13057e() {
        this(0);
    }
}
