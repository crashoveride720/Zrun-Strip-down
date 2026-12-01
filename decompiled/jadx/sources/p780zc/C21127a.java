package p780zc;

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
import com.umeng.analytics.pro.C11880q;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.p524ws.WebSocketProtocol;
import org.bouncycastle.math.Primes;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15710s;
import p755yc.AbstractC20618k;
import p755yc.C20609b;
import p755yc.C20615h;
import p755yc.C20617j;
import p755yc.InterfaceC20613f;

/* JADX INFO: renamed from: zc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C21127a extends AbstractC21131e {

    /* JADX INFO: renamed from: h */
    public final int f102673h;

    /* JADX INFO: renamed from: i */
    public final int f102674i;

    /* JADX INFO: renamed from: j */
    public final int f102675j;

    /* JADX INFO: renamed from: k */
    public final long f102676k;

    /* JADX INFO: renamed from: n */
    public List<C20609b> f102679n;

    /* JADX INFO: renamed from: o */
    public List<C20609b> f102680o;

    /* JADX INFO: renamed from: p */
    public int f102681p;

    /* JADX INFO: renamed from: q */
    public int f102682q;

    /* JADX INFO: renamed from: r */
    public boolean f102683r;

    /* JADX INFO: renamed from: s */
    public boolean f102684s;

    /* JADX INFO: renamed from: t */
    public byte f102685t;

    /* JADX INFO: renamed from: u */
    public byte f102686u;

    /* JADX INFO: renamed from: w */
    public boolean f102688w;

    /* JADX INFO: renamed from: x */
    public long f102689x;

    /* JADX INFO: renamed from: y */
    public static final int[] f102670y = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: z */
    public static final int[] f102671z = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: A */
    public static final int[] f102664A = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: B */
    public static final int[] f102665B = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, UMErrorCode.E_UM_BE_EMPTY_URL_PATH, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, 231, 247, 209, Command.CMD_PHONE_NUMBER_PLAY_MODE, 9632};

    /* JADX INFO: renamed from: C */
    public static final int[] f102666C = {174, 176, 189, 191, 8482, 162, Command.CMD_DEVICE_PUSH_SENSOR_LOG_TO_APP, 9834, 224, 32, 232, 226, 234, 238, 244, 251};

    /* JADX INFO: renamed from: D */
    public static final int[] f102667D = {Command.CMD_ADV_GET_INFO, 201, Primes.SMALL_FACTOR_LIMIT, 218, 220, 252, 8216, 161, 42, 39, C11880q.a.f67687D, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, FAUEnum.PR_TRACK_ERROR, FAUEnum.PR_TRACK_NO_RESULT, 239, 212, Command.CMD_GET_DEVICE_CONFIG_INFO, 249, 219, 171, 187};

    /* JADX INFO: renamed from: E */
    public static final int[] f102668E = {195, 227, FAUEnum.PR_TRACK_FAILED, 204, 236, 210, Command.CMD_NOTIFY_FILE_STRUCTURE_CHANGE, Command.CMD_GET_LOW_LATENCY_SETTINGS, 245, 123, 125, 92, 94, 95, 124, WebSocketProtocol.PAYLOAD_SHORT, 196, 228, Command.CMD_GET_EXTERNAL_FLASH_MSG, 246, 223, Command.CMD_HEALTH_SETTING, Command.CMD_NFC_OPERATION, 9474, 197, 229, Command.CMD_SET_DEVICE_STORAGE, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: F */
    public static final boolean[] f102669F = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: g */
    public final C15681b0 f102672g = new C15681b0();

    /* JADX INFO: renamed from: l */
    public final ArrayList<a> f102677l = new ArrayList<>();

    /* JADX INFO: renamed from: m */
    public a f102678m = new a(0, 4);

    /* JADX INFO: renamed from: v */
    public int f102687v = 0;

    /* JADX INFO: renamed from: zc.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final List<C21798a> f102690a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final List<SpannableString> f102691b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final StringBuilder f102692c = new StringBuilder();

        /* JADX INFO: renamed from: d */
        public int f102693d;

        /* JADX INFO: renamed from: e */
        public int f102694e;

        /* JADX INFO: renamed from: f */
        public int f102695f;

        /* JADX INFO: renamed from: g */
        public int f102696g;

        /* JADX INFO: renamed from: h */
        public int f102697h;

        /* JADX INFO: renamed from: zc.a$a$a, reason: collision with other inner class name */
        public static class C21798a {

            /* JADX INFO: renamed from: a */
            public final int f102698a;

            /* JADX INFO: renamed from: b */
            public final boolean f102699b;

            /* JADX INFO: renamed from: c */
            public int f102700c;

            public C21798a(int i10, boolean z10, int i11) {
                this.f102698a = i10;
                this.f102699b = z10;
                this.f102700c = i11;
            }
        }

        public a(int i10, int i11) {
            m98728j(i10);
            this.f102697h = i11;
        }

        /* JADX INFO: renamed from: n */
        public static void m98720n(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12) {
            if (i12 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i10, i11, 33);
        }

        /* JADX INFO: renamed from: o */
        public static void m98721o(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i10, i11, 33);
        }

        /* JADX INFO: renamed from: q */
        public static void m98722q(SpannableStringBuilder spannableStringBuilder, int i10, int i11) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i11, 33);
        }

        /* JADX INFO: renamed from: e */
        public void m98723e(char c10) {
            if (this.f102692c.length() < 32) {
                this.f102692c.append(c10);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m98724f() {
            int length = this.f102692c.length();
            if (length > 0) {
                this.f102692c.delete(length - 1, length);
                for (int size = this.f102690a.size() - 1; size >= 0; size--) {
                    C21798a c21798a = this.f102690a.get(size);
                    int i10 = c21798a.f102700c;
                    if (i10 != length) {
                        return;
                    }
                    c21798a.f102700c = i10 - 1;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public C20609b m98725g(int i10) {
            float f10;
            int i11 = this.f102694e + this.f102695f;
            int i12 = 32 - i11;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i13 = 0; i13 < this.f102691b.size(); i13++) {
                spannableStringBuilder.append(C15703m0.m80600M0(this.f102691b.get(i13), i12));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(C15703m0.m80600M0(m98726h(), i12));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i12 - spannableStringBuilder.length();
            int i14 = i11 - length;
            if (i10 == Integer.MIN_VALUE) {
                i10 = (this.f102696g != 2 || (Math.abs(i14) >= 3 && length >= 0)) ? (this.f102696g != 2 || i14 <= 0) ? 0 : 2 : 1;
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    i11 = 32 - length;
                }
                f10 = ((i11 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f10 = 0.5f;
            }
            int i15 = this.f102693d;
            if (i15 > 7) {
                i15 -= 17;
            } else if (this.f102696g == 1) {
                i15 -= this.f102697h - 1;
            }
            return new C20609b.b().m97174o(spannableStringBuilder).m97175p(Layout.Alignment.ALIGN_NORMAL).m97167h(i15, 1).m97170k(f10).m97171l(i10).m97160a();
        }

        /* JADX INFO: renamed from: h */
        public final SpannableString m98726h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f102692c);
            int length = spannableStringBuilder.length();
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = 0;
            int i15 = 0;
            boolean z10 = false;
            while (i14 < this.f102690a.size()) {
                C21798a c21798a = this.f102690a.get(i14);
                boolean z11 = c21798a.f102699b;
                int i16 = c21798a.f102698a;
                if (i16 != 8) {
                    boolean z12 = i16 == 7;
                    if (i16 != 7) {
                        i13 = C21127a.f102664A[i16];
                    }
                    z10 = z12;
                }
                int i17 = c21798a.f102700c;
                i14++;
                if (i17 != (i14 < this.f102690a.size() ? this.f102690a.get(i14).f102700c : length)) {
                    if (i10 != -1 && !z11) {
                        m98722q(spannableStringBuilder, i10, i17);
                        i10 = -1;
                    } else if (i10 == -1 && z11) {
                        i10 = i17;
                    }
                    if (i11 != -1 && !z10) {
                        m98721o(spannableStringBuilder, i11, i17);
                        i11 = -1;
                    } else if (i11 == -1 && z10) {
                        i11 = i17;
                    }
                    if (i13 != i12) {
                        m98720n(spannableStringBuilder, i15, i17, i12);
                        i12 = i13;
                        i15 = i17;
                    }
                }
            }
            if (i10 != -1 && i10 != length) {
                m98722q(spannableStringBuilder, i10, length);
            }
            if (i11 != -1 && i11 != length) {
                m98721o(spannableStringBuilder, i11, length);
            }
            if (i15 != length) {
                m98720n(spannableStringBuilder, i15, length, i12);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: i */
        public boolean m98727i() {
            return this.f102690a.isEmpty() && this.f102691b.isEmpty() && this.f102692c.length() == 0;
        }

        /* JADX INFO: renamed from: j */
        public void m98728j(int i10) {
            this.f102696g = i10;
            this.f102690a.clear();
            this.f102691b.clear();
            this.f102692c.setLength(0);
            this.f102693d = 15;
            this.f102694e = 0;
            this.f102695f = 0;
        }

        /* JADX INFO: renamed from: k */
        public void m98729k() {
            this.f102691b.add(m98726h());
            this.f102692c.setLength(0);
            this.f102690a.clear();
            int iMin = Math.min(this.f102697h, this.f102693d);
            while (this.f102691b.size() >= iMin) {
                this.f102691b.remove(0);
            }
        }

        /* JADX INFO: renamed from: l */
        public void m98730l(int i10) {
            this.f102696g = i10;
        }

        /* JADX INFO: renamed from: m */
        public void m98731m(int i10) {
            this.f102697h = i10;
        }

        /* JADX INFO: renamed from: p */
        public void m98732p(int i10, boolean z10) {
            this.f102690a.add(new C21798a(i10, z10, this.f102692c.length()));
        }
    }

    public C21127a(String str, int i10, long j10) {
        this.f102676k = j10 > 0 ? j10 * 1000 : -9223372036854775807L;
        this.f102673h = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i10 == 1) {
            this.f102675j = 0;
            this.f102674i = 0;
        } else if (i10 == 2) {
            this.f102675j = 1;
            this.f102674i = 0;
        } else if (i10 == 3) {
            this.f102675j = 0;
            this.f102674i = 1;
        } else if (i10 != 4) {
            C15710s.m80717i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f102675j = 0;
            this.f102674i = 0;
        } else {
            this.f102675j = 1;
            this.f102674i = 1;
        }
        m98702M(0);
        m98701L();
        this.f102688w = true;
        this.f102689x = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: A */
    public static boolean m98682A(byte b10, byte b11) {
        return (b10 & 246) == 18 && (b11 & CommandCode.COMMAND_RET_CHATAI) == 32;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m98683B(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m98684C(byte b10, byte b11) {
        return (b10 & 246) == 20 && (b11 & 240) == 32;
    }

    /* JADX INFO: renamed from: D */
    public static boolean m98685D(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & CommandCode.COMMAND_REQ_UPDATE) == 64;
    }

    /* JADX INFO: renamed from: E */
    public static boolean m98686E(byte b10) {
        return (b10 & 240) == 16;
    }

    /* JADX INFO: renamed from: G */
    public static boolean m98687G(byte b10) {
        return (b10 & 247) == 20;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m98688H(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 48;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m98689I(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    /* JADX INFO: renamed from: J */
    public static boolean m98690J(byte b10) {
        return 1 <= b10 && b10 <= 15;
    }

    /* JADX INFO: renamed from: p */
    public static char m98692p(byte b10) {
        return (char) f102665B[(b10 & 127) - 32];
    }

    /* JADX INFO: renamed from: q */
    public static int m98693q(byte b10) {
        return (b10 >> 3) & 1;
    }

    /* JADX INFO: renamed from: s */
    public static char m98694s(byte b10) {
        return (char) f102667D[b10 & BTConstants.NOTIFY_TYPE_OTHER];
    }

    /* JADX INFO: renamed from: t */
    public static char m98695t(byte b10) {
        return (char) f102668E[b10 & BTConstants.NOTIFY_TYPE_OTHER];
    }

    /* JADX INFO: renamed from: u */
    public static char m98696u(byte b10, byte b11) {
        return (b10 & 1) == 0 ? m98694s(b11) : m98695t(b11);
    }

    /* JADX INFO: renamed from: v */
    public static char m98697v(byte b10) {
        return (char) f102666C[b10 & 15];
    }

    /* JADX INFO: renamed from: z */
    public static boolean m98698z(byte b10) {
        return (b10 & CommandCode.COMMAND_RET_CHATAI) == 0;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m98699F(boolean z10, byte b10, byte b11) {
        if (!z10 || !m98686E(b10)) {
            this.f102684s = false;
        } else {
            if (this.f102684s && this.f102685t == b10 && this.f102686u == b11) {
                this.f102684s = false;
                return true;
            }
            this.f102684s = true;
            this.f102685t = b10;
            this.f102686u = b11;
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    public final void m98700K(byte b10, byte b11) {
        if (m98690J(b10)) {
            this.f102688w = false;
            return;
        }
        if (m98687G(b10)) {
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
                                this.f102688w = false;
                                break;
                        }
                        return;
                }
            }
            this.f102688w = true;
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m98701L() {
        this.f102678m.m98728j(this.f102681p);
        this.f102677l.clear();
        this.f102677l.add(this.f102678m);
    }

    /* JADX INFO: renamed from: M */
    public final void m98702M(int i10) {
        int i11 = this.f102681p;
        if (i11 == i10) {
            return;
        }
        this.f102681p = i10;
        if (i10 == 3) {
            for (int i12 = 0; i12 < this.f102677l.size(); i12++) {
                this.f102677l.get(i12).m98730l(i10);
            }
            return;
        }
        m98701L();
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.f102679n = Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m98703N(int i10) {
        this.f102682q = i10;
        this.f102678m.m98731m(i10);
    }

    /* JADX INFO: renamed from: O */
    public final boolean m98704O() {
        return (this.f102676k == -9223372036854775807L || this.f102689x == -9223372036854775807L || m98770j() - this.f102689x < this.f102676k) ? false : true;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m98705P(byte b10) {
        if (m98698z(b10)) {
            this.f102687v = m98693q(b10);
        }
        return this.f102687v == this.f102675j;
    }

    @Override // p780zc.AbstractC21131e, p755yc.InterfaceC20614g
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo97182b(long j10) {
        super.mo97182b(j10);
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: e */
    public InterfaceC20613f mo98706e() {
        List<C20609b> list = this.f102679n;
        this.f102680o = list;
        return new C21132f((List) C15678a.m80393e(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0064  */
    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: f */
    public void mo98707f(C20617j c20617j) {
        boolean z10;
        ByteBuffer byteBuffer = (ByteBuffer) C15678a.m80393e(c20617j.f98371c);
        this.f102672g.m80432N(byteBuffer.array(), byteBuffer.limit());
        boolean z11 = false;
        while (true) {
            int iM80436a = this.f102672g.m80436a();
            int i10 = this.f102673h;
            if (iM80436a < i10) {
                break;
            }
            byte bM80422D = i10 == 2 ? (byte) -4 : (byte) this.f102672g.m80422D();
            int iM80422D = this.f102672g.m80422D();
            int iM80422D2 = this.f102672g.m80422D();
            if ((bM80422D & 2) == 0 && (bM80422D & 1) == this.f102674i) {
                byte b10 = (byte) (iM80422D & 127);
                byte b11 = (byte) (iM80422D2 & 127);
                if (b10 != 0 || b11 != 0) {
                    boolean z12 = this.f102683r;
                    if ((bM80422D & 4) == 4) {
                        boolean[] zArr = f102669F;
                        if (zArr[iM80422D] && zArr[iM80422D2]) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    this.f102683r = z10;
                    if (!m98699F(z10, b10, b11)) {
                        if (this.f102683r) {
                            m98700K(b10, b11);
                            if (this.f102688w && m98705P(b10)) {
                                if (!m98698z(b10)) {
                                    this.f102678m.m98723e(m98692p(b10));
                                    if ((b11 & CommandCode.COMMAND_RET_CHATAI) != 0) {
                                        this.f102678m.m98723e(m98692p(b11));
                                    }
                                } else if (m98688H(b10, b11)) {
                                    this.f102678m.m98723e(m98697v(b11));
                                } else if (m98682A(b10, b11)) {
                                    this.f102678m.m98724f();
                                    this.f102678m.m98723e(m98696u(b10, b11));
                                } else if (m98683B(b10, b11)) {
                                    m98713w(b11);
                                } else if (m98685D(b10, b11)) {
                                    m98715y(b10, b11);
                                } else if (m98689I(b10, b11)) {
                                    this.f102678m.f102695f = b11 + CommandCode.COMMAND_RET_CHATAI;
                                } else if (m98684C(b10, b11)) {
                                    m98714x(b11);
                                }
                                z11 = true;
                            }
                        } else if (z12) {
                            m98701L();
                            z11 = true;
                        }
                    }
                }
            }
        }
        if (z11) {
            int i11 = this.f102681p;
            if (i11 == 1 || i11 == 3) {
                this.f102679n = m98712r();
                this.f102689x = m98770j();
            }
        }
    }

    @Override // p780zc.AbstractC21131e, p701wb.InterfaceC19689d
    public void flush() {
        super.flush();
        this.f102679n = null;
        this.f102680o = null;
        m98702M(0);
        m98703N(4);
        m98701L();
        this.f102683r = false;
        this.f102684s = false;
        this.f102685t = (byte) 0;
        this.f102686u = (byte) 0;
        this.f102687v = 0;
        this.f102688w = true;
        this.f102689x = -9223372036854775807L;
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: g */
    public /* bridge */ /* synthetic */ C20617j mo94184d() throws C20615h {
        return super.mo94184d();
    }

    @Override // p780zc.AbstractC21131e, p701wb.InterfaceC19689d
    /* JADX INFO: renamed from: h */
    public AbstractC20618k mo94182a() throws C20615h {
        AbstractC20618k abstractC20618kM98769i;
        AbstractC20618k abstractC20618kMo94182a = super.mo94182a();
        if (abstractC20618kMo94182a != null) {
            return abstractC20618kMo94182a;
        }
        if (!m98704O() || (abstractC20618kM98769i = m98769i()) == null) {
            return null;
        }
        this.f102679n = Collections.EMPTY_LIST;
        this.f102689x = -9223372036854775807L;
        abstractC20618kM98769i.m97193s(m98770j(), mo98706e(), Long.MAX_VALUE);
        return abstractC20618kM98769i;
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: k */
    public boolean mo98710k() {
        return this.f102679n != this.f102680o;
    }

    @Override // p780zc.AbstractC21131e
    /* JADX INFO: renamed from: l */
    public /* bridge */ /* synthetic */ void mo94183c(C20617j c20617j) throws C20615h {
        super.mo94183c(c20617j);
    }

    /* JADX INFO: renamed from: r */
    public final List<C20609b> m98712r() {
        int size = this.f102677l.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i10 = 0; i10 < size; i10++) {
            C20609b c20609bM98725g = this.f102677l.get(i10).m98725g(Integer.MIN_VALUE);
            arrayList.add(c20609bM98725g);
            if (c20609bM98725g != null) {
                iMin = Math.min(iMin, c20609bM98725g.f101398i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            C20609b c20609b = (C20609b) arrayList.get(i11);
            if (c20609b != null) {
                if (c20609b.f101398i != iMin) {
                    c20609b = (C20609b) C15678a.m80393e(this.f102677l.get(i11).m98725g(iMin));
                }
                arrayList2.add(c20609b);
            }
        }
        return arrayList2;
    }

    @Override // p780zc.AbstractC21131e, p701wb.InterfaceC19689d
    public void release() {
    }

    /* JADX INFO: renamed from: w */
    public final void m98713w(byte b10) {
        this.f102678m.m98723e(' ');
        this.f102678m.m98732p((b10 >> 1) & 7, (b10 & 1) == 1);
    }

    /* JADX INFO: renamed from: x */
    public final void m98714x(byte b10) {
        if (b10 == 32) {
            m98702M(2);
            return;
        }
        if (b10 == 41) {
            m98702M(3);
            return;
        }
        switch (b10) {
            case 37:
                m98702M(1);
                m98703N(2);
                break;
            case 38:
                m98702M(1);
                m98703N(3);
                break;
            case 39:
                m98702M(1);
                m98703N(4);
                break;
            default:
                int i10 = this.f102681p;
                if (i10 != 0) {
                    if (b10 != 33) {
                        switch (b10) {
                            case 44:
                                this.f102679n = Collections.EMPTY_LIST;
                                if (i10 == 1 || i10 == 3) {
                                    m98701L();
                                }
                                break;
                            case 45:
                                if (i10 == 1 && !this.f102678m.m98727i()) {
                                    this.f102678m.m98729k();
                                    break;
                                }
                                break;
                            case 46:
                                m98701L();
                                break;
                            case 47:
                                this.f102679n = m98712r();
                                m98701L();
                                break;
                        }
                    } else {
                        this.f102678m.m98724f();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m98715y(byte b10, byte b11) {
        int i10 = f102670y[b10 & 7];
        if ((b11 & CommandCode.COMMAND_SET_REAL_SYNCH) != 0) {
            i10++;
        }
        if (i10 != this.f102678m.f102693d) {
            if (this.f102681p != 1 && !this.f102678m.m98727i()) {
                a aVar = new a(this.f102681p, this.f102682q);
                this.f102678m = aVar;
                this.f102677l.add(aVar);
            }
            this.f102678m.f102693d = i10;
        }
        boolean z10 = (b11 & 16) == 16;
        boolean z11 = (b11 & 1) == 1;
        int i11 = (b11 >> 1) & 7;
        this.f102678m.m98732p(z10 ? 8 : i11, z11);
        if (z10) {
            this.f102678m.f102694e = f102671z[i11];
        }
    }
}
