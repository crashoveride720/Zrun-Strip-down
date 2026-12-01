package com.baidu.navcore.http;

import android.net.Uri;
import android.text.TextUtils;
import com.baidu.navcore.http.handler.AbstractC4247b;
import com.baidu.navcore.http.handler.AbstractC4248c;
import com.baidu.navcore.http.handler.AbstractC4249d;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.http.center.AbstractC7327a;
import com.baidu.navisdk.util.http.center.AbstractC7330d;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.C7332f;
import com.baidu.navisdk.util.http.center.C7334h;
import com.baidu.navisdk.util.http.center.EnumC7342p;
import com.baidu.navisdk.util.http.center.InterfaceC7337k;
import com.baidu.navisdk.util.http.center.InterfaceC7338l;
import com.baidu.navisdk.util.http.center.InterfaceC7340n;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navcore.http.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4238b implements InterfaceC7337k {

    /* JADX INFO: renamed from: a */
    private static final String f20937a = "b";

    /* JADX INFO: renamed from: a */
    private void m18688a(String str, HashMap<String, String> map, InterfaceC7338l interfaceC7338l, C7331e c7331e, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f20937a, "getInner --> url = " + str);
        }
        C7331e c7331e2 = c7331e == null ? new C7331e() : c7331e;
        if (interfaceC7338l instanceof AbstractC7333g) {
            C4239c.m18701a().m18705a(!c7331e2.f35023a, str, map, z10, new a(this, interfaceC7338l, str));
        } else if (interfaceC7338l instanceof AbstractC7330d) {
            C4239c.m18701a().m18705a(!c7331e2.f35023a, str, map, z10, new b(this, c7331e2.f35025c, interfaceC7338l, str));
        } else if (interfaceC7338l instanceof AbstractC7327a) {
            C4239c.m18701a().m18705a(!c7331e2.f35023a, str, map, z10, new c(this, new String[]{"text/plain", "application/octet-stream", "image/jpeg", "image/png", "image/gif", "application/octet-stream".concat(";charset=utf-8"), "image/jpeg;charset=utf-8", "image/png;charset=utf-8", "image/gif;charset=utf-8", "application/javascript;charset=utf-8"}, str, interfaceC7338l));
        }
    }

    /* JADX INFO: renamed from: c */
    private C7331e m18690c(C7332f c7332f) {
        C7331e c7331e = new C7331e(!c7332f.m38560i());
        c7332f.m38554c();
        c7331e.f35026d = c7332f.m38553b();
        return c7331e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: b */
    public void mo18693b(C7332f c7332f) {
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f20937a, "post --> request = " + c7332f);
        }
        if (c7332f == null || c7332f.m38554c()) {
            return;
        }
        String strM38561j = c7332f.m38561j();
        InterfaceC7338l interfaceC7338lM38555d = c7332f.m38555d();
        HashMap map = new HashMap(c7332f.m38556e());
        HashMap map2 = new HashMap(c7332f.m38557f());
        HashMap map3 = new HashMap();
        C7331e c7331eM18690c = m18690c(c7332f);
        EnumC7342p enumC7342pM38552a = c7332f.m38552a();
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null && c7332f.m38558g()) {
                entry.setValue(((String) entry.getValue()).replaceAll("\\\\", ""));
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (entry2 != null) {
                if (c7332f.m38558g()) {
                    entry2.setValue(((String) entry2.getValue()).replaceAll("\\\\", ""));
                }
                map3.put(entry2.getKey(), C7334h.m38573a(enumC7342pM38552a, (String) entry2.getValue()));
            }
        }
        InterfaceC7340n interfaceC7340nM38559h = c7332f.m38559h();
        if (interfaceC7340nM38559h != null) {
            HashMap map4 = new HashMap();
            map4.putAll(map);
            map4.putAll(map2);
            map3.put(interfaceC7340nM38559h.mo32412b(), C7334h.m38575a(map4, interfaceC7340nM38559h, enumC7342pM38552a));
        }
        new HashMap(c7332f.m38553b());
        if (!map.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(strM38561j);
            if (!strM38561j.contains("?")) {
                sb2.append("?");
            } else if (!TextUtils.isEmpty(Uri.parse(strM38561j).getQuery())) {
                sb2.append("&");
            }
            sb2.append(C7334h.m38579b(map, enumC7342pM38552a));
            strM38561j = sb2.toString();
        }
        m18689b(strM38561j, map3, interfaceC7338lM38555d, c7331eM18690c, false);
    }

    /* JADX INFO: renamed from: com.baidu.navcore.http.b$b */
    public class b extends AbstractC4248c {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ InterfaceC7338l f20940f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ String f20941g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4238b c4238b, File file, InterfaceC7338l interfaceC7338l, String str) {
            super(file);
            this.f20940f = interfaceC7338l;
            this.f20941g = str;
        }

        @Override // com.baidu.navcore.http.handler.AbstractC4248c
        /* JADX INFO: renamed from: a */
        public void mo18698a(int i10, Throwable th2, File file) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("onFailure() url=" + this.f20941g + ", statusCode=" + i10 + "， throwable=" + th2.getMessage());
            }
            ((AbstractC7330d) this.f20940f).m38545a(i10, th2, file);
        }

        @Override // com.baidu.navcore.http.handler.AbstractC4248c
        /* JADX INFO: renamed from: a */
        public void mo18697a(int i10, File file) {
            ((AbstractC7330d) this.f20940f).m38544a(i10, file);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navcore.http.b$c */
    public class c extends AbstractC4247b {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f20942e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ InterfaceC7338l f20943f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C4238b c4238b, String[] strArr, String str, InterfaceC7338l interfaceC7338l) {
            super(strArr);
            this.f20942e = str;
            this.f20943f = interfaceC7338l;
        }

        @Override // com.baidu.navcore.http.handler.AbstractC4246a
        /* JADX INFO: renamed from: a */
        public void mo18700a(int i10, byte[] bArr, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("onFailure() url=" + this.f20942e + ", statusCode=" + i10 + "， throwable=" + th2.getMessage());
            }
            ((AbstractC7327a) this.f20943f).mo19083a(i10, bArr, th2);
        }

        @Override // com.baidu.navcore.http.handler.AbstractC4246a
        /* JADX INFO: renamed from: a */
        public void mo18699a(int i10, byte[] bArr) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C4238b.f20937a, "onSuccess() url=" + this.f20942e + ", statusCode=" + i10);
            }
            ((AbstractC7327a) this.f20943f).mo19082a(i10, bArr);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navcore.http.b$d */
    public class d extends AbstractC4249d {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f20944e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ InterfaceC7338l f20945f;

        public d(C4238b c4238b, String str, InterfaceC7338l interfaceC7338l) {
            this.f20944e = str;
            this.f20945f = interfaceC7338l;
        }

        @Override // com.baidu.navcore.http.handler.AbstractC4249d
        /* JADX INFO: renamed from: a */
        public void mo18695a(int i10, String str) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C4238b.f20937a, "onSuccess() url=" + this.f20944e + ", statusCode =" + i10 + ", responseString=" + str);
            }
            ((AbstractC7333g) this.f20945f).mo18937a(i10, str);
        }

        @Override // com.baidu.navcore.http.handler.AbstractC4249d
        /* JADX INFO: renamed from: a */
        public void mo18696a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(C4238b.f20937a, "onFailure() url=" + this.f20944e + ", statusCode =" + i10 + ", responseString=" + str);
            }
            ((AbstractC7333g) this.f20945f).mo18938a(i10, str, th2);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navcore.http.b$a */
    public class a extends AbstractC4249d {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC7338l f20938e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ String f20939f;

        public a(C4238b c4238b, InterfaceC7338l interfaceC7338l, String str) {
            this.f20938e = interfaceC7338l;
            this.f20939f = str;
        }

        @Override // com.baidu.navcore.http.handler.AbstractC4249d
        /* JADX INFO: renamed from: a */
        public void mo18696a(int i10, String str, Throwable th2) {
            EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38121e("onFailure() url=" + this.f20939f + ", statusCode=" + i10 + ", responseString=" + str + "， throwable=" + th2.getMessage());
            }
            ((AbstractC7333g) this.f20938e).mo18938a(i10, str, th2);
        }

        @Override // com.baidu.navcore.http.handler.AbstractC4249d
        /* JADX INFO: renamed from: a */
        public void mo18695a(int i10, String str) {
            ((AbstractC7333g) this.f20938e).mo18937a(i10, str);
        }
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: a */
    public void mo18692a(String str, HashMap<String, String> map, InterfaceC7338l interfaceC7338l, C7331e c7331e) {
        m18688a(str, map, interfaceC7338l, c7331e, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: a */
    public void mo18691a(C7332f c7332f) {
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f20937a, "get --> request = " + c7332f);
        }
        if (c7332f == null) {
            return;
        }
        String strM38561j = c7332f.m38561j();
        HashMap map = new HashMap(c7332f.m38556e());
        HashMap map2 = new HashMap();
        EnumC7342p enumC7342pM38552a = c7332f.m38552a();
        for (Map.Entry entry : map.entrySet()) {
            if (entry != null && c7332f.m38558g()) {
                entry.setValue(((String) entry.getValue()).replaceAll("\\\\", ""));
            }
            if (entry != null) {
                map2.put(entry.getKey(), C7334h.m38573a(enumC7342pM38552a, (String) entry.getValue()));
            }
        }
        InterfaceC7340n interfaceC7340nM38559h = c7332f.m38559h();
        if (interfaceC7340nM38559h != null) {
            map2.put(interfaceC7340nM38559h.mo32412b(), C7334h.m38575a(map, interfaceC7340nM38559h, enumC7342pM38552a));
        }
        m18688a(strM38561j, map2, c7332f.m38555d(), m18690c(c7332f), false);
    }

    @Override // com.baidu.navisdk.util.http.center.InterfaceC7337k
    /* JADX INFO: renamed from: b */
    public void mo18694b(String str, HashMap<String, String> map, InterfaceC7338l interfaceC7338l, C7331e c7331e) {
        m18689b(str, map, interfaceC7338l, c7331e, true);
    }

    /* JADX INFO: renamed from: b */
    private void m18689b(String str, HashMap<String, String> map, InterfaceC7338l interfaceC7338l, C7331e c7331e, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.OPEN_SDK;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(f20937a, "postInner --> url = " + str);
        }
        if (c7331e == null) {
            c7331e = new C7331e();
        }
        HashMap<String, File> map2 = c7331e.f35026d;
        if (map2 == null) {
            if (c7331e.f35024b == null || c7331e.f35025c == null) {
                map2 = null;
            } else {
                map2 = new HashMap<>();
                map2.put(c7331e.f35024b, c7331e.f35025c);
            }
        }
        HashMap<String, File> map3 = map2;
        if (interfaceC7338l instanceof AbstractC7333g) {
            C4239c.m18701a().m18706a(!c7331e.f35023a, str, map, z10, map3, new d(this, str, interfaceC7338l));
        }
    }
}
