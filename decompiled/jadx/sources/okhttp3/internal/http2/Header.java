package okhttp3.internal.http2;

import com.baidu.p055ar.util.SystemInfoUtil;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p614rp.C18241o;

/* JADX INFO: loaded from: classes5.dex */
public final class Header {
    public static final Companion Companion = new Companion(null);
    public static final C18241o PSEUDO_PREFIX;
    public static final C18241o RESPONSE_STATUS;
    public static final String RESPONSE_STATUS_UTF8 = ":status";
    public static final C18241o TARGET_AUTHORITY;
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";
    public static final C18241o TARGET_METHOD;
    public static final String TARGET_METHOD_UTF8 = ":method";
    public static final C18241o TARGET_PATH;
    public static final String TARGET_PATH_UTF8 = ":path";
    public static final C18241o TARGET_SCHEME;
    public static final String TARGET_SCHEME_UTF8 = ":scheme";
    public final int hpackSize;
    public final C18241o name;
    public final C18241o value;

    static {
        C18241o.a aVar = C18241o.f93358d;
        PSEUDO_PREFIX = aVar.m88748d(SystemInfoUtil.COLON);
        RESPONSE_STATUS = aVar.m88748d(RESPONSE_STATUS_UTF8);
        TARGET_METHOD = aVar.m88748d(TARGET_METHOD_UTF8);
        TARGET_PATH = aVar.m88748d(TARGET_PATH_UTF8);
        TARGET_SCHEME = aVar.m88748d(TARGET_SCHEME_UTF8);
        TARGET_AUTHORITY = aVar.m88748d(TARGET_AUTHORITY_UTF8);
    }

    public Header(C18241o c18241o, C18241o c18241o2) {
        c18241o.getClass();
        c18241o2.getClass();
        this.name = c18241o;
        this.value = c18241o2;
        this.hpackSize = c18241o.m88719F() + 32 + c18241o2.m88719F();
    }

    public static /* synthetic */ Header copy$default(Header header, C18241o c18241o, C18241o c18241o2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c18241o = header.name;
        }
        if ((i10 & 2) != 0) {
            c18241o2 = header.value;
        }
        return header.copy(c18241o, c18241o2);
    }

    public final C18241o component1() {
        return this.name;
    }

    public final C18241o component2() {
        return this.value;
    }

    public final Header copy(C18241o c18241o, C18241o c18241o2) {
        c18241o.getClass();
        c18241o2.getClass();
        return new Header(c18241o, c18241o2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return C15526s.m79938b(this.name, header.name) && C15526s.m79938b(this.value, header.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    public String toString() {
        return this.name.m88724L() + ": " + this.value.m88724L();
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Header(String str, String str2) {
        str.getClass();
        str2.getClass();
        C18241o.a aVar = C18241o.f93358d;
        this(aVar.m88748d(str), aVar.m88748d(str2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(C18241o c18241o, String str) {
        this(c18241o, C18241o.f93358d.m88748d(str));
        c18241o.getClass();
        str.getClass();
    }
}
