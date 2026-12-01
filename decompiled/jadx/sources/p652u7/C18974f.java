package p652u7;

import com.baidu.p057b.C3582i;
import com.baidu.p057b.p058a.C3531m;
import com.baidu.tts.client.SpeechSynthesizer;
import com.qix.library.command.CommandCode;
import java.io.EOFException;
import java.io.IOException;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.C18248r0;
import p614rp.InterfaceC18235l;

/* JADX INFO: renamed from: u7.f */
/* JADX INFO: loaded from: classes.dex */
public final class C18974f extends AbstractC18971c {

    /* JADX INFO: renamed from: n */
    public static final C18241o f96430n = C18241o.m88710d("'\\");

    /* JADX INFO: renamed from: o */
    public static final C18241o f96431o = C18241o.m88710d("\"\\");

    /* JADX INFO: renamed from: p */
    public static final C18241o f96432p = C18241o.m88710d("{}[]:, \n\t\r\f/\\;#=");

    /* JADX INFO: renamed from: q */
    public static final C18241o f96433q = C18241o.m88710d("\n\r");

    /* JADX INFO: renamed from: r */
    public static final C18241o f96434r = C18241o.m88710d("*/");

    /* JADX INFO: renamed from: h */
    public final InterfaceC18235l f96435h;

    /* JADX INFO: renamed from: i */
    public final C18231j f96436i;

    /* JADX INFO: renamed from: j */
    public int f96437j = 0;

    /* JADX INFO: renamed from: k */
    public long f96438k;

    /* JADX INFO: renamed from: l */
    public int f96439l;

    /* JADX INFO: renamed from: m */
    public String f96440m;

    public C18974f(InterfaceC18235l interfaceC18235l) {
        if (interfaceC18235l == null) {
            C3582i.m15514a("source == null");
            throw null;
        }
        this.f96435h = interfaceC18235l;
        this.f96436i = interfaceC18235l.mo88665x();
        m92180c0(6);
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m92195A0(int i10) throws IOException {
        if (i10 == 9 || i10 == 10 || i10 == 12 || i10 == 13 || i10 == 32) {
            return false;
        }
        if (i10 != 35) {
            if (i10 == 44) {
                return false;
            }
            if (i10 != 47 && i10 != 61) {
                if (i10 == 123 || i10 == 125 || i10 == 58) {
                    return false;
                }
                if (i10 != 59) {
                    switch (i10) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m92203p0();
        return false;
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: D */
    public double mo92175D() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 == 16) {
            this.f96437j = 0;
            int[] iArr = this.f96414d;
            int i10 = this.f96411a - 1;
            iArr[i10] = iArr[i10] + 1;
            return this.f96438k;
        }
        if (iM92205q0 == 17) {
            this.f96440m = this.f96436i.mo88668y0(this.f96439l);
        } else if (iM92205q0 == 9) {
            this.f96440m = m92197H0(f96431o);
        } else if (iM92205q0 == 8) {
            this.f96440m = m92197H0(f96430n);
        } else if (iM92205q0 == 10) {
            this.f96440m = m92198I0();
        } else if (iM92205q0 != 11) {
            StringBuilder sb2 = new StringBuilder("Expected a double but was ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at path ", getPath());
            return 0.0d;
        }
        this.f96437j = 11;
        try {
            double d10 = Double.parseDouble(this.f96440m);
            if (this.f96415e || !(Double.isNaN(d10) || Double.isInfinite(d10))) {
                this.f96440m = null;
                this.f96437j = 0;
                int[] iArr2 = this.f96414d;
                int i11 = this.f96411a - 1;
                iArr2[i11] = iArr2[i11] + 1;
                return d10;
            }
            throw new C18970b("JSON forbids NaN and infinities: " + d10 + " at path " + getPath());
        } catch (NumberFormatException unused) {
            throw new C18969a("Expected a double but was " + this.f96440m + " at path " + getPath());
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final int m92196E0(boolean z10) throws IOException {
        byte bM88610F;
        while (true) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (!this.f96435h.mo88625X(i11)) {
                    if (z10) {
                        throw new EOFException("End of input");
                    }
                    return -1;
                }
                bM88610F = this.f96436i.m88610F(i10);
                if (bM88610F == 10 || bM88610F == 32 || bM88610F == 13 || bM88610F == 9) {
                    i10 = i11;
                }
            }
            this.f96436i.skip(i10);
            if (bM88610F == 47) {
                if (this.f96435h.mo88625X(2L)) {
                    m92203p0();
                    byte bM88610F2 = this.f96436i.m88610F(1L);
                    if (bM88610F2 == 42) {
                        this.f96436i.readByte();
                        this.f96436i.readByte();
                        if (!m92204p1()) {
                            throw m92190o0("Unterminated comment");
                        }
                    } else if (bM88610F2 == 47) {
                        this.f96436i.readByte();
                        this.f96436i.readByte();
                        m92206w1();
                    }
                }
                return bM88610F;
            }
            if (bM88610F != 35) {
                return bM88610F;
            }
            m92203p0();
            m92206w1();
        }
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: F */
    public int mo92176F() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 == 16) {
            long j10 = this.f96438k;
            int i10 = (int) j10;
            if (j10 == i10) {
                this.f96437j = 0;
                int[] iArr = this.f96414d;
                int i11 = this.f96411a - 1;
                iArr[i11] = iArr[i11] + 1;
                return i10;
            }
            throw new C18969a("Expected an int but was " + this.f96438k + " at path " + getPath());
        }
        if (iM92205q0 == 17) {
            this.f96440m = this.f96436i.mo88668y0(this.f96439l);
        } else if (iM92205q0 == 9 || iM92205q0 == 8) {
            String strM92197H0 = iM92205q0 == 9 ? m92197H0(f96431o) : m92197H0(f96430n);
            this.f96440m = strM92197H0;
            try {
                int i12 = Integer.parseInt(strM92197H0);
                this.f96437j = 0;
                int[] iArr2 = this.f96414d;
                int i13 = this.f96411a - 1;
                iArr2[i13] = iArr2[i13] + 1;
                return i12;
            } catch (NumberFormatException unused) {
            }
        } else if (iM92205q0 != 11) {
            StringBuilder sb2 = new StringBuilder("Expected an int but was ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at path ", getPath());
            return 0;
        }
        this.f96437j = 11;
        try {
            double d10 = Double.parseDouble(this.f96440m);
            int i14 = (int) d10;
            if (i14 == d10) {
                this.f96440m = null;
                this.f96437j = 0;
                int[] iArr3 = this.f96414d;
                int i15 = this.f96411a - 1;
                iArr3[i15] = iArr3[i15] + 1;
                return i14;
            }
            throw new C18969a("Expected an int but was " + this.f96440m + " at path " + getPath());
        } catch (NumberFormatException unused2) {
            throw new C18969a("Expected an int but was " + this.f96440m + " at path " + getPath());
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final String m92197H0(C18241o c18241o) throws IOException {
        StringBuilder sb2 = null;
        while (true) {
            long jMo88631b1 = this.f96435h.mo88631b1(c18241o);
            if (jMo88631b1 == -1) {
                throw m92190o0("Unterminated string");
            }
            if (this.f96436i.m88610F(jMo88631b1) != 92) {
                C18231j c18231j = this.f96436i;
                if (sb2 == null) {
                    String strMo88668y0 = c18231j.mo88668y0(jMo88631b1);
                    this.f96436i.readByte();
                    return strMo88668y0;
                }
                sb2.append(c18231j.mo88668y0(jMo88631b1));
                this.f96436i.readByte();
                return sb2.toString();
            }
            if (sb2 == null) {
                sb2 = new StringBuilder();
            }
            sb2.append(this.f96436i.mo88668y0(jMo88631b1));
            this.f96436i.readByte();
            sb2.append(m92201g1());
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final String m92198I0() throws IOException {
        long jMo88631b1 = this.f96435h.mo88631b1(f96432p);
        C18231j c18231j = this.f96436i;
        return jMo88631b1 != -1 ? c18231j.mo88668y0(jMo88631b1) : c18231j.m88654p0();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: J0 */
    public final int m92199J0() throws IOException {
        String str;
        String str2;
        int i10;
        byte bM88610F = this.f96436i.m88610F(0L);
        if (bM88610F == 116 || bM88610F == 84) {
            str = SpeechSynthesizer.PARAM_OPEN_UPLOG;
            str2 = "TRUE";
            i10 = 5;
        } else if (bM88610F == 102 || bM88610F == 70) {
            str = SpeechSynthesizer.PARAM_CLOSE_UPLOG;
            str2 = "FALSE";
            i10 = 6;
        } else {
            if (bM88610F != 110 && bM88610F != 78) {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i10 = 7;
        }
        int length = str.length();
        int i11 = 1;
        while (true) {
            InterfaceC18235l interfaceC18235l = this.f96435h;
            if (i11 >= length) {
                if (interfaceC18235l.mo88625X(length + 1) && m92195A0(this.f96436i.m88610F(length))) {
                    return 0;
                }
                this.f96436i.skip(length);
                this.f96437j = i10;
                return i10;
            }
            int i12 = i11 + 1;
            if (!interfaceC18235l.mo88625X(i12)) {
                return 0;
            }
            byte bM88610F2 = this.f96436i.m88610F(i11);
            if (bM88610F2 != str.charAt(i11) && bM88610F2 != str2.charAt(i11)) {
                return 0;
            }
            i11 = i12;
        }
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: P */
    public String mo92177P() throws IOException {
        String strM92197H0;
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 == 14) {
            strM92197H0 = m92198I0();
        } else if (iM92205q0 == 13) {
            strM92197H0 = m92197H0(f96431o);
        } else if (iM92205q0 == 12) {
            strM92197H0 = m92197H0(f96430n);
        } else {
            if (iM92205q0 != 15) {
                StringBuilder sb2 = new StringBuilder("Expected a name but was ");
                sb2.append(mo92179a0());
                C18973e.m92194a(sb2, " at path ", getPath());
                return null;
            }
            strM92197H0 = this.f96440m;
        }
        this.f96437j = 0;
        this.f96413c[this.f96411a - 1] = strM92197H0;
        return strM92197H0;
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: W */
    public String mo92178W() throws IOException {
        String strMo88668y0;
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 == 10) {
            strMo88668y0 = m92198I0();
        } else if (iM92205q0 == 9) {
            strMo88668y0 = m92197H0(f96431o);
        } else if (iM92205q0 == 8) {
            strMo88668y0 = m92197H0(f96430n);
        } else if (iM92205q0 == 11) {
            strMo88668y0 = this.f96440m;
            this.f96440m = null;
        } else if (iM92205q0 == 16) {
            strMo88668y0 = Long.toString(this.f96438k);
        } else {
            if (iM92205q0 != 17) {
                StringBuilder sb2 = new StringBuilder("Expected a string but was ");
                sb2.append(mo92179a0());
                C18973e.m92194a(sb2, " at path ", getPath());
                return null;
            }
            strMo88668y0 = this.f96436i.mo88668y0(this.f96439l);
        }
        this.f96437j = 0;
        int[] iArr = this.f96414d;
        int i10 = this.f96411a - 1;
        iArr[i10] = iArr[i10] + 1;
        return strMo88668y0;
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: a0 */
    public AbstractC18971c.b mo92179a0() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        switch (iM92205q0) {
            case 1:
                return AbstractC18971c.b.BEGIN_OBJECT;
            case 2:
                return AbstractC18971c.b.END_OBJECT;
            case 3:
                return AbstractC18971c.b.BEGIN_ARRAY;
            case 4:
                return AbstractC18971c.b.END_ARRAY;
            case 5:
            case 6:
                return AbstractC18971c.b.BOOLEAN;
            case 7:
                return AbstractC18971c.b.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return AbstractC18971c.b.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return AbstractC18971c.b.NAME;
            case 16:
            case 17:
                return AbstractC18971c.b.NUMBER;
            case 18:
                return AbstractC18971c.b.END_DOCUMENT;
            default:
                C3531m.m15300a();
                return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f96437j = 0;
        this.f96412b[0] = 8;
        this.f96411a = 1;
        this.f96436i.m88639g();
        this.f96435h.close();
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: e0 */
    public int mo92181e0(AbstractC18971c.a aVar) throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 < 12 || iM92205q0 > 15) {
            return -1;
        }
        if (iM92205q0 == 15) {
            return m92207x0(this.f96440m, aVar);
        }
        int iMo88635d1 = this.f96435h.mo88635d1(aVar.f96418b);
        if (iMo88635d1 != -1) {
            this.f96437j = 0;
            this.f96413c[this.f96411a - 1] = aVar.f96417a[iMo88635d1];
            return iMo88635d1;
        }
        String str = this.f96413c[this.f96411a - 1];
        String strMo92177P = mo92177P();
        int iM92207x0 = m92207x0(strMo92177P, aVar);
        if (iM92207x0 == -1) {
            this.f96437j = 15;
            this.f96440m = strMo92177P;
            this.f96413c[this.f96411a - 1] = str;
        }
        return iM92207x0;
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: f0 */
    public void mo92182f0() throws IOException {
        if (this.f96416f) {
            StringBuilder sb2 = new StringBuilder("Cannot skip unexpected ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at ", getPath());
            return;
        }
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 == 14) {
            m92208x1();
        } else if (iM92205q0 == 13) {
            m92202h1(f96431o);
        } else if (iM92205q0 == 12) {
            m92202h1(f96430n);
        } else if (iM92205q0 != 15) {
            StringBuilder sb3 = new StringBuilder("Expected a name but was ");
            sb3.append(mo92179a0());
            C18973e.m92194a(sb3, " at path ", getPath());
            return;
        }
        this.f96437j = 0;
        this.f96413c[this.f96411a - 1] = "null";
    }

    /* JADX INFO: renamed from: f1 */
    public final int m92200f1() throws IOException {
        long j10;
        int i10;
        boolean z10 = true;
        int i11 = 0;
        char c10 = 0;
        long j11 = 0;
        boolean z11 = false;
        while (true) {
            int i12 = i11 + 1;
            if (!this.f96435h.mo88625X(i12)) {
                j10 = 0;
                i10 = 0;
                break;
            }
            j10 = 0;
            byte bM88610F = this.f96436i.m88610F(i11);
            i10 = 0;
            if (bM88610F != 43) {
                if (bM88610F == 69 || bM88610F == 101) {
                    if (c10 != 2 && c10 != 4) {
                        return 0;
                    }
                    c10 = 5;
                } else if (bM88610F != 45) {
                    if (bM88610F != 46) {
                        if (bM88610F < 48 || bM88610F > 57) {
                            if (!m92195A0(bM88610F)) {
                                break;
                            }
                            return 0;
                        }
                        if (c10 == 1 || c10 == 0) {
                            j11 = -(bM88610F - 48);
                            c10 = 2;
                        } else if (c10 == 2) {
                            if (j11 == 0) {
                                return 0;
                            }
                            long j12 = (10 * j11) - ((long) (bM88610F - 48));
                            z10 &= j11 > -922337203685477580L || (j11 == -922337203685477580L && j12 < j11);
                            j11 = j12;
                        } else if (c10 == 3) {
                            c10 = 4;
                        } else if (c10 == 5 || c10 == 6) {
                            c10 = 7;
                        }
                    } else {
                        if (c10 != 2) {
                            return 0;
                        }
                        c10 = 3;
                    }
                } else if (c10 == 0) {
                    c10 = 1;
                    z11 = true;
                } else if (c10 != 5) {
                    return 0;
                }
                i11 = i12;
            } else if (c10 != 5) {
                return 0;
            }
            c10 = 6;
            i11 = i12;
        }
        if (c10 == 2 && z10 && ((j11 != Long.MIN_VALUE || z11) && (j11 != j10 || !z11))) {
            if (!z11) {
                j11 = -j11;
            }
            this.f96438k = j11;
            this.f96436i.skip(i11);
            this.f96437j = 16;
            return 16;
        }
        if (c10 != 2 && c10 != 4 && c10 != 7) {
            return i10;
        }
        this.f96439l = i11;
        this.f96437j = 17;
        return 17;
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: g */
    public void mo92183g() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 == 3) {
            m92180c0(1);
            this.f96414d[this.f96411a - 1] = 0;
            this.f96437j = 0;
        } else {
            StringBuilder sb2 = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at path ", getPath());
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final char m92201g1() throws IOException {
        int i10;
        if (!this.f96435h.mo88625X(1L)) {
            throw m92190o0("Unterminated escape sequence");
        }
        byte b10 = this.f96436i.readByte();
        if (b10 == 10 || b10 == 34 || b10 == 39 || b10 == 47 || b10 == 92) {
            return (char) b10;
        }
        if (b10 == 98) {
            return '\b';
        }
        if (b10 == 102) {
            return '\f';
        }
        if (b10 == 110) {
            return '\n';
        }
        if (b10 == 114) {
            return '\r';
        }
        if (b10 == 116) {
            return '\t';
        }
        if (b10 != 117) {
            if (this.f96415e) {
                return (char) b10;
            }
            throw m92190o0("Invalid escape sequence: \\" + ((char) b10));
        }
        if (!this.f96435h.mo88625X(4L)) {
            throw new EOFException("Unterminated escape sequence at path " + getPath());
        }
        int i11 = 0;
        char c10 = 0;
        while (true) {
            C18231j c18231j = this.f96436i;
            if (i11 >= 4) {
                c18231j.skip(4L);
                return c10;
            }
            byte bM88610F = c18231j.m88610F(i11);
            char c11 = (char) (c10 << 4);
            if (bM88610F >= 48 && bM88610F <= 57) {
                i10 = bM88610F - 48;
            } else if (bM88610F >= 97 && bM88610F <= 102) {
                i10 = bM88610F + CommandCode.COMMAND_TEST_GET_MEMORY;
            } else {
                if (bM88610F < 65 || bM88610F > 70) {
                    throw m92190o0("\\u" + this.f96436i.mo88668y0(4L));
                }
                i10 = bM88610F - 55;
            }
            c10 = (char) (c11 + i10);
            i11++;
        }
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: h0 */
    public void mo92184h0() throws IOException {
        if (this.f96416f) {
            StringBuilder sb2 = new StringBuilder("Cannot skip unexpected ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at ", getPath());
            return;
        }
        int i10 = 0;
        do {
            int iM92205q0 = this.f96437j;
            if (iM92205q0 == 0) {
                iM92205q0 = m92205q0();
            }
            if (iM92205q0 == 3) {
                m92180c0(1);
            } else {
                if (iM92205q0 == 1) {
                    m92180c0(3);
                } else if (iM92205q0 == 4) {
                    i10--;
                    if (i10 < 0) {
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(mo92179a0());
                        C18973e.m92194a(sb3, " at path ", getPath());
                        return;
                    }
                    this.f96411a--;
                } else if (iM92205q0 == 2) {
                    i10--;
                    if (i10 < 0) {
                        StringBuilder sb4 = new StringBuilder("Expected a value but was ");
                        sb4.append(mo92179a0());
                        C18973e.m92194a(sb4, " at path ", getPath());
                        return;
                    }
                    this.f96411a--;
                } else if (iM92205q0 == 14 || iM92205q0 == 10) {
                    m92208x1();
                } else if (iM92205q0 == 9 || iM92205q0 == 13) {
                    m92202h1(f96431o);
                } else if (iM92205q0 == 8 || iM92205q0 == 12) {
                    m92202h1(f96430n);
                } else if (iM92205q0 == 17) {
                    this.f96436i.skip(this.f96439l);
                } else if (iM92205q0 == 18) {
                    StringBuilder sb5 = new StringBuilder("Expected a value but was ");
                    sb5.append(mo92179a0());
                    C18973e.m92194a(sb5, " at path ", getPath());
                    return;
                }
                this.f96437j = 0;
            }
            i10++;
            this.f96437j = 0;
        } while (i10 != 0);
        int[] iArr = this.f96414d;
        int i11 = this.f96411a;
        int i12 = i11 - 1;
        iArr[i12] = iArr[i12] + 1;
        this.f96413c[i11 - 1] = "null";
    }

    /* JADX INFO: renamed from: h1 */
    public final void m92202h1(C18241o c18241o) throws IOException {
        while (true) {
            long jMo88631b1 = this.f96435h.mo88631b1(c18241o);
            if (jMo88631b1 == -1) {
                throw m92190o0("Unterminated string");
            }
            byte bM88610F = this.f96436i.m88610F(jMo88631b1);
            C18231j c18231j = this.f96436i;
            if (bM88610F != 92) {
                c18231j.skip(jMo88631b1 + 1);
                return;
            } else {
                c18231j.skip(jMo88631b1 + 1);
                m92201g1();
            }
        }
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: j */
    public void mo92185j() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 == 1) {
            m92180c0(3);
            this.f96437j = 0;
        } else {
            StringBuilder sb2 = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at path ", getPath());
        }
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: k */
    public void mo92186k() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 != 4) {
            StringBuilder sb2 = new StringBuilder("Expected END_ARRAY but was ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at path ", getPath());
        } else {
            int i10 = this.f96411a;
            this.f96411a = i10 - 1;
            int[] iArr = this.f96414d;
            int i11 = i10 - 2;
            iArr[i11] = iArr[i11] + 1;
            this.f96437j = 0;
        }
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: l */
    public void mo92187l() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 != 2) {
            StringBuilder sb2 = new StringBuilder("Expected END_OBJECT but was ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at path ", getPath());
            return;
        }
        int i10 = this.f96411a;
        int i11 = i10 - 1;
        this.f96411a = i11;
        this.f96413c[i11] = null;
        int[] iArr = this.f96414d;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f96437j = 0;
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: m */
    public boolean mo92188m() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        return (iM92205q0 == 2 || iM92205q0 == 4 || iM92205q0 == 18) ? false : true;
    }

    @Override // p652u7.AbstractC18971c
    /* JADX INFO: renamed from: n */
    public boolean mo92189n() throws IOException {
        int iM92205q0 = this.f96437j;
        if (iM92205q0 == 0) {
            iM92205q0 = m92205q0();
        }
        if (iM92205q0 == 5) {
            this.f96437j = 0;
            int[] iArr = this.f96414d;
            int i10 = this.f96411a - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM92205q0 != 6) {
            StringBuilder sb2 = new StringBuilder("Expected a boolean but was ");
            sb2.append(mo92179a0());
            C18973e.m92194a(sb2, " at path ", getPath());
            return false;
        }
        this.f96437j = 0;
        int[] iArr2 = this.f96414d;
        int i11 = this.f96411a - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return false;
    }

    /* JADX INFO: renamed from: p0 */
    public final void m92203p0() throws IOException {
        if (!this.f96415e) {
            throw m92190o0("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: p1 */
    public final boolean m92204p1() throws IOException {
        InterfaceC18235l interfaceC18235l = this.f96435h;
        C18241o c18241o = f96434r;
        long jMo88648k0 = interfaceC18235l.mo88648k0(c18241o);
        boolean z10 = jMo88648k0 != -1;
        C18231j c18231j = this.f96436i;
        c18231j.skip(z10 ? jMo88648k0 + ((long) c18241o.m88719F()) : c18231j.size());
        return z10;
    }

    /* JADX INFO: renamed from: q0 */
    public final int m92205q0() throws IOException {
        int[] iArr = this.f96412b;
        int i10 = this.f96411a;
        int i11 = iArr[i10 - 1];
        if (i11 == 1) {
            iArr[i10 - 1] = 2;
        } else if (i11 == 2) {
            int iM92196E0 = m92196E0(true);
            this.f96436i.readByte();
            if (iM92196E0 != 44) {
                if (iM92196E0 != 59) {
                    if (iM92196E0 != 93) {
                        throw m92190o0("Unterminated array");
                    }
                    this.f96437j = 4;
                    return 4;
                }
                m92203p0();
            }
        } else {
            if (i11 == 3 || i11 == 5) {
                iArr[i10 - 1] = 4;
                if (i11 == 5) {
                    int iM92196E1 = m92196E0(true);
                    this.f96436i.readByte();
                    if (iM92196E1 != 44) {
                        if (iM92196E1 != 59) {
                            if (iM92196E1 != 125) {
                                throw m92190o0("Unterminated object");
                            }
                            this.f96437j = 2;
                            return 2;
                        }
                        m92203p0();
                    }
                }
                int iM92196E2 = m92196E0(true);
                if (iM92196E2 == 34) {
                    this.f96436i.readByte();
                    this.f96437j = 13;
                    return 13;
                }
                if (iM92196E2 == 39) {
                    this.f96436i.readByte();
                    m92203p0();
                    this.f96437j = 12;
                    return 12;
                }
                if (iM92196E2 != 125) {
                    m92203p0();
                    if (!m92195A0((char) iM92196E2)) {
                        throw m92190o0("Expected name");
                    }
                    this.f96437j = 14;
                    return 14;
                }
                if (i11 == 5) {
                    throw m92190o0("Expected name");
                }
                this.f96436i.readByte();
                this.f96437j = 2;
                return 2;
            }
            if (i11 == 4) {
                iArr[i10 - 1] = 5;
                int iM92196E3 = m92196E0(true);
                this.f96436i.readByte();
                if (iM92196E3 != 58) {
                    if (iM92196E3 != 61) {
                        throw m92190o0("Expected ':'");
                    }
                    m92203p0();
                    if (this.f96435h.mo88625X(1L) && this.f96436i.m88610F(0L) == 62) {
                        this.f96436i.readByte();
                    }
                }
            } else if (i11 == 6) {
                iArr[i10 - 1] = 7;
            } else if (i11 == 7) {
                if (m92196E0(false) == -1) {
                    this.f96437j = 18;
                    return 18;
                }
                m92203p0();
            } else if (i11 == 8) {
                C18248r0.m88772a("JsonReader is closed");
                return 0;
            }
        }
        int iM92196E4 = m92196E0(true);
        if (iM92196E4 == 34) {
            this.f96436i.readByte();
            this.f96437j = 9;
            return 9;
        }
        if (iM92196E4 == 39) {
            m92203p0();
            this.f96436i.readByte();
            this.f96437j = 8;
            return 8;
        }
        if (iM92196E4 != 44 && iM92196E4 != 59) {
            if (iM92196E4 == 91) {
                this.f96436i.readByte();
                this.f96437j = 3;
                return 3;
            }
            if (iM92196E4 != 93) {
                if (iM92196E4 == 123) {
                    this.f96436i.readByte();
                    this.f96437j = 1;
                    return 1;
                }
                int iM92199J0 = m92199J0();
                if (iM92199J0 != 0) {
                    return iM92199J0;
                }
                int iM92200f1 = m92200f1();
                if (iM92200f1 != 0) {
                    return iM92200f1;
                }
                if (!m92195A0(this.f96436i.m88610F(0L))) {
                    throw m92190o0("Expected value");
                }
                m92203p0();
                this.f96437j = 10;
                return 10;
            }
            if (i11 == 1) {
                this.f96436i.readByte();
                this.f96437j = 4;
                return 4;
            }
        }
        if (i11 != 1 && i11 != 2) {
            throw m92190o0("Unexpected value");
        }
        m92203p0();
        this.f96437j = 7;
        return 7;
    }

    public String toString() {
        return "JsonReader(" + this.f96435h + ")";
    }

    /* JADX INFO: renamed from: w1 */
    public final void m92206w1() throws IOException {
        long jMo88631b1 = this.f96435h.mo88631b1(f96433q);
        C18231j c18231j = this.f96436i;
        c18231j.skip(jMo88631b1 != -1 ? jMo88631b1 + 1 : c18231j.size());
    }

    /* JADX INFO: renamed from: x0 */
    public final int m92207x0(String str, AbstractC18971c.a aVar) {
        int length = aVar.f96417a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (str.equals(aVar.f96417a[i10])) {
                this.f96437j = 0;
                this.f96413c[this.f96411a - 1] = str;
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: x1 */
    public final void m92208x1() throws IOException {
        long jMo88631b1 = this.f96435h.mo88631b1(f96432p);
        C18231j c18231j = this.f96436i;
        if (jMo88631b1 == -1) {
            jMo88631b1 = c18231j.size();
        }
        c18231j.skip(jMo88631b1);
    }
}
