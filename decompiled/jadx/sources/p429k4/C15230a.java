package p429k4;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.recyclerview.widget.C1167l;
import com.baidu.p055ar.face.algo.FAUEnum;
import com.jieli.jl_rcsp.constant.Command;
import com.qix.library.command.CommandCode;
import com.qix.library.sdk.BTConstants;
import com.qix.library.utils.OtaConstant;
import com.umeng.analytics.pro.C11880q;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.math.Primes;
import p405j4.AbstractC14751q;
import p405j4.C14747m;
import p405j4.C14750p;
import p405j4.InterfaceC14745k;
import p618s2.C18339a;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;

/* JADX INFO: renamed from: k4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C15230a extends AbstractC15234e {

    /* JADX INFO: renamed from: i */
    public final int f82278i;

    /* JADX INFO: renamed from: j */
    public final int f82279j;

    /* JADX INFO: renamed from: k */
    public final int f82280k;

    /* JADX INFO: renamed from: l */
    public final long f82281l;

    /* JADX INFO: renamed from: o */
    public List<C18339a> f82284o;

    /* JADX INFO: renamed from: p */
    public List<C18339a> f82285p;

    /* JADX INFO: renamed from: q */
    public int f82286q;

    /* JADX INFO: renamed from: r */
    public int f82287r;

    /* JADX INFO: renamed from: s */
    public boolean f82288s;

    /* JADX INFO: renamed from: t */
    public boolean f82289t;

    /* JADX INFO: renamed from: u */
    public byte f82290u;

    /* JADX INFO: renamed from: v */
    public byte f82291v;

    /* JADX INFO: renamed from: x */
    public boolean f82293x;

    /* JADX INFO: renamed from: y */
    public long f82294y;

    /* JADX INFO: renamed from: z */
    public static final int[] f82276z = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: A */
    public static final int[] f82269A = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: B */
    public static final int[] f82270B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: C */
    public static final int[] f82271C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 231, 247, 209, Command.CMD_PHONE_NUMBER_PLAY_MODE, 9632};

    /* JADX INFO: renamed from: D */
    public static final int[] f82272D = {174, 176, 189, 191, 8482, 162, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: E */
    public static final int[] f82273E = {Command.CMD_ADV_GET_INFO, 201, Primes.SMALL_FACTOR_LIMIT, 218, 220, 252, 8216, 161, 42, 39, C11880q.a.f67687D, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, FAUEnum.PR_TRACK_ERROR, FAUEnum.PR_TRACK_NO_RESULT, 239, 212, Command.CMD_GET_DEVICE_CONFIG_INFO, 249, 219, 171, 187};

    /* JADX INFO: renamed from: F */
    public static final int[] f82274F = {195, 227, FAUEnum.PR_TRACK_FAILED, 204, 236, 210, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, Command.CMD_GET_LOW_LATENCY_SETTINGS, 245, 123, 125, 92, 94, 95, 124, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, Command.CMD_GET_EXTERNAL_FLASH_MSG, 246, 223, Command.CMD_HEALTH_SETTING, Command.CMD_NFC_OPERATION, 9474, 197, 229, Command.CMD_SET_DEVICE_STORAGE, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: G */
    public static final boolean[] f82275G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: h */
    public final C18615i0 f82277h = new C18615i0();

    /* JADX INFO: renamed from: m */
    public final ArrayList<a> f82282m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    public a f82283n = new a(0, 4);

    /* JADX INFO: renamed from: w */
    public int f82292w = 0;

    /* JADX INFO: renamed from: k4.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final List<C21730a> f82295a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<SpannableString> f82296b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final StringBuilder f82297c = new StringBuilder();

        /* JADX INFO: renamed from: d */
        public int f82298d;

        /* JADX INFO: renamed from: e */
        public int f82299e;

        /* JADX INFO: renamed from: f */
        public int f82300f;

        /* JADX INFO: renamed from: g */
        public int f82301g;

        /* JADX INFO: renamed from: h */
        public int f82302h;

        /* JADX INFO: renamed from: k4.a$a$a, reason: collision with other inner class name */
        public static class C21730a {

            /* JADX INFO: renamed from: a */
            public final int f82303a;

            /* JADX INFO: renamed from: b */
            public final boolean f82304b;

            /* JADX INFO: renamed from: c */
            public int f82305c;

            public C21730a(int i10, boolean z10, int i11) {
                this.f82303a = i10;
                this.f82304b = z10;
                this.f82305c = i11;
            }
        }

        public a(int i10, int i11) {
            m78820j(i10);
            this.f82302h = i11;
        }

        /* JADX INFO: renamed from: n */
        public static void m78812n(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        /* JADX INFO: renamed from: o */
        public static void m78813o(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        /* JADX INFO: renamed from: q */
        public static void m78814q(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        /* JADX INFO: renamed from: e */
        public void m78815e(char c10) {
            if (this.f82297c.length() < 32) {
                this.f82297c.append(c10);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m78816f() {
            int length = this.f82297c.length();
            if (length > 0) {
                this.f82297c.delete(length - 1, length);
                for (int size = this.f82295a.size() - 1; size >= 0; size--) {
                    C21730a c21730a = this.f82295a.get(size);
                    int i10 = c21730a.f82305c;
                    if (i10 != length) {
                        return;
                    }
                    c21730a.f82305c = i10 - 1;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public C18339a m78817g(int i10) {
            float f10;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i11 = 0; i11 < this.f82296b.size(); i11++) {
                spannableStringBuilder.append((CharSequence) this.f82296b.get(i11));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m78818h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i12 = this.f82299e + this.f82300f;
            int length = (32 - i12) - spannableStringBuilder.length();
            int i13 = i12 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f82301g != 2 || (Math.abs(i13) >= 3 && length >= 0)) ? (this.f82301g != 2 || i13 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i12 = 32 - length;
                }
                f10 = ((i12 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i14 = this.f82298d;
            if (i14 > 7) {
                i14 -= 17;
            } else if (this.f82301g == 1) {
                i14 -= this.f82302h - 1;
            }
            return new C18339a.b().m89019o(spannableStringBuilder).m89020p(Layout.Alignment.ALIGN_NORMAL).m89012h(i14, 1).m89015k(f10).m89016l(i10).m89005a();
        }

        /* JADX INFO: renamed from: h */
        public final SpannableString m78818h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f82297c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f82295a.size()) {
                C21730a c21730a = this.f82295a.get(i14);
                boolean z11 = c21730a.f82304b;
                int i16 = c21730a.f82303a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = C15230a.f82270B[i16];
                    }
                    z10 = z12;
                }
                int i17 = c21730a.f82305c;
                i14++;
                if (i17 != (i14 < this.f82295a.size() ? this.f82295a.get(i14).f82305c : length)) {
                    if (i10 != -1 && !z11) {
                        m78814q(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        m78813o(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        m78812n(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                m78814q(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                m78813o(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                m78812n(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: i */
        public boolean m78819i() {
            return this.f82295a.isEmpty() && this.f82296b.isEmpty() && this.f82297c.length() == 0;
        }

        /* JADX INFO: renamed from: j */
        public void m78820j(int i10) {
            this.f82301g = i10;
            this.f82295a.clear();
            this.f82296b.clear();
            this.f82297c.setLength(0);
            this.f82298d = 15;
            this.f82299e = 0;
            this.f82300f = 0;
        }

        /* JADX INFO: renamed from: k */
        public void m78821k() {
            this.f82296b.add(m78818h());
            this.f82297c.setLength(0);
            this.f82295a.clear();
            int iMin = Math.min(this.f82302h, this.f82298d);
            while (this.f82296b.size() >= iMin) {
                this.f82296b.remove(0);
            }
        }

        /* JADX INFO: renamed from: l */
        public void m78822l(int i10) {
            this.f82301g = i10;
        }

        /* JADX INFO: renamed from: m */
        public void m78823m(int i10) {
            this.f82302h = i10;
        }

        /* JADX INFO: renamed from: p */
        public void m78824p(int i10, boolean z10) {
            this.f82295a.add(new C21730a(i10, z10, this.f82297c.length()));
        }
    }

    public C15230a(String str, int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            C18598a.m90012a(j10 >= OtaConstant.SCAN_TIMEOUT);
            this.f82281l = j10 * 1000;
        } else {
            this.f82281l = -9223372036854775807L;
        }
        this.f82278i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f82280k = 0;
            this.f82279j = 0;
        } else if (i10 == 2) {
            this.f82280k = 1;
            this.f82279j = 0;
        } else if (i10 == 3) {
            this.f82280k = 0;
            this.f82279j = 1;
        } else if (i10 != 4) {
            C18642w.m90344i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f82280k = 0;
            this.f82279j = 0;
        } else {
            this.f82280k = 1;
            this.f82279j = 1;
        }
        m78795O(0);
        m78794N();
        this.f82293x = true;
        this.f82294y = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m78774B(byte b10) {
        return (b10 & CommandCode.COMMAND_RET_CHATAI) == 0;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m78775C(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & CommandCode.COMMAND_RET_CHATAI) == 32;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m78776D(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m78777E(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m78778F(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & CommandCode.COMMAND_REQ_UPDATE) == 64;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m78779G(byte b10) {
        return (b10 & 240) == 16;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m78780I(byte b10) {
        return (b10 & 246) == 20;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m78781J(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m78782K(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m78783L(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    /* JADX INFO: renamed from: r */
    public static char m78785r(byte b10) {
        return (char) f82271C[(b10 & 127) - 32];
    }

    /* JADX INFO: renamed from: s */
    public static int m78786s(byte b10) {
        return (b10 >> 3) & 1;
    }

    /* JADX INFO: renamed from: u */
    public static char m78787u(byte b10) {
        return (char) f82273E[b10 & BTConstants.NOTIFY_TYPE_OTHER];
    }

    /* JADX INFO: renamed from: v */
    public static char m78788v(byte b10) {
        return (char) f82274F[b10 & BTConstants.NOTIFY_TYPE_OTHER];
    }

    /* JADX INFO: renamed from: w */
    public static char m78789w(byte b10, byte b11) {
        return (b10 & 1) == 0 ? m78787u(b11) : m78788v(b11);
    }

    /* JADX INFO: renamed from: x */
    public static char m78790x(byte b10) {
        return (char) f82272D[b10 & 15];
    }

    /* JADX INFO: renamed from: A */
    public final void m78791A(byte b10, byte b11) {
        int i10 = f82276z[b10 & 7];
        if ((b11 & CommandCode.COMMAND_SET_REAL_SYNCH) != 0) {
            i10++;
        }
        if (i10 != this.f82283n.f82298d) {
            if (this.f82286q != 1 && !this.f82283n.m78819i()) {
                a aVar = new a(this.f82286q, this.f82287r);
                this.f82283n = aVar;
                this.f82282m.add(aVar);
            }
            this.f82283n.f82298d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f82283n.m78824p(z10 ? 8 : i11, z11);
        if (z10) {
            this.f82283n.f82299e = f82269A[i11];
        }
    }

    /* JADX INFO: renamed from: H */
    public final boolean m78792H(boolean z10, byte b10, byte b11) {
        if (!z10 || !m78779G(b10)) {
            this.f82289t = false;
        } else {
            if (this.f82289t && this.f82290u == b10 && this.f82291v == b11) {
                this.f82289t = false;
                return true;
            }
            this.f82289t = true;
            this.f82290u = b10;
            this.f82291v = b11;
        }
        return false;
    }

    /* JADX INFO: renamed from: M */
    public final void m78793M(byte b10, byte b11) {
        if (m78783L(b10)) {
            this.f82293x = false;
            return;
        }
        if (m78780I(b10)) {
            if (b11 != 32 && b11 != 47) {
                switch (b11) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b11) {
                            case 42:
                            case 43:
                                this.f82293x = false;
                                break;
                        }
                        return;
                }
            }
            this.f82293x = true;
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m78794N() {
        this.f82283n.m78820j(this.f82286q);
        this.f82282m.clear();
        this.f82282m.add(this.f82283n);
    }

    /* JADX INFO: renamed from: O */
    public final void m78795O(int i10) {
        int i11 = this.f82286q;
        if (i11 == i10) {
            return;
        }
        this.f82286q = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f82282m.size(); i12++) {
                this.f82282m.get(i12).m78822l(i10);
            }
            return;
        }
        m78794N();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f82284o = Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m78796P(int i10) {
        this.f82287r = i10;
        this.f82283n.m78823m(i10);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m78797Q() {
        return (this.f82281l == -9223372036854775807L || this.f82294y == -9223372036854775807L || m78866l() - this.f82294y < this.f82281l) ? false : true;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m78798R(byte b10) {
        if (m78774B(b10)) {
            this.f82292w = m78786s(b10);
        }
        return this.f82292w == this.f82280k;
    }

    @Override // p429k4.AbstractC15234e, p405j4.InterfaceC14746l
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo76478b(long j10) {
        super.mo76478b(j10);
    }

    @Override // p429k4.AbstractC15234e, p692w2.InterfaceC19650d
    public void flush() {
        super.flush();
        this.f82284o = null;
        this.f82285p = null;
        m78795O(0);
        m78796P(4);
        m78794N();
        this.f82288s = false;
        this.f82289t = false;
        this.f82290u = (byte) 0;
        this.f82291v = (byte) 0;
        this.f82292w = 0;
        this.f82293x = true;
        this.f82294y = -9223372036854775807L;
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: g */
    public InterfaceC14745k mo78799g() {
        List<C18339a> list = this.f82284o;
        this.f82285p = list;
        return new C15235f((List) C18598a.m90016e(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: h */
    public void mo78800h(C14750p c14750p) {
        boolean z10;
        ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(c14750p.f98245d);
        this.f82277h.m90109Y(byteBuffer.array(), byteBuffer.limit());
        boolean z11 = false;
        while (true) {
            int iM90111a = this.f82277h.m90111a();
            int i10 = this.f82278i;
            if (iM90111a < i10) {
                break;
            }
            int iM90096L = i10 == 2 ? -4 : this.f82277h.m90096L();
            int iM90096L2 = this.f82277h.m90096L();
            int iM90096L3 = this.f82277h.m90096L();
            if ((iM90096L & 2) == 0 && (iM90096L & 1) == this.f82279j) {
                byte b10 = (byte) (iM90096L2 & 127);
                byte b11 = (byte) (iM90096L3 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f82288s;
                    if ((iM90096L & 4) == 4) {
                        boolean[] zArr = f82275G;
                        if (zArr[iM90096L2] && zArr[iM90096L3]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f82288s = z10;
                    if (!m78792H(z10, b10, b11)) {
                        if (this.f82288s) {
                            m78793M(b10, b11);
                            if (this.f82293x && m78798R(b10)) {
                                if (!m78774B(b10)) {
                                    this.f82283n.m78815e(m78785r(b10));
                                    if ((b11 & CommandCode.COMMAND_RET_CHATAI) != 0) {
                                        this.f82283n.m78815e(m78785r(b11));
                                    }
                                } else if (m78781J(b10, b11)) {
                                    this.f82283n.m78815e(m78790x(b11));
                                } else if (m78775C(b10, b11)) {
                                    this.f82283n.m78816f();
                                    this.f82283n.m78815e(m78789w(b10, b11));
                                } else if (m78776D(b10, b11)) {
                                    m78806y(b11);
                                } else if (m78778F(b10, b11)) {
                                    m78791A(b10, b11);
                                } else if (m78782K(b10, b11)) {
                                    this.f82283n.f82300f = b11 + CommandCode.COMMAND_RET_CHATAI;
                                } else if (m78777E(b10, b11)) {
                                    m78807z(b11);
                                }
                                z11 = true;
                            }
                        } else if (z12) {
                            m78794N();
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            int i11 = this.f82286q;
            if (i11 == 1 || i11 == 3) {
                this.f82284o = m78805t();
                this.f82294y = m78866l();
            }
        }
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ C14750p mo78863d() throws C14747m {
        return super.mo78863d();
    }

    @Override // p429k4.AbstractC15234e, p692w2.InterfaceC19650d, p041c3.InterfaceC2102b
    /* JADX INFO: renamed from: j */
    public AbstractC14751q mo9033a() throws C14747m {
        AbstractC14751q abstractC14751qM78865k;
        AbstractC14751q abstractC14751qMo9033a = super.mo9033a();
        if (abstractC14751qMo9033a != null) {
            return abstractC14751qMo9033a;
        }
        if (!m78797Q() || (abstractC14751qM78865k = m78865k()) == null) {
            return null;
        }
        this.f82284o = Collections.EMPTY_LIST;
        this.f82294y = -9223372036854775807L;
        abstractC14751qM78865k.m76490t(m78866l(), mo78799g(), Long.MAX_VALUE);
        return abstractC14751qM78865k;
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: m */
    public boolean mo78803m() {
        return this.f82284o != this.f82285p;
    }

    @Override // p429k4.AbstractC15234e
    /* JADX INFO: renamed from: n */
    public /* bridge */ /* synthetic */ void mo78862c(C14750p c14750p) throws C14747m {
        super.mo78862c(c14750p);
    }

    @Override // p429k4.AbstractC15234e, p692w2.InterfaceC19650d
    public void release() {
    }

    /* JADX INFO: renamed from: t */
    public final List<C18339a> m78805t() {
        int size = this.f82282m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            C18339a c18339aM78817g = this.f82282m.get(i10).m78817g(Integer.MIN_VALUE);
            arrayList.add(c18339aM78817g);
            if (c18339aM78817g != null) {
                iMin = Math.min(iMin, c18339aM78817g.f93622i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            C18339a c18339a = (C18339a) arrayList.get(i11);
            if (c18339a != null) {
                if (c18339a.f93622i != iMin) {
                    c18339a = (C18339a) C18598a.m90016e(this.f82282m.get(i11).m78817g(iMin));
                }
                arrayList2.add(c18339a);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: y */
    public final void m78806y(byte b10) {
        this.f82283n.m78815e(' ');
        this.f82283n.m78824p((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    /* JADX INFO: renamed from: z */
    public final void m78807z(byte b10) {
        if (b10 == 32) {
            m78795O(2);
            return;
        }
        if (b10 == 41) {
            m78795O(3);
            return;
        }
        switch (b10) {
            case 37:
                m78795O(1);
                m78796P(2);
                break;
            case 38:
                m78795O(1);
                m78796P(3);
                break;
            case 39:
                m78795O(1);
                m78796P(4);
                break;
            default:
                int i10 = this.f82286q;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f82284o = Collections.EMPTY_LIST;
                                if (i10 == 1 || i10 == 3) {
                                    m78794N();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f82283n.m78819i()) {
                                    this.f82283n.m78821k();
                                    break;
                                }
                                break;
                            case 46:
                                m78794N();
                                break;
                            case 47:
                                this.f82284o = m78805t();
                                m78794N();
                                break;
                        }
                    } else {
                        this.f82283n.m78816f();
                        break;
                    }
                }
                break;
        }
    }
}
