package p352gj;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Locale;

/* JADX INFO: renamed from: gj.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C14025t implements InterfaceC14024s {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f77571a;

    public C14025t(Context context) {
        this.f77571a = context.getApplicationContext().getSharedPreferences("qm_protocol_map", 0);
    }

    /* JADX INFO: renamed from: c */
    public static String m73987c(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        return strTrim.toUpperCase(Locale.US);
    }

    @Override // p352gj.InterfaceC14024s
    /* JADX INFO: renamed from: a */
    public EnumC14027v mo73985a(String str) {
        String strM73987c = m73987c(str);
        if (strM73987c == null) {
            C14010e.m73947d("ProtocolArchiveSp", "get: empty mac, return null");
            return null;
        }
        String string = this.f77571a.getString("protocol_".concat(strM73987c), null);
        if (string == null) {
            return null;
        }
        try {
            return EnumC14027v.valueOf(string);
        } catch (IllegalArgumentException unused) {
            C14010e.m73947d("ProtocolArchiveSp", "get: corrupt protocol value '" + string + "' for " + strM73987c + ", treat as unknown");
            return null;
        }
    }

    @Override // p352gj.InterfaceC14024s
    /* JADX INFO: renamed from: b */
    public void mo73986b(String str, EnumC14027v enumC14027v) {
        String strM73987c = m73987c(str);
        if (strM73987c == null || enumC14027v == null) {
            C14010e.m73947d("ProtocolArchiveSp", "put: empty mac or null type, ignored");
        } else {
            this.f77571a.edit().putString("protocol_".concat(strM73987c), enumC14027v.name()).apply();
        }
    }
}
