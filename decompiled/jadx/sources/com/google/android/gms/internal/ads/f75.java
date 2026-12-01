package com.google.android.gms.internal.ads;

import com.baidu.tts.client.SpeechSynthesizer;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;
import java.util.Objects;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class f75 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final Reader f47401a;

    /* JADX INFO: renamed from: i */
    public long f47409i;

    /* JADX INFO: renamed from: j */
    public int f47410j;

    /* JADX INFO: renamed from: k */
    public int[] f47411k;

    /* JADX INFO: renamed from: m */
    public String[] f47413m;

    /* JADX INFO: renamed from: n */
    public int[] f47414n;

    /* JADX INFO: renamed from: b */
    public n65 f47402b = n65.LEGACY_STRICT;

    /* JADX INFO: renamed from: c */
    public final char[] f47403c = new char[1024];

    /* JADX INFO: renamed from: d */
    public int f47404d = 0;

    /* JADX INFO: renamed from: e */
    public int f47405e = 0;

    /* JADX INFO: renamed from: f */
    public int f47406f = 0;

    /* JADX INFO: renamed from: g */
    public int f47407g = 0;

    /* JADX INFO: renamed from: h */
    public int f47408h = 0;

    /* JADX INFO: renamed from: l */
    public int f47412l = 1;

    static {
        p65.f54251a = new d75();
    }

    public f75(Reader reader) {
        int[] iArr = new int[32];
        this.f47411k = iArr;
        iArr[0] = 6;
        this.f47413m = new String[32];
        this.f47414n = new int[32];
        Objects.requireNonNull(reader, "in == null");
        this.f47401a = reader;
    }

    /* JADX INFO: renamed from: A0 */
    public final IllegalStateException m49092A0(String str) throws IOException {
        int iM49098a0 = m49098a0();
        String strM49652a = g75.m49652a(m49098a0());
        String strM49097Z = m49097Z();
        int length = str.length() + 18 + strM49652a.length() + strM49097Z.length();
        String strConcat = "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iM49098a0 == 9 ? "adapter-not-null-safe" : "unexpected-json-structure");
        StringBuilder sb2 = new StringBuilder(length + 5 + strConcat.length());
        sb2.append("Expected ");
        sb2.append(str);
        sb2.append(" but was ");
        sb2.append(strM49652a);
        sb2.append(strM49097Z);
        sb2.append("\nSee ");
        sb2.append(strConcat);
        return new IllegalStateException(sb2.toString());
    }

    /* JADX INFO: renamed from: D */
    public final String m49093D() throws IOException {
        String strM49101e0;
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        if (iM49110n == 14) {
            strM49101e0 = m49102f0();
        } else if (iM49110n == 12) {
            strM49101e0 = m49101e0('\'');
        } else {
            if (iM49110n != 13) {
                throw m49092A0("a name");
            }
            strM49101e0 = m49101e0('\"');
        }
        this.f47408h = 0;
        this.f47413m[this.f47412l - 1] = strM49101e0;
        return strM49101e0;
    }

    /* JADX INFO: renamed from: F */
    public final String m49094F() throws IOException {
        String string;
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        if (iM49110n == 10) {
            string = m49102f0();
        } else if (iM49110n == 8) {
            string = m49101e0('\'');
        } else if (iM49110n == 9) {
            string = m49101e0('\"');
        } else if (iM49110n == 11) {
            string = null;
        } else if (iM49110n == 15) {
            string = Long.toString(this.f47409i);
        } else {
            if (iM49110n != 16) {
                throw m49092A0("a string");
            }
            String str = new String(this.f47403c, this.f47404d, this.f47410j);
            this.f47404d += this.f47410j;
            string = str;
        }
        this.f47408h = 0;
        int[] iArr = this.f47414n;
        int i10 = this.f47412l - 1;
        iArr[i10] = iArr[i10] + 1;
        return string;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m49095P() throws IOException {
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        if (iM49110n == 5) {
            this.f47408h = 0;
            int[] iArr = this.f47414n;
            int i10 = this.f47412l - 1;
            iArr[i10] = iArr[i10] + 1;
            return true;
        }
        if (iM49110n != 6) {
            throw m49092A0("a boolean");
        }
        this.f47408h = 0;
        int[] iArr2 = this.f47414n;
        int i11 = this.f47412l - 1;
        iArr2[i11] = iArr2[i11] + 1;
        return false;
    }

    /* JADX INFO: renamed from: W */
    public final void m49096W() throws IOException {
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        if (iM49110n != 7) {
            throw m49092A0("null");
        }
        this.f47408h = 0;
        int[] iArr = this.f47414n;
        int i10 = this.f47412l - 1;
        iArr[i10] = iArr[i10] + 1;
    }

    /* JADX INFO: renamed from: Z */
    public final String m49097Z() {
        int i10 = this.f47406f + 1;
        int i11 = this.f47404d - this.f47407g;
        StringBuilder sb2 = new StringBuilder("$");
        for (int i12 = 0; i12 < this.f47412l; i12++) {
            int i13 = this.f47411k[i12];
            switch (i13) {
                case 1:
                case 2:
                    int i14 = this.f47414n[i12];
                    sb2.append('[');
                    sb2.append(i14);
                    sb2.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb2.append('.');
                    String str = this.f47413m[i12];
                    if (str != null) {
                        sb2.append(str);
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i13).length() + 21);
                    sb3.append("Unknown scope value: ");
                    sb3.append(i13);
                    throw new AssertionError(sb3.toString());
            }
        }
        int i15 = i11 + 1;
        String string = sb2.toString();
        StringBuilder sb4 = new StringBuilder(String.valueOf(i10).length() + 17 + String.valueOf(i15).length() + 6 + string.length());
        sb4.append(" at line ");
        sb4.append(i10);
        sb4.append(" column ");
        sb4.append(i15);
        sb4.append(" path ");
        sb4.append(string);
        return sb4.toString();
    }

    /* JADX INFO: renamed from: a0 */
    public final int m49098a0() throws IOException {
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        switch (iM49110n) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m49099c(n65 n65Var) {
        Objects.requireNonNull(n65Var);
        this.f47402b = n65Var;
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m49100c0(char c10) throws IOException {
        if (c10 == '\t' || c10 == '\n' || c10 == '\f' || c10 == '\r' || c10 == ' ') {
            return false;
        }
        if (c10 != '#') {
            if (c10 == ',') {
                return false;
            }
            if (c10 != '/' && c10 != '=') {
                if (c10 == '{' || c10 == '}' || c10 == ':') {
                    return false;
                }
                if (c10 != ';') {
                    switch (c10) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        m49112p0();
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f47408h = 0;
        this.f47411k[0] = 8;
        this.f47412l = 1;
        this.f47401a.close();
    }

    /* JADX INFO: renamed from: e0 */
    public final String m49101e0(char c10) throws IOException {
        char[] cArr;
        int i10;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f47404d;
            int i12 = this.f47405e;
            int i13 = i11;
            while (true) {
                cArr = this.f47403c;
                if (i11 < i12) {
                    int i14 = i11 + 1;
                    char c11 = cArr[i11];
                    n65 n65Var = this.f47402b;
                    n65 n65Var2 = n65.STRICT;
                    if (n65Var == n65Var2 && c11 < ' ') {
                        throw m49114x0("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                    }
                    if (c11 == c10) {
                        int i15 = (i14 - i13) - 1;
                        this.f47404d = i14;
                        if (sb2 == null) {
                            return new String(cArr, i13, i15);
                        }
                        sb2.append(cArr, i13, i15);
                        return sb2.toString();
                    }
                    char c12 = '\n';
                    if (c11 == '\\') {
                        int i16 = i14 - i13;
                        int i17 = i16 - 1;
                        this.f47404d = i14;
                        if (sb2 == null) {
                            sb2 = new StringBuilder(Math.max(i16 + i16, 16));
                        }
                        sb2.append(cArr, i13, i17);
                        if (this.f47404d == this.f47405e && !m49105i0(1)) {
                            throw m49114x0("Unterminated escape sequence");
                        }
                        int i18 = this.f47404d;
                        int i19 = i18 + 1;
                        this.f47404d = i19;
                        char c13 = cArr[i18];
                        if (c13 != '\n') {
                            if (c13 == '\"') {
                                c12 = c13;
                            } else {
                                if (c13 != '\'') {
                                    if (c13 != '/' && c13 != '\\') {
                                        if (c13 == 'b') {
                                            c12 = '\b';
                                        } else if (c13 == 'f') {
                                            c12 = '\f';
                                        } else if (c13 != 'n') {
                                            if (c13 == 'r') {
                                                c12 = '\r';
                                            } else if (c13 == 't') {
                                                c12 = '\t';
                                            } else {
                                                if (c13 != 'u') {
                                                    throw m49114x0("Invalid escape sequence");
                                                }
                                                if (i18 + 5 > this.f47405e && !m49105i0(4)) {
                                                    throw m49114x0("Unterminated escape sequence");
                                                }
                                                int i20 = this.f47404d;
                                                int i21 = i20 + 4;
                                                int i22 = 0;
                                                while (i20 < i21) {
                                                    int i23 = i22 << 4;
                                                    char c14 = cArr[i20];
                                                    if (c14 >= '0' && c14 <= '9') {
                                                        i10 = c14 - '0';
                                                    } else if (c14 >= 'a' && c14 <= 'f') {
                                                        i10 = c14 - 'W';
                                                    } else {
                                                        if (c14 < 'A' || c14 > 'F') {
                                                            throw m49114x0("Malformed Unicode escape \\u".concat(new String(cArr, this.f47404d, 4)));
                                                        }
                                                        i10 = c14 - '7';
                                                    }
                                                    i22 = i23 + i10;
                                                    i20++;
                                                }
                                                this.f47404d += 4;
                                                c12 = (char) i22;
                                            }
                                        }
                                    }
                                }
                                c12 = c13;
                            }
                            sb2.append(c12);
                            i13 = this.f47404d;
                            i12 = this.f47405e;
                            i11 = i13;
                        } else {
                            if (this.f47402b == n65Var2) {
                                throw m49114x0("Cannot escape a newline character in strict mode");
                            }
                            this.f47406f++;
                            this.f47407g = i19;
                        }
                        if (this.f47402b == n65Var2) {
                            throw m49114x0("Invalid escaped character \"'\" in strict mode");
                        }
                        c12 = c13;
                        sb2.append(c12);
                        i13 = this.f47404d;
                        i12 = this.f47405e;
                        i11 = i13;
                    } else {
                        if (c11 == '\n') {
                            this.f47406f++;
                            this.f47407g = i14;
                        }
                        i11 = i14;
                    }
                }
            }
            int i24 = i11 - i13;
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max(i24 + i24, 16));
            }
            sb2.append(cArr, i13, i24);
            this.f47404d = i11;
        } while (m49105i0(1));
        throw m49114x0("Unterminated string");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    /* JADX INFO: renamed from: f0 */
    public final String m49102f0() throws IOException {
        String string;
        int i10 = 0;
        StringBuilder sb2 = null;
        while (true) {
            int i11 = 0;
            while (true) {
                int i12 = this.f47404d + i11;
                if (i12 < this.f47405e) {
                    char c10 = this.f47403c[i12];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        if (c10 != '#') {
                            if (c10 != ',') {
                                if (c10 != '/' && c10 != '=') {
                                    if (c10 != '{' && c10 != '}' && c10 != ':') {
                                        if (c10 != ';') {
                                            switch (c10) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        m49112p0();
                    }
                    i10 = i11;
                } else if (i11 >= 1024) {
                    if (sb2 == null) {
                        sb2 = new StringBuilder(Math.max(i11, 16));
                    }
                    sb2.append(this.f47403c, this.f47404d, i11);
                    this.f47404d += i11;
                    if (!m49105i0(1)) {
                    }
                } else if (!m49105i0(i11 + 1)) {
                    i10 = i11;
                }
                char[] cArr = this.f47403c;
                if (sb2 == null) {
                    string = new String(cArr, this.f47404d, i10);
                } else {
                    sb2.append(cArr, this.f47404d, i10);
                    string = sb2.toString();
                }
                this.f47404d += i10;
                return string;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m49103g() throws IOException {
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        if (iM49110n != 3) {
            throw m49092A0("BEGIN_ARRAY");
        }
        m49104h0(1);
        this.f47414n[this.f47412l - 1] = 0;
        this.f47408h = 0;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m49104h0(int i10) throws i75 {
        int i11 = this.f47412l;
        if (i11 - 1 >= 1280) {
            String strM49097Z = m49097Z();
            StringBuilder sb2 = new StringBuilder(strM49097Z.length() + 26);
            sb2.append("Nesting limit 1280 reached");
            sb2.append(strM49097Z);
            throw new i75(sb2.toString());
        }
        int[] iArr = this.f47411k;
        if (i11 == iArr.length) {
            int i12 = i11 + i11;
            this.f47411k = Arrays.copyOf(iArr, i12);
            this.f47414n = Arrays.copyOf(this.f47414n, i12);
            this.f47413m = (String[]) Arrays.copyOf(this.f47413m, i12);
        }
        int[] iArr2 = this.f47411k;
        int i13 = this.f47412l;
        this.f47412l = i13 + 1;
        iArr2[i13] = i10;
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m49105i0(int i10) throws IOException {
        int i11;
        int i12 = this.f47407g;
        int i13 = this.f47404d;
        this.f47407g = i12 - i13;
        char[] cArr = this.f47403c;
        int i14 = this.f47405e;
        if (i14 != i13) {
            int i15 = i14 - i13;
            this.f47405e = i15;
            System.arraycopy(cArr, i13, cArr, 0, i15);
        } else {
            this.f47405e = 0;
        }
        this.f47404d = 0;
        do {
            Reader reader = this.f47401a;
            int i16 = this.f47405e;
            int i17 = reader.read(cArr, i16, 1024 - i16);
            if (i17 == -1) {
                return false;
            }
            i11 = this.f47405e + i17;
            this.f47405e = i11;
            if (this.f47406f == 0 && this.f47407g == 0 && i11 > 0 && cArr[0] == 65279) {
                this.f47404d++;
                this.f47407g = 1;
                i10++;
            }
        } while (i11 < i10);
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final void m49106j() throws IOException {
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        if (iM49110n != 4) {
            throw m49092A0("END_ARRAY");
        }
        int i10 = this.f47412l;
        this.f47412l = i10 - 1;
        int[] iArr = this.f47414n;
        int i11 = i10 - 2;
        iArr[i11] = iArr[i11] + 1;
        this.f47408h = 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m49107k() throws IOException {
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        if (iM49110n != 1) {
            throw m49092A0("BEGIN_OBJECT");
        }
        m49104h0(3);
        this.f47408h = 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m49108l() throws IOException {
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        if (iM49110n != 2) {
            throw m49092A0("END_OBJECT");
        }
        int i10 = this.f47412l;
        int i11 = i10 - 1;
        this.f47412l = i11;
        this.f47413m[i11] = null;
        int[] iArr = this.f47414n;
        int i12 = i10 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f47408h = 0;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m49109m() throws IOException {
        int iM49110n = this.f47408h;
        if (iM49110n == 0) {
            iM49110n = m49110n();
        }
        return (iM49110n == 2 || iM49110n == 4 || iM49110n == 17) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x016e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0176  */
    /* JADX WARN: Code duplicated, block: B:112:0x018b  */
    /* JADX WARN: Code duplicated, block: B:115:0x019b  */
    /* JADX WARN: Code duplicated, block: B:118:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:122:0x01af  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b5 A[PHI: r2 r6
      0x01b5: PHI (r2v39 int) = (r2v38 int), (r2v41 int) binds: [B:114:0x0199, B:122:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x01b5: PHI (r6v14 int) = (r6v13 int), (r6v15 int) binds: [B:114:0x0199, B:122:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:125:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:168:0x0229  */
    /* JADX WARN: Code duplicated, block: B:169:0x022b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0231 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0237  */
    /* JADX WARN: Code duplicated, block: B:177:0x023d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x0240 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x0250  */
    /* JADX WARN: Code duplicated, block: B:186:0x0253  */
    /* JADX WARN: Code duplicated, block: B:198:0x026f  */
    /* JADX WARN: Code duplicated, block: B:200:0x0273  */
    /* JADX WARN: Code duplicated, block: B:203:0x0278  */
    /* JADX WARN: Code duplicated, block: B:208:0x0282 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x0283  */
    /* JADX WARN: Code duplicated, block: B:211:0x028d  */
    /* JADX WARN: Code duplicated, block: B:213:0x0293  */
    /* JADX WARN: Code duplicated, block: B:215:0x029a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:216:0x029b  */
    /* JADX WARN: Code duplicated, block: B:217:0x029e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:227:0x02be  */
    /* JADX WARN: Code duplicated, block: B:229:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:245:0x02f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:246:0x02f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:249:0x030b  */
    /* JADX WARN: Code duplicated, block: B:250:0x030e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0315 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x0318  */
    /* JADX WARN: Code duplicated, block: B:256:0x031f  */
    /* JADX WARN: Code duplicated, block: B:258:0x0327  */
    /* JADX WARN: Code duplicated, block: B:267:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0133  */
    /* JADX WARN: Code duplicated, block: B:92:0x0145  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0153  */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x023d, code lost:
    
        if (r3 == 0) goto L181;
     */
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m49110n() throws IOException {
        int iM49111o0;
        int iM49111o1;
        int i10;
        int iM49111o2;
        char[] cArr;
        char c10;
        String str;
        String str2;
        int i11;
        int i12;
        int length;
        int i13;
        char c11;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z10;
        long j10;
        char c12;
        long j11;
        int i19;
        boolean z11;
        int i20;
        int i21;
        int[] iArr = this.f47411k;
        int i22 = this.f47412l - 1;
        int i23 = iArr[i22];
        int i24 = 3;
        int i25 = 1;
        if (i23 != 1) {
            if (i23 == 2) {
                int iM49111o3 = m49111o0(true);
                if (iM49111o3 != 44) {
                    if (iM49111o3 == 59) {
                        m49112p0();
                    } else {
                        if (iM49111o3 != 93) {
                            throw m49114x0("Unterminated array");
                        }
                        i24 = 4;
                    }
                }
            } else if (i23 == 3 || i23 == 5) {
                int i26 = 2;
                iArr[i22] = 4;
                if (i23 != 5 || (iM49111o1 = m49111o0(true)) == 44) {
                    iM49111o0 = m49111o0(true);
                    if (iM49111o0 != 34) {
                        i24 = 13;
                    } else {
                        if (iM49111o0 != 39) {
                            m49112p0();
                            this.f47408h = 12;
                            return 12;
                        }
                        if (iM49111o0 != 125) {
                            m49112p0();
                            this.f47404d--;
                            if (m49100c0((char) iM49111o0)) {
                                throw m49114x0("Expected name");
                            }
                            i24 = 14;
                        } else {
                            if (i23 == 5) {
                                throw m49114x0("Expected name");
                            }
                            i24 = i26;
                        }
                    }
                } else {
                    if (iM49111o1 == 59) {
                        m49112p0();
                        iM49111o0 = m49111o0(true);
                        if (iM49111o0 != 34) {
                            i24 = 13;
                        } else {
                            if (iM49111o0 != 39) {
                                m49112p0();
                                this.f47408h = 12;
                                return 12;
                            }
                            if (iM49111o0 != 125) {
                                m49112p0();
                                this.f47404d--;
                                if (m49100c0((char) iM49111o0)) {
                                    throw m49114x0("Expected name");
                                }
                                i24 = 14;
                            } else if (i23 == 5) {
                                throw m49114x0("Expected name");
                            }
                        }
                    } else if (iM49111o1 != 125) {
                        throw m49114x0("Unterminated object");
                    }
                    i24 = i26;
                }
            } else if (i23 == 4) {
                iArr[i22] = 5;
                int iM49111o4 = m49111o0(true);
                if (iM49111o4 != 58) {
                    if (iM49111o4 != 61) {
                        throw m49114x0("Expected ':'");
                    }
                    m49112p0();
                    if (this.f47404d < this.f47405e || m49105i0(1)) {
                        char[] cArr2 = this.f47403c;
                        int i27 = this.f47404d;
                        if (cArr2[i27] == '>') {
                            this.f47404d = i27 + 1;
                        }
                    }
                }
            } else if (i23 == 6) {
                if (this.f47402b == n65.LENIENT) {
                    m49111o0(true);
                    int i28 = this.f47404d;
                    this.f47404d = i28 - 1;
                    if (i28 + 4 <= this.f47405e || m49105i0(5)) {
                        int i29 = this.f47404d;
                        char[] cArr3 = this.f47403c;
                        if (cArr3[i29] == ')' && cArr3[i29 + 1] == ']' && cArr3[i29 + 2] == '}' && cArr3[i29 + 3] == '\'' && cArr3[i29 + 4] == '\n') {
                            this.f47404d = i29 + 5;
                        }
                    }
                }
                this.f47411k[this.f47412l - 1] = 7;
            } else {
                if (i23 == 7) {
                    i10 = 0;
                    if (m49111o0(false) == -1) {
                        i24 = 17;
                    } else {
                        m49112p0();
                        this.f47404d--;
                    }
                } else {
                    i10 = 0;
                    if (i23 == 8) {
                        C18248r0.m88772a("JsonReader is closed");
                        return 0;
                    }
                }
                iM49111o2 = m49111o0(true);
                if (iM49111o2 != 34) {
                    if (iM49111o2 != 39) {
                        m49112p0();
                        this.f47408h = 8;
                        return 8;
                    }
                    if (iM49111o2 != 44 && iM49111o2 != 59) {
                        if (iM49111o2 != 91) {
                            if (iM49111o2 != 93) {
                                if (iM49111o2 != 123) {
                                    int i30 = this.f47404d - 1;
                                    this.f47404d = i30;
                                    cArr = this.f47403c;
                                    c10 = cArr[i30];
                                    if (c10 != 't' || c10 == 'T') {
                                        str = "TRUE";
                                        str2 = SpeechSynthesizer.PARAM_OPEN_UPLOG;
                                        i11 = 5;
                                    } else {
                                        if (c10 != 'f' && c10 != 'F') {
                                            if (c10 != 'n' && c10 != 'N') {
                                                i11 = i10;
                                                break;
                                            }
                                            str = "NULL";
                                            str2 = "null";
                                            i11 = 7;
                                            if (i11 != 0) {
                                                return i11;
                                            }
                                            i14 = this.f47404d;
                                            i15 = this.f47405e;
                                            i16 = i10;
                                            i17 = i16;
                                            i18 = i17;
                                            z10 = true;
                                            j10 = 0;
                                            while (true) {
                                                if (i14 + i16 != i15) {
                                                    c12 = cArr[i14 + i16];
                                                    j11 = 0;
                                                    if (c12 != '+') {
                                                        if (c12 != 'E' || c12 == 'e') {
                                                            if (i17 != 2 || i17 == 4) {
                                                                i17 = 5;
                                                                i16++;
                                                            }
                                                        } else if (c12 == '-') {
                                                            i19 = 6;
                                                            if (i17 == 0) {
                                                                i17 = 1;
                                                                i18 = 1;
                                                            } else {
                                                                if (i17 != 5) {
                                                                }
                                                                i17 = i19;
                                                            }
                                                            i16++;
                                                        } else if (c12 != '.') {
                                                            if (c12 >= '0' && c12 <= '9') {
                                                                if (i17 == 1 || i17 == 0) {
                                                                    j10 = -(c12 - '0');
                                                                    i17 = 2;
                                                                } else if (i17 == 2) {
                                                                    if (!z10) {
                                                                        z11 = false;
                                                                    } else if (j10 != 0) {
                                                                        z11 = true;
                                                                    }
                                                                    j10 = (10 * j10) - ((long) (c12 - '0'));
                                                                    z10 = z11 & (j10 > -922337203685477580L || (j10 == -922337203685477580L && j10 < -922337203685477580L));
                                                                } else if (i17 == 3) {
                                                                    i17 = 4;
                                                                } else if (i17 == 5 || i17 == 6) {
                                                                    i17 = 7;
                                                                }
                                                                i16++;
                                                            } else if (!m49100c0(c12)) {
                                                                if (i17 == 2) {
                                                                    if (z10) {
                                                                        if (j10 == Long.MIN_VALUE) {
                                                                            i25 = i18;
                                                                        } else if (i18 != 0) {
                                                                        }
                                                                        if (j10 == j11) {
                                                                            if (i25 == 0) {
                                                                            }
                                                                            this.f47409i = j10;
                                                                            this.f47404d += i16;
                                                                            i20 = 15;
                                                                            this.f47408h = i20;
                                                                        }
                                                                        j10 = -j10;
                                                                        this.f47409i = j10;
                                                                        this.f47404d += i16;
                                                                        i20 = 15;
                                                                        this.f47408h = i20;
                                                                    }
                                                                    i21 = 2;
                                                                    i17 = 2;
                                                                } else {
                                                                    i21 = 2;
                                                                }
                                                                if (i17 != i21 || i17 == 4 || i17 == 7) {
                                                                    this.f47410j = i16;
                                                                    i20 = 16;
                                                                    this.f47408h = i20;
                                                                }
                                                            }
                                                        } else if (i17 == 2) {
                                                            i17 = 3;
                                                            i16++;
                                                        }
                                                        if (i20 != 0) {
                                                            return i20;
                                                        }
                                                        if (m49100c0(cArr[this.f47404d])) {
                                                            throw m49114x0("Expected value");
                                                        }
                                                        m49112p0();
                                                        this.f47408h = 10;
                                                        return 10;
                                                    }
                                                    i19 = 6;
                                                    if (i17 != 5) {
                                                    }
                                                    i17 = i19;
                                                    i16++;
                                                } else if (i16 != 1024) {
                                                    if (m49105i0(i16 + 1)) {
                                                        int i31 = this.f47404d;
                                                        i15 = this.f47405e;
                                                        i14 = i31;
                                                        c12 = cArr[i14 + i16];
                                                        j11 = 0;
                                                        if (c12 != '+') {
                                                            if (c12 != 'E') {
                                                                if (i17 != 2) {
                                                                }
                                                                i17 = 5;
                                                                i16++;
                                                            } else {
                                                                if (i17 != 2) {
                                                                }
                                                                i17 = 5;
                                                                i16++;
                                                            }
                                                            if (i20 != 0) {
                                                                return i20;
                                                            }
                                                            if (m49100c0(cArr[this.f47404d])) {
                                                                throw m49114x0("Expected value");
                                                            }
                                                            m49112p0();
                                                            this.f47408h = 10;
                                                            return 10;
                                                        }
                                                        i19 = 6;
                                                        if (i17 != 5) {
                                                        }
                                                        i17 = i19;
                                                        i16++;
                                                    } else {
                                                        j11 = 0;
                                                    }
                                                    if (i17 == 2) {
                                                        if (z10) {
                                                            if (j10 == Long.MIN_VALUE) {
                                                                i25 = i18;
                                                            } else if (i18 != 0) {
                                                            }
                                                            if (j10 == j11) {
                                                                if (i25 == 0) {
                                                                }
                                                                this.f47409i = j10;
                                                                this.f47404d += i16;
                                                                i20 = 15;
                                                                this.f47408h = i20;
                                                                if (i20 != 0) {
                                                                    return i20;
                                                                }
                                                                if (m49100c0(cArr[this.f47404d])) {
                                                                    throw m49114x0("Expected value");
                                                                }
                                                                m49112p0();
                                                                this.f47408h = 10;
                                                                return 10;
                                                            }
                                                            j10 = -j10;
                                                            this.f47409i = j10;
                                                            this.f47404d += i16;
                                                            i20 = 15;
                                                            this.f47408h = i20;
                                                            if (i20 != 0) {
                                                                return i20;
                                                            }
                                                            if (m49100c0(cArr[this.f47404d])) {
                                                                throw m49114x0("Expected value");
                                                            }
                                                            m49112p0();
                                                            this.f47408h = 10;
                                                            return 10;
                                                        }
                                                        i21 = 2;
                                                        i17 = 2;
                                                    } else {
                                                        i21 = 2;
                                                    }
                                                    if (i17 != i21) {
                                                    }
                                                    this.f47410j = i16;
                                                    i20 = 16;
                                                    this.f47408h = i20;
                                                    if (i20 != 0) {
                                                        return i20;
                                                    }
                                                    if (m49100c0(cArr[this.f47404d])) {
                                                        throw m49114x0("Expected value");
                                                    }
                                                    m49112p0();
                                                    this.f47408h = 10;
                                                    return 10;
                                                }
                                                i20 = 0;
                                                if (i20 != 0) {
                                                    return i20;
                                                }
                                                if (m49100c0(cArr[this.f47404d])) {
                                                    throw m49114x0("Expected value");
                                                }
                                                m49112p0();
                                                this.f47408h = 10;
                                                return 10;
                                            }
                                        }
                                        str = "FALSE";
                                        str2 = SpeechSynthesizer.PARAM_CLOSE_UPLOG;
                                        i11 = 6;
                                    }
                                    n65 n65Var = this.f47402b;
                                    n65 n65Var2 = n65.STRICT;
                                    i12 = i10;
                                    while (true) {
                                        length = str2.length();
                                        i13 = this.f47404d;
                                        if (i12 >= length) {
                                            if ((i13 + length < this.f47405e && !m49105i0(length + 1)) || !m49100c0(cArr[this.f47404d + length])) {
                                                this.f47404d += length;
                                                this.f47408h = i11;
                                                break;
                                            }
                                            break;
                                        }
                                        if ((i13 + i12 >= this.f47405e || m49105i0(i12 + 1)) && ((c11 = cArr[this.f47404d + i12]) == str2.charAt(i12) || (n65Var != n65Var2 && c11 == str.charAt(i12)))) {
                                        }
                                        i11 = i10;
                                        break;
                                    }
                                    if (i11 != 0) {
                                        return i11;
                                    }
                                    i14 = this.f47404d;
                                    i15 = this.f47405e;
                                    i16 = i10;
                                    i17 = i16;
                                    i18 = i17;
                                    z10 = true;
                                    j10 = 0;
                                    while (true) {
                                        if (i14 + i16 != i15) {
                                            c12 = cArr[i14 + i16];
                                            j11 = 0;
                                            if (c12 != '+') {
                                                if (c12 != 'E') {
                                                    if (i17 != 2) {
                                                    }
                                                    i17 = 5;
                                                    i16++;
                                                } else {
                                                    if (i17 != 2) {
                                                    }
                                                    i17 = 5;
                                                    i16++;
                                                }
                                                if (i20 != 0) {
                                                    return i20;
                                                }
                                                if (m49100c0(cArr[this.f47404d])) {
                                                    throw m49114x0("Expected value");
                                                }
                                                m49112p0();
                                                this.f47408h = 10;
                                                return 10;
                                            }
                                            i19 = 6;
                                            if (i17 != 5) {
                                            }
                                            i17 = i19;
                                            i16++;
                                        } else if (i16 != 1024) {
                                            if (m49105i0(i16 + 1)) {
                                                j11 = 0;
                                            } else {
                                                int i32 = this.f47404d;
                                                i15 = this.f47405e;
                                                i14 = i32;
                                                c12 = cArr[i14 + i16];
                                                j11 = 0;
                                                if (c12 != '+') {
                                                    if (c12 != 'E') {
                                                        if (i17 != 2) {
                                                        }
                                                        i17 = 5;
                                                        i16++;
                                                    } else {
                                                        if (i17 != 2) {
                                                        }
                                                        i17 = 5;
                                                        i16++;
                                                    }
                                                    if (i20 != 0) {
                                                        return i20;
                                                    }
                                                    if (m49100c0(cArr[this.f47404d])) {
                                                        throw m49114x0("Expected value");
                                                    }
                                                    m49112p0();
                                                    this.f47408h = 10;
                                                    return 10;
                                                }
                                                i19 = 6;
                                                if (i17 != 5) {
                                                }
                                                i17 = i19;
                                                i16++;
                                            }
                                            if (i17 == 2) {
                                                if (z10) {
                                                    if (j10 == Long.MIN_VALUE) {
                                                        i25 = i18;
                                                    } else if (i18 != 0) {
                                                    }
                                                    if (j10 == j11) {
                                                        if (i25 == 0) {
                                                        }
                                                        this.f47409i = j10;
                                                        this.f47404d += i16;
                                                        i20 = 15;
                                                        this.f47408h = i20;
                                                        if (i20 != 0) {
                                                            return i20;
                                                        }
                                                        if (m49100c0(cArr[this.f47404d])) {
                                                            throw m49114x0("Expected value");
                                                        }
                                                        m49112p0();
                                                        this.f47408h = 10;
                                                        return 10;
                                                    }
                                                    j10 = -j10;
                                                    this.f47409i = j10;
                                                    this.f47404d += i16;
                                                    i20 = 15;
                                                    this.f47408h = i20;
                                                    if (i20 != 0) {
                                                        return i20;
                                                    }
                                                    if (m49100c0(cArr[this.f47404d])) {
                                                        throw m49114x0("Expected value");
                                                    }
                                                    m49112p0();
                                                    this.f47408h = 10;
                                                    return 10;
                                                }
                                                i21 = 2;
                                                i17 = 2;
                                            } else {
                                                i21 = 2;
                                            }
                                            if (i17 != i21) {
                                            }
                                            this.f47410j = i16;
                                            i20 = 16;
                                            this.f47408h = i20;
                                            if (i20 != 0) {
                                                return i20;
                                            }
                                            if (m49100c0(cArr[this.f47404d])) {
                                                throw m49114x0("Expected value");
                                            }
                                            m49112p0();
                                            this.f47408h = 10;
                                            return 10;
                                        }
                                        i20 = 0;
                                        if (i20 != 0) {
                                            return i20;
                                        }
                                        if (m49100c0(cArr[this.f47404d])) {
                                            throw m49114x0("Expected value");
                                        }
                                        m49112p0();
                                        this.f47408h = 10;
                                        return 10;
                                    }
                                }
                                i24 = 1;
                            } else if (i23 == 1) {
                                i24 = 4;
                            }
                        }
                    }
                    if (i23 == 1 && i23 != 2) {
                        throw m49114x0("Unexpected value");
                    }
                    m49112p0();
                    this.f47404d--;
                    this.f47408h = 7;
                    return 7;
                }
                i24 = 9;
            }
            this.f47408h = i24;
            return i24;
        }
        iArr[i22] = 2;
        i10 = 0;
        iM49111o2 = m49111o0(true);
        if (iM49111o2 != 34) {
            if (iM49111o2 != 39) {
                m49112p0();
                this.f47408h = 8;
                return 8;
            }
            if (iM49111o2 != 44) {
                if (iM49111o2 != 91) {
                    if (iM49111o2 != 93) {
                        if (iM49111o2 != 123) {
                            int i33 = this.f47404d - 1;
                            this.f47404d = i33;
                            cArr = this.f47403c;
                            c10 = cArr[i33];
                            if (c10 != 't') {
                                str = "TRUE";
                                str2 = SpeechSynthesizer.PARAM_OPEN_UPLOG;
                                i11 = 5;
                                n65 n65Var3 = this.f47402b;
                                n65 n65Var4 = n65.STRICT;
                                i12 = i10;
                                while (true) {
                                    length = str2.length();
                                    i13 = this.f47404d;
                                    if (i12 >= length) {
                                        if (i13 + length < this.f47405e) {
                                        }
                                        this.f47404d += length;
                                        this.f47408h = i11;
                                        break;
                                    }
                                    i12 = i13 + i12 >= this.f47405e ? i12 + 1 : i12 + 1;
                                }
                                if (i11 != 0) {
                                    return i11;
                                }
                                i14 = this.f47404d;
                                i15 = this.f47405e;
                                i16 = i10;
                                i17 = i16;
                                i18 = i17;
                                z10 = true;
                                j10 = 0;
                                while (true) {
                                    if (i14 + i16 != i15) {
                                        c12 = cArr[i14 + i16];
                                        j11 = 0;
                                        if (c12 != '+') {
                                            if (c12 != 'E') {
                                                if (i17 != 2) {
                                                }
                                                i17 = 5;
                                                i16++;
                                            } else {
                                                if (i17 != 2) {
                                                }
                                                i17 = 5;
                                                i16++;
                                            }
                                            if (i20 != 0) {
                                                return i20;
                                            }
                                            if (m49100c0(cArr[this.f47404d])) {
                                                throw m49114x0("Expected value");
                                            }
                                            m49112p0();
                                            this.f47408h = 10;
                                            return 10;
                                        }
                                        i19 = 6;
                                        if (i17 != 5) {
                                        }
                                        i17 = i19;
                                        i16++;
                                    } else if (i16 != 1024) {
                                        if (m49105i0(i16 + 1)) {
                                            j11 = 0;
                                        } else {
                                            int i34 = this.f47404d;
                                            i15 = this.f47405e;
                                            i14 = i34;
                                            c12 = cArr[i14 + i16];
                                            j11 = 0;
                                            if (c12 != '+') {
                                                if (c12 != 'E') {
                                                    if (i17 != 2) {
                                                    }
                                                    i17 = 5;
                                                    i16++;
                                                } else {
                                                    if (i17 != 2) {
                                                    }
                                                    i17 = 5;
                                                    i16++;
                                                }
                                                if (i20 != 0) {
                                                    return i20;
                                                }
                                                if (m49100c0(cArr[this.f47404d])) {
                                                    throw m49114x0("Expected value");
                                                }
                                                m49112p0();
                                                this.f47408h = 10;
                                                return 10;
                                            }
                                            i19 = 6;
                                            if (i17 != 5) {
                                            }
                                            i17 = i19;
                                            i16++;
                                        }
                                        if (i17 == 2) {
                                            if (z10) {
                                                if (j10 == Long.MIN_VALUE) {
                                                    i25 = i18;
                                                } else if (i18 != 0) {
                                                }
                                                if (j10 == j11) {
                                                    if (i25 == 0) {
                                                    }
                                                    this.f47409i = j10;
                                                    this.f47404d += i16;
                                                    i20 = 15;
                                                    this.f47408h = i20;
                                                    if (i20 != 0) {
                                                        return i20;
                                                    }
                                                    if (m49100c0(cArr[this.f47404d])) {
                                                        throw m49114x0("Expected value");
                                                    }
                                                    m49112p0();
                                                    this.f47408h = 10;
                                                    return 10;
                                                }
                                                j10 = -j10;
                                                this.f47409i = j10;
                                                this.f47404d += i16;
                                                i20 = 15;
                                                this.f47408h = i20;
                                                if (i20 != 0) {
                                                    return i20;
                                                }
                                                if (m49100c0(cArr[this.f47404d])) {
                                                    throw m49114x0("Expected value");
                                                }
                                                m49112p0();
                                                this.f47408h = 10;
                                                return 10;
                                            }
                                            i21 = 2;
                                            i17 = 2;
                                        } else {
                                            i21 = 2;
                                        }
                                        if (i17 != i21) {
                                        }
                                        this.f47410j = i16;
                                        i20 = 16;
                                        this.f47408h = i20;
                                        if (i20 != 0) {
                                            return i20;
                                        }
                                        if (m49100c0(cArr[this.f47404d])) {
                                            throw m49114x0("Expected value");
                                        }
                                        m49112p0();
                                        this.f47408h = 10;
                                        return 10;
                                    }
                                    i20 = 0;
                                    if (i20 != 0) {
                                        return i20;
                                    }
                                    if (m49100c0(cArr[this.f47404d])) {
                                        throw m49114x0("Expected value");
                                    }
                                    m49112p0();
                                    this.f47408h = 10;
                                    return 10;
                                }
                            }
                            str = "TRUE";
                            str2 = SpeechSynthesizer.PARAM_OPEN_UPLOG;
                            i11 = 5;
                            n65 n65Var5 = this.f47402b;
                            n65 n65Var6 = n65.STRICT;
                            i12 = i10;
                            while (true) {
                                length = str2.length();
                                i13 = this.f47404d;
                                if (i12 >= length) {
                                    if (i13 + length < this.f47405e) {
                                    }
                                    this.f47404d += length;
                                    this.f47408h = i11;
                                    break;
                                }
                                if (i13 + i12 >= this.f47405e) {
                                }
                            }
                            if (i11 != 0) {
                                return i11;
                            }
                            i14 = this.f47404d;
                            i15 = this.f47405e;
                            i16 = i10;
                            i17 = i16;
                            i18 = i17;
                            z10 = true;
                            j10 = 0;
                            while (true) {
                                if (i14 + i16 != i15) {
                                    c12 = cArr[i14 + i16];
                                    j11 = 0;
                                    if (c12 != '+') {
                                        if (c12 != 'E') {
                                            if (i17 != 2) {
                                            }
                                            i17 = 5;
                                            i16++;
                                        } else {
                                            if (i17 != 2) {
                                            }
                                            i17 = 5;
                                            i16++;
                                        }
                                        if (i20 != 0) {
                                            return i20;
                                        }
                                        if (m49100c0(cArr[this.f47404d])) {
                                            throw m49114x0("Expected value");
                                        }
                                        m49112p0();
                                        this.f47408h = 10;
                                        return 10;
                                    }
                                    i19 = 6;
                                    if (i17 != 5) {
                                    }
                                    i17 = i19;
                                    i16++;
                                } else if (i16 != 1024) {
                                    if (m49105i0(i16 + 1)) {
                                        j11 = 0;
                                    } else {
                                        int i35 = this.f47404d;
                                        i15 = this.f47405e;
                                        i14 = i35;
                                        c12 = cArr[i14 + i16];
                                        j11 = 0;
                                        if (c12 != '+') {
                                            if (c12 != 'E') {
                                                if (i17 != 2) {
                                                }
                                                i17 = 5;
                                                i16++;
                                            } else {
                                                if (i17 != 2) {
                                                }
                                                i17 = 5;
                                                i16++;
                                            }
                                            if (i20 != 0) {
                                                return i20;
                                            }
                                            if (m49100c0(cArr[this.f47404d])) {
                                                throw m49114x0("Expected value");
                                            }
                                            m49112p0();
                                            this.f47408h = 10;
                                            return 10;
                                        }
                                        i19 = 6;
                                        if (i17 != 5) {
                                        }
                                        i17 = i19;
                                        i16++;
                                    }
                                    if (i17 == 2) {
                                        if (z10) {
                                            if (j10 == Long.MIN_VALUE) {
                                                i25 = i18;
                                            } else if (i18 != 0) {
                                            }
                                            if (j10 == j11) {
                                                if (i25 == 0) {
                                                }
                                                this.f47409i = j10;
                                                this.f47404d += i16;
                                                i20 = 15;
                                                this.f47408h = i20;
                                                if (i20 != 0) {
                                                    return i20;
                                                }
                                                if (m49100c0(cArr[this.f47404d])) {
                                                    throw m49114x0("Expected value");
                                                }
                                                m49112p0();
                                                this.f47408h = 10;
                                                return 10;
                                            }
                                            j10 = -j10;
                                            this.f47409i = j10;
                                            this.f47404d += i16;
                                            i20 = 15;
                                            this.f47408h = i20;
                                            if (i20 != 0) {
                                                return i20;
                                            }
                                            if (m49100c0(cArr[this.f47404d])) {
                                                throw m49114x0("Expected value");
                                            }
                                            m49112p0();
                                            this.f47408h = 10;
                                            return 10;
                                        }
                                        i21 = 2;
                                        i17 = 2;
                                    } else {
                                        i21 = 2;
                                    }
                                    if (i17 != i21) {
                                    }
                                    this.f47410j = i16;
                                    i20 = 16;
                                    this.f47408h = i20;
                                    if (i20 != 0) {
                                        return i20;
                                    }
                                    if (m49100c0(cArr[this.f47404d])) {
                                        throw m49114x0("Expected value");
                                    }
                                    m49112p0();
                                    this.f47408h = 10;
                                    return 10;
                                }
                                i20 = 0;
                                if (i20 != 0) {
                                    return i20;
                                }
                                if (m49100c0(cArr[this.f47404d])) {
                                    throw m49114x0("Expected value");
                                }
                                m49112p0();
                                this.f47408h = 10;
                                return 10;
                            }
                            i11 = i10;
                            if (i11 != 0) {
                                return i11;
                            }
                            i14 = this.f47404d;
                            i15 = this.f47405e;
                            i16 = i10;
                            i17 = i16;
                            i18 = i17;
                            z10 = true;
                            j10 = 0;
                            while (true) {
                                if (i14 + i16 != i15) {
                                    c12 = cArr[i14 + i16];
                                    j11 = 0;
                                    if (c12 != '+') {
                                        if (c12 != 'E') {
                                            if (i17 != 2) {
                                            }
                                            i17 = 5;
                                            i16++;
                                        } else {
                                            if (i17 != 2) {
                                            }
                                            i17 = 5;
                                            i16++;
                                        }
                                        if (i20 != 0) {
                                            return i20;
                                        }
                                        if (m49100c0(cArr[this.f47404d])) {
                                            throw m49114x0("Expected value");
                                        }
                                        m49112p0();
                                        this.f47408h = 10;
                                        return 10;
                                    }
                                    i19 = 6;
                                    if (i17 != 5) {
                                    }
                                    i17 = i19;
                                    i16++;
                                } else if (i16 != 1024) {
                                    if (m49105i0(i16 + 1)) {
                                        j11 = 0;
                                    } else {
                                        int i36 = this.f47404d;
                                        i15 = this.f47405e;
                                        i14 = i36;
                                        c12 = cArr[i14 + i16];
                                        j11 = 0;
                                        if (c12 != '+') {
                                            if (c12 != 'E') {
                                                if (i17 != 2) {
                                                }
                                                i17 = 5;
                                                i16++;
                                            } else {
                                                if (i17 != 2) {
                                                }
                                                i17 = 5;
                                                i16++;
                                            }
                                            if (i20 != 0) {
                                                return i20;
                                            }
                                            if (m49100c0(cArr[this.f47404d])) {
                                                throw m49114x0("Expected value");
                                            }
                                            m49112p0();
                                            this.f47408h = 10;
                                            return 10;
                                        }
                                        i19 = 6;
                                        if (i17 != 5) {
                                        }
                                        i17 = i19;
                                        i16++;
                                    }
                                    if (i17 == 2) {
                                        if (z10) {
                                            if (j10 == Long.MIN_VALUE) {
                                                i25 = i18;
                                            } else if (i18 != 0) {
                                            }
                                            if (j10 == j11) {
                                                if (i25 == 0) {
                                                }
                                                this.f47409i = j10;
                                                this.f47404d += i16;
                                                i20 = 15;
                                                this.f47408h = i20;
                                                if (i20 != 0) {
                                                    return i20;
                                                }
                                                if (m49100c0(cArr[this.f47404d])) {
                                                    throw m49114x0("Expected value");
                                                }
                                                m49112p0();
                                                this.f47408h = 10;
                                                return 10;
                                            }
                                            j10 = -j10;
                                            this.f47409i = j10;
                                            this.f47404d += i16;
                                            i20 = 15;
                                            this.f47408h = i20;
                                            if (i20 != 0) {
                                                return i20;
                                            }
                                            if (m49100c0(cArr[this.f47404d])) {
                                                throw m49114x0("Expected value");
                                            }
                                            m49112p0();
                                            this.f47408h = 10;
                                            return 10;
                                        }
                                        i21 = 2;
                                        i17 = 2;
                                    } else {
                                        i21 = 2;
                                    }
                                    if (i17 != i21) {
                                    }
                                    this.f47410j = i16;
                                    i20 = 16;
                                    this.f47408h = i20;
                                    if (i20 != 0) {
                                        return i20;
                                    }
                                    if (m49100c0(cArr[this.f47404d])) {
                                        throw m49114x0("Expected value");
                                    }
                                    m49112p0();
                                    this.f47408h = 10;
                                    return 10;
                                }
                                i20 = 0;
                                if (i20 != 0) {
                                    return i20;
                                }
                                if (m49100c0(cArr[this.f47404d])) {
                                    throw m49114x0("Expected value");
                                }
                                m49112p0();
                                this.f47408h = 10;
                                return 10;
                            }
                        }
                        i24 = 1;
                    } else if (i23 == 1) {
                        i24 = 4;
                    }
                }
            }
            if (i23 == 1) {
            }
            m49112p0();
            this.f47404d--;
            this.f47408h = 7;
            return 7;
        }
        i24 = 9;
        this.f47408h = i24;
        return i24;
    }

    /* JADX INFO: renamed from: o0 */
    public final int m49111o0(boolean z10) throws IOException {
        int i10 = this.f47404d;
        int i11 = this.f47405e;
        while (true) {
            if (i10 == i11) {
                this.f47404d = i10;
                if (!m49105i0(1)) {
                    if (z10) {
                        throw new EOFException("End of input".concat(m49097Z()));
                    }
                    return -1;
                }
                i10 = this.f47404d;
                i11 = this.f47405e;
            }
            char[] cArr = this.f47403c;
            int i12 = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '\n') {
                this.f47406f++;
                this.f47407g = i12;
            } else if (c10 != ' ' && c10 != '\r' && c10 != '\t') {
                if (c10 == '/') {
                    this.f47404d = i12;
                    if (i12 == i11) {
                        this.f47404d = i10;
                        boolean zM49105i0 = m49105i0(2);
                        this.f47404d++;
                        if (!zM49105i0) {
                            return 47;
                        }
                    }
                    m49112p0();
                    int i13 = this.f47404d;
                    char c11 = cArr[i13];
                    if (c11 == '*') {
                        this.f47404d = i13 + 1;
                        while (true) {
                            if (this.f47404d + 2 > this.f47405e && !m49105i0(2)) {
                                throw m49114x0("Unterminated comment");
                            }
                            int i14 = this.f47404d;
                            if (cArr[i14] != '\n') {
                                int i15 = 0;
                                while (true) {
                                    int i16 = this.f47404d;
                                    if (i15 >= 2) {
                                        i10 = i16 + 2;
                                        i11 = this.f47405e;
                                        break;
                                    }
                                    if (cArr[i16 + i15] != "*/".charAt(i15)) {
                                        break;
                                    }
                                    i15++;
                                }
                            } else {
                                this.f47406f++;
                                this.f47407g = i14 + 1;
                            }
                            this.f47404d++;
                        }
                    } else {
                        if (c11 != '/') {
                            return 47;
                        }
                        this.f47404d = i13 + 1;
                        m49113q0();
                        i10 = this.f47404d;
                        i11 = this.f47405e;
                    }
                } else {
                    if (c10 != '#') {
                        this.f47404d = i12;
                        return c10;
                    }
                    this.f47404d = i12;
                    m49112p0();
                    m49113q0();
                    i10 = this.f47404d;
                    i11 = this.f47405e;
                }
            }
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m49112p0() throws i75 {
        if (this.f47402b != n65.LENIENT) {
            throw m49114x0("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m49113q0() throws IOException {
        char c10;
        do {
            if (this.f47404d >= this.f47405e && !m49105i0(1)) {
                return;
            }
            char[] cArr = this.f47403c;
            int i10 = this.f47404d;
            int i11 = i10 + 1;
            this.f47404d = i11;
            c10 = cArr[i10];
            if (c10 == '\n') {
                this.f47406f++;
                this.f47407g = i11;
                return;
            }
        } while (c10 != '\r');
    }

    public final String toString() {
        return f75.class.getSimpleName().concat(m49097Z());
    }

    /* JADX INFO: renamed from: x0 */
    public final i75 m49114x0(String str) throws i75 {
        String strM49097Z = m49097Z();
        StringBuilder sb2 = new StringBuilder(str.length() + strM49097Z.length() + 79);
        sb2.append(str);
        sb2.append(strM49097Z);
        sb2.append("\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json");
        throw new i75(sb2.toString());
    }
}
