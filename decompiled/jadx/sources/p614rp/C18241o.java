package p614rp;

import com.qix.library.command.CommandCode;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.C15509j;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import p490n6.C16412h0;
import p627sp.C18528b;
import p627sp.C18529c;
import p687vo.C19606c0;
import p765yn.C20792l;
import ro.C18203d;

/* JADX INFO: renamed from: rp.o */
/* JADX INFO: loaded from: classes5.dex */
public class C18241o implements Serializable, Comparable<C18241o> {

    /* JADX INFO: renamed from: d */
    public static final a f93358d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final C18241o f93359e = new C18241o(new byte[0]);

    /* JADX INFO: renamed from: a */
    public final byte[] f93360a;

    /* JADX INFO: renamed from: b */
    public transient int f93361b;

    /* JADX INFO: renamed from: c */
    public transient String f93362c;

    public C18241o(byte[] bArr) {
        bArr.getClass();
        this.f93360a = bArr;
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ C18241o m88709I(C18241o c18241o, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: substring");
            return null;
        }
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = C18209b.m88520c();
        }
        return c18241o.mo88721H(i10, i11);
    }

    /* JADX INFO: renamed from: d */
    public static final C18241o m88710d(String str) {
        return f93358d.m88748d(str);
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ int m88711r(C18241o c18241o, C18241o c18241o2, int i10, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: indexOf");
            return 0;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return c18241o.m88736o(c18241o2, i10);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ int m88712w(C18241o c18241o, C18241o c18241o2, int i10, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: lastIndexOf");
            return 0;
        }
        if ((i11 & 2) != 0) {
            i10 = C18209b.m88520c();
        }
        return c18241o.m88740u(c18241o2, i10);
    }

    /* JADX INFO: renamed from: y */
    public static final C18241o m88713y(byte[] bArr, int i10, int i11) {
        return f93358d.m88749e(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: A */
    public boolean mo88714A(int i10, byte[] bArr, int i11, int i12) {
        bArr.getClass();
        return i10 >= 0 && i10 <= m88731g().length - i12 && i11 >= 0 && i11 <= bArr.length - i12 && C18209b.m88518a(m88731g(), i10, bArr, i11, i12);
    }

    /* JADX INFO: renamed from: B */
    public final void m88715B(int i10) {
        this.f93361b = i10;
    }

    /* JADX INFO: renamed from: C */
    public final void m88716C(String str) {
        this.f93362c = str;
    }

    /* JADX INFO: renamed from: D */
    public final C18241o m88717D() {
        return mo88728c(McElieceCCA2KeyGenParameterSpec.SHA1);
    }

    /* JADX INFO: renamed from: E */
    public final C18241o m88718E() {
        return mo88728c("SHA-256");
    }

    /* JADX INFO: renamed from: F */
    public final int m88719F() {
        return mo88733l();
    }

    /* JADX INFO: renamed from: G */
    public final boolean m88720G(C18241o c18241o) {
        c18241o.getClass();
        return mo88743z(0, c18241o, 0, c18241o.m88719F());
    }

    /* JADX INFO: renamed from: H */
    public C18241o mo88721H(int i10, int i11) {
        int iM88522e = C18209b.m88522e(this, i11);
        if (i10 < 0) {
            C16412h0.m82600a("beginIndex < 0");
            return null;
        }
        if (iM88522e > m88731g().length) {
            C18239n.m88708a("endIndex > length(", m88731g().length, 41);
            return null;
        }
        if (iM88522e - i10 >= 0) {
            return (i10 == 0 && iM88522e == m88731g().length) ? this : new C18241o(C20792l.m97624k(m88731g(), i10, iM88522e));
        }
        C16412h0.m82600a("endIndex < beginIndex");
        return null;
    }

    /* JADX INFO: renamed from: J */
    public C18241o mo88722J() {
        for (int i10 = 0; i10 < m88731g().length; i10++) {
            byte b10 = m88731g()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrM88731g = m88731g();
                byte[] bArrCopyOf = Arrays.copyOf(bArrM88731g, bArrM88731g.length);
                bArrCopyOf[i10] = (byte) (b10 + CommandCode.COMMAND_SET_REAL_SYNCH);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + CommandCode.COMMAND_SET_REAL_SYNCH);
                    }
                }
                return new C18241o(bArrCopyOf);
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: K */
    public byte[] mo88723K() {
        byte[] bArrM88731g = m88731g();
        return Arrays.copyOf(bArrM88731g, bArrM88731g.length);
    }

    /* JADX INFO: renamed from: L */
    public String m88724L() {
        String strM88734m = m88734m();
        if (strM88734m != null) {
            return strM88734m;
        }
        String strM88593c = C18226g1.m88593c(mo88738s());
        m88716C(strM88593c);
        return strM88593c;
    }

    /* JADX INFO: renamed from: M */
    public void mo88725M(C18231j c18231j, int i10, int i11) {
        c18231j.getClass();
        C18528b.m89846c(this, c18231j, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public String mo88726a() {
        return C18206a.m88513c(m88731g(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C18241o c18241o) {
        c18241o.getClass();
        int iM88719F = m88719F();
        int iM88719F2 = c18241o.m88719F();
        int iMin = Math.min(iM88719F, iM88719F2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iM88730f = m88730f(i10) & 255;
            int iM88730f2 = c18241o.m88730f(i10) & 255;
            if (iM88730f != iM88730f2) {
                return iM88730f < iM88730f2 ? -1 : 1;
            }
        }
        if (iM88719F == iM88719F2) {
            return 0;
        }
        return iM88719F < iM88719F2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: c */
    public C18241o mo88728c(String str) throws NoSuchAlgorithmException {
        str.getClass();
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f93360a, 0, m88719F());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new C18241o(bArrDigest);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m88729e(C18241o c18241o) {
        c18241o.getClass();
        return mo88743z(m88719F() - c18241o.m88719F(), c18241o, 0, c18241o.m88719F());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C18241o) {
            C18241o c18241o = (C18241o) obj;
            if (c18241o.m88719F() == m88731g().length && c18241o.mo88714A(0, m88731g(), 0, m88731g().length)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final byte m88730f(int i10) {
        return mo88739t(i10);
    }

    /* JADX INFO: renamed from: g */
    public final byte[] m88731g() {
        return this.f93360a;
    }

    /* JADX INFO: renamed from: h */
    public final int m88732h() {
        return this.f93361b;
    }

    public int hashCode() {
        int iM88732h = m88732h();
        if (iM88732h != 0) {
            return iM88732h;
        }
        int iHashCode = Arrays.hashCode(m88731g());
        m88715B(iHashCode);
        return iHashCode;
    }

    /* JADX INFO: renamed from: l */
    public int mo88733l() {
        return m88731g().length;
    }

    /* JADX INFO: renamed from: m */
    public final String m88734m() {
        return this.f93362c;
    }

    /* JADX INFO: renamed from: n */
    public String mo88735n() {
        char[] cArr = new char[m88731g().length * 2];
        int i10 = 0;
        for (byte b10 : m88731g()) {
            int i11 = i10 + 1;
            cArr[i10] = C18528b.m89847d()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = C18528b.m89847d()[b10 & 15];
        }
        return C19606c0.m93829z(cArr);
    }

    /* JADX INFO: renamed from: o */
    public final int m88736o(C18241o c18241o, int i10) {
        c18241o.getClass();
        return mo88737q(c18241o.mo88738s(), i10);
    }

    /* JADX INFO: renamed from: q */
    public int mo88737q(byte[] bArr, int i10) {
        bArr.getClass();
        int length = m88731g().length - bArr.length;
        int iMax = Math.max(i10, 0);
        if (iMax > length) {
            return -1;
        }
        while (!C18209b.m88518a(m88731g(), iMax, bArr, 0, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    /* JADX INFO: renamed from: s */
    public byte[] mo88738s() {
        return m88731g();
    }

    /* JADX INFO: renamed from: t */
    public byte mo88739t(int i10) {
        return m88731g()[i10];
    }

    public String toString() {
        if (m88731g().length == 0) {
            return "[size=0]";
        }
        int iM89845b = C18528b.m89845b(m88731g(), 64);
        if (iM89845b != -1) {
            String strM88724L = m88724L();
            String strM93824Q = C19606c0.m93824Q(C19606c0.m93824Q(C19606c0.m93824Q(strM88724L.substring(0, iM89845b), "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iM89845b >= strM88724L.length()) {
                return "[text=" + strM93824Q + ']';
            }
            return "[size=" + m88731g().length + " text=" + strM93824Q + "…]";
        }
        if (m88731g().length <= 64) {
            return "[hex=" + mo88735n() + ']';
        }
        StringBuilder sb2 = new StringBuilder("[size=");
        sb2.append(m88731g().length);
        sb2.append(" hex=");
        int iM88522e = C18209b.m88522e(this, 64);
        if (iM88522e > m88731g().length) {
            C18239n.m88708a("endIndex > length(", m88731g().length, 41);
            return null;
        }
        if (iM88522e < 0) {
            C16412h0.m82600a("endIndex < beginIndex");
            return null;
        }
        sb2.append((iM88522e == m88731g().length ? this : new C18241o(C20792l.m97624k(m88731g(), 0, iM88522e))).mo88735n());
        sb2.append("…]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final int m88740u(C18241o c18241o, int i10) {
        c18241o.getClass();
        return mo88741v(c18241o.mo88738s(), i10);
    }

    /* JADX INFO: renamed from: v */
    public int mo88741v(byte[] bArr, int i10) {
        bArr.getClass();
        for (int iMin = Math.min(C18209b.m88522e(this, i10), m88731g().length - bArr.length); -1 < iMin; iMin--) {
            if (C18209b.m88518a(m88731g(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    public final C18241o m88742x() {
        return mo88728c("MD5");
    }

    /* JADX INFO: renamed from: z */
    public boolean mo88743z(int i10, C18241o c18241o, int i11, int i12) {
        c18241o.getClass();
        return c18241o.mo88714A(i11, m88731g(), i10, i12);
    }

    /* JADX INFO: renamed from: rp.o$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ C18241o m88744f(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = C18209b.m88520c();
            }
            return aVar.m88749e(bArr, i10, i11);
        }

        /* JADX INFO: renamed from: a */
        public final C18241o m88745a(String str) {
            str.getClass();
            byte[] bArrM88511a = C18206a.m88511a(str);
            if (bArrM88511a != null) {
                return new C18241o(bArrM88511a);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final C18241o m88746b(String str) {
            str.getClass();
            if (str.length() % 2 != 0) {
                C18203d.m88505a("Unexpected hex string: ".concat(str));
                return null;
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) ((C18529c.m89849b(str.charAt(i11)) << 4) + C18529c.m89849b(str.charAt(i11 + 1)));
            }
            return new C18241o(bArr);
        }

        /* JADX INFO: renamed from: c */
        public final C18241o m88747c(String str, Charset charset) {
            str.getClass();
            charset.getClass();
            byte[] bytes = str.getBytes(charset);
            bytes.getClass();
            return new C18241o(bytes);
        }

        /* JADX INFO: renamed from: d */
        public final C18241o m88748d(String str) {
            str.getClass();
            C18241o c18241o = new C18241o(C18226g1.m88591a(str));
            c18241o.m88716C(str);
            return c18241o;
        }

        /* JADX INFO: renamed from: e */
        public final C18241o m88749e(byte[] bArr, int i10, int i11) {
            bArr.getClass();
            int iM88523f = C18209b.m88523f(bArr, i11);
            C18209b.m88519b(bArr.length, i10, iM88523f);
            return new C18241o(C20792l.m97624k(bArr, i10, iM88523f + i10));
        }

        public a() {
        }
    }
}
