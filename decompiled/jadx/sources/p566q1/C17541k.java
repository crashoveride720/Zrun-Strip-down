package p566q1;

import android.os.LocaleList;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Locale;

/* JADX INFO: renamed from: q1.k */
/* JADX INFO: loaded from: classes.dex */
public final class C17541k {

    /* JADX INFO: renamed from: b */
    public static final C17541k f89354b = m85583a(new Locale[0]);

    /* JADX INFO: renamed from: a */
    public final InterfaceC17542l f89355a;

    /* JADX INFO: renamed from: q1.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final Locale[] f89356a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        /* JADX INFO: renamed from: a */
        public static Locale m85591a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: renamed from: q1.k$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static LocaleList m85592a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    public C17541k(InterfaceC17542l interfaceC17542l) {
        this.f89355a = interfaceC17542l;
    }

    /* JADX INFO: renamed from: a */
    public static C17541k m85583a(Locale... localeArr) {
        return m85586h(b.m85592a(localeArr));
    }

    /* JADX INFO: renamed from: b */
    public static C17541k m85584b(String str) {
        if (str == null || str.isEmpty()) {
            return m85585d();
        }
        String[] strArrSplit = str.split(SystemInfoUtil.COMMA, -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.m85591a(strArrSplit[i10]);
        }
        return m85583a(localeArr);
    }

    /* JADX INFO: renamed from: d */
    public static C17541k m85585d() {
        return f89354b;
    }

    /* JADX INFO: renamed from: h */
    public static C17541k m85586h(LocaleList localeList) {
        return new C17541k(new C17543m(localeList));
    }

    /* JADX INFO: renamed from: c */
    public Locale m85587c(int i10) {
        return this.f89355a.get(i10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m85588e() {
        return this.f89355a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C17541k) && this.f89355a.equals(((C17541k) obj).f89355a);
    }

    /* JADX INFO: renamed from: f */
    public int m85589f() {
        return this.f89355a.size();
    }

    /* JADX INFO: renamed from: g */
    public String m85590g() {
        return this.f89355a.mo85593a();
    }

    public int hashCode() {
        return this.f89355a.hashCode();
    }

    public String toString() {
        return this.f89355a.toString();
    }
}
