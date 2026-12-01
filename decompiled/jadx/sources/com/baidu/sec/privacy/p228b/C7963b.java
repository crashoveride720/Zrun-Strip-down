package com.baidu.sec.privacy.p228b;

import android.content.Context;
import com.baidu.sec.privacy.InterfaceC7961a;
import com.baidu.sec.privacy.InterfaceC7964c;
import com.baidu.sec.privacy.p229d.C7965a;
import com.baidu.sec.privacy.p229d.C7966b;
import com.baidu.sec.privacy.p230e.C7967a;
import com.baidu.sec.privacy.p232f.C7973c;

/* JADX INFO: renamed from: com.baidu.sec.privacy.b.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7963b {

    /* JADX INFO: renamed from: a */
    public static Context f38432a;

    /* JADX INFO: renamed from: b */
    public static boolean f38433b;

    /* JADX INFO: renamed from: c */
    public static InterfaceC7961a f38434c;

    /* JADX INFO: renamed from: d */
    public static InterfaceC7964c f38435d;

    /* JADX INFO: renamed from: e */
    public static boolean f38436e;

    /* JADX INFO: renamed from: a */
    public static void m42684a(Context context, String str, boolean z10, InterfaceC7964c interfaceC7964c) {
        if (f38433b) {
            return;
        }
        try {
            f38433b = true;
            f38432a = context.getApplicationContext();
            f38435d = interfaceC7964c;
            f38436e = z10;
            C7966b.m42707a(str, z10, interfaceC7964c);
            C7965a.m42698b(str);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC7961a m42686b() {
        return f38434c;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC7964c m42687c() {
        return f38435d;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m42688d() {
        return f38436e;
    }

    /* JADX INFO: renamed from: a */
    public static void m42682a(Context context, String str) {
        if (f38433b) {
            return;
        }
        try {
            f38436e = false;
            m42684a(context, str, false, null);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m42683a(Context context, String str, InterfaceC7961a interfaceC7961a) {
        f38434c = interfaceC7961a;
        m42682a(context, str);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7962a m42681a(Context context) {
        return C7967a.m42712a(context);
    }

    /* JADX INFO: renamed from: a */
    public static Context m42680a() {
        return f38432a;
    }

    /* JADX INFO: renamed from: a */
    public static void m42685a(boolean z10) {
        try {
            C7973c.m42770a(z10);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }
}
