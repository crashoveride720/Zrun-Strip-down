package p297e4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import com.artillery.ctc.uitls.MemoryConstants;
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
import java.util.Objects;
import java.util.UUID;
import kg.AbstractC15407z;
import p405j4.C14754t;
import p405j4.InterfaceC14753s;
import p472m3.C15859a;
import p472m3.C15864c0;
import p472m3.C15865d;
import p472m3.C15871g;
import p472m3.C15876i0;
import p472m3.C15890p0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17549a0;
import p567q2.C17555d0;
import p567q2.C17562h;
import p567q2.C17564i;
import p614rp.C18246q0;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.C18644x;
import p647u2.C18943a;
import p647u2.C18949g;

/* JADX INFO: renamed from: e4.e */
/* JADX INFO: loaded from: classes.dex */
public class C13268e implements InterfaceC15889p {

    /* JADX INFO: renamed from: f0 */
    @Deprecated
    public static final InterfaceC15898u f74732f0 = new InterfaceC15898u() { // from class: e4.d
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C13268e.m71421b();
        }
    };

    /* JADX INFO: renamed from: g0 */
    public static final byte[] f74733g0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_SPORT_DATA, 62, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: h0 */
    public static final byte[] f74734h0 = C18643w0.m90439o0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: i0 */
    public static final byte[] f74735i0 = {68, 105, CommandCode.COMMAND_RET_BIND, 108, 111, 103, 117, 101, 58, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: j0 */
    public static final byte[] f74736j0 = {87, CommandCode.COMMAND_SEND_STOCK_CONTENT, CommandCode.COMMAND_GET_NOTIFY_TYPE, CommandCode.COMMAND_SEND_SOS_CONTACTS_SWITCH, CommandCode.COMMAND_SEND_SOS_CONTACTS, CommandCode.COMMAND_SEND_SOS_CONTACTS, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, CommandCode.COMMAND_SET_REAL_SYNCH, CommandCode.COMMAND_REQ_SPORT_DATA, CommandCode.COMMAND_REQ_SPORT_DATA, 62, CommandCode.COMMAND_SET_REAL_SYNCH, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: k0 */
    public static final UUID f74737k0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: l0 */
    public static final Map<String, Integer> f74738l0;

    /* JADX INFO: renamed from: A */
    public long f74739A;

    /* JADX INFO: renamed from: B */
    public boolean f74740B;

    /* JADX INFO: renamed from: C */
    public long f74741C;

    /* JADX INFO: renamed from: D */
    public long f74742D;

    /* JADX INFO: renamed from: E */
    public long f74743E;

    /* JADX INFO: renamed from: F */
    public C18644x f74744F;

    /* JADX INFO: renamed from: G */
    public C18644x f74745G;

    /* JADX INFO: renamed from: H */
    public boolean f74746H;

    /* JADX INFO: renamed from: I */
    public boolean f74747I;

    /* JADX INFO: renamed from: J */
    public int f74748J;

    /* JADX INFO: renamed from: K */
    public long f74749K;

    /* JADX INFO: renamed from: L */
    public long f74750L;

    /* JADX INFO: renamed from: M */
    public int f74751M;

    /* JADX INFO: renamed from: N */
    public int f74752N;

    /* JADX INFO: renamed from: O */
    public int[] f74753O;

    /* JADX INFO: renamed from: P */
    public int f74754P;

    /* JADX INFO: renamed from: Q */
    public int f74755Q;

    /* JADX INFO: renamed from: R */
    public int f74756R;

    /* JADX INFO: renamed from: S */
    public int f74757S;

    /* JADX INFO: renamed from: T */
    public boolean f74758T;

    /* JADX INFO: renamed from: U */
    public long f74759U;

    /* JADX INFO: renamed from: V */
    public int f74760V;

    /* JADX INFO: renamed from: W */
    public int f74761W;

    /* JADX INFO: renamed from: X */
    public int f74762X;

    /* JADX INFO: renamed from: Y */
    public boolean f74763Y;

    /* JADX INFO: renamed from: Z */
    public boolean f74764Z;

    /* JADX INFO: renamed from: a */
    public final InterfaceC13266c f74765a;

    /* JADX INFO: renamed from: a0 */
    public boolean f74766a0;

    /* JADX INFO: renamed from: b */
    public final C13270g f74767b;

    /* JADX INFO: renamed from: b0 */
    public int f74768b0;

    /* JADX INFO: renamed from: c */
    public final SparseArray<c> f74769c;

    /* JADX INFO: renamed from: c0 */
    public byte f74770c0;

    /* JADX INFO: renamed from: d */
    public final boolean f74771d;

    /* JADX INFO: renamed from: d0 */
    public boolean f74772d0;

    /* JADX INFO: renamed from: e */
    public final boolean f74773e;

    /* JADX INFO: renamed from: e0 */
    public InterfaceC15893r f74774e0;

    /* JADX INFO: renamed from: f */
    public final InterfaceC14753s.a f74775f;

    /* JADX INFO: renamed from: g */
    public final C18615i0 f74776g;

    /* JADX INFO: renamed from: h */
    public final C18615i0 f74777h;

    /* JADX INFO: renamed from: i */
    public final C18615i0 f74778i;

    /* JADX INFO: renamed from: j */
    public final C18615i0 f74779j;

    /* JADX INFO: renamed from: k */
    public final C18615i0 f74780k;

    /* JADX INFO: renamed from: l */
    public final C18615i0 f74781l;

    /* JADX INFO: renamed from: m */
    public final C18615i0 f74782m;

    /* JADX INFO: renamed from: n */
    public final C18615i0 f74783n;

    /* JADX INFO: renamed from: o */
    public final C18615i0 f74784o;

    /* JADX INFO: renamed from: p */
    public final C18615i0 f74785p;

    /* JADX INFO: renamed from: q */
    public ByteBuffer f74786q;

    /* JADX INFO: renamed from: r */
    public long f74787r;

    /* JADX INFO: renamed from: s */
    public long f74788s;

    /* JADX INFO: renamed from: t */
    public long f74789t;

    /* JADX INFO: renamed from: u */
    public long f74790u;

    /* JADX INFO: renamed from: v */
    public long f74791v;

    /* JADX INFO: renamed from: w */
    public boolean f74792w;

    /* JADX INFO: renamed from: x */
    public c f74793x;

    /* JADX INFO: renamed from: y */
    public boolean f74794y;

    /* JADX INFO: renamed from: z */
    public int f74795z;

    /* JADX INFO: renamed from: e4.e$b */
    public final class b implements InterfaceC13265b {
        public b() {
        }

        @Override // p297e4.InterfaceC13265b
        /* JADX INFO: renamed from: a */
        public void mo71410a(int i10) throws C17555d0 {
            C13268e.this.m71448q(i10);
        }

        @Override // p297e4.InterfaceC13265b
        /* JADX INFO: renamed from: b */
        public void mo71411b(int i10, double d10) throws C17555d0 {
            C13268e.this.m71450t(i10, d10);
        }

        @Override // p297e4.InterfaceC13265b
        /* JADX INFO: renamed from: c */
        public void mo71412c(int i10, long j10) throws C17555d0 {
            C13268e.this.m71455z(i10, j10);
        }

        @Override // p297e4.InterfaceC13265b
        /* JADX INFO: renamed from: d */
        public int mo71413d(int i10) {
            return C13268e.this.m71452w(i10);
        }

        @Override // p297e4.InterfaceC13265b
        /* JADX INFO: renamed from: e */
        public boolean mo71414e(int i10) {
            return C13268e.this.m71428B(i10);
        }

        @Override // p297e4.InterfaceC13265b
        /* JADX INFO: renamed from: f */
        public void mo71415f(int i10, String str) throws C17555d0 {
            C13268e.this.m71434I(i10, str);
        }

        @Override // p297e4.InterfaceC13265b
        /* JADX INFO: renamed from: g */
        public void mo71416g(int i10, long j10, long j11) throws C17555d0 {
            C13268e.this.m71433H(i10, j10, j11);
        }

        @Override // p297e4.InterfaceC13265b
        /* JADX INFO: renamed from: h */
        public void mo71417h(int i10, int i11, InterfaceC15891q interfaceC15891q) throws IOException {
            C13268e.this.m71445n(i10, i11, interfaceC15891q);
        }
    }

    /* JADX INFO: renamed from: e4.e$c */
    public static final class c {

        /* JADX INFO: renamed from: P */
        public byte[] f74812P;

        /* JADX INFO: renamed from: V */
        public C15890p0 f74818V;

        /* JADX INFO: renamed from: W */
        public boolean f74819W;

        /* JADX INFO: renamed from: Z */
        public InterfaceC15888o0 f74822Z;

        /* JADX INFO: renamed from: a */
        public boolean f74823a;

        /* JADX INFO: renamed from: a0 */
        public int f74824a0;

        /* JADX INFO: renamed from: b */
        public String f74825b;

        /* JADX INFO: renamed from: c */
        public String f74826c;

        /* JADX INFO: renamed from: d */
        public int f74827d;

        /* JADX INFO: renamed from: e */
        public int f74828e;

        /* JADX INFO: renamed from: f */
        public int f74829f;

        /* JADX INFO: renamed from: g */
        public int f74830g;

        /* JADX INFO: renamed from: h */
        public int f74831h;

        /* JADX INFO: renamed from: i */
        public boolean f74832i;

        /* JADX INFO: renamed from: j */
        public byte[] f74833j;

        /* JADX INFO: renamed from: k */
        public InterfaceC15888o0.a f74834k;

        /* JADX INFO: renamed from: l */
        public byte[] f74835l;

        /* JADX INFO: renamed from: m */
        public DrmInitData f74836m;

        /* JADX INFO: renamed from: n */
        public int f74837n = -1;

        /* JADX INFO: renamed from: o */
        public int f74838o = -1;

        /* JADX INFO: renamed from: p */
        public int f74839p = -1;

        /* JADX INFO: renamed from: q */
        public int f74840q = -1;

        /* JADX INFO: renamed from: r */
        public int f74841r = -1;

        /* JADX INFO: renamed from: s */
        public int f74842s = 0;

        /* JADX INFO: renamed from: t */
        public int f74843t = -1;

        /* JADX INFO: renamed from: u */
        public float f74844u = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: v */
        public float f74845v = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: w */
        public float f74846w = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: x */
        public byte[] f74847x = null;

        /* JADX INFO: renamed from: y */
        public int f74848y = -1;

        /* JADX INFO: renamed from: z */
        public boolean f74849z = false;

        /* JADX INFO: renamed from: A */
        public int f74797A = -1;

        /* JADX INFO: renamed from: B */
        public int f74798B = -1;

        /* JADX INFO: renamed from: C */
        public int f74799C = -1;

        /* JADX INFO: renamed from: D */
        public int f74800D = 1000;

        /* JADX INFO: renamed from: E */
        public int f74801E = 200;

        /* JADX INFO: renamed from: F */
        public float f74802F = -1.0f;

        /* JADX INFO: renamed from: G */
        public float f74803G = -1.0f;

        /* JADX INFO: renamed from: H */
        public float f74804H = -1.0f;

        /* JADX INFO: renamed from: I */
        public float f74805I = -1.0f;

        /* JADX INFO: renamed from: J */
        public float f74806J = -1.0f;

        /* JADX INFO: renamed from: K */
        public float f74807K = -1.0f;

        /* JADX INFO: renamed from: L */
        public float f74808L = -1.0f;

        /* JADX INFO: renamed from: M */
        public float f74809M = -1.0f;

        /* JADX INFO: renamed from: N */
        public float f74810N = -1.0f;

        /* JADX INFO: renamed from: O */
        public float f74811O = -1.0f;

        /* JADX INFO: renamed from: Q */
        public int f74813Q = 1;

        /* JADX INFO: renamed from: R */
        public int f74814R = -1;

        /* JADX INFO: renamed from: S */
        public int f74815S = 8000;

        /* JADX INFO: renamed from: T */
        public long f74816T = 0;

        /* JADX INFO: renamed from: U */
        public long f74817U = 0;

        /* JADX INFO: renamed from: X */
        public boolean f74820X = true;

        /* JADX INFO: renamed from: Y */
        public String f74821Y = "eng";

        /* JADX INFO: renamed from: k */
        public static Pair<String, List<byte[]>> m71461k(C18615i0 c18615i0) throws C17555d0 {
            try {
                c18615i0.m90114b0(16);
                long jM90086B = c18615i0.m90086B();
                if (jM90086B == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jM90086B == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jM90086B != 826496599) {
                    C18642w.m90344i("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrM90119f = c18615i0.m90119f();
                for (int iM90120g = c18615i0.m90120g() + 20; iM90120g < bArrM90119f.length - 4; iM90120g++) {
                    if (bArrM90119f[iM90120g] == 0 && bArrM90119f[iM90120g + 1] == 0 && bArrM90119f[iM90120g + 2] == 1 && bArrM90119f[iM90120g + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrM90119f, iM90120g, bArrM90119f.length)));
                    }
                }
                throw C17555d0.m85644a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C17555d0.m85644a("Error parsing FourCC private data", null);
            }
        }

        /* JADX INFO: renamed from: l */
        public static boolean m71462l(C18615i0 c18615i0) throws C17555d0 {
            try {
                int iM90088D = c18615i0.m90088D();
                if (iM90088D == 1) {
                    return true;
                }
                if (iM90088D == 65534) {
                    c18615i0.m90112a0(24);
                    if (c18615i0.m90089E() == C13268e.f74737k0.getMostSignificantBits() && c18615i0.m90089E() == C13268e.f74737k0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C17555d0.m85644a("Error parsing MS/ACM codec private", null);
            }
        }

        /* JADX INFO: renamed from: m */
        public static List<byte[]> m71463m(byte[] bArr) throws C17555d0 {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw C17555d0.m85644a("Error parsing vorbis codec private", null);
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
                    throw C17555d0.m85644a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw C17555d0.m85644a("Error parsing vorbis codec private", null);
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw C17555d0.m85644a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw C17555d0.m85644a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m71464f() {
            C18598a.m90016e(this.f74822Z);
        }

        /* JADX INFO: renamed from: g */
        public final byte[] m71465g(String str) throws C17555d0 {
            byte[] bArr = this.f74835l;
            if (bArr != null) {
                return bArr;
            }
            throw C17555d0.m85644a("Missing CodecPrivate for codec " + str, null);
        }

        /* JADX INFO: renamed from: h */
        public final byte[] m71466h() {
            if (this.f74802F == -1.0f || this.f74803G == -1.0f || this.f74804H == -1.0f || this.f74805I == -1.0f || this.f74806J == -1.0f || this.f74807K == -1.0f || this.f74808L == -1.0f || this.f74809M == -1.0f || this.f74810N == -1.0f || this.f74811O == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f74802F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f74803G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f74804H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f74805I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f74806J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f74807K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f74808L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f74809M * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f74810N + 0.5f));
            byteBufferOrder.putShort((short) (this.f74811O + 0.5f));
            byteBufferOrder.putShort((short) this.f74800D);
            byteBufferOrder.putShort((short) this.f74801E);
            return bArr;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:222:0x0430  */
        /* JADX WARN: Code duplicated, block: B:227:0x0449  */
        /* JADX WARN: Code duplicated, block: B:228:0x044b  */
        /* JADX WARN: Code duplicated, block: B:231:0x0458  */
        /* JADX WARN: Code duplicated, block: B:232:0x046a  */
        /* JADX WARN: Code duplicated, block: B:234:0x0470  */
        /* JADX WARN: Code duplicated, block: B:236:0x0474  */
        /* JADX WARN: Code duplicated, block: B:238:0x0479  */
        /* JADX WARN: Code duplicated, block: B:241:0x0481  */
        /* JADX WARN: Code duplicated, block: B:243:0x0486  */
        /* JADX WARN: Code duplicated, block: B:246:0x048b  */
        /* JADX WARN: Code duplicated, block: B:249:0x0499  */
        /* JADX WARN: Code duplicated, block: B:252:0x049f  */
        /* JADX WARN: Code duplicated, block: B:255:0x04d2  */
        /* JADX WARN: Code duplicated, block: B:260:0x04f2  */
        /* JADX WARN: Code duplicated, block: B:266:0x050b  */
        /* JADX WARN: Code duplicated, block: B:267:0x050d  */
        /* JADX WARN: Code duplicated, block: B:269:0x0517  */
        /* JADX WARN: Code duplicated, block: B:270:0x051a  */
        /* JADX WARN: Code duplicated, block: B:272:0x0524  */
        /* JADX WARN: Code duplicated, block: B:278:0x053c  */
        /* JADX WARN: Code duplicated, block: B:280:0x0563  */
        /* JADX WARN: Code duplicated, block: B:282:0x0569  */
        /* JADX WARN: Code duplicated, block: B:298:0x0594  */
        /* JADX WARN: Code duplicated, block: B:303:0x05af  */
        /* JADX WARN: Code duplicated, block: B:304:0x05b2  */
        /* JADX WARN: Code duplicated, block: B:4:0x0017  */
        /* JADX INFO: renamed from: i */
        public void m71467i(InterfaceC15893r interfaceC15893r, int i10) throws C17555d0 {
            byte b10;
            List<byte[]> listSingletonList;
            String str;
            int i11;
            int i12;
            List<byte[]> list;
            String str2;
            int iM90409c0;
            String str3;
            int i13;
            C1072a.b bVar;
            int i14;
            int iIntValue;
            int i15;
            float f10;
            int i16;
            int i17;
            int i18;
            String str4;
            C18943a c18943aM92048a;
            String str5 = this.f74826c;
            str5.getClass();
            switch (str5) {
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
                    b10 = 24;
                    break;
                case "S_TEXT/ASS":
                    b10 = 25;
                    break;
                case "S_TEXT/SSA":
                    b10 = 26;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                    break;
                case "S_TEXT/WEBVTT":
                    b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                    break;
                case "S_TEXT/UTF8":
                    b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                    break;
                case "V_MPEG2":
                    b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                    break;
                case "A_EAC3":
                    b10 = BTConstants.NOTIFY_TYPE_OTHER;
                    break;
                case "A_FLAC":
                    b10 = 32;
                    break;
                case "A_OPUS":
                    b10 = CommandCode.COMMAND_RET_SYNCH_STATE;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            String str6 = "audio/raw";
            switch (b10) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr = this.f74835l;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str6 = "video/mp4v-es";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null && (c18943aM92048a = C18943a.m92048a(new C18615i0(this.f74812P))) != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z10 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i19 = i13 | (z10 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    } else if (C17549a0.m85626o(str3)) {
                        if (this.f74842s == 0) {
                            i17 = this.f74840q;
                            iIntValue = -1;
                            if (i17 == -1) {
                                i17 = this.f74837n;
                            }
                            this.f74840q = i17;
                            i18 = this.f74841r;
                            if (i18 == -1) {
                                i18 = this.f74838o;
                            }
                            this.f74841r = i18;
                        } else {
                            iIntValue = -1;
                        }
                        i15 = this.f74840q;
                        if (i15 != iIntValue || (i16 = this.f74841r) == iIntValue) {
                            f10 = -1.0f;
                        } else {
                            f10 = (this.f74838o * i15) / (this.f74837n * i16);
                        }
                        C17564i c17564iM85723a = this.f74849z ? new C17564i.b().m85726d(this.f74797A).m85725c(this.f74799C).m85727e(this.f74798B).m85728f(m71466h()).m85729g(this.f74839p).m85724b(this.f74839p).m85723a() : null;
                        if (this.f74825b != null && C13268e.f74738l0.containsKey(this.f74825b)) {
                            iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                        }
                        if (this.f74843t == 0 && Float.compare(this.f74844u, LlmConfig.TEMPERATURE_MIN) == 0 && Float.compare(this.f74845v, LlmConfig.TEMPERATURE_MIN) == 0) {
                            if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                iIntValue = 0;
                            } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                iIntValue = 90;
                            } else if (Float.compare(this.f74846w, -180.0f) != 0 || Float.compare(this.f74846w, 180.0f) == 0) {
                                iIntValue = 180;
                            } else if (Float.compare(this.f74846w, -90.0f) == 0) {
                                iIntValue = 270;
                            }
                        }
                        bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                        i14 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw C17555d0.m85644a("Unexpected MIME type.", null);
                        }
                        i14 = 3;
                    }
                    if (this.f74825b != null && !C13268e.f74738l0.containsKey(this.f74825b)) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i0 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P = bVarM5473i0.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i19).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l;
                    interfaceC15888o0Mo72503l.mo72592a(c1072aM5454P);
                    return;
                case 2:
                    if (m71462l(new C18615i0(m71465g(this.f74826c)))) {
                        int iM90409c1 = C18643w0.m90409c0(this.f74814R);
                        if (iM90409c1 == 0) {
                            C18642w.m90344i("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f74814R + ". Setting mimeType to audio/x-unknown");
                        } else {
                            i11 = iM90409c1;
                            listSingletonList = null;
                            str = null;
                            i12 = -1;
                        }
                        if (this.f74812P != null) {
                            str = c18943aM92048a.f96206c;
                            str6 = "video/dolby-vision";
                        }
                        str3 = str6;
                        boolean z11 = this.f74820X;
                        if (this.f74819W) {
                            i13 = 2;
                        } else {
                            i13 = 0;
                        }
                        int i110 = i13 | (z11 ? 1 : 0);
                        bVar = new C1072a.b();
                        if (C17549a0.m85623l(str3)) {
                            if (C17549a0.m85626o(str3)) {
                                if (this.f74842s == 0) {
                                    i17 = this.f74840q;
                                    iIntValue = -1;
                                    if (i17 == -1) {
                                        i17 = this.f74837n;
                                    }
                                    this.f74840q = i17;
                                    i18 = this.f74841r;
                                    if (i18 == -1) {
                                        i18 = this.f74838o;
                                    }
                                    this.f74841r = i18;
                                } else {
                                    iIntValue = -1;
                                }
                                i15 = this.f74840q;
                                if (i15 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f74849z) {
                                }
                                if (this.f74825b != null) {
                                    iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                                }
                                if (this.f74843t == 0) {
                                    if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                                i14 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i14 = 3;
                            }
                            break;
                        } else {
                            bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                            i14 = 1;
                        }
                        if (this.f74825b != null) {
                            bVar.m5476l0(this.f74825b);
                        }
                        C1072a.b bVarM5473i1 = bVar.m5473i0(i10);
                        if (this.f74823a) {
                            str4 = "video/webm";
                        } else {
                            str4 = "video/x-matroska";
                        }
                        C1072a c1072aM5454P2 = bVarM5473i1.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i110).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                        InterfaceC15888o0 interfaceC15888o0Mo72503l2 = interfaceC15893r.mo72503l(this.f74827d, i14);
                        this.f74822Z = interfaceC15888o0Mo72503l2;
                        interfaceC15888o0Mo72503l2.mo72592a(c1072aM5454P2);
                        return;
                    }
                    C18642w.m90344i("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str6 = "audio/x-unknown";
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z12 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111 = i13 | (z12 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i2 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P3 = bVarM5473i2.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i111).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l3 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l3;
                    interfaceC15888o0Mo72503l3.mo72592a(c1072aM5454P3);
                    return;
                case 3:
                    this.f74818V = new C15890p0();
                    str6 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z13 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i112 = i13 | (z13 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i3 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P4 = bVarM5473i3.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i112).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l4 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l4;
                    interfaceC15888o0Mo72503l4.mo72592a(c1072aM5454P4);
                    return;
                case 4:
                    listSingletonList = m71463m(m71465g(this.f74826c));
                    str6 = "audio/vorbis";
                    i12 = 8192;
                    str = null;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z14 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i113 = i13 | (z14 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i4 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P5 = bVarM5473i4.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i113).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l5 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l5;
                    interfaceC15888o0Mo72503l5.mo72592a(c1072aM5454P5);
                    return;
                case 5:
                    str6 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i12 = 4096;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z15 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i114 = i13 | (z15 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i5 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P6 = bVarM5473i5.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i114).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l6 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l6;
                    interfaceC15888o0Mo72503l6.mo72592a(c1072aM5454P6);
                    return;
                case 6:
                    str6 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i12 = 4096;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z16 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i115 = i13 | (z16 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i6 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P7 = bVarM5473i6.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i115).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l7 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l7;
                    interfaceC15888o0Mo72503l7.mo72592a(c1072aM5454P7);
                    return;
                case 7:
                    Pair<String, List<byte[]>> pairM71461k = m71461k(new C18615i0(m71465g(this.f74826c)));
                    str6 = (String) pairM71461k.first;
                    listSingletonList = (List) pairM71461k.second;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z17 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i116 = i13 | (z17 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i7 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P8 = bVarM5473i7.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i116).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l8 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l8;
                    interfaceC15888o0Mo72503l8.mo72592a(c1072aM5454P8);
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(m71465g(this.f74826c), 0, bArr2, 0, 4);
                    listSingletonList = AbstractC15407z.m79720D(bArr2);
                    str = null;
                    str6 = "application/dvbsubs";
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z18 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i117 = i13 | (z18 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i8 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P9 = bVarM5473i8.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i117).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l9 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l9;
                    interfaceC15888o0Mo72503l9.mo72592a(c1072aM5454P9);
                    return;
                case 10:
                    C15865d c15865dM81136b = C15865d.m81136b(new C18615i0(m71465g(this.f74826c)));
                    list = c15865dM81136b.f84188a;
                    this.f74824a0 = c15865dM81136b.f84189b;
                    str2 = c15865dM81136b.f84199l;
                    str6 = "video/avc";
                    List<byte[]> list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z19 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i118 = i13 | (z19 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i9 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P10 = bVarM5473i9.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i118).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l10 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l10;
                    interfaceC15888o0Mo72503l10.mo72592a(c1072aM5454P10);
                    return;
                case 11:
                    listSingletonList = AbstractC15407z.m79720D(m71465g(this.f74826c));
                    str = null;
                    str6 = "application/vobsub";
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z110 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i119 = i13 | (z110 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i10 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P11 = bVarM5473i10.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i119).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l11 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l11;
                    interfaceC15888o0Mo72503l11.mo72592a(c1072aM5454P11);
                    return;
                case 12:
                    str6 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z111 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1110 = i13 | (z111 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i11 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P12 = bVarM5473i11.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1110).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l12 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l12;
                    interfaceC15888o0Mo72503l12.mo72592a(c1072aM5454P12);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(m71465g(this.f74826c));
                    C15859a.b bVarM81104e = C15859a.m81104e(this.f74835l);
                    this.f74815S = bVarM81104e.f84138a;
                    this.f74813Q = bVarM81104e.f84139b;
                    str = bVarM81104e.f84140c;
                    str6 = "audio/mp4a-latm";
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z112 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1111 = i13 | (z112 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i12 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P13 = bVarM5473i12.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1111).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l13 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l13;
                    interfaceC15888o0Mo72503l13.mo72592a(c1072aM5454P13);
                    return;
                case 14:
                    str6 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z113 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1112 = i13 | (z113 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i13 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P14 = bVarM5473i13.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1112).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l14 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l14;
                    interfaceC15888o0Mo72503l14.mo72592a(c1072aM5454P14);
                    return;
                case 15:
                case 21:
                    str6 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z114 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1113 = i13 | (z114 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i14 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P15 = bVarM5473i14.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1113).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l15 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l15;
                    interfaceC15888o0Mo72503l15.mo72592a(c1072aM5454P15);
                    return;
                case 16:
                    byte[] bArr3 = this.f74835l;
                    listSingletonList = bArr3 == null ? null : AbstractC15407z.m79720D(bArr3);
                    str6 = "video/av01";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z115 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1114 = i13 | (z115 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i15 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P16 = bVarM5473i15.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1114).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l16 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l16;
                    interfaceC15888o0Mo72503l16.mo72592a(c1072aM5454P16);
                    return;
                case 17:
                    str6 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z116 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1115 = i13 | (z116 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i16 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P17 = bVarM5473i16.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1115).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l17 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l17;
                    interfaceC15888o0Mo72503l17.mo72592a(c1072aM5454P17);
                    return;
                case 18:
                    byte[] bArr4 = this.f74835l;
                    listSingletonList = bArr4 == null ? null : AbstractC15407z.m79720D(bArr4);
                    str6 = "video/x-vnd.on2.vp9";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z117 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1116 = i13 | (z117 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i17 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P18 = bVarM5473i17.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1116).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l18 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l18;
                    interfaceC15888o0Mo72503l18.mo72592a(c1072aM5454P18);
                    return;
                case 19:
                    listSingletonList = null;
                    str = null;
                    str6 = "application/pgs";
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z118 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1117 = i13 | (z118 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i18 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P19 = bVarM5473i18.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1117).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l19 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l19;
                    interfaceC15888o0Mo72503l19.mo72592a(c1072aM5454P19);
                    return;
                case 20:
                    str6 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z119 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1118 = i13 | (z119 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i19 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P110 = bVarM5473i19.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1118).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l110 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l110;
                    interfaceC15888o0Mo72503l110.mo72592a(c1072aM5454P110);
                    return;
                case 22:
                    if (this.f74814R == 32) {
                        listSingletonList = null;
                        str = null;
                        i12 = -1;
                        i11 = 4;
                    } else {
                        C18642w.m90344i("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f74814R + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str6 = "audio/x-unknown";
                        i12 = -1;
                        i11 = -1;
                    }
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1110 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i1119 = i13 | (z1110 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i110 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P111 = bVarM5473i110.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i1119).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l111 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l111;
                    interfaceC15888o0Mo72503l111.mo72592a(c1072aM5454P111);
                    return;
                case 23:
                    int i20 = this.f74814R;
                    if (i20 == 8) {
                        listSingletonList = null;
                        str = null;
                        i11 = 3;
                    } else {
                        if (i20 == 16) {
                            iM90409c0 = 268435456;
                        } else if (i20 == 24) {
                            iM90409c0 = 1342177280;
                        } else {
                            if (i20 != 32) {
                                C18642w.m90344i("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f74814R + ". Setting mimeType to audio/x-unknown");
                                listSingletonList = null;
                                str = null;
                                str6 = "audio/x-unknown";
                                i12 = -1;
                                i11 = -1;
                                if (this.f74812P != null) {
                                    str = c18943aM92048a.f96206c;
                                    str6 = "video/dolby-vision";
                                }
                                str3 = str6;
                                boolean z1111 = this.f74820X;
                                if (this.f74819W) {
                                    i13 = 2;
                                } else {
                                    i13 = 0;
                                }
                                int i11110 = i13 | (z1111 ? 1 : 0);
                                bVar = new C1072a.b();
                                if (C17549a0.m85623l(str3)) {
                                    if (C17549a0.m85626o(str3)) {
                                        if (this.f74842s == 0) {
                                            i17 = this.f74840q;
                                            iIntValue = -1;
                                            if (i17 == -1) {
                                                i17 = this.f74837n;
                                            }
                                            this.f74840q = i17;
                                            i18 = this.f74841r;
                                            if (i18 == -1) {
                                                i18 = this.f74838o;
                                            }
                                            this.f74841r = i18;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        i15 = this.f74840q;
                                        if (i15 != iIntValue) {
                                            f10 = -1.0f;
                                        } else {
                                            f10 = -1.0f;
                                        }
                                        if (this.f74849z) {
                                        }
                                        if (this.f74825b != null) {
                                            iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                                        }
                                        if (this.f74843t == 0) {
                                            if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                                iIntValue = 0;
                                            } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                                iIntValue = 90;
                                            } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                                iIntValue = 180;
                                            } else {
                                                iIntValue = 180;
                                            }
                                        }
                                        bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                                        i14 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str3)) {
                                        }
                                        i14 = 3;
                                    }
                                    break;
                                } else {
                                    bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                                    i14 = 1;
                                }
                                if (this.f74825b != null) {
                                    bVar.m5476l0(this.f74825b);
                                }
                                C1072a.b bVarM5473i111 = bVar.m5473i0(i10);
                                if (this.f74823a) {
                                    str4 = "video/webm";
                                } else {
                                    str4 = "video/x-matroska";
                                }
                                C1072a c1072aM5454P112 = bVarM5473i111.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11110).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                                InterfaceC15888o0 interfaceC15888o0Mo72503l112 = interfaceC15893r.mo72503l(this.f74827d, i14);
                                this.f74822Z = interfaceC15888o0Mo72503l112;
                                interfaceC15888o0Mo72503l112.mo72592a(c1072aM5454P112);
                                return;
                            }
                            iM90409c0 = 1610612736;
                        }
                        i11 = iM90409c0;
                        listSingletonList = null;
                        str = null;
                    }
                    i12 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1112 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11111 = i13 | (z1112 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i112 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P113 = bVarM5473i112.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11111).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l113 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l113;
                    interfaceC15888o0Mo72503l113.mo72592a(c1072aM5454P113);
                    return;
                case 24:
                    iM90409c0 = C18643w0.m90409c0(this.f74814R);
                    if (iM90409c0 == 0) {
                        C18642w.m90344i("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f74814R + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str6 = "audio/x-unknown";
                        i12 = -1;
                        i11 = -1;
                        if (this.f74812P != null) {
                            str = c18943aM92048a.f96206c;
                            str6 = "video/dolby-vision";
                        }
                        str3 = str6;
                        boolean z1113 = this.f74820X;
                        if (this.f74819W) {
                            i13 = 2;
                        } else {
                            i13 = 0;
                        }
                        int i11112 = i13 | (z1113 ? 1 : 0);
                        bVar = new C1072a.b();
                        if (C17549a0.m85623l(str3)) {
                            if (C17549a0.m85626o(str3)) {
                                if (this.f74842s == 0) {
                                    i17 = this.f74840q;
                                    iIntValue = -1;
                                    if (i17 == -1) {
                                        i17 = this.f74837n;
                                    }
                                    this.f74840q = i17;
                                    i18 = this.f74841r;
                                    if (i18 == -1) {
                                        i18 = this.f74838o;
                                    }
                                    this.f74841r = i18;
                                } else {
                                    iIntValue = -1;
                                }
                                i15 = this.f74840q;
                                if (i15 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f74849z) {
                                }
                                if (this.f74825b != null) {
                                    iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                                }
                                if (this.f74843t == 0) {
                                    if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                                i14 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i14 = 3;
                            }
                            break;
                        } else {
                            bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                            i14 = 1;
                        }
                        if (this.f74825b != null) {
                            bVar.m5476l0(this.f74825b);
                        }
                        C1072a.b bVarM5473i113 = bVar.m5473i0(i10);
                        if (this.f74823a) {
                            str4 = "video/webm";
                        } else {
                            str4 = "video/x-matroska";
                        }
                        C1072a c1072aM5454P114 = bVarM5473i113.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11112).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                        InterfaceC15888o0 interfaceC15888o0Mo72503l114 = interfaceC15893r.mo72503l(this.f74827d, i14);
                        this.f74822Z = interfaceC15888o0Mo72503l114;
                        interfaceC15888o0Mo72503l114.mo72592a(c1072aM5454P114);
                        return;
                    }
                    i11 = iM90409c0;
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1114 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11113 = i13 | (z1114 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i114 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P115 = bVarM5473i114.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11113).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l115 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l115;
                    interfaceC15888o0Mo72503l115.mo72592a(c1072aM5454P115);
                    return;
                case 25:
                case 26:
                    listSingletonList = AbstractC15407z.m79721E(C13268e.f74734h0, m71465g(this.f74826c));
                    str6 = "text/x-ssa";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1115 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11114 = i13 | (z1115 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i115 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P116 = bVarM5473i115.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11114).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l116 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l116;
                    interfaceC15888o0Mo72503l116.mo72592a(c1072aM5454P116);
                    return;
                case 27:
                    C15864c0 c15864c0M81132a = C15864c0.m81132a(new C18615i0(m71465g(this.f74826c)));
                    list = c15864c0M81132a.f84171a;
                    this.f74824a0 = c15864c0M81132a.f84172b;
                    str2 = c15864c0M81132a.f84186p;
                    str6 = "video/hevc";
                    List<byte[]> list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1116 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11115 = i13 | (z1116 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i116 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P117 = bVarM5473i116.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11115).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l117 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l117;
                    interfaceC15888o0Mo72503l117.mo72592a(c1072aM5454P117);
                    return;
                case 28:
                    str6 = "text/vtt";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1117 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11116 = i13 | (z1117 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i117 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P118 = bVarM5473i117.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11116).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l118 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l118;
                    interfaceC15888o0Mo72503l118.mo72592a(c1072aM5454P118);
                    return;
                case 29:
                    str6 = "application/x-subrip";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1118 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11117 = i13 | (z1118 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i118 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P119 = bVarM5473i118.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11117).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l119 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l119;
                    interfaceC15888o0Mo72503l119.mo72592a(c1072aM5454P119);
                    return;
                case 30:
                    str6 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1119 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11118 = i13 | (z1119 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i119 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P1110 = bVarM5473i119.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11118).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l1110 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l1110;
                    interfaceC15888o0Mo72503l1110.mo72592a(c1072aM5454P1110);
                    return;
                case 31:
                    str6 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z11110 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i11119 = i13 | (z11110 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i1110 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P1111 = bVarM5473i1110.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i11119).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l1111 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l1111;
                    interfaceC15888o0Mo72503l1111.mo72592a(c1072aM5454P1111);
                    return;
                case 32:
                    listSingletonList = Collections.singletonList(m71465g(this.f74826c));
                    str6 = "audio/flac";
                    str = null;
                    i12 = -1;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z11111 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111110 = i13 | (z11111 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i1111 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P1112 = bVarM5473i1111.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i111110).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l1112 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l1112;
                    interfaceC15888o0Mo72503l1112.mo72592a(c1072aM5454P1112);
                    return;
                case 33:
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(m71465g(this.f74826c));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f74816T).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f74817U).array());
                    str6 = "audio/opus";
                    i12 = 5760;
                    str = null;
                    i11 = -1;
                    if (this.f74812P != null) {
                        str = c18943aM92048a.f96206c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z11112 = this.f74820X;
                    if (this.f74819W) {
                        i13 = 2;
                    } else {
                        i13 = 0;
                    }
                    int i111111 = i13 | (z11112 ? 1 : 0);
                    bVar = new C1072a.b();
                    if (C17549a0.m85623l(str3)) {
                        if (C17549a0.m85626o(str3)) {
                            if (this.f74842s == 0) {
                                i17 = this.f74840q;
                                iIntValue = -1;
                                if (i17 == -1) {
                                    i17 = this.f74837n;
                                }
                                this.f74840q = i17;
                                i18 = this.f74841r;
                                if (i18 == -1) {
                                    i18 = this.f74838o;
                                }
                                this.f74841r = i18;
                            } else {
                                iIntValue = -1;
                            }
                            i15 = this.f74840q;
                            if (i15 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f74849z) {
                            }
                            if (this.f74825b != null) {
                                iIntValue = ((Integer) C13268e.f74738l0.get(this.f74825b)).intValue();
                            }
                            if (this.f74843t == 0) {
                                if (Float.compare(this.f74846w, LlmConfig.TEMPERATURE_MIN) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f74846w, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f74846w, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            bVar.m5453D0(this.f74837n).m5472h0(this.f74838o).m5485u0(f10).m5488x0(iIntValue).m5486v0(this.f74847x).m5451B0(this.f74848y).m5460V(c17564iM85723a);
                            i14 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i14 = 3;
                        }
                        break;
                    } else {
                        bVar.m5458T(this.f74813Q).m5490z0(this.f74815S).m5483s0(i11);
                        i14 = 1;
                    }
                    if (this.f74825b != null) {
                        bVar.m5476l0(this.f74825b);
                    }
                    C1072a.b bVarM5473i1112 = bVar.m5473i0(i10);
                    if (this.f74823a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    C1072a c1072aM5454P1113 = bVarM5473i1112.m5461W(str4).m5489y0(str3).m5479o0(i12).m5478n0(this.f74821Y).m5450A0(i111111).m5475k0(listSingletonList).m5459U(str).m5467c0(this.f74836m).m5454P();
                    InterfaceC15888o0 interfaceC15888o0Mo72503l1113 = interfaceC15893r.mo72503l(this.f74827d, i14);
                    this.f74822Z = interfaceC15888o0Mo72503l1113;
                    interfaceC15888o0Mo72503l1113.mo72592a(c1072aM5454P1113);
                    return;
                default:
                    throw C17555d0.m85644a("Unrecognized codec identifier.", null);
            }
        }

        /* JADX INFO: renamed from: j */
        public void m71468j() {
            C15890p0 c15890p0 = this.f74818V;
            if (c15890p0 != null) {
                c15890p0.m81270a(this.f74822Z, this.f74834k);
            }
        }

        /* JADX INFO: renamed from: n */
        public void m71469n() {
            C15890p0 c15890p0 = this.f74818V;
            if (c15890p0 != null) {
                c15890p0.m81271b();
            }
        }

        /* JADX INFO: renamed from: o */
        public final boolean m71470o(boolean z10) {
            if ("A_OPUS".equals(this.f74826c)) {
                return z10;
            }
            return this.f74830g > 0;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f74738l0 = Collections.unmodifiableMap(map);
    }

    public C13268e(InterfaceC13266c interfaceC13266c, int i10, InterfaceC14753s.a aVar) {
        this.f74788s = -1L;
        this.f74789t = -9223372036854775807L;
        this.f74790u = -9223372036854775807L;
        this.f74791v = -9223372036854775807L;
        this.f74741C = -1L;
        this.f74742D = -1L;
        this.f74743E = -9223372036854775807L;
        this.f74765a = interfaceC13266c;
        interfaceC13266c.mo71404b(new b());
        this.f74775f = aVar;
        this.f74771d = (i10 & 1) == 0;
        this.f74773e = (i10 & 2) == 0;
        this.f74767b = new C13270g();
        this.f74769c = new SparseArray<>();
        this.f74778i = new C18615i0(4);
        this.f74779j = new C18615i0(ByteBuffer.allocate(4).putInt(-1).array());
        this.f74780k = new C18615i0(4);
        this.f74776g = new C18615i0(C18949g.f96222a);
        this.f74777h = new C18615i0(4);
        this.f74781l = new C18615i0();
        this.f74782m = new C18615i0();
        this.f74783n = new C18615i0(8);
        this.f74784o = new C18615i0();
        this.f74785p = new C18615i0();
        this.f74753O = new int[1];
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: A */
    public static boolean m71419A(String str) {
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
            case 738614379:
                if (str.equals("S_TEXT/SSA")) {
                    b10 = 26;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b10 = CommandCode.COMMAND_SET_BRIGHT_SCREEN;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b10 = CommandCode.COMMAND_SET_PUSH_DIAL;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b10 = CommandCode.COMMAND_SET_TEMP_DETECT;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b10 = CommandCode.COMMAND_SET_SPORT_MODE;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b10 = BTConstants.NOTIFY_TYPE_OTHER;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b10 = CommandCode.COMMAND_SET_REAL_SYNCH;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b10 = CommandCode.COMMAND_RET_SYNCH_STATE;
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
            case 33:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: G */
    public static void m71420G(String str, long j10, byte[] bArr) {
        byte[] bArrM71427u;
        int i10;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
                bArrM71427u = m71427u(j10, "%01d:%02d:%02d:%02d", 10000L);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrM71427u = m71427u(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrM71427u = m71427u(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                C18246q0.m88765a();
                return;
        }
        System.arraycopy(bArrM71427u, 0, bArr, i10, bArrM71427u.length);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC15889p[] m71421b() {
        return new InterfaceC15889p[]{new C13268e(InterfaceC14753s.a.f80380a, 2)};
    }

    /* JADX INFO: renamed from: m */
    private void m71425m() {
        C18598a.m90020i(this.f74774e0);
    }

    /* JADX INFO: renamed from: r */
    public static int[] m71426r(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    /* JADX INFO: renamed from: u */
    public static byte[] m71427u(long j10, String str, long j11) {
        C18598a.m90012a(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return C18643w0.m90439o0(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    /* JADX INFO: renamed from: B */
    public boolean m71428B(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m71429C(C15876i0 c15876i0, long j10) {
        if (this.f74740B) {
            this.f74742D = j10;
            c15876i0.f84255a = this.f74741C;
            this.f74740B = false;
            return true;
        }
        if (this.f74794y) {
            long j11 = this.f74742D;
            if (j11 != -1) {
                c15876i0.f84255a = j11;
                this.f74742D = -1L;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: D */
    public final void m71430D(InterfaceC15891q interfaceC15891q, int i10) throws IOException {
        if (this.f74778i.m90121j() >= i10) {
            return;
        }
        if (this.f74778i.m90113b() < i10) {
            C18615i0 c18615i0 = this.f74778i;
            c18615i0.m90116d(Math.max(c18615i0.m90113b() * 2, i10));
        }
        interfaceC15891q.readFully(this.f74778i.m90119f(), this.f74778i.m90121j(), i10 - this.f74778i.m90121j());
        this.f74778i.m90110Z(i10);
    }

    /* JADX INFO: renamed from: E */
    public final void m71431E() {
        this.f74760V = 0;
        this.f74761W = 0;
        this.f74762X = 0;
        this.f74763Y = false;
        this.f74764Z = false;
        this.f74766a0 = false;
        this.f74768b0 = 0;
        this.f74770c0 = (byte) 0;
        this.f74772d0 = false;
        this.f74781l.m90107W(0);
    }

    /* JADX INFO: renamed from: F */
    public final long m71432F(long j10) throws C17555d0 {
        long j11 = this.f74789t;
        if (j11 != -9223372036854775807L) {
            return C18643w0.m90393V0(j10, j11, 1000L);
        }
        throw C17555d0.m85644a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX INFO: renamed from: H */
    public void m71433H(int i10, long j10, long j11) throws C17555d0 {
        m71425m();
        if (i10 == 160) {
            this.f74758T = false;
            this.f74759U = 0L;
            return;
        }
        if (i10 == 174) {
            c cVar = new c();
            this.f74793x = cVar;
            cVar.f74823a = this.f74792w;
            return;
        }
        if (i10 == 187) {
            this.f74746H = false;
            return;
        }
        if (i10 == 19899) {
            this.f74795z = -1;
            this.f74739A = -1L;
            return;
        }
        if (i10 == 20533) {
            m71451v(i10).f74832i = true;
            return;
        }
        if (i10 == 21968) {
            m71451v(i10).f74849z = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f74788s;
            if (j12 != -1 && j12 != j10) {
                throw C17555d0.m85644a("Multiple Segment elements not supported", null);
            }
            this.f74788s = j10;
            this.f74787r = j11;
            return;
        }
        if (i10 == 475249515) {
            this.f74744F = new C18644x();
            this.f74745G = new C18644x();
        } else if (i10 == 524531317 && !this.f74794y) {
            if (this.f74771d && this.f74741C != -1) {
                this.f74740B = true;
            } else {
                this.f74774e0.mo72505u(new InterfaceC15878j0.b(this.f74791v));
                this.f74794y = true;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public void m71434I(int i10, String str) throws C17555d0 {
        if (i10 == 134) {
            m71451v(i10).f74826c = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                m71451v(i10).f74825b = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                m71451v(i10).f74821Y = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.f74792w = Objects.equals(str, "webm");
            return;
        }
        throw C17555d0.m85644a("DocType " + str + " not supported", null);
    }

    /* JADX INFO: renamed from: J */
    public final int m71435J(InterfaceC15891q interfaceC15891q, c cVar, int i10, boolean z10) throws IOException {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f74826c)) {
            m71436K(interfaceC15891q, f74733g0, i10);
            return m71449s();
        }
        if ("S_TEXT/ASS".equals(cVar.f74826c) || "S_TEXT/SSA".equals(cVar.f74826c)) {
            m71436K(interfaceC15891q, f74735i0, i10);
            return m71449s();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f74826c)) {
            m71436K(interfaceC15891q, f74736j0, i10);
            return m71449s();
        }
        InterfaceC15888o0 interfaceC15888o0 = cVar.f74822Z;
        if (!this.f74763Y) {
            if (cVar.f74832i) {
                this.f74756R &= -1073741825;
                if (!this.f74764Z) {
                    interfaceC15891q.readFully(this.f74778i.m90119f(), 0, 1);
                    this.f74760V++;
                    if ((this.f74778i.m90119f()[0] & 128) == 128) {
                        throw C17555d0.m85644a("Extension bit is set in signal byte", null);
                    }
                    this.f74770c0 = this.f74778i.m90119f()[0];
                    this.f74764Z = true;
                }
                byte b10 = this.f74770c0;
                if ((b10 & 1) == 1) {
                    boolean z11 = (b10 & 2) == 2;
                    this.f74756R |= MemoryConstants.f12967GB;
                    if (!this.f74772d0) {
                        interfaceC15891q.readFully(this.f74783n.m90119f(), 0, 8);
                        this.f74760V += 8;
                        this.f74772d0 = true;
                        this.f74778i.m90119f()[0] = (byte) ((z11 ? 128 : 0) | 8);
                        this.f74778i.m90112a0(0);
                        interfaceC15888o0.mo72595g(this.f74778i, 1, 1);
                        this.f74761W++;
                        this.f74783n.m90112a0(0);
                        interfaceC15888o0.mo72595g(this.f74783n, 8, 1);
                        this.f74761W += 8;
                    }
                    if (z11) {
                        if (!this.f74766a0) {
                            interfaceC15891q.readFully(this.f74778i.m90119f(), 0, 1);
                            this.f74760V++;
                            this.f74778i.m90112a0(0);
                            this.f74768b0 = this.f74778i.m90096L();
                            this.f74766a0 = true;
                        }
                        int i12 = this.f74768b0 * 4;
                        this.f74778i.m90107W(i12);
                        interfaceC15891q.readFully(this.f74778i.m90119f(), 0, i12);
                        this.f74760V += i12;
                        short s10 = (short) ((this.f74768b0 / 2) + 1);
                        int i13 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f74786q;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f74786q = ByteBuffer.allocate(i13);
                        }
                        this.f74786q.position(0);
                        this.f74786q.putShort(s10);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.f74768b0;
                            if (i14 >= i11) {
                                break;
                            }
                            int iM90100P = this.f74778i.m90100P();
                            int i16 = i14 % 2;
                            ByteBuffer byteBuffer2 = this.f74786q;
                            if (i16 == 0) {
                                byteBuffer2.putShort((short) (iM90100P - i15));
                            } else {
                                byteBuffer2.putInt(iM90100P - i15);
                            }
                            i14++;
                            i15 = iM90100P;
                        }
                        int i17 = (i10 - this.f74760V) - i15;
                        int i18 = i11 % 2;
                        ByteBuffer byteBuffer3 = this.f74786q;
                        if (i18 == 1) {
                            byteBuffer3.putInt(i17);
                        } else {
                            byteBuffer3.putShort((short) i17);
                            this.f74786q.putInt(0);
                        }
                        this.f74784o.m90109Y(this.f74786q.array(), i13);
                        interfaceC15888o0.mo72595g(this.f74784o, i13, 1);
                        this.f74761W += i13;
                    }
                }
            } else {
                byte[] bArr = cVar.f74833j;
                if (bArr != null) {
                    this.f74781l.m90109Y(bArr, bArr.length);
                }
            }
            if (cVar.m71470o(z10)) {
                this.f74756R |= 268435456;
                this.f74785p.m90107W(0);
                int iM90121j = (this.f74781l.m90121j() + i10) - this.f74760V;
                this.f74778i.m90107W(4);
                this.f74778i.m90119f()[0] = (byte) ((iM90121j >> 24) & 255);
                this.f74778i.m90119f()[1] = (byte) ((iM90121j >> 16) & 255);
                this.f74778i.m90119f()[2] = (byte) ((iM90121j >> 8) & 255);
                this.f74778i.m90119f()[3] = (byte) (iM90121j & 255);
                interfaceC15888o0.mo72595g(this.f74778i, 4, 2);
                this.f74761W += 4;
            }
            this.f74763Y = true;
        }
        int iM90121j2 = i10 + this.f74781l.m90121j();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f74826c) && !"V_MPEGH/ISO/HEVC".equals(cVar.f74826c)) {
            if (cVar.f74818V != null) {
                C18598a.m90018g(this.f74781l.m90121j() == 0);
                cVar.f74818V.m81273d(interfaceC15891q);
            }
            while (true) {
                int i19 = this.f74760V;
                if (i19 >= iM90121j2) {
                    break;
                }
                int iM71437L = m71437L(interfaceC15891q, interfaceC15888o0, iM90121j2 - i19);
                this.f74760V += iM71437L;
                this.f74761W += iM71437L;
            }
        } else {
            byte[] bArrM90119f = this.f74777h.m90119f();
            bArrM90119f[0] = 0;
            bArrM90119f[1] = 0;
            bArrM90119f[2] = 0;
            int i20 = cVar.f74824a0;
            int i21 = 4 - i20;
            while (this.f74760V < iM90121j2) {
                int i22 = this.f74762X;
                if (i22 == 0) {
                    m71438M(interfaceC15891q, bArrM90119f, i21, i20);
                    this.f74760V += i20;
                    this.f74777h.m90112a0(0);
                    this.f74762X = this.f74777h.m90100P();
                    this.f74776g.m90112a0(0);
                    interfaceC15888o0.m81268f(this.f74776g, 4);
                    this.f74761W += 4;
                } else {
                    int iM71437L2 = m71437L(interfaceC15891q, interfaceC15888o0, i22);
                    this.f74760V += iM71437L2;
                    this.f74761W += iM71437L2;
                    this.f74762X -= iM71437L2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f74826c)) {
            this.f74779j.m90112a0(0);
            interfaceC15888o0.m81268f(this.f74779j, 4);
            this.f74761W += 4;
        }
        return m71449s();
    }

    /* JADX INFO: renamed from: K */
    public final void m71436K(InterfaceC15891q interfaceC15891q, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        int iM90113b = this.f74782m.m90113b();
        C18615i0 c18615i0 = this.f74782m;
        if (iM90113b < length) {
            c18615i0.m90108X(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, c18615i0.m90119f(), 0, bArr.length);
        }
        interfaceC15891q.readFully(this.f74782m.m90119f(), bArr.length, i10);
        this.f74782m.m90112a0(0);
        this.f74782m.m90110Z(length);
    }

    /* JADX INFO: renamed from: L */
    public final int m71437L(InterfaceC15891q interfaceC15891q, InterfaceC15888o0 interfaceC15888o0, int i10) throws IOException {
        int iM90111a = this.f74781l.m90111a();
        if (iM90111a <= 0) {
            return interfaceC15888o0.m81267e(interfaceC15891q, i10, false);
        }
        int iMin = Math.min(i10, iM90111a);
        interfaceC15888o0.m81268f(this.f74781l, iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: M */
    public final void m71438M(InterfaceC15891q interfaceC15891q, byte[] bArr, int i10, int i11) throws IOException {
        int iMin = Math.min(i11, this.f74781l.m90111a());
        interfaceC15891q.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f74781l.m90128q(bArr, i10, iMin);
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f74743E = -9223372036854775807L;
        this.f74748J = 0;
        this.f74765a.reset();
        this.f74767b.m71477e();
        m71431E();
        for (int i10 = 0; i10 < this.f74769c.size(); i10++) {
            this.f74769c.valueAt(i10).m71469n();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m71440f(int i10) throws C17555d0 {
        if (this.f74744F == null || this.f74745G == null) {
            throw C17555d0.m85644a("Element " + i10 + " must be in a Cues", null);
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public final void mo71441g(InterfaceC15893r interfaceC15893r) {
        if (this.f74773e) {
            interfaceC15893r = new C14754t(interfaceC15893r, this.f74775f);
        }
        this.f74774e0 = interfaceC15893r;
    }

    /* JADX INFO: renamed from: h */
    public final void m71442h(int i10) throws C17555d0 {
        if (this.f74793x != null) {
            return;
        }
        throw C17555d0.m85644a("Element " + i10 + " must be in a TrackEntry", null);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public final boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        return new C13269f().m71472b(interfaceC15891q);
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public final int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        this.f74747I = false;
        boolean zMo71403a = true;
        while (zMo71403a && !this.f74747I) {
            zMo71403a = this.f74765a.mo71403a(interfaceC15891q);
            if (zMo71403a && m71429C(c15876i0, interfaceC15891q.getPosition())) {
                return 1;
            }
        }
        if (zMo71403a) {
            return 0;
        }
        for (int i10 = 0; i10 < this.f74769c.size(); i10++) {
            c cVarValueAt = this.f74769c.valueAt(i10);
            cVarValueAt.m71464f();
            cVarValueAt.m71468j();
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x028c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public void m71445n(int i10, int i11, InterfaceC15891q interfaceC15891q) throws IOException {
        int i12;
        int i13;
        int i14;
        long j10;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        int i18;
        InterfaceC15891q interfaceC15891q2 = interfaceC15891q;
        int i19 = 0;
        int i20 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.f74748J != 2) {
                    return;
                }
                m71454y(this.f74769c.get(this.f74754P), this.f74757S, interfaceC15891q2, i11);
                return;
            }
            if (i10 == 16877) {
                m71453x(m71451v(i10), interfaceC15891q2, i11);
                return;
            }
            if (i10 == 16981) {
                m71442h(i10);
                byte[] bArr = new byte[i11];
                this.f74793x.f74833j = bArr;
                interfaceC15891q2.readFully(bArr, 0, i11);
                return;
            }
            if (i10 == 18402) {
                byte[] bArr2 = new byte[i11];
                interfaceC15891q2.readFully(bArr2, 0, i11);
                m71451v(i10).f74834k = new InterfaceC15888o0.a(1, bArr2, 0, 0);
                return;
            }
            if (i10 == 21419) {
                Arrays.fill(this.f74780k.m90119f(), (byte) 0);
                interfaceC15891q2.readFully(this.f74780k.m90119f(), 4 - i11, i11);
                this.f74780k.m90112a0(0);
                this.f74795z = (int) this.f74780k.m90098N();
                return;
            }
            if (i10 == 25506) {
                m71442h(i10);
                byte[] bArr3 = new byte[i11];
                this.f74793x.f74835l = bArr3;
                interfaceC15891q2.readFully(bArr3, 0, i11);
                return;
            }
            if (i10 != 30322) {
                throw C17555d0.m85644a("Unexpected id: " + i10, null);
            }
            m71442h(i10);
            byte[] bArr4 = new byte[i11];
            this.f74793x.f74847x = bArr4;
            interfaceC15891q2.readFully(bArr4, 0, i11);
            return;
        }
        int i21 = 8;
        if (this.f74748J == 0) {
            this.f74754P = (int) this.f74767b.m71476d(interfaceC15891q2, false, true, 8);
            this.f74755Q = this.f74767b.m71475b();
            this.f74750L = -9223372036854775807L;
            this.f74748J = 1;
            this.f74778i.m90107W(0);
        }
        c cVar = this.f74769c.get(this.f74754P);
        if (cVar == null) {
            interfaceC15891q2.mo81224i(i11 - this.f74755Q);
            this.f74748J = 0;
            return;
        }
        cVar.m71464f();
        if (this.f74748J == 1) {
            m71430D(interfaceC15891q2, 3);
            int i22 = (this.f74778i.m90119f()[2] & 6) >> 1;
            if (i22 == 0) {
                this.f74752N = 1;
                int[] iArrM71426r = m71426r(this.f74753O, 1);
                this.f74753O = iArrM71426r;
                iArrM71426r[0] = (i11 - this.f74755Q) - 3;
            } else {
                m71430D(interfaceC15891q2, 4);
                int i23 = (this.f74778i.m90119f()[3] & 255) + 1;
                this.f74752N = i23;
                int[] iArrM71426r2 = m71426r(this.f74753O, i23);
                this.f74753O = iArrM71426r2;
                if (i22 == 2) {
                    int i24 = (i11 - this.f74755Q) - 4;
                    int i25 = this.f74752N;
                    Arrays.fill(iArrM71426r2, 0, i25, i24 / i25);
                } else if (i22 == 1) {
                    int i26 = 0;
                    int i27 = 0;
                    int i28 = 4;
                    while (true) {
                        i15 = this.f74752N;
                        int i29 = i15 - 1;
                        i12 = i20;
                        iArr = this.f74753O;
                        if (i26 >= i29) {
                            break;
                        }
                        iArr[i26] = 0;
                        while (true) {
                            i16 = i28 + 1;
                            m71430D(interfaceC15891q2, i16);
                            int i30 = this.f74778i.m90119f()[i28] & 255;
                            int[] iArr2 = this.f74753O;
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
                        i20 = i12;
                    }
                    iArr[i15 - 1] = ((i11 - this.f74755Q) - i28) - i27;
                } else {
                    i12 = 1;
                    if (i22 != 3) {
                        throw C17555d0.m85644a("Unexpected lacing value: " + i22, null);
                    }
                    int i31 = 0;
                    int i32 = 0;
                    int i33 = 4;
                    while (true) {
                        int i34 = this.f74752N;
                        int i35 = i34 - 1;
                        i19 = i19;
                        int[] iArr3 = this.f74753O;
                        if (i31 >= i35) {
                            iArr3[i34 - 1] = ((i11 - this.f74755Q) - i33) - i32;
                            break;
                        }
                        iArr3[i31] = i19;
                        int i36 = i33 + 1;
                        m71430D(interfaceC15891q2, i36);
                        if (this.f74778i.m90119f()[i33] == 0) {
                            throw C17555d0.m85644a("No valid varint length mask found", null);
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
                            if ((this.f74778i.m90119f()[i33] & i38) != 0) {
                                i36 += i37;
                                m71430D(interfaceC15891q2, i36);
                                int i39 = i33 + 1;
                                j10 = this.f74778i.m90119f()[i33] & 255 & (~i38);
                                for (int i40 = i39; i40 < i36; i40++) {
                                    j10 = (j10 << i14) | ((long) (this.f74778i.m90119f()[i40] & 255));
                                }
                                if (i31 <= 0) {
                                    break;
                                }
                                j10 -= (1 << ((i37 * 7) + 6)) - 1;
                                break;
                            }
                            i37++;
                            interfaceC15891q2 = interfaceC15891q;
                            i21 = i14;
                        }
                        if (j10 < -2147483648L || j10 > 2147483647L) {
                            throw C17555d0.m85644a("EBML lacing sample size out of range.", null);
                        }
                        int i41 = (int) j10;
                        int[] iArr4 = this.f74753O;
                        if (i31 != 0) {
                            i41 += iArr4[i31 - 1];
                        }
                        iArr4[i31] = i41;
                        i32 += i41;
                        i31++;
                        interfaceC15891q2 = interfaceC15891q;
                        i33 = i36;
                        i19 = i19;
                        i21 = i14;
                    }
                }
                this.f74749K = this.f74743E + m71432F((this.f74778i.m90119f()[i19] << 8) | (this.f74778i.m90119f()[i12] & 255));
                if (cVar.f74828e != 2 || (i10 == 163 && (this.f74778i.m90119f()[2] & 128) == 128)) {
                    i18 = i12;
                } else {
                    i18 = i19;
                }
                this.f74756R = i18;
                this.f74748J = 2;
                this.f74751M = i19;
                i13 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
            }
            i12 = 1;
            this.f74749K = this.f74743E + m71432F((this.f74778i.m90119f()[i19] << 8) | (this.f74778i.m90119f()[i12] & 255));
            if (cVar.f74828e != 2) {
                i18 = i12;
            } else {
                i18 = i12;
            }
            this.f74756R = i18;
            this.f74748J = 2;
            this.f74751M = i19;
            i13 = Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP;
        } else {
            i12 = 1;
            i13 = 163;
        }
        if (i10 == i13) {
            while (true) {
                int i42 = this.f74751M;
                if (i42 >= this.f74752N) {
                    this.f74748J = 0;
                    return;
                }
                int iM71435J = m71435J(interfaceC15891q, cVar, this.f74753O[i42], false);
                c cVar2 = cVar;
                m71447p(cVar2, this.f74749K + ((long) ((this.f74751M * cVar.f74829f) / 1000)), this.f74756R, iM71435J, 0);
                this.f74751M++;
                cVar = cVar2;
            }
        } else {
            while (true) {
                int i43 = this.f74751M;
                if (i43 >= this.f74752N) {
                    return;
                }
                int[] iArr5 = this.f74753O;
                boolean z10 = i12;
                iArr5[i43] = m71435J(interfaceC15891q, cVar, iArr5[i43], z10);
                this.f74751M += z10 ? 1 : 0;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC15878j0 m71446o(C18644x c18644x, C18644x c18644x2) {
        int i10;
        if (this.f74788s == -1 || this.f74791v == -9223372036854775807L || c18644x == null || c18644x.m90465d() == 0 || c18644x2 == null || c18644x2.m90465d() != c18644x.m90465d()) {
            return new InterfaceC15878j0.b(this.f74791v);
        }
        int iM90465d = c18644x.m90465d();
        int[] iArrCopyOf = new int[iM90465d];
        long[] jArrCopyOf = new long[iM90465d];
        long[] jArrCopyOf2 = new long[iM90465d];
        long[] jArrCopyOf3 = new long[iM90465d];
        int i11 = 0;
        for (int i12 = 0; i12 < iM90465d; i12++) {
            jArrCopyOf3[i12] = c18644x.m90464c(i12);
            jArrCopyOf[i12] = this.f74788s + c18644x2.m90464c(i12);
        }
        while (true) {
            i10 = iM90465d - 1;
            if (i11 >= i10) {
                break;
            }
            int i13 = i11 + 1;
            iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
            jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
            i11 = i13;
        }
        int i14 = i10;
        while (i14 > 0 && jArrCopyOf3[i14] > this.f74791v) {
            i14--;
        }
        iArrCopyOf[i14] = (int) ((this.f74788s + this.f74787r) - jArrCopyOf[i14]);
        jArrCopyOf2[i14] = this.f74791v - jArrCopyOf3[i14];
        if (i14 < i10) {
            C18642w.m90344i("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration");
            int i15 = i14 + 1;
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i15);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i15);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i15);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i15);
        }
        return new C15871g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    /* JADX INFO: renamed from: p */
    public final void m71447p(c cVar, long j10, int i10, int i11, int i12) {
        int iM90121j;
        C15890p0 c15890p0 = cVar.f74818V;
        if (c15890p0 != null) {
            c15890p0.m81272c(cVar.f74822Z, j10, i10, i11, i12, cVar.f74834k);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f74826c) || "S_TEXT/ASS".equals(cVar.f74826c) || "S_TEXT/SSA".equals(cVar.f74826c) || "S_TEXT/WEBVTT".equals(cVar.f74826c)) {
                if (this.f74752N > 1) {
                    C18642w.m90344i("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f74750L;
                    if (j11 == -9223372036854775807L) {
                        C18642w.m90344i("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        m71420G(cVar.f74826c, j11, this.f74782m.m90119f());
                        for (int iM90120g = this.f74782m.m90120g(); iM90120g < this.f74782m.m90121j(); iM90120g++) {
                            if (this.f74782m.m90119f()[iM90120g] == 0) {
                                this.f74782m.m90110Z(iM90120g);
                                break;
                            }
                        }
                        InterfaceC15888o0 interfaceC15888o0 = cVar.f74822Z;
                        C18615i0 c18615i0 = this.f74782m;
                        interfaceC15888o0.m81268f(c18615i0, c18615i0.m90121j());
                        iM90121j = i11 + this.f74782m.m90121j();
                    }
                }
                iM90121j = i11;
            } else {
                iM90121j = i11;
            }
            if ((i10 & 268435456) != 0) {
                int i13 = this.f74752N;
                C18615i0 c18615i1 = this.f74785p;
                if (i13 > 1) {
                    c18615i1.m90107W(0);
                } else {
                    int iM90121j2 = c18615i1.m90121j();
                    cVar.f74822Z.mo72595g(this.f74785p, iM90121j2, 2);
                    iM90121j += iM90121j2;
                }
            }
            cVar.f74822Z.mo72593b(j10, i10, iM90121j, i12, cVar.f74834k);
        }
        this.f74747I = true;
    }

    /* JADX INFO: renamed from: q */
    public void m71448q(int i10) throws C17555d0 {
        m71425m();
        if (i10 == 160) {
            if (this.f74748J != 2) {
                return;
            }
            c cVar = this.f74769c.get(this.f74754P);
            cVar.m71464f();
            if (this.f74759U > 0 && "A_OPUS".equals(cVar.f74826c)) {
                this.f74785p.m90108X(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f74759U).array());
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.f74752N; i12++) {
                i11 += this.f74753O[i12];
            }
            int i13 = 0;
            while (i13 < this.f74752N) {
                long j10 = this.f74749K + ((long) ((cVar.f74829f * i13) / 1000));
                int i14 = this.f74756R;
                if (i13 == 0 && !this.f74758T) {
                    i14 |= 1;
                }
                int i15 = this.f74753O[i13];
                int i16 = i11 - i15;
                m71447p(cVar, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.f74748J = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) C18598a.m90020i(this.f74793x);
            String str = cVar2.f74826c;
            if (str == null) {
                throw C17555d0.m85644a("CodecId is missing in TrackEntry element", null);
            }
            if (m71419A(str)) {
                cVar2.m71467i(this.f74774e0, cVar2.f74827d);
                this.f74769c.put(cVar2.f74827d, cVar2);
            }
            this.f74793x = null;
            return;
        }
        if (i10 == 19899) {
            int i17 = this.f74795z;
            if (i17 != -1) {
                long j11 = this.f74739A;
                if (j11 != -1) {
                    if (i17 == 475249515) {
                        this.f74741C = j11;
                        return;
                    }
                    return;
                }
            }
            throw C17555d0.m85644a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            m71442h(i10);
            c cVar3 = this.f74793x;
            if (cVar3.f74832i) {
                if (cVar3.f74834k == null) {
                    throw C17555d0.m85644a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f74836m = new DrmInitData(new DrmInitData.SchemeData(C17562h.f89471a, "video/webm", this.f74793x.f74834k.f84319b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            m71442h(i10);
            c cVar4 = this.f74793x;
            if (cVar4.f74832i && cVar4.f74833j != null) {
                throw C17555d0.m85644a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f74789t == -9223372036854775807L) {
                this.f74789t = 1000000L;
            }
            long j12 = this.f74790u;
            if (j12 != -9223372036854775807L) {
                this.f74791v = m71432F(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f74769c.size() == 0) {
                throw C17555d0.m85644a("No valid tracks were found", null);
            }
            this.f74774e0.mo72500j();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f74794y) {
                this.f74774e0.mo72505u(m71446o(this.f74744F, this.f74745G));
                this.f74794y = true;
            }
            this.f74744F = null;
            this.f74745G = null;
        }
    }

    @Override // p472m3.InterfaceC15889p
    public final void release() {
    }

    /* JADX INFO: renamed from: s */
    public final int m71449s() {
        int i10 = this.f74761W;
        m71431E();
        return i10;
    }

    /* JADX INFO: renamed from: t */
    public void m71450t(int i10, double d10) throws C17555d0 {
        if (i10 == 181) {
            m71451v(i10).f74815S = (int) d10;
            return;
        }
        if (i10 == 17545) {
            this.f74790u = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                m71451v(i10).f74802F = (float) d10;
                break;
            case 21970:
                m71451v(i10).f74803G = (float) d10;
                break;
            case 21971:
                m71451v(i10).f74804H = (float) d10;
                break;
            case 21972:
                m71451v(i10).f74805I = (float) d10;
                break;
            case 21973:
                m71451v(i10).f74806J = (float) d10;
                break;
            case 21974:
                m71451v(i10).f74807K = (float) d10;
                break;
            case 21975:
                m71451v(i10).f74808L = (float) d10;
                break;
            case 21976:
                m71451v(i10).f74809M = (float) d10;
                break;
            case 21977:
                m71451v(i10).f74810N = (float) d10;
                break;
            case 21978:
                m71451v(i10).f74811O = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        m71451v(i10).f74844u = (float) d10;
                        break;
                    case 30324:
                        m71451v(i10).f74845v = (float) d10;
                        break;
                    case 30325:
                        m71451v(i10).f74846w = (float) d10;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: v */
    public c m71451v(int i10) throws C17555d0 {
        m71442h(i10);
        return this.f74793x;
    }

    /* JADX INFO: renamed from: w */
    public int m71452w(int i10) {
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
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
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

    /* JADX INFO: renamed from: x */
    public void m71453x(c cVar, InterfaceC15891q interfaceC15891q, int i10) throws IOException {
        if (cVar.f74831h != 1685485123 && cVar.f74831h != 1685480259) {
            interfaceC15891q.mo81224i(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.f74812P = bArr;
        interfaceC15891q.readFully(bArr, 0, i10);
    }

    /* JADX INFO: renamed from: y */
    public void m71454y(c cVar, int i10, InterfaceC15891q interfaceC15891q, int i11) throws IOException {
        if (i10 != 4 || !"V_VP9".equals(cVar.f74826c)) {
            interfaceC15891q.mo81224i(i11);
        } else {
            this.f74785p.m90107W(i11);
            interfaceC15891q.readFully(this.f74785p.m90119f(), 0, i11);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m71455z(int i10, long j10) throws C17555d0 {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw C17555d0.m85644a("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw C17555d0.m85644a("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case 131:
                m71451v(i10).f74828e = (int) j10;
                return;
            case 136:
                m71451v(i10).f74820X = j10 == 1;
                return;
            case 155:
                this.f74750L = m71432F(j10);
                return;
            case 159:
                m71451v(i10).f74813Q = (int) j10;
                return;
            case 176:
                m71451v(i10).f74837n = (int) j10;
                return;
            case 179:
                m71440f(i10);
                this.f74744F.m90462a(m71432F(j10));
                return;
            case 186:
                m71451v(i10).f74838o = (int) j10;
                return;
            case 215:
                m71451v(i10).f74827d = (int) j10;
                return;
            case 231:
                this.f74743E = m71432F(j10);
                return;
            case 238:
                this.f74757S = (int) j10;
                return;
            case Command.CMD_PHONE_NUMBER_PLAY_MODE /* 241 */:
                if (this.f74746H) {
                    return;
                }
                m71440f(i10);
                this.f74745G.m90462a(j10);
                this.f74746H = true;
                return;
            case 251:
                this.f74758T = true;
                return;
            case 16871:
                m71451v(i10).f74831h = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw C17555d0.m85644a("ContentCompAlgo " + j10 + " not supported", null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    throw C17555d0.m85644a("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw C17555d0.m85644a("EBMLReadVersion " + j10 + " not supported", null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw C17555d0.m85644a("ContentEncAlgo " + j10 + " not supported", null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw C17555d0.m85644a("AESSettingsCipherMode " + j10 + " not supported", null);
            case 21420:
                this.f74739A = j10 + this.f74788s;
                return;
            case 21432:
                int i11 = (int) j10;
                m71442h(i10);
                if (i11 == 0) {
                    this.f74793x.f74848y = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f74793x.f74848y = 2;
                    return;
                } else if (i11 == 3) {
                    this.f74793x.f74848y = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f74793x.f74848y = 3;
                    return;
                }
            case 21680:
                m71451v(i10).f74840q = (int) j10;
                return;
            case 21682:
                m71451v(i10).f74842s = (int) j10;
                return;
            case 21690:
                m71451v(i10).f74841r = (int) j10;
                return;
            case 21930:
                m71451v(i10).f74819W = j10 == 1;
                return;
            case 21938:
                m71442h(i10);
                c cVar = this.f74793x;
                cVar.f74849z = true;
                cVar.f74839p = (int) j10;
                return;
            case 21998:
                m71451v(i10).f74830g = (int) j10;
                return;
            case 22186:
                m71451v(i10).f74816T = j10;
                return;
            case 22203:
                m71451v(i10).f74817U = j10;
                return;
            case 25188:
                m71451v(i10).f74814R = (int) j10;
                return;
            case 30114:
                this.f74759U = j10;
                return;
            case 30321:
                m71442h(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f74793x.f74843t = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f74793x.f74843t = 1;
                    return;
                } else if (i12 == 2) {
                    this.f74793x.f74843t = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f74793x.f74843t = 3;
                    return;
                }
            case 2352003:
                m71451v(i10).f74829f = (int) j10;
                return;
            case 2807729:
                this.f74789t = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        m71442h(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f74793x.f74799C = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f74793x.f74799C = 1;
                            return;
                        }
                    case 21946:
                        m71442h(i10);
                        int iM85716l = C17564i.m85716l((int) j10);
                        if (iM85716l != -1) {
                            this.f74793x.f74798B = iM85716l;
                            return;
                        }
                        return;
                    case 21947:
                        m71442h(i10);
                        this.f74793x.f74849z = true;
                        int iM85715k = C17564i.m85715k((int) j10);
                        if (iM85715k != -1) {
                            this.f74793x.f74797A = iM85715k;
                            return;
                        }
                        return;
                    case 21948:
                        m71451v(i10).f74800D = (int) j10;
                        return;
                    case 21949:
                        m71451v(i10).f74801E = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    public C13268e(InterfaceC14753s.a aVar, int i10) {
        this(new C13264a(), i10, aVar);
    }
}
