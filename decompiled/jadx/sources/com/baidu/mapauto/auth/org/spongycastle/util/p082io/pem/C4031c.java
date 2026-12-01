package com.baidu.mapauto.auth.org.spongycastle.util.p082io.pem;

import com.baidu.mapauto.auth.C3930a;
import com.baidu.mapauto.auth.org.spongycastle.util.C4023d;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4024a;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4025b;
import com.baidu.mapauto.auth.org.spongycastle.util.encoders.C4026c;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Iterator;

/* JADX INFO: renamed from: com.baidu.mapauto.auth.org.spongycastle.util.io.pem.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4031c extends BufferedWriter {

    /* JADX INFO: renamed from: a */
    public char[] f20077a;

    public C4031c(StringWriter stringWriter) {
        super(stringWriter);
        this.f20077a = new char[64];
        int i10 = C4023d.f20066a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f6  */
    /* JADX INFO: renamed from: a */
    public final void m17374a(C4030b c4030b) throws IOException {
        byte[] byteArray;
        int length;
        int i10;
        char[] cArr;
        int i11;
        write("-----BEGIN RSA PUBLIC KEY-----");
        newLine();
        if (!c4030b.f20075a.isEmpty()) {
            Iterator it = c4030b.f20075a.iterator();
            while (it.hasNext()) {
                ((C4029a) it.next()).getClass();
                write((String) null);
                write(": ");
                write((String) null);
                newLine();
            }
            newLine();
        }
        byte[] bArr = c4030b.f20076b;
        C4025b c4025b = C4024a.f20067a;
        int length2 = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((length2 + 2) / 3) * 4);
        try {
            c4025b.getClass();
            int i12 = length2 % 3;
            int i13 = length2 - i12;
            for (int i14 = 0; i14 < i13; i14 += 3) {
                int i15 = bArr[i14] & 255;
                int i16 = bArr[i14 + 1] & 255;
                byte b10 = bArr[i14 + 2];
                byteArrayOutputStream.write(c4025b.f20068a[(i15 >>> 2) & 63]);
                byteArrayOutputStream.write(c4025b.f20068a[((i15 << 4) | (i16 >>> 4)) & 63]);
                byteArrayOutputStream.write(c4025b.f20068a[((i16 << 2) | ((b10 & 255) >>> 6)) & 63]);
                byteArrayOutputStream.write(c4025b.f20068a[b10 & 63]);
            }
            if (i12 != 1) {
                if (i12 == 2) {
                    int i17 = bArr[i13] & 255;
                    int i18 = bArr[i13 + 1] & 255;
                    byteArrayOutputStream.write(c4025b.f20068a[(i17 >>> 2) & 63]);
                    byteArrayOutputStream.write(c4025b.f20068a[((i17 << 4) | (i18 >>> 4)) & 63]);
                    byteArrayOutputStream.write(c4025b.f20068a[(i18 << 2) & 63]);
                }
                byteArray = byteArrayOutputStream.toByteArray();
                length = 0;
                while (length < byteArray.length) {
                    i10 = 0;
                    while (true) {
                        cArr = this.f20077a;
                        if (i10 == cArr.length || (i11 = length + i10) >= byteArray.length) {
                            break;
                        }
                        cArr[i10] = (char) byteArray[i11];
                        i10++;
                    }
                    write(cArr, 0, i10);
                    newLine();
                    length += this.f20077a.length;
                }
                write("-----END RSA PUBLIC KEY-----");
                newLine();
            }
            int i19 = bArr[i13] & 255;
            byteArrayOutputStream.write(c4025b.f20068a[(i19 >>> 2) & 63]);
            byteArrayOutputStream.write(c4025b.f20068a[(i19 << 4) & 63]);
            byteArrayOutputStream.write(61);
            byteArrayOutputStream.write(61);
            byteArray = byteArrayOutputStream.toByteArray();
            length = 0;
            while (length < byteArray.length) {
                i10 = 0;
                while (true) {
                    cArr = this.f20077a;
                    if (i10 == cArr.length) {
                        break;
                    }
                    cArr[i10] = (char) byteArray[i11];
                    i10++;
                }
                write(cArr, 0, i10);
                newLine();
                length += this.f20077a.length;
            }
            write("-----END RSA PUBLIC KEY-----");
            newLine();
        } catch (Exception e10) {
            StringBuilder sbM17285a = C3930a.m17285a("exception encoding base64 string: ");
            sbM17285a.append(e10.getMessage());
            throw new C4026c(sbM17285a.toString(), e10);
        }
    }
}
