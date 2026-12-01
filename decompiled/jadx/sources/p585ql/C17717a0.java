package p585ql;

import android.graphics.Bitmap;
import p287di.C13094b;
import p580qg.C17677l;
import p580qg.EnumC17666a;
import p789zl.C21275b0;

/* JADX INFO: renamed from: ql.a0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17717a0 {

    /* JADX INFO: renamed from: a */
    public static final C17717a0 f90457a = new C17717a0();

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Bitmap m86377b(C17717a0 c17717a0, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 600;
        }
        if ((i12 & 4) != 0) {
            i11 = 600;
        }
        return c17717a0.m86378a(str, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m86378a(String str, int i10, int i11) {
        str.getClass();
        try {
            return new C13094b().m70433a(new C17677l().m86251b(str, EnumC17666a.QR_CODE, i10, i11));
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m86379c(int i10) {
        String strM86380d = m86380d(i10);
        if (strM86380d.length() > 0) {
            return C21275b0.m99166o(C21275b0.f103086a, strM86380d, null, 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final String m86380d(int i10) {
        if (i10 == 2) {
            return "card_wechat_wallet";
        }
        if (i10 == 3) {
            return "card_alipay_wallet";
        }
        if (i10 != 4) {
            return i10 != 5 ? "" : "card_wechat_carte";
        }
        return "card_qq_carte";
    }

    /* JADX INFO: renamed from: e */
    public final void m86381e(int i10, String str) {
        str.getClass();
        String strM86380d = m86380d(i10);
        if (strM86380d.length() > 0) {
            C21275b0.f103086a.m99175p(strM86380d, str);
        }
    }
}
