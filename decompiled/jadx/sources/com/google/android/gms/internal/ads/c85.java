package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c85 implements Iterable<Byte>, Serializable {

    /* JADX INFO: renamed from: b */
    public static final c85 f45180b = new a85(x95.f59669a);

    /* JADX INFO: renamed from: a */
    public int f45181a = 0;

    static {
        int i10 = o75.f53717a;
    }

    /* JADX INFO: renamed from: F */
    public static c85 m47680F(byte[] bArr, int i10, int i11) {
        try {
            return m47681G(bArr, i10, i11, false);
        } catch (ca5 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    /* JADX INFO: renamed from: G */
    public static c85 m47681G(byte[] bArr, int i10, int i11, boolean z10) throws ca5 {
        if (i11 == 0) {
            return f45180b;
        }
        m47687i(i10, i10 + i11, bArr.length);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new a85(bArr2);
    }

    /* JADX INFO: renamed from: H */
    public static c85 m47682H(byte[] bArr) {
        try {
            return m47683I(bArr, false);
        } catch (ca5 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    /* JADX INFO: renamed from: I */
    public static c85 m47683I(byte[] bArr, boolean z10) throws ca5 {
        return bArr.length == 0 ? f45180b : new a85(bArr);
    }

    /* JADX INFO: renamed from: J */
    public static c85 m47684J(String str) {
        return str.isEmpty() ? f45180b : new a85(str.getBytes(StandardCharsets.UTF_8));
    }

    /* JADX INFO: renamed from: K */
    public static c85 m47685K(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? f45180b : m47689x(iterable.iterator(), size);
    }

    /* JADX INFO: renamed from: h */
    public static b85 m47686h() {
        return new b85(128);
    }

    /* JADX INFO: renamed from: i */
    public static int m47687i(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 21);
            sb2.append("Beginning index: ");
            sb2.append(i10);
            sb2.append(" < 0");
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < i10) {
            u92.m56442a(String.valueOf(i10).length() + 44 + String.valueOf(i11).length(), "Beginning index larger than ending index: ", i10, ", ", i11);
            return 0;
        }
        u92.m56442a(String.valueOf(i11).length() + 15 + String.valueOf(i12).length(), "End index: ", i11, " >= ", i12);
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ boolean m47688j(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        int i13 = i10 + i12;
        m47687i(i10, i13, bArr.length);
        m47687i(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    /* JADX INFO: renamed from: x */
    public static c85 m47689x(Iterator it, int i10) {
        if (i10 <= 0) {
            C16412h0.m82600a(String.format(Locale.ROOT, "length (%s) must be >= 1", Integer.valueOf(i10)));
            return null;
        }
        if (i10 == 1) {
            return (c85) it.next();
        }
        int i11 = i10 >>> 1;
        c85 c85VarM47689x = m47689x(it, i11);
        c85 c85VarM47689x2 = m47689x(it, i10 - i11);
        if (Integer.MAX_VALUE - c85VarM47689x.mo46096o() >= c85VarM47689x2.mo46096o()) {
            return gb5.m49683O(c85VarM47689x, c85VarM47689x2);
        }
        int iMo46096o = c85VarM47689x.mo46096o();
        int iMo46096o2 = c85VarM47689x2.mo46096o();
        StringBuilder sb2 = new StringBuilder(String.valueOf(iMo46096o).length() + 31 + String.valueOf(iMo46096o2).length());
        sb2.append("ByteString would be too long: ");
        sb2.append(iMo46096o);
        sb2.append("+");
        sb2.append(iMo46096o2);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: A */
    public abstract int mo47690A();

    /* JADX INFO: renamed from: C */
    public abstract boolean mo47691C();

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public x75 iterator() {
        return new u75(this);
    }

    /* JADX INFO: renamed from: E */
    public final boolean m47693E() {
        return mo46096o() == 0;
    }

    @Deprecated
    /* JADX INFO: renamed from: L */
    public final void m47694L(byte[] bArr, int i10, int i11, int i12) {
        m47687i(0, i12, mo46096o());
        m47687i(i11, i11 + i12, bArr.length);
        if (i12 > 0) {
            mo46099s(bArr, 0, i11, i12);
        }
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m47695e() {
        int iMo46096o = mo46096o();
        if (iMo46096o == 0) {
            return x95.f59669a;
        }
        byte[] bArr = new byte[iMo46096o];
        mo46099s(bArr, 0, 0, iMo46096o);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c85)) {
            return false;
        }
        c85 c85Var = (c85) obj;
        int iMo46096o = mo46096o();
        if (iMo46096o != c85Var.mo46096o()) {
            return false;
        }
        if (iMo46096o == 0) {
            return true;
        }
        int i10 = this.f45181a;
        int i11 = c85Var.f45181a;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return mo46103w(c85Var);
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final String m47696g(Charset charset) {
        return m47693E() ? "" : mo46102v(charset);
    }

    public final int hashCode() {
        int iMo46104y = this.f45181a;
        if (iMo46104y == 0) {
            int iMo46096o = mo46096o();
            iMo46104y = mo46104y(iMo46096o, 0, iMo46096o);
            if (iMo46104y == 0) {
                iMo46104y = 1;
            }
            this.f45181a = iMo46104y;
        }
        return iMo46104y;
    }

    /* JADX INFO: renamed from: m */
    public abstract byte mo46095m(int i10);

    /* JADX INFO: renamed from: o */
    public abstract int mo46096o();

    /* JADX INFO: renamed from: q */
    public abstract c85 mo46097q(int i10, int i11);

    /* JADX INFO: renamed from: r */
    public abstract c85 mo46098r(int i10, int i11);

    /* JADX INFO: renamed from: s */
    public abstract void mo46099s(byte[] bArr, int i10, int i11, int i12);

    /* JADX INFO: renamed from: t */
    public abstract ByteBuffer mo46100t();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        Integer numValueOf = Integer.valueOf(mo46096o());
        if (mo46096o() <= 50) {
            String[] strArr = pb5.f54372a;
            strConcat = pb5.m54211a(m47695e());
        } else {
            c85 c85VarMo46098r = mo46098r(0, 47);
            String[] strArr2 = pb5.f54372a;
            strConcat = pb5.m54211a(c85VarMo46098r.m47695e()).concat("...");
        }
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, numValueOf, strConcat);
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo46101u(t75 t75Var) throws IOException;

    /* JADX INFO: renamed from: v */
    public abstract String mo46102v(Charset charset);

    /* JADX INFO: renamed from: w */
    public abstract boolean mo46103w(c85 c85Var);

    /* JADX INFO: renamed from: y */
    public abstract int mo46104y(int i10, int i11, int i12);

    /* JADX INFO: renamed from: z */
    public abstract i85 mo46105z();
}
