package p652u7;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import p614rp.C18227h;
import p614rp.C18231j;
import p614rp.C18232j0;
import p614rp.C18241o;
import p614rp.InterfaceC18233k;
import p614rp.InterfaceC18235l;

/* JADX INFO: renamed from: u7.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18971c implements Closeable {

    /* JADX INFO: renamed from: g */
    public static final String[] f96410g = new String[128];

    /* JADX INFO: renamed from: a */
    public int f96411a;

    /* JADX INFO: renamed from: b */
    public int[] f96412b = new int[32];

    /* JADX INFO: renamed from: c */
    public String[] f96413c = new String[32];

    /* JADX INFO: renamed from: d */
    public int[] f96414d = new int[32];

    /* JADX INFO: renamed from: e */
    public boolean f96415e;

    /* JADX INFO: renamed from: f */
    public boolean f96416f;

    /* JADX INFO: renamed from: u7.c$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String[] f96417a;

        /* JADX INFO: renamed from: b */
        public final C18232j0 f96418b;

        public a(String[] strArr, C18232j0 c18232j0) {
            this.f96417a = strArr;
            this.f96418b = c18232j0;
        }

        /* JADX INFO: renamed from: a */
        public static a m92191a(String... strArr) {
            try {
                C18241o[] c18241oArr = new C18241o[strArr.length];
                C18231j c18231j = new C18231j();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    AbstractC18971c.m92174i0(c18231j, strArr[i10]);
                    c18231j.readByte();
                    c18241oArr[i10] = c18231j.mo88633c1();
                }
                return new a((String[]) strArr.clone(), C18232j0.m88676s(c18241oArr));
            } catch (IOException e10) {
                C18227h.m88594a(e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: u7.c$b */
    public enum b {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f96410g[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f96410g;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    /* JADX INFO: renamed from: Z */
    public static AbstractC18971c m92172Z(InterfaceC18235l interfaceC18235l) {
        return new C18974f(interfaceC18235l);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX INFO: renamed from: i0 */
    public static void m92174i0(InterfaceC18233k interfaceC18233k, String str) throws IOException {
        String str2;
        String[] strArr = f96410g;
        interfaceC18233k.writeByte(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        interfaceC18233k.mo88624T(str, i10, i11);
                    }
                    interfaceC18233k.mo88620O(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    interfaceC18233k.mo88624T(str, i10, i11);
                }
                interfaceC18233k.mo88620O(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            interfaceC18233k.mo88624T(str, i10, length);
        }
        interfaceC18233k.writeByte(34);
    }

    /* JADX INFO: renamed from: D */
    public abstract double mo92175D() throws IOException;

    /* JADX INFO: renamed from: F */
    public abstract int mo92176F() throws IOException;

    /* JADX INFO: renamed from: P */
    public abstract String mo92177P() throws IOException;

    /* JADX INFO: renamed from: W */
    public abstract String mo92178W() throws IOException;

    /* JADX INFO: renamed from: a0 */
    public abstract b mo92179a0() throws IOException;

    /* JADX INFO: renamed from: c0 */
    public final void m92180c0(int i10) {
        int i11 = this.f96411a;
        int[] iArr = this.f96412b;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new C18969a("Nesting too deep at " + getPath());
            }
            this.f96412b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f96413c;
            this.f96413c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f96414d;
            this.f96414d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f96412b;
        int i12 = this.f96411a;
        this.f96411a = i12 + 1;
        iArr3[i12] = i10;
    }

    /* JADX INFO: renamed from: e0 */
    public abstract int mo92181e0(a aVar) throws IOException;

    /* JADX INFO: renamed from: f0 */
    public abstract void mo92182f0() throws IOException;

    /* JADX INFO: renamed from: g */
    public abstract void mo92183g() throws IOException;

    public final String getPath() {
        return C18972d.m92193a(this.f96411a, this.f96412b, this.f96413c, this.f96414d);
    }

    /* JADX INFO: renamed from: h0 */
    public abstract void mo92184h0() throws IOException;

    /* JADX INFO: renamed from: j */
    public abstract void mo92185j() throws IOException;

    /* JADX INFO: renamed from: k */
    public abstract void mo92186k() throws IOException;

    /* JADX INFO: renamed from: l */
    public abstract void mo92187l() throws IOException;

    /* JADX INFO: renamed from: m */
    public abstract boolean mo92188m() throws IOException;

    /* JADX INFO: renamed from: n */
    public abstract boolean mo92189n() throws IOException;

    /* JADX INFO: renamed from: o0 */
    public final C18970b m92190o0(String str) throws C18970b {
        throw new C18970b(str + " at path " + getPath());
    }
}
