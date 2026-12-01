package p624s8;

import android.net.Uri;
import android.text.TextUtils;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import p365h9.C14196k;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: s8.h */
/* JADX INFO: loaded from: classes3.dex */
public class C18424h implements InterfaceC15924f {

    /* JADX INFO: renamed from: b */
    public final InterfaceC18425i f93990b;

    /* JADX INFO: renamed from: c */
    public final URL f93991c;

    /* JADX INFO: renamed from: d */
    public final String f93992d;

    /* JADX INFO: renamed from: e */
    public String f93993e;

    /* JADX INFO: renamed from: f */
    public URL f93994f;

    /* JADX INFO: renamed from: g */
    public volatile byte[] f93995g;

    /* JADX INFO: renamed from: h */
    public int f93996h;

    public C18424h(URL url, InterfaceC18425i interfaceC18425i) {
        this.f93991c = (URL) C14196k.m74656d(url);
        this.f93992d = null;
        this.f93990b = (InterfaceC18425i) C14196k.m74656d(interfaceC18425i);
    }

    /* JADX INFO: renamed from: a */
    public String m89409a() {
        String str = this.f93992d;
        return str != null ? str : ((URL) C14196k.m74656d(this.f93991c)).toString();
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m89410b() {
        if (this.f93995g == null) {
            this.f93995g = m89409a().getBytes(InterfaceC15924f.f84420a);
        }
        return this.f93995g;
    }

    /* JADX INFO: renamed from: c */
    public Map<String, String> m89411c() {
        return this.f93990b.mo89415a();
    }

    /* JADX INFO: renamed from: d */
    public final String m89412d() {
        if (TextUtils.isEmpty(this.f93993e)) {
            String string = this.f93992d;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) C14196k.m74656d(this.f93991c)).toString();
            }
            this.f93993e = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f93993e;
    }

    /* JADX INFO: renamed from: e */
    public final URL m89413e() throws MalformedURLException {
        if (this.f93994f == null) {
            this.f93994f = new URL(m89412d());
        }
        return this.f93994f;
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C18424h) {
            C18424h c18424h = (C18424h) obj;
            if (m89409a().equals(c18424h.m89409a()) && this.f93990b.equals(c18424h.f93990b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public URL m89414f() throws MalformedURLException {
        return m89413e();
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        if (this.f93996h == 0) {
            int iHashCode = m89409a().hashCode();
            this.f93996h = iHashCode;
            this.f93996h = (iHashCode * 31) + this.f93990b.hashCode();
        }
        return this.f93996h;
    }

    public String toString() {
        return m89409a();
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(m89410b());
    }

    public C18424h(String str) {
        this(str, InterfaceC18425i.f93998b);
    }

    public C18424h(URL url) {
        this(url, InterfaceC18425i.f93998b);
    }

    public C18424h(String str, InterfaceC18425i interfaceC18425i) {
        this.f93991c = null;
        this.f93992d = C14196k.m74654b(str);
        this.f93990b = (InterfaceC18425i) C14196k.m74656d(interfaceC18425i);
    }
}
