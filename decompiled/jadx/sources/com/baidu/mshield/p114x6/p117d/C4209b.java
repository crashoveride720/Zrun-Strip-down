package com.baidu.mshield.p114x6.p117d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.mshield.p114x6.p116c.C4207b;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.C4225h;
import com.baidu.mshield.utility.C4164c;
import com.jieli.jl_rcsp.constant.WatchConstant;
import java.net.URLEncoder;

/* JADX INFO: renamed from: com.baidu.mshield.x6.d.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4209b {

    /* JADX INFO: renamed from: a */
    public Context f20876a;

    /* JADX INFO: renamed from: b */
    public String f20877b = "";

    public C4209b(Context context) {
        this.f20876a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m18569a(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m18568a());
        if (C4207b.m18563b()) {
            sb2.append(m18573e("f/2/ejc"));
        } else {
            sb2.append(m18573e("f/2/jc"));
        }
        sb2.append("?skey=");
        sb2.append(m18572d(str));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public String m18570b(String str) {
        return m18568a() + m18573e("f/2/sig") + "?skey=" + m18572d(str);
    }

    /* JADX INFO: renamed from: c */
    public String m18571c(String str) {
        return m18568a() + m18573e("c/11/z") + "?skey=" + m18572d(str);
    }

    /* JADX INFO: renamed from: d */
    public String m18572d(String str) {
        return URLEncoder.encode(Base64.encodeToString(C4225h.m18659d(str.getBytes(), C4146e.m18016a(C4164c.m18212b(this.f20876a)).getBytes()), 0));
    }

    /* JADX INFO: renamed from: e */
    public final String m18573e(String str) {
        String strM18632a;
        try {
            String strM18629a = C4223f.m18629a();
            String strM18639b = C4223f.m18639b();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                strM18632a = C4223f.m18632a(strM18629a, strM18639b, jCurrentTimeMillis);
            } catch (Throwable th2) {
                C4223f.m18642b(th2);
                strM18632a = "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append(WatchConstant.FAT_FS_ROOT + strM18629a);
            stringBuffer.append(WatchConstant.FAT_FS_ROOT + jCurrentTimeMillis);
            stringBuffer.append(WatchConstant.FAT_FS_ROOT + strM18632a);
            return stringBuffer.toString();
        } catch (Throwable th3) {
            C4223f.m18642b(th3);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m18568a() {
        if (!TextUtils.isEmpty(this.f20877b)) {
            return this.f20877b;
        }
        String strM18650f = C4223f.m18650f(this.f20876a);
        if (!TextUtils.isEmpty(strM18650f)) {
            this.f20877b = strM18650f;
        }
        return this.f20877b;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4209b m18567a(Context context) {
        return new C4209b(context);
    }
}
