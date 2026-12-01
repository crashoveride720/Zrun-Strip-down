package p298e5;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.qix.library.command.CommandCode;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: e5.i */
/* JADX INFO: loaded from: classes.dex */
public class C13279i {

    /* JADX INFO: renamed from: a */
    public static final byte[] f74882a = {CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 111, 0};

    /* JADX INFO: renamed from: b */
    public static final byte[] f74883b = {CommandCode.COMMAND_WECHAT_MSG_DEVICE_REQ_INFO, CommandCode.COMMAND_WECHAT_MSG_APP_SEND_INFO, 109, 0};

    /* JADX INFO: renamed from: A */
    public static void m71498A(byte[] bArr, int i10, int i11, C13272b c13272b) {
        int iM71527m = m71527m(i10, i11, c13272b.f74865g);
        int i12 = iM71527m / 8;
        bArr[i12] = (byte) ((1 << (iM71527m % 8)) | bArr[i12]);
    }

    /* JADX INFO: renamed from: B */
    public static void m71499B(InputStream inputStream) throws IOException {
        C13273c.m71485h(inputStream);
        int iM71487j = C13273c.m71487j(inputStream);
        if (iM71487j == 6 || iM71487j == 7) {
            return;
        }
        while (iM71487j > 0) {
            C13273c.m71487j(inputStream);
            for (int iM71487j2 = C13273c.m71487j(inputStream); iM71487j2 > 0; iM71487j2--) {
                C13273c.m71485h(inputStream);
            }
            iM71487j--;
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m71500C(OutputStream outputStream, byte[] bArr, C13272b[] c13272bArr) throws IOException {
        if (Arrays.equals(bArr, C13280j.f74884a)) {
            m71513P(outputStream, c13272bArr);
            return true;
        }
        if (Arrays.equals(bArr, C13280j.f74885b)) {
            m71512O(outputStream, c13272bArr);
            return true;
        }
        if (Arrays.equals(bArr, C13280j.f74887d)) {
            m71510M(outputStream, c13272bArr);
            return true;
        }
        if (Arrays.equals(bArr, C13280j.f74886c)) {
            m71511N(outputStream, c13272bArr);
            return true;
        }
        if (!Arrays.equals(bArr, C13280j.f74888e)) {
            return false;
        }
        m71509L(outputStream, c13272bArr);
        return true;
    }

    /* JADX INFO: renamed from: D */
    public static void m71501D(OutputStream outputStream, C13272b c13272b) throws IOException {
        int[] iArr = c13272b.f74866h;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = iArr[i10];
            C13273c.m71493p(outputStream, i12 - i11);
            i10++;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: E */
    public static C13281k m71502E(C13272b[] c13272bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            C13273c.m71493p(byteArrayOutputStream, c13272bArr.length);
            int i10 = 2;
            for (C13272b c13272b : c13272bArr) {
                C13273c.m71494q(byteArrayOutputStream, c13272b.f74861c);
                C13273c.m71494q(byteArrayOutputStream, c13272b.f74862d);
                C13273c.m71494q(byteArrayOutputStream, c13272b.f74865g);
                String strM71524j = m71524j(c13272b.f74859a, c13272b.f74860b, C13280j.f74884a);
                int iM71488k = C13273c.m71488k(strM71524j);
                C13273c.m71493p(byteArrayOutputStream, iM71488k);
                i10 = i10 + 14 + iM71488k;
                C13273c.m71491n(byteArrayOutputStream, strM71524j);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i10 == byteArray.length) {
                C13281k c13281k = new C13281k(EnumC13274d.DEX_FILES, i10, byteArray, false);
                byteArrayOutputStream.close();
                return c13281k;
            }
            throw C13273c.m71480c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: F */
    public static void m71503F(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f74882a);
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: G */
    public static void m71504G(OutputStream outputStream, C13272b c13272b) throws IOException {
        m71508K(outputStream, c13272b);
        m71501D(outputStream, c13272b);
        m71506I(outputStream, c13272b);
    }

    /* JADX INFO: renamed from: H */
    public static void m71505H(OutputStream outputStream, C13272b c13272b, String str) throws IOException {
        C13273c.m71493p(outputStream, C13273c.m71488k(str));
        C13273c.m71493p(outputStream, c13272b.f74863e);
        C13273c.m71494q(outputStream, c13272b.f74864f);
        C13273c.m71494q(outputStream, c13272b.f74861c);
        C13273c.m71494q(outputStream, c13272b.f74865g);
        C13273c.m71491n(outputStream, str);
    }

    /* JADX INFO: renamed from: I */
    public static void m71506I(OutputStream outputStream, C13272b c13272b) throws IOException {
        byte[] bArr = new byte[m71525k(c13272b.f74865g)];
        for (Map.Entry<Integer, Integer> entry : c13272b.f74867i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                m71498A(bArr, 2, iIntValue, c13272b);
            }
            if ((iIntValue2 & 4) != 0) {
                m71498A(bArr, 4, iIntValue, c13272b);
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: J */
    public static void m71507J(OutputStream outputStream, int i10, C13272b c13272b) throws IOException {
        byte[] bArr = new byte[m71526l(i10, c13272b.f74865g)];
        for (Map.Entry<Integer, Integer> entry : c13272b.f74867i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int i11 = 0;
            for (int i12 = 1; i12 <= 4; i12 <<= 1) {
                if (i12 != 1 && (i12 & i10) != 0) {
                    if ((i12 & iIntValue2) == i12) {
                        int i13 = (c13272b.f74865g * i11) + iIntValue;
                        int i14 = i13 / 8;
                        bArr[i14] = (byte) ((1 << (i13 % 8)) | bArr[i14]);
                    }
                    i11++;
                }
            }
        }
        outputStream.write(bArr);
    }

    /* JADX INFO: renamed from: K */
    public static void m71508K(OutputStream outputStream, C13272b c13272b) throws IOException {
        int i10 = 0;
        for (Map.Entry<Integer, Integer> entry : c13272b.f74867i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                C13273c.m71493p(outputStream, iIntValue - i10);
                C13273c.m71493p(outputStream, 0);
                i10 = iIntValue;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m71509L(OutputStream outputStream, C13272b[] c13272bArr) throws IOException {
        C13273c.m71493p(outputStream, c13272bArr.length);
        for (C13272b c13272b : c13272bArr) {
            String strM71524j = m71524j(c13272b.f74859a, c13272b.f74860b, C13280j.f74888e);
            C13273c.m71493p(outputStream, C13273c.m71488k(strM71524j));
            C13273c.m71493p(outputStream, c13272b.f74867i.size());
            C13273c.m71493p(outputStream, c13272b.f74866h.length);
            C13273c.m71494q(outputStream, c13272b.f74861c);
            C13273c.m71491n(outputStream, strM71524j);
            Iterator<Integer> it = c13272b.f74867i.keySet().iterator();
            while (it.hasNext()) {
                C13273c.m71493p(outputStream, it.next().intValue());
            }
            for (int i10 : c13272b.f74866h) {
                C13273c.m71493p(outputStream, i10);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public static void m71510M(OutputStream outputStream, C13272b[] c13272bArr) throws IOException {
        C13273c.m71495r(outputStream, c13272bArr.length);
        for (C13272b c13272b : c13272bArr) {
            int size = c13272b.f74867i.size() * 4;
            String strM71524j = m71524j(c13272b.f74859a, c13272b.f74860b, C13280j.f74887d);
            C13273c.m71493p(outputStream, C13273c.m71488k(strM71524j));
            C13273c.m71493p(outputStream, c13272b.f74866h.length);
            C13273c.m71494q(outputStream, size);
            C13273c.m71494q(outputStream, c13272b.f74861c);
            C13273c.m71491n(outputStream, strM71524j);
            Iterator<Integer> it = c13272b.f74867i.keySet().iterator();
            while (it.hasNext()) {
                C13273c.m71493p(outputStream, it.next().intValue());
                C13273c.m71493p(outputStream, 0);
            }
            for (int i10 : c13272b.f74866h) {
                C13273c.m71493p(outputStream, i10);
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public static void m71511N(OutputStream outputStream, C13272b[] c13272bArr) throws IOException {
        byte[] bArrM71516b = m71516b(c13272bArr, C13280j.f74886c);
        C13273c.m71495r(outputStream, c13272bArr.length);
        C13273c.m71490m(outputStream, bArrM71516b);
    }

    /* JADX INFO: renamed from: O */
    public static void m71512O(OutputStream outputStream, C13272b[] c13272bArr) throws IOException {
        byte[] bArrM71516b = m71516b(c13272bArr, C13280j.f74885b);
        C13273c.m71495r(outputStream, c13272bArr.length);
        C13273c.m71490m(outputStream, bArrM71516b);
    }

    /* JADX INFO: renamed from: P */
    public static void m71513P(OutputStream outputStream, C13272b[] c13272bArr) throws IOException {
        m71514Q(outputStream, c13272bArr);
    }

    /* JADX INFO: renamed from: Q */
    public static void m71514Q(OutputStream outputStream, C13272b[] c13272bArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(m71502E(c13272bArr));
        arrayList.add(m71517c(c13272bArr));
        arrayList.add(m71518d(c13272bArr));
        long length2 = ((long) C13280j.f74884a.length) + ((long) f74882a.length) + 4 + ((long) (arrayList.size() * 16));
        C13273c.m71494q(outputStream, arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C13281k c13281k = (C13281k) arrayList.get(i10);
            C13273c.m71494q(outputStream, c13281k.f74891a.m71497b());
            C13273c.m71494q(outputStream, length2);
            boolean z10 = c13281k.f74894d;
            byte[] bArr = c13281k.f74893c;
            if (z10) {
                long length3 = bArr.length;
                byte[] bArrM71479b = C13273c.m71479b(bArr);
                arrayList2.add(bArrM71479b);
                C13273c.m71494q(outputStream, bArrM71479b.length);
                C13273c.m71494q(outputStream, length3);
                length = bArrM71479b.length;
            } else {
                arrayList2.add(bArr);
                C13273c.m71494q(outputStream, c13281k.f74893c.length);
                C13273c.m71494q(outputStream, 0L);
                length = c13281k.f74893c.length;
            }
            length2 += (long) length;
        }
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            outputStream.write((byte[]) arrayList2.get(i11));
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m71515a(C13272b c13272b) {
        Iterator<Map.Entry<Integer, Integer>> it = c13272b.f74867i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= it.next().getValue().intValue();
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m71516b(C13272b[] c13272bArr, byte[] bArr) throws IOException {
        int i10 = 0;
        int iM71488k = 0;
        for (C13272b c13272b : c13272bArr) {
            iM71488k += C13273c.m71488k(m71524j(c13272b.f74859a, c13272b.f74860b, bArr)) + 16 + (c13272b.f74863e * 2) + c13272b.f74864f + m71525k(c13272b.f74865g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iM71488k);
        if (Arrays.equals(bArr, C13280j.f74886c)) {
            int length = c13272bArr.length;
            while (i10 < length) {
                C13272b c13272b2 = c13272bArr[i10];
                m71505H(byteArrayOutputStream, c13272b2, m71524j(c13272b2.f74859a, c13272b2.f74860b, bArr));
                m71504G(byteArrayOutputStream, c13272b2);
                i10++;
            }
        } else {
            for (C13272b c13272b3 : c13272bArr) {
                m71505H(byteArrayOutputStream, c13272b3, m71524j(c13272b3.f74859a, c13272b3.f74860b, bArr));
            }
            int length2 = c13272bArr.length;
            while (i10 < length2) {
                m71504G(byteArrayOutputStream, c13272bArr[i10]);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == iM71488k) {
            return byteArrayOutputStream.toByteArray();
        }
        throw C13273c.m71480c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iM71488k);
    }

    /* JADX INFO: renamed from: c */
    public static C13281k m71517c(C13272b[] c13272bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < c13272bArr.length; i11++) {
            try {
                C13272b c13272b = c13272bArr[i11];
                C13273c.m71493p(byteArrayOutputStream, i11);
                C13273c.m71493p(byteArrayOutputStream, c13272b.f74863e);
                i10 = i10 + 4 + (c13272b.f74863e * 2);
                m71501D(byteArrayOutputStream, c13272b);
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            C13281k c13281k = new C13281k(EnumC13274d.CLASSES, i10, byteArray, true);
            byteArrayOutputStream.close();
            return c13281k;
        }
        throw C13273c.m71480c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: d */
    public static C13281k m71518d(C13272b[] c13272bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i10 = 0;
        for (int i11 = 0; i11 < c13272bArr.length; i11++) {
            try {
                C13272b c13272b = c13272bArr[i11];
                int iM71515a = m71515a(c13272b);
                byte[] bArrM71519e = m71519e(iM71515a, c13272b);
                byte[] bArrM71520f = m71520f(c13272b);
                C13273c.m71493p(byteArrayOutputStream, i11);
                int length = bArrM71519e.length + 2 + bArrM71520f.length;
                C13273c.m71494q(byteArrayOutputStream, length);
                C13273c.m71493p(byteArrayOutputStream, iM71515a);
                byteArrayOutputStream.write(bArrM71519e);
                byteArrayOutputStream.write(bArrM71520f);
                i10 = i10 + 6 + length;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i10 == byteArray.length) {
            C13281k c13281k = new C13281k(EnumC13274d.METHODS, i10, byteArray, true);
            byteArrayOutputStream.close();
            return c13281k;
        }
        throw C13273c.m71480c("Expected size " + i10 + ", does not match actual size " + byteArray.length);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m71519e(int i10, C13272b c13272b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m71507J(byteArrayOutputStream, i10, c13272b);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m71520f(C13272b c13272b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m71508K(byteArrayOutputStream, c13272b);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th2) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m71521g(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(SystemInfoUtil.COLON, "!");
        }
        return SystemInfoUtil.COLON.equals(str2) ? str.replace("!", SystemInfoUtil.COLON) : str;
    }

    /* JADX INFO: renamed from: h */
    public static String m71522h(String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(SystemInfoUtil.COLON);
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    /* JADX INFO: renamed from: i */
    public static C13272b m71523i(C13272b[] c13272bArr, String str) {
        if (c13272bArr.length <= 0) {
            return null;
        }
        String strM71522h = m71522h(str);
        for (int i10 = 0; i10 < c13272bArr.length; i10++) {
            if (c13272bArr[i10].f74860b.equals(strM71522h)) {
                return c13272bArr[i10];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static String m71524j(String str, String str2, byte[] bArr) {
        String strM71541a = C13280j.m71541a(bArr);
        if (str.length() <= 0) {
            return m71521g(str2, strM71541a);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(SystemInfoUtil.COLON)) {
            return m71521g(str2, strM71541a);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + C13280j.m71541a(bArr) + str2;
    }

    /* JADX INFO: renamed from: k */
    public static int m71525k(int i10) {
        return m71540z(i10 * 2) / 8;
    }

    /* JADX INFO: renamed from: l */
    public static int m71526l(int i10, int i11) {
        return m71540z(Integer.bitCount(i10 & (-2)) * i11) / 8;
    }

    /* JADX INFO: renamed from: m */
    public static int m71527m(int i10, int i11, int i12) {
        if (i10 == 1) {
            throw C13273c.m71480c("HOT methods are not stored in the bitmap");
        }
        if (i10 == 2) {
            return i11;
        }
        if (i10 == 4) {
            return i11 + i12;
        }
        throw C13273c.m71480c("Unexpected flag: " + i10);
    }

    /* JADX INFO: renamed from: n */
    public static int[] m71528n(InputStream inputStream, int i10) throws IOException {
        int[] iArr = new int[i10];
        int iM71485h = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iM71485h += C13273c.m71485h(inputStream);
            iArr[i11] = iM71485h;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: o */
    public static int m71529o(BitSet bitSet, int i10, int i11) {
        int i12 = bitSet.get(m71527m(2, i10, i11)) ? 2 : 0;
        return bitSet.get(m71527m(4, i10, i11)) ? i12 | 4 : i12;
    }

    /* JADX INFO: renamed from: p */
    public static byte[] m71530p(InputStream inputStream, byte[] bArr) throws IOException {
        if (Arrays.equals(bArr, C13273c.m71481d(inputStream, bArr.length))) {
            return C13273c.m71481d(inputStream, C13280j.f74885b.length);
        }
        throw C13273c.m71480c("Invalid magic");
    }

    /* JADX INFO: renamed from: q */
    public static void m71531q(InputStream inputStream, C13272b c13272b) throws IOException {
        int iAvailable = inputStream.available() - c13272b.f74864f;
        int iM71485h = 0;
        while (inputStream.available() > iAvailable) {
            iM71485h += C13273c.m71485h(inputStream);
            c13272b.f74867i.put(Integer.valueOf(iM71485h), 1);
            for (int iM71485h2 = C13273c.m71485h(inputStream); iM71485h2 > 0; iM71485h2--) {
                m71499B(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw C13273c.m71480c("Read too much data during profile line parse");
        }
    }

    /* JADX INFO: renamed from: r */
    public static C13272b[] m71532r(InputStream inputStream, byte[] bArr, byte[] bArr2, C13272b[] c13272bArr) throws IOException {
        if (Arrays.equals(bArr, C13280j.f74889f)) {
            if (Arrays.equals(C13280j.f74884a, bArr2)) {
                throw C13273c.m71480c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return m71533s(inputStream, bArr, c13272bArr);
        }
        if (Arrays.equals(bArr, C13280j.f74890g)) {
            return m71535u(inputStream, bArr2, c13272bArr);
        }
        throw C13273c.m71480c("Unsupported meta version");
    }

    /* JADX INFO: renamed from: s */
    public static C13272b[] m71533s(InputStream inputStream, byte[] bArr, C13272b[] c13272bArr) throws IOException {
        if (!Arrays.equals(bArr, C13280j.f74889f)) {
            throw C13273c.m71480c("Unsupported meta version");
        }
        int iM71487j = C13273c.m71487j(inputStream);
        byte[] bArrM71482e = C13273c.m71482e(inputStream, (int) C13273c.m71486i(inputStream), (int) C13273c.m71486i(inputStream));
        if (inputStream.read() > 0) {
            throw C13273c.m71480c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM71482e);
        try {
            C13272b[] c13272bArrM71534t = m71534t(byteArrayInputStream, iM71487j, c13272bArr);
            byteArrayInputStream.close();
            return c13272bArrM71534t;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: t */
    public static C13272b[] m71534t(InputStream inputStream, int i10, C13272b[] c13272bArr) throws IOException {
        if (inputStream.available() == 0) {
            return new C13272b[0];
        }
        if (i10 != c13272bArr.length) {
            throw C13273c.m71480c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i10];
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iM71485h = C13273c.m71485h(inputStream);
            iArr[i11] = C13273c.m71485h(inputStream);
            strArr[i11] = C13273c.m71483f(inputStream, iM71485h);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C13272b c13272b = c13272bArr[i12];
            if (!c13272b.f74860b.equals(strArr[i12])) {
                throw C13273c.m71480c("Order of dexfiles in metadata did not match baseline");
            }
            int i13 = iArr[i12];
            c13272b.f74863e = i13;
            c13272b.f74866h = m71528n(inputStream, i13);
        }
        return c13272bArr;
    }

    /* JADX INFO: renamed from: u */
    public static C13272b[] m71535u(InputStream inputStream, byte[] bArr, C13272b[] c13272bArr) throws IOException {
        int iM71485h = C13273c.m71485h(inputStream);
        byte[] bArrM71482e = C13273c.m71482e(inputStream, (int) C13273c.m71486i(inputStream), (int) C13273c.m71486i(inputStream));
        if (inputStream.read() > 0) {
            throw C13273c.m71480c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM71482e);
        try {
            C13272b[] c13272bArrM71536v = m71536v(byteArrayInputStream, bArr, iM71485h, c13272bArr);
            byteArrayInputStream.close();
            return c13272bArrM71536v;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: v */
    public static C13272b[] m71536v(InputStream inputStream, byte[] bArr, int i10, C13272b[] c13272bArr) throws IOException {
        if (inputStream.available() == 0) {
            return new C13272b[0];
        }
        if (i10 != c13272bArr.length) {
            throw C13273c.m71480c("Mismatched number of dex files found in metadata");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            C13273c.m71485h(inputStream);
            String strM71483f = C13273c.m71483f(inputStream, C13273c.m71485h(inputStream));
            long jM71486i = C13273c.m71486i(inputStream);
            int iM71485h = C13273c.m71485h(inputStream);
            C13272b c13272bM71523i = m71523i(c13272bArr, strM71483f);
            if (c13272bM71523i == null) {
                throw C13273c.m71480c("Missing profile key: " + strM71483f);
            }
            c13272bM71523i.f74862d = jM71486i;
            int[] iArrM71528n = m71528n(inputStream, iM71485h);
            if (Arrays.equals(bArr, C13280j.f74888e)) {
                c13272bM71523i.f74863e = iM71485h;
                c13272bM71523i.f74866h = iArrM71528n;
            }
        }
        return c13272bArr;
    }

    /* JADX INFO: renamed from: w */
    public static void m71537w(InputStream inputStream, C13272b c13272b) throws IOException {
        BitSet bitSetValueOf = BitSet.valueOf(C13273c.m71481d(inputStream, C13273c.m71478a(c13272b.f74865g * 2)));
        int i10 = 0;
        while (true) {
            int i11 = c13272b.f74865g;
            if (i10 >= i11) {
                return;
            }
            int iM71529o = m71529o(bitSetValueOf, i10, i11);
            if (iM71529o != 0) {
                Integer num = c13272b.f74867i.get(Integer.valueOf(i10));
                if (num == null) {
                    num = 0;
                }
                c13272b.f74867i.put(Integer.valueOf(i10), Integer.valueOf(iM71529o | num.intValue()));
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: x */
    public static C13272b[] m71538x(InputStream inputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, C13280j.f74885b)) {
            throw C13273c.m71480c("Unsupported version");
        }
        int iM71487j = C13273c.m71487j(inputStream);
        byte[] bArrM71482e = C13273c.m71482e(inputStream, (int) C13273c.m71486i(inputStream), (int) C13273c.m71486i(inputStream));
        if (inputStream.read() > 0) {
            throw C13273c.m71480c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM71482e);
        try {
            C13272b[] c13272bArrM71539y = m71539y(byteArrayInputStream, str, iM71487j);
            byteArrayInputStream.close();
            return c13272bArrM71539y;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: y */
    public static C13272b[] m71539y(InputStream inputStream, String str, int i10) throws IOException {
        if (inputStream.available() == 0) {
            return new C13272b[0];
        }
        C13272b[] c13272bArr = new C13272b[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iM71485h = C13273c.m71485h(inputStream);
            int iM71485h2 = C13273c.m71485h(inputStream);
            c13272bArr[i11] = new C13272b(str, C13273c.m71483f(inputStream, iM71485h), C13273c.m71486i(inputStream), 0L, iM71485h2, (int) C13273c.m71486i(inputStream), (int) C13273c.m71486i(inputStream), new int[iM71485h2], new TreeMap());
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C13272b c13272b = c13272bArr[i12];
            m71531q(inputStream, c13272b);
            c13272b.f74866h = m71528n(inputStream, c13272b.f74863e);
            m71537w(inputStream, c13272b);
        }
        return c13272bArr;
    }

    /* JADX INFO: renamed from: z */
    public static int m71540z(int i10) {
        return (i10 + 7) & (-8);
    }
}
