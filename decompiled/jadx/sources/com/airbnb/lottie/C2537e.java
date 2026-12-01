package com.airbnb.lottie;

import android.content.Context;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.File;
import p476m7.C15918c;
import p476m7.InterfaceC15917b;
import p623s7.C18410b;
import p623s7.C18415g;
import p623s7.C18416h;
import p623s7.InterfaceC18413e;
import p623s7.InterfaceC18414f;
import p676v7.C19223h;

/* JADX INFO: renamed from: com.airbnb.lottie.e */
/* JADX INFO: loaded from: classes.dex */
public class C2537e {

    /* JADX INFO: renamed from: a */
    public static boolean f11932a = false;

    /* JADX INFO: renamed from: b */
    public static boolean f11933b = false;

    /* JADX INFO: renamed from: c */
    public static boolean f11934c = true;

    /* JADX INFO: renamed from: d */
    public static boolean f11935d = true;

    /* JADX INFO: renamed from: f */
    public static InterfaceC18414f f11937f;

    /* JADX INFO: renamed from: g */
    public static InterfaceC18413e f11938g;

    /* JADX INFO: renamed from: h */
    public static volatile C18416h f11939h;

    /* JADX INFO: renamed from: i */
    public static volatile C18415g f11940i;

    /* JADX INFO: renamed from: j */
    public static ThreadLocal<C19223h> f11941j;

    /* JADX INFO: renamed from: e */
    public static EnumC2529a f11936e = EnumC2529a.AUTOMATIC;

    /* JADX INFO: renamed from: k */
    public static InterfaceC15917b f11942k = new C15918c();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ File m10721a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    /* JADX INFO: renamed from: b */
    public static void m10722b(String str) {
        if (f11933b) {
            m10727g().m92801a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m10723c(String str) {
        return !f11933b ? LlmConfig.TEMPERATURE_MIN : m10727g().m92802b(str);
    }

    /* JADX INFO: renamed from: d */
    public static EnumC2529a m10724d() {
        return f11936e;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10725e() {
        return f11935d;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC15917b m10726f() {
        return f11942k;
    }

    /* JADX INFO: renamed from: g */
    public static C19223h m10727g() {
        C19223h c19223h = f11941j.get();
        if (c19223h != null) {
            return c19223h;
        }
        C19223h c19223h2 = new C19223h();
        f11941j.set(c19223h2);
        return c19223h2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m10728h() {
        return f11933b;
    }

    /* JADX INFO: renamed from: i */
    public static C18415g m10729i(Context context) {
        C18415g c18415g;
        if (!f11934c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        C18415g c18415g2 = f11940i;
        if (c18415g2 != null) {
            return c18415g2;
        }
        synchronized (C18415g.class) {
            try {
                c18415g = f11940i;
                if (c18415g == null) {
                    InterfaceC18413e interfaceC18413e = f11938g;
                    if (interfaceC18413e == null) {
                        interfaceC18413e = new InterfaceC18413e() { // from class: com.airbnb.lottie.d
                            @Override // p623s7.InterfaceC18413e
                            /* JADX INFO: renamed from: a */
                            public final File mo10720a() {
                                return C2537e.m10721a(applicationContext);
                            }
                        };
                    }
                    c18415g = new C18415g(interfaceC18413e);
                    f11940i = c18415g;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c18415g;
    }

    /* JADX INFO: renamed from: j */
    public static C18416h m10730j(Context context) {
        C18416h c18416h;
        C18416h c18416h2 = f11939h;
        if (c18416h2 != null) {
            return c18416h2;
        }
        synchronized (C18416h.class) {
            try {
                c18416h = f11939h;
                if (c18416h == null) {
                    C18415g c18415gM10729i = m10729i(context);
                    InterfaceC18414f c18410b = f11937f;
                    if (c18410b == null) {
                        c18410b = new C18410b();
                    }
                    c18416h = new C18416h(c18415gM10729i, c18410b);
                    f11939h = c18416h;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c18416h;
    }
}
