package com.baidu.location.p075e;

import android.content.Context;
import android.os.Build;
import com.baidu.location.ServiceC3747f;
import com.baidu.location.p071c.C3716d;

/* JADX INFO: renamed from: com.baidu.location.e.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3738b {

    /* JADX INFO: renamed from: e */
    public static String f17688e = null;

    /* JADX INFO: renamed from: f */
    public static String f17689f = null;

    /* JADX INFO: renamed from: g */
    public static String f17690g = null;

    /* JADX INFO: renamed from: h */
    public static String f17691h = null;

    /* JADX INFO: renamed from: i */
    public static String f17692i = null;

    /* JADX INFO: renamed from: j */
    public static int f17693j = 0;

    /* JADX INFO: renamed from: k */
    public static int f17694k = -2;

    /* JADX INFO: renamed from: l */
    public static long f17695l = -1;

    /* JADX INFO: renamed from: a */
    public String f17696a;

    /* JADX INFO: renamed from: b */
    public String f17697b;

    /* JADX INFO: renamed from: c */
    public String f17698c;

    /* JADX INFO: renamed from: d */
    public String f17699d;

    /* JADX INFO: renamed from: m */
    private boolean f17700m;

    /* JADX INFO: renamed from: com.baidu.location.e.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C3738b f17701a = new C3738b();
    }

    private C3738b() {
        this.f17696a = null;
        this.f17697b = null;
        this.f17698c = null;
        this.f17699d = null;
        this.f17700m = false;
        if (ServiceC3747f.getServiceContext() != null) {
            m16434a(ServiceC3747f.getServiceContext());
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m16431d() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:62:0x0102  */
    /* JADX INFO: renamed from: a */
    public String m16433a(boolean z10, String str) {
        String strSubstring;
        String str2;
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&sdk=9.643");
        if (z10) {
            if (C3746h.f17880e.equals("all")) {
                stringBuffer.append("&addr=allj2");
            }
            if (C3746h.f17883h) {
                stringBuffer.append("&adtp=n2");
            }
            if (C3746h.f17882g || C3746h.f17885j || C3746h.f17886k || C3746h.f17884i || m16431d()) {
                stringBuffer.append("&sema=");
                if (C3746h.f17882g) {
                    stringBuffer.append("aptag|");
                }
                if (C3746h.f17884i || m16431d()) {
                    stringBuffer.append("aptagd2|");
                }
                if (C3746h.f17885j) {
                    stringBuffer.append("poiregion|");
                }
                if (C3746h.f17886k) {
                    stringBuffer.append("regular");
                }
            }
        }
        if (z10) {
            if (str == null) {
                str = "&coor=gcj02";
            } else {
                stringBuffer.append("&coor=");
            }
            stringBuffer.append(str);
            String strM16296l = C3716d.m16296l();
            if (strM16296l != null) {
                stringBuffer.append(strM16296l);
            }
        }
        if (this.f17698c != null) {
            stringBuffer.append("&cu=");
            stringBuffer.append(this.f17698c);
            String str3 = this.f17696a;
            str2 = (str3 == null || str3.equals("NULL") || this.f17698c.contains(new StringBuffer(this.f17696a).reverse().toString())) ? "&im=" : "&Aim=";
            if (this.f17697b != null) {
                stringBuffer.append("&snd=");
                stringBuffer.append(this.f17697b);
            }
            if (this.f17699d != null) {
                stringBuffer.append("&Aid=");
                stringBuffer.append(this.f17699d);
            }
            stringBuffer.append("&fw=");
            stringBuffer.append(ServiceC3747f.getFrameVersion());
            stringBuffer.append("&lt=1&mb=");
            stringBuffer.append(Build.MODEL);
            stringBuffer.append("&resid=12&os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            if (z10) {
                stringBuffer.append("&sv=");
                strSubstring = Build.VERSION.RELEASE;
                if (strSubstring != null && strSubstring.length() > 6) {
                    strSubstring = strSubstring.substring(0, 6);
                }
                stringBuffer.append(strSubstring);
            }
            return stringBuffer.toString();
        }
        stringBuffer.append(str2);
        stringBuffer.append(this.f17696a);
        if (this.f17697b != null) {
            stringBuffer.append("&snd=");
            stringBuffer.append(this.f17697b);
        }
        if (this.f17699d != null) {
            stringBuffer.append("&Aid=");
            stringBuffer.append(this.f17699d);
        }
        stringBuffer.append("&fw=");
        stringBuffer.append(ServiceC3747f.getFrameVersion());
        stringBuffer.append("&lt=1&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=12&os=A");
        stringBuffer.append(Build.VERSION.SDK_INT);
        if (z10) {
            stringBuffer.append("&sv=");
            strSubstring = Build.VERSION.RELEASE;
            if (strSubstring != null) {
                strSubstring = strSubstring.substring(0, 6);
            }
            stringBuffer.append(strSubstring);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: b */
    public String m16437b() {
        return this.f17698c;
    }

    /* JADX INFO: renamed from: c */
    public String m16438c() {
        String str;
        StringBuffer stringBuffer = new StringBuffer(200);
        if (this.f17698c != null) {
            stringBuffer.append("&cu=");
            str = this.f17698c;
        } else {
            stringBuffer.append("&im=");
            str = this.f17696a;
        }
        stringBuffer.append(str);
        try {
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
        } catch (Exception unused) {
        }
        stringBuffer.append("&pack=");
        try {
            stringBuffer.append(f17688e);
        } catch (Exception unused2) {
        }
        stringBuffer.append("&sdk=9.643");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public String m16432a(boolean z10) {
        return m16433a(z10, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static C3738b m16430a() {
        return a.f17701a;
    }

    /* JADX INFO: renamed from: a */
    public void m16434a(Context context) {
        if (context == null || this.f17700m) {
            return;
        }
        try {
            f17688e = context.getPackageName();
        } catch (Exception unused) {
            f17688e = null;
        }
        try {
            f17692i = C3746h.m16492f(context);
        } catch (Exception unused2) {
            f17692i = null;
        }
        C3746h.f17889n = "" + this.f17698c;
        this.f17700m = true;
    }

    /* JADX INFO: renamed from: a */
    public void m16435a(String str) {
        this.f17698c = str;
        C3746h.f17889n = "" + this.f17698c;
    }

    /* JADX INFO: renamed from: a */
    public void m16436a(String str, String str2) {
        f17689f = str;
        f17688e = str2;
    }
}
