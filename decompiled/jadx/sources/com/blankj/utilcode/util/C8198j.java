package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.app.Notification;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.google.gson.Gson;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p382i1.C14448n;
import p409j8.C14779a;
import p409j8.C14782d;
import p409j8.C14786h;
import p409j8.C14787i;
import p409j8.C14788j;
import p409j8.C14789k;
import p409j8.C14790l;
import p409j8.C14791m;
import p409j8.C14793o;
import p409j8.C14794p;
import p409j8.C14795q;
import p409j8.C14796r;
import p409j8.C14797s;
import p409j8.C14799u;
import p409j8.C14800v;
import p409j8.C14801w;
import p409j8.C14802x;
import p409j8.C14803y;

/* JADX INFO: renamed from: com.blankj.utilcode.util.j */
/* JADX INFO: loaded from: classes3.dex */
public class C8198j {

    /* JADX INFO: renamed from: com.blankj.utilcode.util.j$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public String f39734a;

        /* JADX INFO: renamed from: b */
        public LinkedHashMap<String, String> f39735b = new LinkedHashMap<>();

        /* JADX INFO: renamed from: c */
        public LinkedHashMap<String, String> f39736c = new LinkedHashMap<>();

        public a(String str) {
            this.f39734a = str;
        }

        /* JADX INFO: renamed from: a */
        public void m43537a(String str, String str2) {
            m43538b(this.f39735b, str, str2);
        }

        /* JADX INFO: renamed from: b */
        public final void m43538b(Map<String, String> map, String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            int length = 19 - str.length();
            if (length > 0) {
                str = str.concat("                   ".substring(0, length));
            }
            map.put(str, str2);
        }

        /* JADX INFO: renamed from: c */
        public String m43539c() {
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, String> entry : this.f39736c.entrySet()) {
                sb2.append(entry.getKey());
                sb2.append(": ");
                sb2.append(entry.getValue());
                sb2.append("\n");
            }
            return sb2.toString();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            String str = "************* " + this.f39734a + " Head ****************\n";
            sb2.append(str);
            for (Map.Entry<String, String> entry : this.f39735b.entrySet()) {
                sb2.append(entry.getKey());
                sb2.append(": ");
                sb2.append(entry.getValue());
                sb2.append("\n");
            }
            sb2.append("Rom Info           : ");
            sb2.append(C8195g.m43460c());
            sb2.append("\nDevice Manufacturer: ");
            sb2.append(Build.MANUFACTURER);
            sb2.append("\nDevice Model       : ");
            sb2.append(Build.MODEL);
            sb2.append("\nAndroid Version    : ");
            sb2.append(Build.VERSION.RELEASE);
            sb2.append("\nAndroid SDK        : ");
            sb2.append(Build.VERSION.SDK_INT);
            sb2.append("\nApp VersionName    : ");
            sb2.append(C8190b.m43370e());
            sb2.append("\nApp VersionCode    : ");
            sb2.append(C8190b.m43368c());
            sb2.append("\n");
            sb2.append(m43539c());
            sb2.append(str);
            sb2.append("\n");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: A */
    public static View m43502A(int i10) {
        return C14803y.m76724b(i10);
    }

    /* JADX INFO: renamed from: B */
    public static void m43503B() {
        m43504C(C14779a.m76612f());
    }

    /* JADX INFO: renamed from: C */
    public static void m43504C(Runnable... runnableArr) {
        for (Runnable runnable : runnableArr) {
            C14801w.m76710i().execute(runnable);
        }
    }

    /* JADX INFO: renamed from: D */
    public static void m43505D(C8196h.a aVar) {
        C8197i.f39717g.m43498s(aVar);
    }

    /* JADX INFO: renamed from: E */
    public static void m43506E(Runnable runnable) {
        C14801w.m76714m(runnable);
    }

    /* JADX INFO: renamed from: F */
    public static void m43507F(Runnable runnable, long j10) {
        C14801w.m76715n(runnable, j10);
    }

    /* JADX INFO: renamed from: G */
    public static void m43508G(Application application) {
        C8197i.f39717g.m43501w(application);
    }

    /* JADX INFO: renamed from: H */
    public static Bitmap m43509H(View view) {
        return C14789k.m76657a(view);
    }

    /* JADX INFO: renamed from: I */
    public static boolean m43510I(String str, String str2, boolean z10) {
        return C14786h.m76635d(str, str2, z10);
    }

    /* JADX INFO: renamed from: a */
    public static void m43511a(C8196h.a aVar) {
        C8197i.f39717g.m43483d(aVar);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m43512b(File file) {
        return C14787i.m76637a(file);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m43513c(File file) {
        return C14787i.m76638b(file);
    }

    /* JADX INFO: renamed from: d */
    public static int m43514d(float f10) {
        return C14799u.m76697a(f10);
    }

    /* JADX INFO: renamed from: e */
    public static void m43515e(Activity activity) {
        C14791m.m76660a(activity);
    }

    /* JADX INFO: renamed from: f */
    public static String m43516f(String str, Object... objArr) {
        return C14800v.m76698a(str, objArr);
    }

    /* JADX INFO: renamed from: g */
    public static String m43517g(String str) {
        return C14790l.m76658a(str);
    }

    /* JADX INFO: renamed from: h */
    public static List<Activity> m43518h() {
        return C8197i.f39717g.m43488i();
    }

    /* JADX INFO: renamed from: i */
    public static int m43519i() {
        return C14797s.m76690a();
    }

    /* JADX INFO: renamed from: j */
    public static Application m43520j() {
        return C8197i.f39717g.m43492m();
    }

    /* JADX INFO: renamed from: k */
    public static String m43521k() {
        return C14794p.m76673a();
    }

    /* JADX INFO: renamed from: l */
    public static File m43522l(String str) {
        return C14787i.m76640d(str);
    }

    /* JADX INFO: renamed from: m */
    public static String m43523m(Throwable th2) {
        return C14802x.m76720a(th2);
    }

    /* JADX INFO: renamed from: n */
    public static Gson m43524n() {
        return C14788j.m76654e();
    }

    /* JADX INFO: renamed from: o */
    public static int m43525o() {
        return C14782d.m76619a();
    }

    /* JADX INFO: renamed from: p */
    public static Notification m43526p(C8194f.a aVar, C8196h.b<C14448n.e> bVar) {
        return C8194f.m43455a(aVar, bVar);
    }

    /* JADX INFO: renamed from: q */
    public static C14796r m43527q() {
        return C14796r.m76678a("Utils");
    }

    /* JADX INFO: renamed from: r */
    public static int m43528r() {
        return C14782d.m76620b();
    }

    /* JADX INFO: renamed from: s */
    public static void m43529s(Application application) {
        C8197i.f39717g.m43493n(application);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m43530t(Activity activity) {
        return C8189a.m43365a(activity);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m43531u() {
        return C8197i.f39717g.m43494o();
    }

    /* JADX INFO: renamed from: v */
    public static boolean m43532v(File file) {
        return C14787i.m76642f(file);
    }

    /* JADX INFO: renamed from: w */
    public static boolean m43533w() {
        return C14793o.m76672a();
    }

    /* JADX INFO: renamed from: x */
    public static boolean m43534x() {
        return C14803y.m76723a();
    }

    /* JADX INFO: renamed from: y */
    public static boolean m43535y() {
        return C14795q.m76677a();
    }

    /* JADX INFO: renamed from: z */
    public static boolean m43536z(String str) {
        return C14800v.m76701d(str);
    }
}
