package com.baidu.sec.privacy.p230e;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.sec.privacy.p228b.C7963b;
import com.baidu.sec.privacy.p228b.InterfaceC7962a;
import com.baidu.sec.privacy.p229d.C7965a;
import com.baidu.sec.privacy.p229d.C7966b;
import com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a;
import com.baidu.sec.privacy.p232f.C7972b;
import com.baidu.sec.privacy.p232f.C7973c;
import com.baidu.sec.privacy.p232f.C7974d;
import com.baidu.sec.privacy.p232f.C7975e;
import com.baidu.sec.privacy.p232f.C7976f;
import com.baidu.tts.client.SpeechSynthesizer;
import com.hjq.permissions.Permission;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.sec.privacy.e.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7967a implements InterfaceC7962a {

    /* JADX INFO: renamed from: a */
    public static volatile C7967a f38451a;

    /* JADX INFO: renamed from: b */
    public static Context f38452b;

    /* JADX INFO: renamed from: c */
    public InterfaceC7970a<String> f38453c;

    /* JADX INFO: renamed from: d */
    public InterfaceC7970a<Integer> f38454d;

    /* JADX INFO: renamed from: e */
    public InterfaceC7970a<Integer> f38455e;

    /* JADX INFO: renamed from: f */
    public InterfaceC7970a<String> f38456f;

    /* JADX INFO: renamed from: g */
    public InterfaceC7970a<String> f38457g;

    /* JADX INFO: renamed from: h */
    public InterfaceC7970a<String> f38458h;

    /* JADX INFO: renamed from: i */
    public InterfaceC7970a<String> f38459i;

    /* JADX INFO: renamed from: com.baidu.sec.privacy.e.a$a */
    public class a implements InterfaceC7970a<String> {
        public a() {
        }

        @Override // com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo42739a(String str, Object... objArr) {
            return (String) C7967a.this.m42730d(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.e.a$b */
    public class b implements InterfaceC7970a<Integer> {
        public b() {
        }

        @Override // com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo42739a(String str, Object... objArr) {
            return (Integer) C7967a.this.m42730d(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.e.a$c */
    public class c implements InterfaceC7970a<Integer> {
        public c(C7967a c7967a) {
        }

        @Override // com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer mo42739a(String str, Object... objArr) {
            return (Integer) C7967a.m42717c(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.e.a$d */
    public class d implements InterfaceC7970a<String> {
        public d() {
        }

        @Override // com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo42739a(String str, Object... objArr) {
            return C7967a.this.m42735f();
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.e.a$e */
    public class e implements InterfaceC7970a<String> {
        public e() {
        }

        @Override // com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo42739a(String str, Object... objArr) {
            return C7967a.this.m42733e();
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.e.a$f */
    public class f implements InterfaceC7970a<String> {
        public f() {
        }

        @Override // com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo42739a(String str, Object... objArr) {
            return C7967a.this.m42731d();
        }
    }

    /* JADX INFO: renamed from: com.baidu.sec.privacy.e.a$g */
    public class g implements InterfaceC7970a<String> {
        public g(C7967a c7967a) {
        }

        @Override // com.baidu.sec.privacy.p230e.p231d.InterfaceC7970a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String mo42739a(String str, Object... objArr) {
            return Build.MANUFACTURER;
        }
    }

    public C7967a(Context context) {
        f38452b = context;
    }

    /* JADX INFO: renamed from: c */
    public static Object m42717c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split("&&");
            if (strArrSplit.length != 2) {
                return null;
            }
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[1];
            if ("1".equals(str2)) {
                return m42712a(C7963b.m42680a()).m42736g(str3);
            }
            if (SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(str2)) {
                return Integer.valueOf(m42712a(C7963b.m42680a()).m42732e(str3));
            }
            return null;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public int m42720a(String str, boolean z10, boolean z11) {
        if (!z10) {
            return C7976f.m42814a(f38452b, 48) ? m42732e(str) : C7976f.m42810a(f38452b, -1, z11);
        }
        if (this.f38455e == null) {
            this.f38455e = new c(this);
        }
        return C7976f.m42809a(f38452b, 48, "2&&" + str, -1, z11, this.f38455e, new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public int m42724b(String str, boolean z10, boolean z11) {
        if (!z10) {
            return C7976f.m42814a(f38452b, 42) ? m42734f(str) : C7976f.m42810a(f38452b, -1, z11);
        }
        if (this.f38454d == null) {
            this.f38454d = new b();
        }
        return C7976f.m42809a(f38452b, 42, "2&&" + str, -1, z11, this.f38454d, new Object[0]);
    }

    /* JADX INFO: renamed from: d */
    public final Object m42730d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String[] strArrSplit = str.split("&&");
            if (strArrSplit.length != 2) {
                return null;
            }
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[1];
            if ("1".equals(str2)) {
                return m42738h(str3);
            }
            if (SpeechSynthesizer.REQUEST_HTTP_DNS_ON.equals(str2)) {
                return Integer.valueOf(m42734f(str3));
            }
            return null;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m42732e(String str) {
        try {
            return Settings.Secure.getInt(f38452b.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m42734f(String str) {
        try {
            return Settings.System.getInt(f38452b.getContentResolver(), str);
        } catch (Settings.SettingNotFoundException unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m42736g(String str) {
        try {
            return Settings.Secure.getString(f38452b.getContentResolver(), str);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    public final String m42738h(String str) {
        try {
            return Settings.System.getString(f38452b.getContentResolver(), str);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public final String m42733e() {
        return C7972b.m42757a(f38452b);
    }

    /* JADX INFO: renamed from: f */
    public final String m42735f() {
        return C7972b.m42768b(f38452b);
    }

    /* JADX INFO: renamed from: g */
    public boolean m42737g() {
        if (C7973c.m42774d(f38452b)) {
            return true;
        }
        return C7965a.m42695a();
    }

    /* JADX INFO: renamed from: d */
    public final String m42731d() {
        try {
            return C7974d.m42781b(f38452b);
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7967a m42712a(Context context) {
        if (f38451a == null) {
            synchronized (C7967a.class) {
                f38451a = new C7967a(context);
            }
        }
        return f38451a;
    }

    /* JADX INFO: renamed from: b */
    public int m42723b(String str, boolean z10) {
        return m42724b(str, z10, false);
    }

    /* JADX INFO: renamed from: b */
    public String m42726b(boolean z10) {
        if (this.f38456f == null) {
            this.f38456f = new d();
        }
        return C7976f.m42812a(f38452b, 7, z10, this.f38456f, new Object[0]);
    }

    @Override // com.baidu.sec.privacy.p228b.InterfaceC7962a
    /* JADX INFO: renamed from: a */
    public boolean mo42679a() {
        return C7966b.m42710b(C7965a.f38441e);
    }

    /* JADX INFO: renamed from: b */
    public String m42725b() {
        if (this.f38459i == null) {
            this.f38459i = new g(this);
        }
        return C7976f.m42812a(f38452b, 71, false, this.f38459i, new Object[0]);
    }

    @Override // com.baidu.sec.privacy.p228b.InterfaceC7962a
    /* JADX INFO: renamed from: a */
    public File mo42677a(String str) {
        try {
            if (C7976f.m42814a(f38452b, 44)) {
                return new File(str);
            }
            return null;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return null;
        }
    }

    @Override // com.baidu.sec.privacy.p228b.InterfaceC7962a
    /* JADX INFO: renamed from: a */
    public Class mo42678a(ClassLoader classLoader, String str) throws ClassNotFoundException {
        if (C7976f.m42814a(f38452b, 54)) {
            return classLoader.loadClass(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public String m42728c(String str, boolean z10) {
        return m42729c(str, z10, false);
    }

    /* JADX INFO: renamed from: c */
    public String m42729c(String str, boolean z10, boolean z11) {
        if (z10) {
            if (this.f38453c == null) {
                this.f38453c = new a();
            }
            return C7976f.m42811a(f38452b, 42, "1&&" + str, z11, this.f38453c, new Object[0]);
        }
        if (C7976f.m42814a(f38452b, 42)) {
            return m42738h(str);
        }
        return C7976f.m42813a(f38452b, z11);
    }

    /* JADX INFO: renamed from: a */
    public boolean m42722a(String str, String str2) {
        try {
            if (C7976f.m42814a(f38452b, 42) && C7975e.m42808a(f38452b, new String[]{Permission.WRITE_SETTINGS})) {
                return Settings.System.putString(f38452b.getContentResolver(), str, str2);
            }
            return false;
        } catch (Throwable th2) {
            C7973c.m42769a(th2);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m42719a(String str, boolean z10) {
        return m42720a(str, z10, false);
    }

    /* JADX INFO: renamed from: a */
    public String m42721a(boolean z10) {
        if (this.f38457g == null) {
            this.f38457g = new e();
        }
        return C7976f.m42812a(f38452b, 8, z10, this.f38457g, new Object[0]);
    }

    /* JADX INFO: renamed from: c */
    public Pair<String, String> m42727c() {
        if (this.f38458h == null) {
            this.f38458h = new f();
        }
        String strM42812a = C7976f.m42812a(f38452b, 64, false, this.f38458h, new Object[0]);
        String str = "";
        if (C7976f.m42815a("64")) {
            str = "" + C7965a.m42693a("64la_in", 0L);
        }
        return new Pair<>(strM42812a, str);
    }
}
