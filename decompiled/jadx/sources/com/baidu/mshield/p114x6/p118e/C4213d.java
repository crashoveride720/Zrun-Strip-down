package com.baidu.mshield.p114x6.p118e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p116c.C4206a;
import com.baidu.mshield.p114x6.p119f.C4223f;

/* JADX INFO: renamed from: com.baidu.mshield.x6.e.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4213d {

    /* JADX INFO: renamed from: a */
    public Context f20884a;

    public C4213d(Context context) {
        this.f20884a = context;
    }

    /* JADX INFO: renamed from: a */
    public void m18583a() {
        try {
            C4204b c4204b = new C4204b(this.f20884a);
            String strM18542a = C4206a.m18542a(this.f20884a);
            String strM18548b = C4206a.m18548b(this.f20884a);
            String strM18450O = c4204b.m18450O();
            String strM18449N = c4204b.m18449N();
            if (!TextUtils.isEmpty(strM18450O)) {
                strM18450O = C4146e.m18016a(strM18450O);
                c4204b.m18509o(strM18450O);
            }
            if (!TextUtils.isEmpty(strM18449N)) {
                strM18449N = C4146e.m18016a(strM18449N);
                c4204b.m18506n(strM18449N);
            }
            if (TextUtils.isEmpty(strM18542a)) {
                if (TextUtils.isEmpty(strM18548b)) {
                    if (TextUtils.isEmpty(strM18450O)) {
                        return;
                    }
                    c4204b.m18479e(true);
                    c4204b.m18509o("");
                    c4204b.m18506n("");
                    return;
                }
                if (strM18449N.equals(C4146e.m18016a(strM18548b))) {
                    return;
                }
                c4204b.m18479e(true);
                c4204b.m18509o("");
                c4204b.m18506n(C4146e.m18016a(strM18548b));
                return;
            }
            if (TextUtils.isEmpty(strM18548b)) {
                if (strM18450O.equals(C4146e.m18016a(strM18542a))) {
                    return;
                }
                c4204b.m18479e(true);
                c4204b.m18509o(C4146e.m18016a(strM18542a));
                c4204b.m18506n("");
                return;
            }
            if (strM18450O.equals(C4146e.m18016a(strM18542a)) && strM18449N.equals(C4146e.m18016a(strM18548b))) {
                return;
            }
            c4204b.m18479e(true);
            c4204b.m18509o(C4146e.m18016a(strM18542a));
            c4204b.m18506n(C4146e.m18016a(strM18548b));
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }
}
