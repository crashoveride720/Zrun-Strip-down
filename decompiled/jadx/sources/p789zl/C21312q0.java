package p789zl;

import com.zijun.zrun.R;
import kotlin.jvm.internal.C15509j;
import p687vo.C19606c0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: zl.q0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21312q0 {

    /* JADX INFO: renamed from: a */
    public static final C21312q0 f103238a = new C21312q0();

    /* JADX INFO: renamed from: a */
    public final a m99313a(String str, int i10, boolean z10) {
        str.getClass();
        if (str.length() == 0) {
            return new a.C21800a(R.string.qr_error_empty);
        }
        switch (i10) {
            case 2:
                return m99322j(str, z10);
            case 3:
                return m99314b(str, z10);
            case 4:
                return m99319g(str, z10);
            case 5:
                return m99321i(str, z10);
            case 6:
                return m99323k(str, z10);
            case 7:
                return m99318f(str, z10);
            case 8:
                return m99316d(str, z10);
            case 9:
                return m99315c(str, z10);
            case 10:
                return m99320h(str, z10);
            case 11:
                return m99317e(str, z10);
            default:
                return new a.C21800a(R.string.qr_error_abnormal_content);
        }
    }

    /* JADX INFO: renamed from: b */
    public final a m99314b(String str, boolean z10) {
        return !C19614g0.m93895a0(str, "https://qr.alipay.com/", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_alipay_wallet) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: c */
    public final a m99315c(String str, boolean z10) {
        return (C19606c0.m93828U(str, "https://open.kakao.com/me/", false, 2, null) || C19606c0.m93828U(str, "https://qr.kakao.com/talk/", false, 2, null) || C19606c0.m93828U(str, "http://qr.kakao.com/talk/", false, 2, null)) ? a.b.f103240a : new a.C21800a(R.string.qr_error_invalid_kakaotalk);
    }

    /* JADX INFO: renamed from: d */
    public final a m99316d(String str, boolean z10) {
        return !C19606c0.m93828U(str, "https://line.me/R/ti/p/", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_line) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: e */
    public final a m99317e(String str, boolean z10) {
        return !C19606c0.m93828U(str, "https://www.linkedin.com/in/", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_linkedin) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: f */
    public final a m99318f(String str, boolean z10) {
        return !C19606c0.m93828U(str, "https://m.me/", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_messenger) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: g */
    public final a m99319g(String str, boolean z10) {
        return !C19606c0.m93828U(str, "https://qm.qq.com/", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_qq_carte) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: h */
    public final a m99320h(String str, boolean z10) {
        return !C19606c0.m93828U(str, "https://www.snapchat.com/add/", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_snapchat) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: i */
    public final a m99321i(String str, boolean z10) {
        return !C19606c0.m93828U(str, "https://u.wechat.com/", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_wechat_carte) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: j */
    public final a m99322j(String str, boolean z10) {
        return !C19606c0.m93828U(str, "wxp://", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_wechat_wallet) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: k */
    public final a m99323k(String str, boolean z10) {
        return !C19606c0.m93828U(str, "https://wa.me/", false, 2, null) ? new a.C21800a(R.string.qr_error_invalid_whatsapp) : a.b.f103240a;
    }

    /* JADX INFO: renamed from: zl.q0$a */
    public static abstract class a {

        /* JADX INFO: renamed from: zl.q0$a$a, reason: collision with other inner class name */
        public static final class C21800a extends a {

            /* JADX INFO: renamed from: a */
            public final int f103239a;

            public C21800a(int i10) {
                super(null);
                this.f103239a = i10;
            }

            /* JADX INFO: renamed from: a */
            public final int m99324a() {
                return this.f103239a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C21800a) && this.f103239a == ((C21800a) obj).f103239a;
            }

            public int hashCode() {
                return Integer.hashCode(this.f103239a);
            }

            public String toString() {
                return "Invalid(reasonResId=" + this.f103239a + ")";
            }
        }

        /* JADX INFO: renamed from: zl.q0$a$b */
        public static final class b extends a {

            /* JADX INFO: renamed from: a */
            public static final b f103240a = new b();

            public b() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof b);
            }

            public int hashCode() {
                return 2114197092;
            }

            public String toString() {
                return "Valid";
            }
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
