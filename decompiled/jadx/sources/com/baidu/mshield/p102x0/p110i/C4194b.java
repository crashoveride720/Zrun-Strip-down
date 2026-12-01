package com.baidu.mshield.p102x0.p110i;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p089a.AbstractC4128c;
import com.baidu.mshield.p088b.p094f.C4145d;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.iflytek.sparkchain.utils.DataUtil;
import com.jieli.jl_rcsp.constant.WatchConstant;

/* JADX INFO: renamed from: com.baidu.mshield.x0.i.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4194b {

    /* JADX INFO: renamed from: a */
    public Context f20825a;

    /* JADX INFO: renamed from: b */
    public String f20826b = "";

    public C4194b(Context context) {
        this.f20825a = context;
    }

    /* JADX INFO: renamed from: a */
    public final String m18360a(String str, String str2, String str3) {
        String strM18259a;
        try {
            String strM18282c = C4179d.m18282c(this.f20825a);
            String strM18284d = C4179d.m18284d(this.f20825a);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            try {
                strM18259a = C4179d.m18259a(strM18282c, strM18284d, jCurrentTimeMillis);
            } catch (Throwable th2) {
                C4179d.m18270a(th2);
                strM18259a = "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(m18357a());
            stringBuffer.append(str);
            stringBuffer.append("/250");
            stringBuffer.append(WatchConstant.FAT_FS_ROOT + strM18282c);
            stringBuffer.append(WatchConstant.FAT_FS_ROOT + jCurrentTimeMillis);
            stringBuffer.append(WatchConstant.FAT_FS_ROOT + strM18259a);
            stringBuffer.append("?skey=" + str2);
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("&page=" + str3);
            }
            return stringBuffer.toString();
        } catch (Throwable th3) {
            C4179d.m18270a(th3);
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public String m18362b(String str) {
        StringBuilder sb2 = new StringBuilder();
        String strM18281c = C4179d.m18281c();
        sb2.append(m18359a("p/1/r", str));
        sb2.append("&msg_id=" + strM18281c);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public final String m18357a() {
        if (!TextUtils.isEmpty(this.f20826b)) {
            return this.f20826b;
        }
        String strM18295l = C4179d.m18295l(this.f20825a);
        if (!TextUtils.isEmpty(strM18295l)) {
            this.f20826b = strM18295l;
        }
        return this.f20826b;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m18361a(byte[] bArr, String str) {
        byte[] bArrM17942a = null;
        try {
            bArrM17942a = AbstractC4128c.m17942a(str.getBytes(DataUtil.UTF8));
            return C4145d.m18011b(bArrM17942a, bArr);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
            return bArrM17942a;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m18358a(String str) {
        return m18359a("s/5/aio", str);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C4194b m18356a(Context context) {
        return new C4194b(context);
    }

    /* JADX INFO: renamed from: a */
    public final String m18359a(String str, String str2) {
        return m18360a(str, str2, "");
    }
}
