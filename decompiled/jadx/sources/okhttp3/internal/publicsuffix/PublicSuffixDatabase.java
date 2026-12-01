package okhttp3.internal.publicsuffix;

import com.qix.library.command.CommandCode;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15510j0;
import kotlin.jvm.internal.C15526s;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import p614rp.C18219e0;
import p614rp.C18248r0;
import p614rp.C18259x;
import p614rp.InterfaceC18235l;
import p666uo.C19138v;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20802q;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
public final class PublicSuffixDatabase {
    private static final char EXCEPTION_MARKER = '!';
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    private byte[] publicSuffixExceptionListBytes;
    private byte[] publicSuffixListBytes;
    public static final Companion Companion = new Companion(null);
    private static final byte[] WILDCARD_LABEL = {CommandCode.COMMAND_SEND_HEALTH_DETECT};
    private static final List<String> PREVAILING_RULE = C20802q.m97718e("*");
    private static final PublicSuffixDatabase instance = new PublicSuffixDatabase();
    private final AtomicBoolean listRead = new AtomicBoolean(false);
    private final CountDownLatch readCompleteLatch = new CountDownLatch(1);

    private final List<String> findMatchingRule(List<String> list) {
        String strBinarySearch;
        String str;
        List<String> listM97725l;
        List<String> listM97725l2;
        if (this.listRead.get() || !this.listRead.compareAndSet(false, true)) {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            readTheListUninterruptibly();
        }
        String str2 = null;
        if (this.publicSuffixListBytes == null) {
            C18248r0.m88772a("Unable to load publicsuffixes.gz resource from the classpath.");
            return null;
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i10 = 0; i10 < size; i10++) {
            String str3 = list.get(i10);
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            byte[] bytes = str3.getBytes(charset);
            bytes.getClass();
            bArr[i10] = bytes;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                strBinarySearch = null;
                break;
            }
            Companion companion = Companion;
            byte[] bArr2 = this.publicSuffixListBytes;
            if (bArr2 == null) {
                C15526s.m79949m("publicSuffixListBytes");
                bArr2 = null;
            }
            strBinarySearch = companion.binarySearch(bArr2, bArr, i11);
            if (strBinarySearch != null) {
                break;
            }
            i11++;
        }
        if (size <= 1) {
            str = null;
            break;
        }
        byte[][] bArr3 = (byte[][]) bArr.clone();
        int length = bArr3.length - 1;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                str = null;
                break;
            }
            bArr3[i12] = WILDCARD_LABEL;
            Companion companion2 = Companion;
            byte[] bArr4 = this.publicSuffixListBytes;
            if (bArr4 == null) {
                C15526s.m79949m("publicSuffixListBytes");
                bArr4 = null;
            }
            String strBinarySearch2 = companion2.binarySearch(bArr4, bArr3, i12);
            if (strBinarySearch2 != null) {
                str = strBinarySearch2;
                break;
            }
            i12++;
        }
        if (str != null) {
            int i13 = size - 1;
            for (int i14 = 0; i14 < i13; i14++) {
                Companion companion3 = Companion;
                byte[] bArr5 = this.publicSuffixExceptionListBytes;
                if (bArr5 == null) {
                    C15526s.m79949m("publicSuffixExceptionListBytes");
                    bArr5 = null;
                }
                String strBinarySearch3 = companion3.binarySearch(bArr5, bArr, i14);
                if (strBinarySearch3 != null) {
                    str2 = strBinarySearch3;
                    break;
                }
            }
        }
        if (str2 != null) {
            return C19614g0.m93878O0("!".concat(str2), new char[]{'.'}, false, 0, 6, null);
        }
        if (strBinarySearch == null && str == null) {
            return PREVAILING_RULE;
        }
        if (strBinarySearch == null || (listM97725l = C19614g0.m93878O0(strBinarySearch, new char[]{'.'}, false, 0, 6, null)) == null) {
            listM97725l = C20803r.m97725l();
        }
        if (str == null || (listM97725l2 = C19614g0.m93878O0(str, new char[]{'.'}, false, 0, 6, null)) == null) {
            listM97725l2 = C20803r.m97725l();
        }
        return listM97725l.size() > listM97725l2.size() ? listM97725l : listM97725l2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, byte[]] */
    private final void readTheList() throws IOException {
        try {
            C15510j0 c15510j0 = new C15510j0();
            C15510j0 c15510j1 = new C15510j0();
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(PUBLIC_SUFFIX_RESOURCE);
            if (resourceAsStream != null) {
                InterfaceC18235l interfaceC18235lM88561d = C18219e0.m88561d(new C18259x(C18219e0.m88570m(resourceAsStream)));
                try {
                    c15510j0.f83335a = interfaceC18235lM88561d.mo88640g0(interfaceC18235lM88561d.readInt());
                    c15510j1.f83335a = interfaceC18235lM88561d.mo88640g0(interfaceC18235lM88561d.readInt());
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    C15099c.m78093a(interfaceC18235lM88561d, null);
                    synchronized (this) {
                        T t10 = c15510j0.f83335a;
                        t10.getClass();
                        this.publicSuffixListBytes = (byte[]) t10;
                        T t11 = c15510j1.f83335a;
                        t11.getClass();
                        this.publicSuffixExceptionListBytes = (byte[]) t11;
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C15099c.m78093a(interfaceC18235lM88561d, th2);
                        throw th3;
                    }
                }
            }
            this.readCompleteLatch.countDown();
        } catch (Throwable th4) {
            this.readCompleteLatch.countDown();
            throw th4;
        }
    }

    private final void readTheListUninterruptibly() {
        boolean z10 = false;
        while (true) {
            try {
                try {
                    readTheList();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z10 = true;
                } catch (IOException e10) {
                    Platform.Companion.get().log("Failed to read public suffix list", 5, e10);
                    if (!z10) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (!z10) {
            return;
        }
        Thread.currentThread().interrupt();
    }

    private final List<String> splitDomain(String str) {
        List<String> listM93878O0 = C19614g0.m93878O0(str, new char[]{'.'}, false, 0, 6, null);
        return C15526s.m79938b(C20771a0.m97544j0(listM93878O0), "") ? C20771a0.m97528T(listM93878O0, 1) : listM93878O0;
    }

    public final String getEffectiveTldPlusOne(String str) {
        int size;
        int size2;
        str.getClass();
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List<String> listSplitDomain = splitDomain(unicode);
        List<String> listFindMatchingRule = findMatchingRule(listSplitDomain);
        if (listSplitDomain.size() == listFindMatchingRule.size() && listFindMatchingRule.get(0).charAt(0) != '!') {
            return null;
        }
        if (listFindMatchingRule.get(0).charAt(0) == '!') {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size();
        } else {
            size = listSplitDomain.size();
            size2 = listFindMatchingRule.size() + 1;
        }
        return C19138v.m92597E(C19138v.m92606w(C20771a0.m97524P(splitDomain(str)), size - size2), ".", null, null, 0, null, null, 62, null);
    }

    public final void setListBytes(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        this.publicSuffixListBytes = bArr;
        this.publicSuffixExceptionListBytes = bArr2;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String binarySearch(byte[] bArr, byte[][] bArr2, int i10) {
            int i11;
            int iAnd;
            boolean z10;
            int iAnd2;
            int length = bArr.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = (i12 + length) / 2;
                while (i13 > -1 && bArr[i13] != 10) {
                    i13--;
                }
                int i14 = i13 + 1;
                int i15 = 1;
                while (true) {
                    i11 = i14 + i15;
                    if (bArr[i11] == 10) {
                        break;
                    }
                    i15++;
                }
                int i16 = i11 - i14;
                int i17 = i10;
                boolean z11 = false;
                int i18 = 0;
                int i19 = 0;
                while (true) {
                    if (z11) {
                        iAnd = 46;
                        z10 = false;
                    } else {
                        boolean z12 = z11;
                        iAnd = Util.and(bArr2[i17][i18], 255);
                        z10 = z12;
                    }
                    iAnd2 = iAnd - Util.and(bArr[i14 + i19], 255);
                    if (iAnd2 != 0) {
                        break;
                    }
                    i19++;
                    i18++;
                    if (i19 == i16) {
                        break;
                    }
                    if (bArr2[i17].length != i18) {
                        z11 = z10;
                    } else {
                        if (i17 == bArr2.length - 1) {
                            break;
                        }
                        i17++;
                        z11 = true;
                        i18 = -1;
                    }
                }
                if (iAnd2 >= 0) {
                    if (iAnd2 <= 0) {
                        int i20 = i16 - i19;
                        int length2 = bArr2[i17].length - i18;
                        int length3 = bArr2.length;
                        for (int i21 = i17 + 1; i21 < length3; i21++) {
                            length2 += bArr2[i21].length;
                        }
                        if (length2 >= i20) {
                            if (length2 <= i20) {
                                Charset charset = StandardCharsets.UTF_8;
                                charset.getClass();
                                return new String(bArr, i14, i16, charset);
                            }
                        }
                    }
                    i12 = i11 + 1;
                }
                length = i13;
            }
            return null;
        }

        public final PublicSuffixDatabase get() {
            return PublicSuffixDatabase.instance;
        }

        private Companion() {
        }
    }
}
