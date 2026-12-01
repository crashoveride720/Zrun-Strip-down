package p507o5;

import android.database.Cursor;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p451l5.C15632a;
import p451l5.InterfaceC15635d;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15909e;
import p474m5.InterfaceC15910f;
import p474m5.InterfaceC15911g;
import p508o6.C16666h;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20224g;

/* JADX INFO: renamed from: o5.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC16651c implements InterfaceC15635d {

    /* JADX INFO: renamed from: d */
    public static final a f86546d = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC15907c f86547a;

    /* JADX INFO: renamed from: b */
    public final String f86548b;

    /* JADX INFO: renamed from: c */
    public boolean f86549c;

    /* JADX INFO: renamed from: o5.c$b */
    public static final class b extends AbstractC16651c implements InterfaceC15635d {

        /* JADX INFO: renamed from: e */
        public final AbstractC16651c f86558e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC15907c interfaceC15907c, String str, AbstractC16651c abstractC16651c) {
            super(interfaceC15907c, str, null);
            interfaceC15907c.getClass();
            str.getClass();
            abstractC16651c.getClass();
            this.f86558e = abstractC16651c;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: G */
        public void mo73563G(int i10, String str) {
            str.getClass();
            this.f86558e.mo73563G(i10, str);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: P0 */
        public boolean mo73564P0(int i10) {
            return this.f86558e.mo73564P0(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: a1 */
        public String mo73565a1(int i10) {
            return this.f86558e.mo73565a1(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: b */
        public void mo73566b(int i10, double d10) {
            this.f86558e.mo73566b(i10, d10);
        }

        @Override // p451l5.InterfaceC15635d, java.lang.AutoCloseable
        public void close() {
            this.f86558e.close();
        }

        @Override // p451l5.InterfaceC15635d
        public int getColumnCount() {
            return this.f86558e.getColumnCount();
        }

        @Override // p451l5.InterfaceC15635d
        public String getColumnName(int i10) {
            return this.f86558e.getColumnName(i10);
        }

        @Override // p451l5.InterfaceC15635d
        public double getDouble(int i10) {
            return this.f86558e.getDouble(i10);
        }

        @Override // p451l5.InterfaceC15635d
        public long getLong(int i10) {
            return this.f86558e.getLong(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: i */
        public void mo73567i(int i10, long j10) {
            this.f86558e.mo73567i(i10, j10);
        }

        @Override // p451l5.InterfaceC15635d
        public boolean isNull(int i10) {
            return this.f86558e.isNull(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: r1 */
        public boolean mo73568r1() {
            boolean zMo73568r1 = this.f86558e.mo73568r1();
            if (C19606c0.m93815H(mo73565a1(0), "wal", true)) {
                m83462g().mo75786I();
                return zMo73568r1;
            }
            m83462g().mo75799y();
            return zMo73568r1;
        }

        @Override // p451l5.InterfaceC15635d
        public void reset() {
            this.f86558e.reset();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: s */
        public void mo73569s(int i10) {
            this.f86558e.mo73569s(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: u */
        public void mo73570u() {
            this.f86558e.mo73570u();
        }
    }

    /* JADX INFO: renamed from: o5.c$c */
    public static final class c extends AbstractC16651c {

        /* JADX INFO: renamed from: e */
        public final InterfaceC15911g f86559e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC15907c interfaceC15907c, String str) {
            super(interfaceC15907c, str, null);
            interfaceC15907c.getClass();
            str.getClass();
            this.f86559e = interfaceC15907c.mo75785G0(str);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: G */
        public void mo73563G(int i10, String str) {
            str.getClass();
            m83465l();
            this.f86559e.mo6535C0(i10, str);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: a1 */
        public String mo73565a1(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: b */
        public void mo73566b(int i10, double d10) {
            m83465l();
            this.f86559e.mo6537b(i10, d10);
        }

        @Override // p451l5.InterfaceC15635d, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f86559e.close();
            m83464k(true);
        }

        @Override // p451l5.InterfaceC15635d
        public int getColumnCount() {
            m83465l();
            return 0;
        }

        @Override // p451l5.InterfaceC15635d
        public String getColumnName(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        public double getDouble(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        public long getLong(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: i */
        public void mo73567i(int i10, long j10) {
            m83465l();
            this.f86559e.mo6540i(i10, j10);
        }

        @Override // p451l5.InterfaceC15635d
        public boolean isNull(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: r1 */
        public boolean mo73568r1() {
            m83465l();
            this.f86559e.execute();
            return false;
        }

        @Override // p451l5.InterfaceC15635d
        public void reset() {
            m83465l();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: s */
        public void mo73569s(int i10) {
            m83465l();
            this.f86559e.mo6544s(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: u */
        public void mo73570u() {
            m83465l();
            this.f86559e.mo75810u();
        }
    }

    /* JADX INFO: renamed from: o5.c$e */
    public static final class e extends AbstractC16651c {

        /* JADX INFO: renamed from: e */
        public final a.b f86568e;

        /* JADX INFO: renamed from: o5.c$e$a */
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f86569a;

            static {
                int[] iArr = new int[a.b.values().length];
                try {
                    iArr[a.b.END.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.b.ROLLBACK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[a.b.BEGIN_EXCLUSIVE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[a.b.BEGIN_IMMEDIATE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[a.b.BEGIN_DEFERRED.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f86569a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC15907c interfaceC15907c, String str, a.b bVar) {
            super(interfaceC15907c, str, null);
            interfaceC15907c.getClass();
            str.getClass();
            bVar.getClass();
            this.f86568e = bVar;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: G */
        public void mo73563G(int i10, String str) {
            str.getClass();
            m83465l();
            C15632a.m80247b(25, "column index out of range");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: a1 */
        public String mo73565a1(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: b */
        public void mo73566b(int i10, double d10) {
            m83465l();
            C15632a.m80247b(25, "column index out of range");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d, java.lang.AutoCloseable
        public void close() {
            m83464k(true);
        }

        @Override // p451l5.InterfaceC15635d
        public int getColumnCount() {
            m83465l();
            return 0;
        }

        @Override // p451l5.InterfaceC15635d
        public String getColumnName(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        public double getDouble(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        public long getLong(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: i */
        public void mo73567i(int i10, long j10) {
            m83465l();
            C15632a.m80247b(25, "column index out of range");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        public boolean isNull(int i10) {
            m83465l();
            C15632a.m80247b(21, "no row");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: r1 */
        public boolean mo73568r1() {
            int i10 = a.f86569a[this.f86568e.ordinal()];
            if (i10 == 1) {
                m83462g().mo75787J();
                m83462g().mo75791R();
                return false;
            }
            if (i10 == 2) {
                m83462g().mo75791R();
                return false;
            }
            if (i10 == 3) {
                m83462g().mo75796v();
                return false;
            }
            if (i10 == 4) {
                m83462g().mo75789L();
                return false;
            }
            if (i10 == 5) {
                m83462g().mo81345L0();
                return false;
            }
            C16666h.m83504a();
            return false;
        }

        @Override // p451l5.InterfaceC15635d
        public void reset() {
            m83465l();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: s */
        public void mo73569s(int i10) {
            m83465l();
            C15632a.m80247b(25, "column index out of range");
            throw new C20224g();
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: u */
        public void mo73570u() {
            m83465l();
        }
    }

    public AbstractC16651c(InterfaceC15907c interfaceC15907c, String str) {
        this.f86547a = interfaceC15907c;
        this.f86548b = str;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC15907c m83462g() {
        return this.f86547a;
    }

    public final boolean isClosed() {
        return this.f86549c;
    }

    /* JADX INFO: renamed from: j */
    public final String m83463j() {
        return this.f86548b;
    }

    /* JADX INFO: renamed from: k */
    public final void m83464k(boolean z10) {
        this.f86549c = z10;
    }

    /* JADX INFO: renamed from: l */
    public final void m83465l() {
        if (this.f86549c) {
            C15632a.m80247b(21, "statement is closed");
            C19620j0.m93943a();
        }
    }

    /* JADX INFO: renamed from: o5.c$a */
    public static final class a {

        /* JADX INFO: renamed from: o5.c$a$b */
        public enum b {
            END,
            ROLLBACK,
            BEGIN_EXCLUSIVE,
            BEGIN_IMMEDIATE,
            BEGIN_DEFERRED;


            /* JADX INFO: renamed from: g */
            public static final /* synthetic */ InterfaceC13781a f86557g = C13782b.m73170a(m83472a());
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC16651c m83466a(InterfaceC15907c interfaceC15907c, String str) {
            interfaceC15907c.getClass();
            str.getClass();
            String upperCase = C19614g0.m93920m1(str).toString().toUpperCase(Locale.ROOT);
            upperCase.getClass();
            String strM83468c = m83468c(upperCase);
            if (strM83468c == null) {
                return new c(interfaceC15907c, str);
            }
            b bVarM83470e = m83470e(strM83468c, upperCase);
            if (bVarM83470e != null) {
                return new e(interfaceC15907c, str, bVarM83470e);
            }
            if (m83467b(strM83468c, upperCase) instanceof AbstractC21748a.C21749a) {
                return new b(interfaceC15907c, str, new d(interfaceC15907c, str));
            }
            return m83471f(strM83468c) ? new d(interfaceC15907c, str) : new c(interfaceC15907c, str);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC21748a m83467b(String str, String str2) {
            if (C15526s.m79938b(str, "PRA")) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (C19614g0.m93895a0(C19614g0.m93888W0(lowerCase, "journal_mode", ""), "=", false, 2, null)) {
                    return AbstractC21748a.C21749a.f86550a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final String m83468c(String str) {
            str.getClass();
            int iM83469d = m83469d(str);
            if (iM83469d < 0 || iM83469d > str.length()) {
                return null;
            }
            return str.substring(iM83469d, Math.min(iM83469d + 3, str.length()));
        }

        /* JADX INFO: renamed from: d */
        public final int m83469d(String str) {
            String str2;
            int i10;
            int length = str.length() - 2;
            if (length < 0) {
                return -1;
            }
            int i11 = 0;
            while (i11 < length) {
                char cCharAt = str.charAt(i11);
                if (C15526s.m79939c(cCharAt, 32) <= 0) {
                    i11++;
                } else {
                    if (cCharAt != '-') {
                        str2 = str;
                        if (cCharAt == '/') {
                            int iM93917l0 = i11 + 1;
                            if (str2.charAt(iM93917l0) == '*') {
                                do {
                                    String str3 = str2;
                                    iM93917l0 = C19614g0.m93917l0(str3, '*', iM93917l0 + 1, false, 4, null);
                                    str2 = str3;
                                    if (iM93917l0 >= 0) {
                                        i10 = iM93917l0 + 1;
                                        if (i10 >= length) {
                                            break;
                                        }
                                    } else {
                                        return -1;
                                    }
                                } while (str2.charAt(i10) != '/');
                                i11 = iM93917l0 + 2;
                                str = str2;
                            }
                        }
                        return i11;
                    }
                    if (str.charAt(i11 + 1) != '-') {
                        return i11;
                    }
                    str2 = str;
                    int iM93917l1 = C19614g0.m93917l0(str2, '\n', i11 + 2, false, 4, null);
                    if (iM93917l1 < 0) {
                        return -1;
                    }
                    i11 = iM93917l1 + 1;
                    str = str2;
                }
            }
            return -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        
            if (r5.equals("END") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
        
            if (r5.equals("COM") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
        
            return p507o5.AbstractC16651c.a.b.f86551a;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final b m83470e(String str, String str2) {
            switch (str.hashCode()) {
                case 65636:
                    if (str.equals("BEG")) {
                        if (C19614g0.m93895a0(str2, "EXCLUSIVE", false, 2, null)) {
                            return b.BEGIN_EXCLUSIVE;
                        }
                        return C19614g0.m93895a0(str2, "IMMEDIATE", false, 2, null) ? b.BEGIN_IMMEDIATE : b.BEGIN_DEFERRED;
                    }
                    return null;
                case 66913:
                    break;
                case 68795:
                    break;
                case 81327:
                    if (str.equals("ROL") && !C19614g0.m93895a0(str2, " TO ", false, 2, null)) {
                        return b.ROLLBACK;
                    }
                    return null;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: f */
        public final boolean m83471f(String str) {
            int iHashCode = str.hashCode();
            if (iHashCode == 79487) {
                return str.equals("PRA");
            }
            if (iHashCode != 81978) {
                return iHashCode == 85954 && str.equals("WIT");
            }
            return str.equals("SEL");
        }

        /* JADX INFO: renamed from: o5.c$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC21748a {

            /* JADX INFO: renamed from: o5.c$a$a$a, reason: collision with other inner class name */
            public static final class C21749a extends AbstractC21748a {

                /* JADX INFO: renamed from: a */
                public static final C21749a f86550a = new C21749a();

                public C21749a() {
                    super(null);
                }
            }

            public /* synthetic */ AbstractC21748a(C15509j c15509j) {
                this();
            }

            public AbstractC21748a() {
            }
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: o5.c$d */
    public static final class d extends AbstractC16651c {

        /* JADX INFO: renamed from: k */
        public static final a f86560k = new a(null);

        /* JADX INFO: renamed from: e */
        public int[] f86561e;

        /* JADX INFO: renamed from: f */
        public long[] f86562f;

        /* JADX INFO: renamed from: g */
        public double[] f86563g;

        /* JADX INFO: renamed from: h */
        public String[] f86564h;

        /* JADX INFO: renamed from: i */
        public byte[][] f86565i;

        /* JADX INFO: renamed from: j */
        public Cursor f86566j;

        /* JADX INFO: renamed from: o5.c$d$b */
        public static final class b implements InterfaceC15910f {
            public b() {
            }

            @Override // p474m5.InterfaceC15910f
            /* JADX INFO: renamed from: c */
            public void mo6538c(InterfaceC15909e interfaceC15909e) {
                interfaceC15909e.getClass();
                int length = d.this.f86561e.length;
                for (int i10 = 1; i10 < length; i10++) {
                    int i11 = d.this.f86561e[i10];
                    if (i11 == 1) {
                        interfaceC15909e.mo6540i(i10, d.this.f86562f[i10]);
                    } else if (i11 == 2) {
                        interfaceC15909e.mo6537b(i10, d.this.f86563g[i10]);
                    } else if (i11 == 3) {
                        String str = d.this.f86564h[i10];
                        str.getClass();
                        interfaceC15909e.mo6535C0(i10, str);
                    } else if (i11 == 4) {
                        byte[] bArr = d.this.f86565i[i10];
                        bArr.getClass();
                        interfaceC15909e.mo6536S0(i10, bArr);
                    } else if (i11 == 5) {
                        interfaceC15909e.mo6544s(i10);
                    }
                }
            }

            @Override // p474m5.InterfaceC15910f
            /* JADX INFO: renamed from: g */
            public String mo6539g() {
                return d.this.m83463j();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC15907c interfaceC15907c, String str) {
            super(interfaceC15907c, str, null);
            interfaceC15907c.getClass();
            str.getClass();
            this.f86561e = new int[0];
            this.f86562f = new long[0];
            this.f86563g = new double[0];
            this.f86564h = new String[0];
            this.f86565i = new byte[0][];
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: G */
        public void mo73563G(int i10, String str) {
            str.getClass();
            m83465l();
            m83478W(3, i10);
            this.f86561e[i10] = 3;
            this.f86564h[i10] = str;
        }

        /* JADX INFO: renamed from: W */
        public final void m83478W(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.f86561e;
            if (iArr.length < i12) {
                this.f86561e = Arrays.copyOf(iArr, i12);
            }
            if (i10 == 1) {
                long[] jArr = this.f86562f;
                if (jArr.length < i12) {
                    this.f86562f = Arrays.copyOf(jArr, i12);
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.f86563g;
                if (dArr.length < i12) {
                    this.f86563g = Arrays.copyOf(dArr, i12);
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.f86564h;
                if (strArr.length < i12) {
                    this.f86564h = (String[]) Arrays.copyOf(strArr, i12);
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.f86565i;
            if (bArr.length < i12) {
                this.f86565i = (byte[][]) Arrays.copyOf(bArr, i12);
            }
        }

        /* JADX INFO: renamed from: Z */
        public final void m83479Z() {
            if (this.f86566j == null) {
                this.f86566j = m83462g().mo75798w0(new b());
            }
        }

        /* JADX INFO: renamed from: a0 */
        public final void m83480a0(Cursor cursor, int i10) {
            if (i10 < 0 || i10 >= cursor.getColumnCount()) {
                C15632a.m80247b(25, "column index out of range");
                C19620j0.m93943a();
            }
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: a1 */
        public String mo73565a1(int i10) {
            m83465l();
            Cursor cursorM83481c0 = m83481c0();
            m83480a0(cursorM83481c0, i10);
            String string = cursorM83481c0.getString(i10);
            string.getClass();
            return string;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: b */
        public void mo73566b(int i10, double d10) {
            m83465l();
            m83478W(2, i10);
            this.f86561e[i10] = 2;
            this.f86563g[i10] = d10;
        }

        /* JADX INFO: renamed from: c0 */
        public final Cursor m83481c0() {
            Cursor cursor = this.f86566j;
            if (cursor != null) {
                return cursor;
            }
            C15632a.m80247b(21, "no row");
            C19620j0.m93943a();
            return null;
        }

        @Override // p451l5.InterfaceC15635d, java.lang.AutoCloseable
        public void close() {
            if (!isClosed()) {
                mo73570u();
                reset();
            }
            m83464k(true);
        }

        @Override // p451l5.InterfaceC15635d
        public int getColumnCount() {
            m83465l();
            m83479Z();
            Cursor cursor = this.f86566j;
            if (cursor != null) {
                return cursor.getColumnCount();
            }
            return 0;
        }

        @Override // p451l5.InterfaceC15635d
        public String getColumnName(int i10) {
            m83465l();
            m83479Z();
            Cursor cursor = this.f86566j;
            if (cursor == null) {
                C18248r0.m88772a("Required value was null.");
                return null;
            }
            m83480a0(cursor, i10);
            String columnName = cursor.getColumnName(i10);
            columnName.getClass();
            return columnName;
        }

        @Override // p451l5.InterfaceC15635d
        public double getDouble(int i10) {
            m83465l();
            Cursor cursorM83481c0 = m83481c0();
            m83480a0(cursorM83481c0, i10);
            return cursorM83481c0.getDouble(i10);
        }

        @Override // p451l5.InterfaceC15635d
        public long getLong(int i10) {
            m83465l();
            Cursor cursorM83481c0 = m83481c0();
            m83480a0(cursorM83481c0, i10);
            return cursorM83481c0.getLong(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: i */
        public void mo73567i(int i10, long j10) {
            m83465l();
            m83478W(1, i10);
            this.f86561e[i10] = 1;
            this.f86562f[i10] = j10;
        }

        @Override // p451l5.InterfaceC15635d
        public boolean isNull(int i10) {
            m83465l();
            Cursor cursorM83481c0 = m83481c0();
            m83480a0(cursorM83481c0, i10);
            return cursorM83481c0.isNull(i10);
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: r1 */
        public boolean mo73568r1() {
            m83465l();
            m83479Z();
            Cursor cursor = this.f86566j;
            if (cursor != null) {
                return cursor.moveToNext();
            }
            C18248r0.m88772a("Required value was null.");
            return false;
        }

        @Override // p451l5.InterfaceC15635d
        public void reset() {
            m83465l();
            Cursor cursor = this.f86566j;
            if (cursor != null) {
                cursor.close();
            }
            this.f86566j = null;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: s */
        public void mo73569s(int i10) {
            m83465l();
            m83478W(5, i10);
            this.f86561e[i10] = 5;
        }

        @Override // p451l5.InterfaceC15635d
        /* JADX INFO: renamed from: u */
        public void mo73570u() {
            m83465l();
            this.f86561e = new int[0];
            this.f86562f = new long[0];
            this.f86563g = new double[0];
            this.f86564h = new String[0];
            this.f86565i = new byte[0][];
        }

        /* JADX INFO: renamed from: o5.c$d$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            public a() {
            }
        }
    }

    public /* synthetic */ AbstractC16651c(InterfaceC15907c interfaceC15907c, String str, C15509j c15509j) {
        this(interfaceC15907c, str);
    }
}
