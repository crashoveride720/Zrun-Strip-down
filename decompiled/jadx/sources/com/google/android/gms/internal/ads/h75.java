package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C2923a0;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.tts.client.SpeechSynthesizer;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public final class h75 implements Closeable, Flushable {

    /* JADX INFO: renamed from: j */
    public static final Pattern f49129j = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* JADX INFO: renamed from: k */
    public static final String[] f49130k = new String[128];

    /* JADX INFO: renamed from: l */
    public static final String[] f49131l;

    /* JADX INFO: renamed from: a */
    public final Writer f49132a;

    /* JADX INFO: renamed from: b */
    public int[] f49133b = new int[32];

    /* JADX INFO: renamed from: c */
    public int f49134c = 0;

    /* JADX INFO: renamed from: d */
    public final g65 f49135d;

    /* JADX INFO: renamed from: e */
    public final String f49136e;

    /* JADX INFO: renamed from: f */
    public String f49137f;

    /* JADX INFO: renamed from: g */
    public final boolean f49138g;

    /* JADX INFO: renamed from: h */
    public n65 f49139h;

    /* JADX INFO: renamed from: i */
    public String f49140i;

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            f49130k[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = f49130k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f49131l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public h75(Writer writer) {
        boolean z10 = false;
        m50199a0(6);
        this.f49139h = n65.LEGACY_STRICT;
        Objects.requireNonNull(writer, "out == null");
        this.f49132a = writer;
        g65 g65Var = g65.f48172d;
        Objects.requireNonNull(g65Var);
        this.f49135d = g65Var;
        this.f49137f = SystemInfoUtil.COMMA;
        if (g65Var.m49647c()) {
            this.f49136e = ": ";
            if (g65Var.m49645a().isEmpty()) {
                this.f49137f = ", ";
            }
        } else {
            this.f49136e = SystemInfoUtil.COLON;
        }
        if (g65Var.m49645a().isEmpty() && g65Var.m49646b().isEmpty()) {
            z10 = true;
        }
        this.f49138g = z10;
    }

    /* JADX INFO: renamed from: D */
    public final h75 m50194D(boolean z10) throws IOException {
        m50203f0();
        m50212o0();
        this.f49132a.write(true != z10 ? SpeechSynthesizer.PARAM_CLOSE_UPLOG : SpeechSynthesizer.PARAM_OPEN_UPLOG);
        return this;
    }

    /* JADX INFO: renamed from: F */
    public final h75 m50195F(Number number) throws IOException {
        if (number == null) {
            m50196P();
            return this;
        }
        m50203f0();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.f49139h != n65.LENIENT) {
                    C16412h0.m82600a("Numeric values must be finite, but was ".concat(string));
                    return null;
                }
            } else if (cls != Float.class && cls != Double.class && !f49129j.matcher(string).matches()) {
                String strValueOf = String.valueOf(cls);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47 + string.length());
                sb2.append("String created by ");
                sb2.append(strValueOf);
                sb2.append(" is not a valid JSON number: ");
                sb2.append(string);
                throw new IllegalArgumentException(sb2.toString());
            }
        }
        m50212o0();
        this.f49132a.append((CharSequence) string);
        return this;
    }

    /* JADX INFO: renamed from: P */
    public final h75 m50196P() throws IOException {
        if (this.f49140i != null) {
            m50203f0();
        }
        m50212o0();
        this.f49132a.write("null");
        return this;
    }

    /* JADX INFO: renamed from: W */
    public final h75 m50197W(int i10, char c10) throws IOException {
        m50212o0();
        m50199a0(i10);
        this.f49132a.write(c10);
        return this;
    }

    /* JADX INFO: renamed from: Z */
    public final h75 m50198Z(int i10, int i11, char c10) throws IOException {
        int iM50201c0 = m50201c0();
        if (iM50201c0 != i11 && iM50201c0 != i10) {
            C18248r0.m88772a("Nesting problem.");
            return null;
        }
        String str = this.f49140i;
        if (str != null) {
            C18248r0.m88772a("Dangling name: ".concat(str));
            return null;
        }
        this.f49134c--;
        if (iM50201c0 == i11) {
            m50206i0();
        }
        this.f49132a.write(c10);
        return this;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m50199a0(int i10) {
        int i11 = this.f49134c;
        int[] iArr = this.f49133b;
        if (i11 == iArr.length) {
            this.f49133b = Arrays.copyOf(iArr, i11 + i11);
        }
        int[] iArr2 = this.f49133b;
        int i12 = this.f49134c;
        this.f49134c = i12 + 1;
        iArr2[i12] = i10;
    }

    /* JADX INFO: renamed from: c */
    public final void m50200c(n65 n65Var) {
        Objects.requireNonNull(n65Var);
        this.f49139h = n65Var;
    }

    /* JADX INFO: renamed from: c0 */
    public final int m50201c0() {
        int i10 = this.f49134c;
        if (i10 != 0) {
            return this.f49133b[i10 - 1];
        }
        C18248r0.m88772a("JsonWriter is closed.");
        return 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f49132a.close();
        int i10 = this.f49134c;
        if (i10 > 1 || (i10 == 1 && this.f49133b[0] != 7)) {
            C2923a0.m12816a("Incomplete document");
        } else {
            this.f49134c = 0;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m50202e0(int i10) {
        this.f49133b[this.f49134c - 1] = i10;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m50203f0() throws IOException {
        if (this.f49140i != null) {
            int iM50201c0 = m50201c0();
            if (iM50201c0 == 5) {
                this.f49132a.write(this.f49137f);
            } else if (iM50201c0 != 3) {
                C18248r0.m88772a("Nesting problem.");
                return;
            }
            m50206i0();
            m50202e0(4);
            m50205h0(this.f49140i);
            this.f49140i = null;
        }
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.f49134c != 0) {
            this.f49132a.flush();
        } else {
            C18248r0.m88772a("JsonWriter is closed.");
        }
    }

    /* JADX INFO: renamed from: g */
    public final h75 m50204g() throws IOException {
        m50203f0();
        m50197W(1, '[');
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX INFO: renamed from: h0 */
    public final void m50205h0(String str) throws IOException {
        String str2;
        Writer writer = this.f49132a;
        String[] strArr = f49130k;
        writer.write(34);
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i11 < i10) {
                        writer.write(str, i11, i10 - i11);
                    }
                    writer.write(str2);
                    i11 = i12;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i11 < i10) {
                    writer.write(str, i11, i10 - i11);
                }
                writer.write(str2);
                i11 = i12;
            }
            i10 = i12;
        }
        if (i11 < length) {
            writer.write(str, i11, length - i11);
        }
        writer.write(34);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m50206i0() throws IOException {
        if (this.f49138g) {
            return;
        }
        Writer writer = this.f49132a;
        g65 g65Var = this.f49135d;
        writer.write(g65Var.m49645a());
        int i10 = this.f49134c;
        for (int i11 = 1; i11 < i10; i11++) {
            writer.write(g65Var.m49646b());
        }
    }

    /* JADX INFO: renamed from: j */
    public final h75 m50207j() throws IOException {
        m50198Z(1, 2, ']');
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final h75 m50208k() throws IOException {
        m50203f0();
        m50197W(3, '{');
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final h75 m50209l() throws IOException {
        m50198Z(3, 5, '}');
        return this;
    }

    /* JADX INFO: renamed from: m */
    public final h75 m50210m(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.f49140i != null) {
            C18248r0.m88772a("Already wrote a name, expecting a value.");
            return null;
        }
        int iM50201c0 = m50201c0();
        if (iM50201c0 == 3 || iM50201c0 == 5) {
            this.f49140i = str;
            return this;
        }
        C18248r0.m88772a("Please begin an object before writing a name.");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final h75 m50211n(String str) throws IOException {
        if (str == null) {
            m50196P();
            return this;
        }
        m50203f0();
        m50212o0();
        m50205h0(str);
        return this;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m50212o0() throws IOException {
        int iM50201c0 = m50201c0();
        if (iM50201c0 == 1) {
            m50202e0(2);
            m50206i0();
            return;
        }
        if (iM50201c0 == 2) {
            this.f49132a.append((CharSequence) this.f49137f);
            m50206i0();
            return;
        }
        if (iM50201c0 == 4) {
            this.f49132a.append((CharSequence) this.f49136e);
            m50202e0(5);
            return;
        }
        if (iM50201c0 != 6) {
            if (iM50201c0 != 7) {
                C18248r0.m88772a("Nesting problem.");
                return;
            } else if (this.f49139h != n65.LENIENT) {
                C18248r0.m88772a("JSON must have only one top-level value.");
                return;
            }
        }
        m50202e0(7);
    }
}
