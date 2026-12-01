package com.baidu.xclient.gdid.p236g;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p094f.C4142a;
import com.baidu.mshield.p088b.p094f.C4145d;
import com.baidu.mshield.p088b.p094f.C4146e;
import com.baidu.xclient.gdid.C8161d;
import com.baidu.xclient.gdid.C8165f;
import com.baidu.xclient.gdid.p238j.C8173d;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.g.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8167b {

    /* JADX INFO: renamed from: a */
    public static String f39569a;

    /* JADX INFO: renamed from: b */
    public String f39570b = C8165f.f39565a;

    public C8167b(Context context) {
    }

    /* JADX INFO: renamed from: a */
    public String m43228a(String str, String str2) {
        String str3 = C8161d.f39545c;
        String str4 = C8161d.f39546d;
        String strM43229a = "";
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        StringBuilder sb2 = new StringBuilder();
        try {
            strM43229a = m43229a(str3, str4, jCurrentTimeMillis);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
        sb2.append(m43227a());
        sb2.append(str);
        sb2.append("250/");
        sb2.append(str3);
        sb2.append(WatchConstant.FAT_FS_ROOT);
        sb2.append(jCurrentTimeMillis);
        sb2.append(WatchConstant.FAT_FS_ROOT);
        sb2.append(strM43229a);
        sb2.append("?skey=");
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public final void m43231b() {
        try {
            f39569a = new String(C4145d.m18010a(Base64.decode(this.f39570b, 0), C4142a.m18001a(16)));
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m43227a() {
        if (TextUtils.isEmpty(f39569a)) {
            m43231b();
        }
        return f39569a;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C8167b m43226a(Context context) {
        return new C8167b(context);
    }

    /* JADX INFO: renamed from: a */
    public String m43229a(String str, String str2, long j10) {
        try {
            return C4146e.m18016a(str + j10 + str2);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m43230a(byte[] bArr, String str) {
        byte[] bArrM17942a;
        try {
            bArrM17942a = AbstractC4128c.m17942a(str.getBytes(DataUtil.UTF8));
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
            bArrM17942a = null;
        }
        return C4145d.m18011b(bArrM17942a, bArr);
    }
}
