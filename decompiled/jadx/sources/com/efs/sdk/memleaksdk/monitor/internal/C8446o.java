package com.efs.sdk.memleaksdk.monitor.internal;

import com.baidu.p051a.C2896l;
import com.baidu.p055ar.C3091e0;
import com.baidu.p057b.p058a.C3531m;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Arrays;
import p490n6.C16412h0;
import p614rp.C18221f;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.o */
/* JADX INFO: loaded from: classes3.dex */
public class C8446o implements Serializable, Comparable<C8446o> {

    /* JADX INFO: renamed from: a */
    static final char[] f41134a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b */
    public static final C8446o f41135b = m44682a(new byte[0]);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: c */
    final byte[] f41136c;

    /* JADX INFO: renamed from: d */
    transient int f41137d;

    /* JADX INFO: renamed from: e */
    transient String f41138e;

    public C8446o(byte[] bArr) {
        this.f41136c = bArr;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        C8446o c8446oM44681a = m44681a(objectInputStream, objectInputStream.readInt());
        try {
            Field declaredField = C8446o.class.getDeclaredField(C11807bt.f67028aL);
            declaredField.setAccessible(true);
            declaredField.set(this, c8446oM44681a.f41136c);
        } catch (IllegalAccessException unused) {
            C3531m.m15300a();
        } catch (NoSuchFieldException unused2) {
            C3531m.m15300a();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.f41136c.length);
        objectOutputStream.write(this.f41136c);
    }

    /* JADX INFO: renamed from: a */
    public C8446o mo44685a(int i10, int i11) {
        if (i10 < 0) {
            C16412h0.m82600a("beginIndex < 0");
            return null;
        }
        byte[] bArr = this.f41136c;
        if (i11 > bArr.length) {
            C2896l.m12728a("endIndex > length(", this.f41136c.length, ")");
            return null;
        }
        int i12 = i11 - i10;
        if (i12 < 0) {
            C16412h0.m82600a("endIndex < beginIndex");
            return null;
        }
        if (i10 == 0 && i11 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i10, bArr2, 0, i12);
        return new C8446o(bArr2);
    }

    /* JADX INFO: renamed from: b */
    public String mo44689b() {
        byte[] bArr = this.f41136c;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = f41134a;
            cArr[i10] = cArr2[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: c */
    public int mo44690c() {
        return this.f41136c.length;
    }

    /* JADX INFO: renamed from: d */
    public byte[] mo44691d() {
        return (byte[]) this.f41136c.clone();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8446o) {
            C8446o c8446o = (C8446o) obj;
            int iMo44690c = c8446o.mo44690c();
            byte[] bArr = this.f41136c;
            if (iMo44690c == bArr.length && c8446o.mo44688a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.f41137d;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = Arrays.hashCode(this.f41136c);
        this.f41137d = iHashCode;
        return iHashCode;
    }

    public String toString() {
        if (this.f41136c.length == 0) {
            return "[size=0]";
        }
        String strMo44686a = mo44686a();
        int iM44680a = m44680a(strMo44686a, 64);
        if (iM44680a == -1) {
            if (this.f41136c.length <= 64) {
                return "[hex=" + mo44689b() + "]";
            }
            return "[size=" + this.f41136c.length + " hex=" + mo44685a(0, 64).mo44689b() + "…]";
        }
        String strReplace = strMo44686a.substring(0, iM44680a).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (iM44680a >= strMo44686a.length()) {
            return "[text=" + strReplace + "]";
        }
        return "[size=" + this.f41136c.length + " text=" + strReplace + "…]";
    }

    /* JADX INFO: renamed from: a */
    public String mo44686a() {
        String str = this.f41138e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f41136c, C8455x.f41159a);
        this.f41138e = str2;
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static C8446o m44681a(InputStream inputStream, int i10) throws IOException {
        if (inputStream == null) {
            C16412h0.m82600a("in == null");
            return null;
        }
        if (i10 >= 0) {
            byte[] bArr = new byte[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = inputStream.read(bArr, i11, i10 - i11);
                if (i12 == -1) {
                    C18221f.m88573a();
                    return null;
                }
                i11 += i12;
            }
            return new C8446o(bArr);
        }
        C3091e0.m13616a("byteCount < 0: ", i10);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C8446o m44682a(byte... bArr) {
        if (bArr != null) {
            return new C8446o((byte[]) bArr.clone());
        }
        C16412h0.m82600a("data == null");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public byte mo44683a(int i10) {
        return this.f41136c[i10];
    }

    /* JADX INFO: renamed from: a */
    public boolean mo44687a(int i10, C8446o c8446o, int i11, int i12) {
        return c8446o.mo44688a(i11, this.f41136c, i10, i12);
    }

    /* JADX INFO: renamed from: a */
    public boolean mo44688a(int i10, byte[] bArr, int i11, int i12) {
        if (i10 < 0) {
            return false;
        }
        byte[] bArr2 = this.f41136c;
        return i10 <= bArr2.length - i12 && i11 >= 0 && i11 <= bArr.length - i12 && C8455x.m44711a(bArr2, i10, bArr, i11, i12);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C8446o c8446o) {
        int iMo44690c = mo44690c();
        int iMo44690c2 = c8446o.mo44690c();
        int iMin = Math.min(iMo44690c, iMo44690c2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iMo44683a = mo44683a(i10) & 255;
            int iMo44683a2 = c8446o.mo44683a(i10) & 255;
            if (iMo44683a != iMo44683a2) {
                return iMo44683a < iMo44683a2 ? -1 : 1;
            }
        }
        if (iMo44690c == iMo44690c2) {
            return 0;
        }
        return iMo44690c < iMo44690c2 ? -1 : 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m44680a(String str, int i10) {
        int length = str.length();
        int iCharCount = 0;
        int i11 = 0;
        while (iCharCount < length) {
            if (i11 == i10) {
                return iCharCount;
            }
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((Character.isISOControl(iCodePointAt) && iCodePointAt != 10 && iCodePointAt != 13) || iCodePointAt == 65533) {
                return -1;
            }
            i11++;
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.length();
    }
}
