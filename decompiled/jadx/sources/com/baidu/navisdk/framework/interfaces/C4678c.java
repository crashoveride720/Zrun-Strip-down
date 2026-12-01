package com.baidu.navisdk.framework.interfaces;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.framework.interfaces.commute.InterfaceC4681b;
import com.baidu.navisdk.framework.interfaces.diyspeak.InterfaceC4685a;
import com.baidu.navisdk.framework.interfaces.lightnavi.InterfaceC4705a;
import com.baidu.navisdk.framework.interfaces.locationshare.InterfaceC4706a;
import com.baidu.navisdk.framework.interfaces.pronavi.AbstractC4714b;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4716d;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4727l;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.voicesquare.interfaces.Map2VoiceSquare;
import com.baidu.voicesquare.interfaces.VoiceInterfaceImplProxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4678c {

    /* JADX INFO: renamed from: d */
    private static final Object f22337d = new Object();

    /* JADX INFO: renamed from: e */
    private static volatile C4678c f22338e;

    /* JADX INFO: renamed from: a */
    private a f22339a = new b();

    /* JADX INFO: renamed from: b */
    private volatile boolean f22340b = false;

    /* JADX INFO: renamed from: c */
    private final Map<String, InterfaceC4693i> f22341c = new HashMap();

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC4693i mo21166a(String str);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.framework.interfaces.c$b */
    public static class b implements a {
        @Override // com.baidu.navisdk.framework.interfaces.C4678c.a
        /* JADX INFO: renamed from: a */
        public InterfaceC4693i mo21166a(String str) {
            return null;
        }
    }

    private C4678c() {
    }

    /* JADX INFO: renamed from: p */
    public static C4678c m21147p() {
        if (f22338e == null) {
            synchronized (C4678c.class) {
                try {
                    if (f22338e == null) {
                        f22338e = new C4678c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22338e;
    }

    /* JADX INFO: renamed from: a */
    public <I extends InterfaceC4693i> I m21150a(String str, String str2) {
        String str3 = str2 + SystemInfoUtil.COLON + str;
        synchronized (f22337d) {
            try {
                I i10 = (I) this.f22341c.get(str3);
                if (i10 != null) {
                    return i10;
                }
                I i11 = (I) this.f22339a.mo21166a(str);
                if (i11 != null) {
                    this.f22341c.put(str3, i11);
                    return i11;
                }
                EnumC7268i enumC7268i = EnumC7268i.INIT;
                if (enumC7268i.m38117c()) {
                    enumC7268i.m38115c("InterfaceBase is null, cannot create an instance of ".concat(str3));
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4744x m21152b() {
        return (InterfaceC4744x) m21149a("route_result_page");
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC4692h m21153c() {
        return (InterfaceC4692h) m21149a("Common");
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC4681b m21154d() {
        return (InterfaceC4681b) m21149a("commute_page");
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC4716d m21155e() {
        return (InterfaceC4716d) m21149a("custom_navi");
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC4685a m21156f() {
        return (InterfaceC4685a) m21149a("DiySpeak");
    }

    /* JADX INFO: renamed from: g */
    public AbstractC4714b m21157g() {
        return (AbstractC4714b) m21149a("guide_page");
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC4705a m21158h() {
        return (InterfaceC4705a) m21149a("LightRouteGuideScene");
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC4706a m21159i() {
        return (InterfaceC4706a) m21149a("location_share");
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC4740v m21160j() {
        return (InterfaceC4740v) m21149a("nav_trace");
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC4704l m21161k() {
        try {
            return (InterfaceC4704l) m21149a("open_sdk");
        } catch (Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (!enumC7268i.m38117c()) {
                return null;
            }
            enumC7268i.m38115c(th2.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC4738t m21162l() {
        try {
            return (InterfaceC4738t) m21149a("sdk_vdr");
        } catch (Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (!enumC7268i.m38117c()) {
                return null;
            }
            enumC7268i.m38115c(th2.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC4712p m21163m() {
        return (InterfaceC4712p) m21149a("setting");
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC4727l m21164n() {
        return (InterfaceC4727l) m21149a("shortcut_fun");
    }

    /* JADX INFO: renamed from: o */
    public VoiceInterfaceImplProxy m21165o() {
        if (C4820j.m21710e()) {
            return Map2VoiceSquare.getInstance().getMap2VoiceInterfaceProxy();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public <I extends InterfaceC4693i> I m21149a(String str) {
        return (I) m21150a(str, "com.baidu.navisdk.framework.interfaces.BNInterfaceFactory.DefaultKey");
    }

    /* JADX INFO: renamed from: a */
    public void m21151a(a aVar) {
        if (this.f22340b) {
            return;
        }
        this.f22340b = true;
        this.f22339a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC4672a m21148a() {
        return (InterfaceC4672a) m21149a("ABTest");
    }
}
