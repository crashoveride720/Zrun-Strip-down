package com.artillery.wechat.diagnostics;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.artillery.wechat.diagnostics.C2754h;
import com.artillery.wechat.diagnostics.C2757k;
import com.artillery.wechat.diagnostics.C2759m;
import com.artillery.wechat.helper.AbstractC2794n0;
import com.artillery.wechat.helper.C2767a;
import com.blankj.utilcode.util.C8193e;
import com.blankj.utilcode.util.C8196h;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.umeng.analytics.pro.C11869f;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;
import jo.C15099c;
import jo.C15108l;
import kotlin.jvm.internal.C15521p;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import np.AbstractC16597j;
import np.C16590f0;
import np.C16592g0;
import np.C16599k;
import np.C16601l;
import p402j1.C14715a;
import p614rp.C18248r0;
import p687vo.C19605c;
import p687vo.C19626o;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: com.artillery.wechat.diagnostics.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2759m {

    /* JADX INFO: renamed from: b */
    public static volatile boolean f13122b;

    /* JADX INFO: renamed from: c */
    public static volatile InterfaceC16567l f13123c;

    /* JADX INFO: renamed from: a */
    public static final C2759m f13121a = new C2759m();

    /* JADX INFO: renamed from: d */
    public static volatile C2750d f13124d = C2750d.f13087c.m11895a(null, null);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i f13125e = C20228j.m95603a(new InterfaceC16556a() { // from class: g8.o
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2759m.m11949c();
        }
    });

    /* JADX INFO: renamed from: com.artillery.wechat.diagnostics.m$a */
    public /* synthetic */ class a extends C15521p implements InterfaceC16567l {
        public a(Object obj) {
            super(1, obj, C2759m.class, C11869f.f67397X, "context$WeChat_release(Lcom/artillery/wechat/diagnostics/DiagnosticRecord;)Lkotlinx/serialization/json/JsonObject;", 0);
        }

        @Override // no.InterfaceC16567l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C16590f0 invoke(C2754h c2754h) {
            c2754h.getClass();
            return ((C2759m) this.receiver).m11958b(c2754h);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final C2758l m11949c() {
        final InterfaceC20227i interfaceC20227iM95603a = C20228j.m95603a(new InterfaceC16556a() { // from class: g8.r
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2759m.m11950d();
            }
        });
        return new C2758l(new InterfaceC16556a() { // from class: g8.s
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C2759m.m11951e();
            }
        }, new a(f13121a), new InterfaceC16567l() { // from class: g8.t
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2759m.m11945a(interfaceC20227iM95603a, (C2757k) obj);
            }
        }, null, 8, null);
    }

    /* JADX INFO: renamed from: d */
    public static final C2756j m11950d() {
        return new C2756j(null, null, 3, null);
    }

    /* JADX INFO: renamed from: e */
    public static final C2755i m11951e() {
        return new C2755i(new File(C8196h.m43469a().getNoBackupFilesDir(), "wechat_diagnostics/pending"));
    }

    /* JADX INFO: renamed from: a */
    public final C2749c m11952a(String str, boolean z10) {
        str.getClass();
        try {
            if (!f13122b) {
                InterfaceC16567l interfaceC16567l = f13123c;
                if (interfaceC16567l == null) {
                    interfaceC16567l = new InterfaceC16567l() { // from class: g8.p
                        @Override // no.InterfaceC16567l
                        public final Object invoke(Object obj) {
                            return C2759m.m11948a((C2754h) obj);
                        }
                    };
                }
                C2749c c2749c = new C2749c(str, z10, interfaceC16567l, null, new InterfaceC16556a() { // from class: g8.q
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return C2759m.m11947a();
                    }
                }, 8, null);
                C2767a.a aVarM11999c = C2767a.f13136a.m11999c();
                c2749c.m11880a(aVarM11999c != null ? aVarM11999c.m12007b() : null, aVarM11999c != null ? aVarM11999c.m12006a() : null);
                C2750d c2750d = f13124d;
                c2749c.m11890c(c2750d.m11894b(), c2750d.m11893a());
                return c2749c;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C16590f0 m11958b(C2754h c2754h) throws IllegalAccessException, IOException, InvocationTargetException {
        String string;
        Object objM95611b;
        c2754h.getClass();
        Application applicationM43469a = C8196h.m43469a();
        File file = new File(applicationM43469a.getNoBackupFilesDir(), "wechat_diagnostics");
        if (!file.isDirectory() && !file.mkdirs()) {
            C18248r0.m88772a("Check failed.");
            return null;
        }
        File file2 = new File(file, "installation_id");
        if (!file2.isFile() || file2.length() > 64) {
            string = "";
        } else {
            FileInputStream fileInputStream = new FileInputStream(file2);
            try {
                string = new String(AbstractC2751e.m11897a(fileInputStream, 64), C19605c.f98122b);
                C15099c.m78093a(fileInputStream, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(fileInputStream, th2);
                    throw th3;
                }
            }
        }
        if (!new C19626o("[a-f0-9-]{36}").m93975g(string)) {
            string = null;
        }
        if (string == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
            C15108l.m78125q(file2, string, null, 2, null);
            string.getClass();
        }
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(applicationM43469a.getPackageManager().getPackageInfo(applicationM43469a.getPackageName(), 0).versionName);
        } catch (Throwable th4) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th4));
        }
        Object obj = C20233o.m95616g(objM95611b) ? null : objM95611b;
        String strM11953a = m11953a(applicationM43469a);
        C16592g0 c16592g0 = new C16592g0();
        C2753g c2753g = C2753g.f13091a;
        C16599k.m83225d(c16592g0, "sdkVersion", c2753g.m11903a("WX_1.0.0.65_mlt", 128));
        C16599k.m83225d(c16592g0, "appVersion", c2753g.m11903a((String) obj, 128));
        C16599k.m83225d(c16592g0, "hostPackageName", c2753g.m11903a(applicationM43469a.getPackageName(), 256));
        C16599k.m83225d(c16592g0, "environment", c2754h.m11909d() ? "debug" : "release");
        C16599k.m83225d(c16592g0, "installationId", string);
        C16599k.m83225d(c16592g0, "deviceModel", c2753g.m11903a(Build.MANUFACTURER + " " + Build.MODEL, 256));
        C16599k.m83225d(c16592g0, "androidVersion", c2753g.m11903a(Build.VERSION.RELEASE, 64));
        C16599k.m83225d(c16592g0, "networkType", strM11953a);
        AbstractC16597j abstractC16597jM83230c = (AbstractC16597j) c2754h.m11910e().get("configSource");
        if (abstractC16597jM83230c == null) {
            abstractC16597jM83230c = C16601l.m83230c(NetworkUtil.NETWORK_CLASS_UNKNOWN);
        }
        c16592g0.m83198b("configSource", abstractC16597jM83230c);
        return c16592g0.m83197a();
    }

    /* JADX INFO: renamed from: f */
    public final void m11959f() {
        try {
            if (f13122b || f13123c != null) {
                return;
            }
            m11956b().m11943c();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C2756j m11946a(InterfaceC20227i interfaceC20227i) {
        return (C2756j) interfaceC20227i.getValue();
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC2747a m11945a(InterfaceC20227i interfaceC20227i, C2757k c2757k) {
        c2757k.getClass();
        return m11946a(interfaceC20227i).m11922a(c2757k);
    }

    /* JADX INFO: renamed from: a */
    public final void m11954a(String str, String str2) {
        try {
            f13124d = C2750d.f13087c.m11895a(str, str2);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C20221e0 m11948a(C2754h c2754h) {
        c2754h.getClass();
        f13121a.m11956b().m11940a(c2754h);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: a */
    public static final Boolean m11947a() {
        C2759m c2759m = f13121a;
        Application applicationM43469a = C8196h.m43469a();
        applicationM43469a.getClass();
        return c2759m.m11957b(applicationM43469a);
    }

    /* JADX INFO: renamed from: a */
    public final void m11955a(String str, boolean z10, String str2, Integer num, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        try {
            C2749c c2749cM11952a = m11952a(str, z10);
            if (c2749cM11952a != null) {
                C2749c.m11873a(c2749cM11952a, str2, (String) null, false, 6, (Object) null);
                C2749c.m11872a(c2749cM11952a, num, str3, (String) null, 4, (Object) null);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m11953a(Context context) {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C14715a.m76420a(context, "android.permission.ACCESS_NETWORK_STATE") == 0 ? C8193e.m43452b().name() : "UNKNOWN");
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        return (String) (C20233o.m95616g(objM95611b) ? "UNKNOWN" : objM95611b);
    }

    /* JADX INFO: renamed from: b */
    public final Boolean m11957b(Context context) {
        context.getClass();
        return AbstractC2794n0.m12350a(context);
    }

    /* JADX INFO: renamed from: b */
    public final C2758l m11956b() {
        return (C2758l) f13125e.getValue();
    }
}
