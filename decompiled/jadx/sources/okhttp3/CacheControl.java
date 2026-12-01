package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import okhttp3.internal.Util;
import p614rp.C18211b1;
import p687vo.C19606c0;
import p687vo.C19614g0;

/* JADX INFO: loaded from: classes5.dex */
public final class CacheControl {
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;
    public static final Companion Companion = new Companion(null);
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();

    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        private final int clampToInt(long j10) {
            if (j10 > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j10;
        }

        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }

        public final Builder immutable() {
            this.immutable = true;
            return this;
        }

        public final Builder maxAge(int i10, TimeUnit timeUnit) {
            timeUnit.getClass();
            if (i10 >= 0) {
                this.maxAgeSeconds = clampToInt(timeUnit.toSeconds(i10));
                return this;
            }
            C18211b1.m88531a("maxAge < 0: ", i10);
            return null;
        }

        public final Builder maxStale(int i10, TimeUnit timeUnit) {
            timeUnit.getClass();
            if (i10 >= 0) {
                this.maxStaleSeconds = clampToInt(timeUnit.toSeconds(i10));
                return this;
            }
            C18211b1.m88531a("maxStale < 0: ", i10);
            return null;
        }

        public final Builder minFresh(int i10, TimeUnit timeUnit) {
            timeUnit.getClass();
            if (i10 >= 0) {
                this.minFreshSeconds = clampToInt(timeUnit.toSeconds(i10));
                return this;
            }
            C18211b1.m88531a("minFresh < 0: ", i10);
            return null;
        }

        public final Builder noCache() {
            this.noCache = true;
            return this;
        }

        public final Builder noStore() {
            this.noStore = true;
            return this;
        }

        public final Builder noTransform() {
            this.noTransform = true;
            return this;
        }

        public final Builder onlyIfCached() {
            this.onlyIfCached = true;
            return this;
        }
    }

    private CacheControl(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.noCache = z10;
        this.noStore = z11;
        this.maxAgeSeconds = i10;
        this.sMaxAgeSeconds = i11;
        this.isPrivate = z12;
        this.isPublic = z13;
        this.mustRevalidate = z14;
        this.maxStaleSeconds = i12;
        this.minFreshSeconds = i13;
        this.onlyIfCached = z15;
        this.noTransform = z16;
        this.immutable = z17;
        this.headerValue = str;
    }

    public static final CacheControl parse(Headers headers) {
        return Companion.parse(headers);
    }

    /* JADX INFO: renamed from: -deprecated_immutable, reason: not valid java name */
    public final boolean m99685deprecated_immutable() {
        return this.immutable;
    }

    /* JADX INFO: renamed from: -deprecated_maxAgeSeconds, reason: not valid java name */
    public final int m99686deprecated_maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_maxStaleSeconds, reason: not valid java name */
    public final int m99687deprecated_maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_minFreshSeconds, reason: not valid java name */
    public final int m99688deprecated_minFreshSeconds() {
        return this.minFreshSeconds;
    }

    /* JADX INFO: renamed from: -deprecated_mustRevalidate, reason: not valid java name */
    public final boolean m99689deprecated_mustRevalidate() {
        return this.mustRevalidate;
    }

    /* JADX INFO: renamed from: -deprecated_noCache, reason: not valid java name */
    public final boolean m99690deprecated_noCache() {
        return this.noCache;
    }

    /* JADX INFO: renamed from: -deprecated_noStore, reason: not valid java name */
    public final boolean m99691deprecated_noStore() {
        return this.noStore;
    }

    /* JADX INFO: renamed from: -deprecated_noTransform, reason: not valid java name */
    public final boolean m99692deprecated_noTransform() {
        return this.noTransform;
    }

    /* JADX INFO: renamed from: -deprecated_onlyIfCached, reason: not valid java name */
    public final boolean m99693deprecated_onlyIfCached() {
        return this.onlyIfCached;
    }

    /* JADX INFO: renamed from: -deprecated_sMaxAgeSeconds, reason: not valid java name */
    public final int m99694deprecated_sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public final boolean immutable() {
        return this.immutable;
    }

    public final boolean isPrivate() {
        return this.isPrivate;
    }

    public final boolean isPublic() {
        return this.isPublic;
    }

    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    public final boolean noCache() {
        return this.noCache;
    }

    public final boolean noStore() {
        return this.noStore;
    }

    public final boolean noTransform() {
        return this.noTransform;
    }

    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    public String toString() {
        String str = this.headerValue;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.noCache) {
            sb2.append("no-cache, ");
        }
        if (this.noStore) {
            sb2.append("no-store, ");
        }
        if (this.maxAgeSeconds != -1) {
            sb2.append("max-age=");
            sb2.append(this.maxAgeSeconds);
            sb2.append(", ");
        }
        if (this.sMaxAgeSeconds != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.sMaxAgeSeconds);
            sb2.append(", ");
        }
        if (this.isPrivate) {
            sb2.append("private, ");
        }
        if (this.isPublic) {
            sb2.append("public, ");
        }
        if (this.mustRevalidate) {
            sb2.append("must-revalidate, ");
        }
        if (this.maxStaleSeconds != -1) {
            sb2.append("max-stale=");
            sb2.append(this.maxStaleSeconds);
            sb2.append(", ");
        }
        if (this.minFreshSeconds != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.minFreshSeconds);
            sb2.append(", ");
        }
        if (this.onlyIfCached) {
            sb2.append("only-if-cached, ");
        }
        if (this.noTransform) {
            sb2.append("no-transform, ");
        }
        if (this.immutable) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        this.headerValue = string;
        return string;
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private final int indexOfElement(String str, String str2, int i10) {
            int length = str.length();
            while (i10 < length) {
                if (C19614g0.m93893Z(str2, str.charAt(i10), false, 2, null)) {
                    return i10;
                }
                i10++;
            }
            return str.length();
        }

        public static /* synthetic */ int indexOfElement$default(Companion companion, String str, String str2, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            return companion.indexOfElement(str, str2, i10);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0049  */
        /* JADX WARN: Code duplicated, block: B:21:0x0073  */
        /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:42:0x010a  */
        /* JADX WARN: Code duplicated, block: B:54:0x0152  */
        /* JADX WARN: Code duplicated, block: B:57:0x0160  */
        /* JADX WARN: Code duplicated, block: B:75:0x00d4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:76:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:77:0x00ca A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:78:0x0191 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:79:0x00dc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:80:0x0112 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x0124 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:82:0x0136 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x0169 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x017d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:85:0x00f3 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x00ee A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:87:0x0104 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:88:0x014a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x015a A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x0189 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0175 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x0142 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x012e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:94:0x011c A[SYNTHETIC] */
        public final CacheControl parse(Headers headers) {
            int iIndexOfElement;
            int iIndexOfElement2;
            String string;
            boolean z10;
            String string2;
            Headers headers2 = headers;
            headers2.getClass();
            int size = headers2.size();
            boolean z11 = true;
            boolean z12 = true;
            int i10 = 0;
            String str = null;
            boolean z13 = false;
            boolean z14 = false;
            int nonNegativeInt = -1;
            int nonNegativeInt2 = -1;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int nonNegativeInt3 = -1;
            int nonNegativeInt4 = -1;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            while (i10 < size) {
                String strName = headers2.name(i10);
                String strValue = headers2.value(i10);
                if (C19606c0.m93815H(strName, "Cache-Control", z11)) {
                    if (str == null) {
                        str = strValue;
                    }
                    iIndexOfElement = 0;
                    while (iIndexOfElement < strValue.length()) {
                        iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                        string = C19614g0.m93920m1(strValue.substring(iIndexOfElement, iIndexOfElement2)).toString();
                        z10 = z11;
                        if (iIndexOfElement2 != strValue.length() || strValue.charAt(iIndexOfElement2) == ',' || strValue.charAt(iIndexOfElement2) == ';') {
                            strValue = strValue;
                            iIndexOfElement = iIndexOfElement2 + 1;
                            string2 = null;
                        } else {
                            int iIndexOfNonWhitespace = Util.indexOfNonWhitespace(strValue, iIndexOfElement2 + 1);
                            if (iIndexOfNonWhitespace >= strValue.length() || strValue.charAt(iIndexOfNonWhitespace) != '\"') {
                                strValue = strValue;
                                iIndexOfElement = indexOfElement(strValue, ",;", iIndexOfNonWhitespace);
                                string2 = C19614g0.m93920m1(strValue.substring(iIndexOfNonWhitespace, iIndexOfElement)).toString();
                            } else {
                                int i11 = iIndexOfNonWhitespace + 1;
                                String str2 = strValue;
                                int iM93917l0 = C19614g0.m93917l0(str2, '\"', i11, false, 4, null);
                                strValue = str2;
                                iIndexOfElement = iM93917l0 + 1;
                                string2 = strValue.substring(i11, iM93917l0);
                            }
                        }
                        if (C19606c0.m93815H("no-cache", string, z10)) {
                            z13 = z10;
                            z11 = z13;
                        } else if (C19606c0.m93815H("no-store", string, z10)) {
                            z14 = z10;
                            z11 = z14;
                        } else {
                            if (C19606c0.m93815H("max-age", string, z10)) {
                                nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                            } else if (C19606c0.m93815H("s-maxage", string, z10)) {
                                nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                            } else if (C19606c0.m93815H("private", string, z10)) {
                                z15 = z10;
                                z11 = z15;
                            } else if (C19606c0.m93815H("public", string, z10)) {
                                z16 = z10;
                                z11 = z16;
                            } else if (C19606c0.m93815H("must-revalidate", string, z10)) {
                                z17 = z10;
                                z11 = z17;
                            } else if (C19606c0.m93815H("max-stale", string, z10)) {
                                nonNegativeInt3 = Util.toNonNegativeInt(string2, Integer.MAX_VALUE);
                            } else if (C19606c0.m93815H("min-fresh", string, z10)) {
                                nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                            } else if (C19606c0.m93815H("only-if-cached", string, z10)) {
                                z18 = z10;
                                z11 = z18;
                            } else if (C19606c0.m93815H("no-transform", string, z10)) {
                                z19 = z10;
                                z11 = z19;
                            } else if (C19606c0.m93815H("immutable", string, z10)) {
                                z20 = z10;
                                z11 = z20;
                            }
                            z11 = z10;
                        }
                    }
                    i10++;
                    headers2 = headers;
                    z11 = z11;
                } else {
                    if (C19606c0.m93815H(strName, "Pragma", z11)) {
                    }
                    i10++;
                    headers2 = headers;
                    z11 = z11;
                }
                z12 = false;
                iIndexOfElement = 0;
                while (iIndexOfElement < strValue.length()) {
                    iIndexOfElement2 = indexOfElement(strValue, "=,;", iIndexOfElement);
                    string = C19614g0.m93920m1(strValue.substring(iIndexOfElement, iIndexOfElement2)).toString();
                    z10 = z11;
                    if (iIndexOfElement2 != strValue.length()) {
                        strValue = strValue;
                        iIndexOfElement = iIndexOfElement2 + 1;
                        string2 = null;
                    } else {
                        strValue = strValue;
                        iIndexOfElement = iIndexOfElement2 + 1;
                        string2 = null;
                    }
                    if (C19606c0.m93815H("no-cache", string, z10)) {
                        z13 = z10;
                        z11 = z13;
                    } else if (C19606c0.m93815H("no-store", string, z10)) {
                        z14 = z10;
                        z11 = z14;
                    } else {
                        if (C19606c0.m93815H("max-age", string, z10)) {
                            nonNegativeInt = Util.toNonNegativeInt(string2, -1);
                        } else if (C19606c0.m93815H("s-maxage", string, z10)) {
                            nonNegativeInt2 = Util.toNonNegativeInt(string2, -1);
                        } else if (C19606c0.m93815H("private", string, z10)) {
                            z15 = z10;
                            z11 = z15;
                        } else if (C19606c0.m93815H("public", string, z10)) {
                            z16 = z10;
                            z11 = z16;
                        } else if (C19606c0.m93815H("must-revalidate", string, z10)) {
                            z17 = z10;
                            z11 = z17;
                        } else if (C19606c0.m93815H("max-stale", string, z10)) {
                            nonNegativeInt3 = Util.toNonNegativeInt(string2, Integer.MAX_VALUE);
                        } else if (C19606c0.m93815H("min-fresh", string, z10)) {
                            nonNegativeInt4 = Util.toNonNegativeInt(string2, -1);
                        } else if (C19606c0.m93815H("only-if-cached", string, z10)) {
                            z18 = z10;
                            z11 = z18;
                        } else if (C19606c0.m93815H("no-transform", string, z10)) {
                            z19 = z10;
                            z11 = z19;
                        } else if (C19606c0.m93815H("immutable", string, z10)) {
                            z20 = z10;
                            z11 = z20;
                        }
                        z11 = z10;
                    }
                }
                i10++;
                headers2 = headers;
                z11 = z11;
            }
            return new CacheControl(z13, z14, nonNegativeInt, nonNegativeInt2, z15, z16, z17, nonNegativeInt3, nonNegativeInt4, z18, z19, z20, !z12 ? null : str, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ CacheControl(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, C15509j c15509j) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }
}
