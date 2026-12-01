package com.baidu.mshield.p102x0.p110i;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p088b.p092d.C4135a;
import com.baidu.mshield.p088b.p094f.C4145d;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.utility.C4164c;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mshield.x0.i.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4195c extends C4135a {

    /* JADX INFO: renamed from: c */
    public C4194b f20827c;

    public C4195c(Context context, Handler handler) {
        super(context, handler);
        this.f20665b = context;
        this.f20827c = C4194b.m18356a(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m18363a(String str) {
        C4134a.m17967b("j=" + str);
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            byte[] bArrM18285d = C4179d.m18285d();
            String strM18362b = this.f20827c.m18362b(URLEncoder.encode(Base64.encodeToString(C4145d.m18013d(bArrM18285d, C4146e.m18016a(C4164c.m18212b(this.f20665b)).getBytes()), 0)));
            byte[] bArrM18361a = this.f20827c.m18361a(bArrM18285d, str);
            if (bArrM18361a == null) {
                return true;
            }
            try {
                String strM17970a = m17970a(strM18362b, bArrM18361a);
                if (TextUtils.isEmpty(strM17970a)) {
                    return false;
                }
                try {
                    new JSONObject(strM17970a).getInt("response");
                    return true;
                } catch (Throwable th2) {
                    C4179d.m18270a(th2);
                    return true;
                }
            } catch (Throwable th3) {
                C4179d.m18270a(th3);
                return false;
            }
        } catch (Throwable th4) {
            C4179d.m18270a(th4);
            return true;
        }
    }
}
