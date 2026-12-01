package p592r1;

import android.util.Base64;
import java.util.List;
import p630t1.C18595i;

/* JADX INFO: renamed from: r1.e */
/* JADX INFO: loaded from: classes.dex */
public final class C17969e {

    /* JADX INFO: renamed from: a */
    public final String f92205a;

    /* JADX INFO: renamed from: b */
    public final String f92206b;

    /* JADX INFO: renamed from: c */
    public final String f92207c;

    /* JADX INFO: renamed from: d */
    public final List<List<byte[]>> f92208d;

    /* JADX INFO: renamed from: e */
    public final int f92209e = 0;

    /* JADX INFO: renamed from: f */
    public final String f92210f;

    public C17969e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f92205a = (String) C18595i.m90007g(str);
        this.f92206b = (String) C18595i.m90007g(str2);
        this.f92207c = (String) C18595i.m90007g(str3);
        this.f92208d = (List) C18595i.m90007g(list);
        this.f92210f = m87592a(str, str2, str3);
    }

    /* JADX INFO: renamed from: a */
    public final String m87592a(String str, String str2, String str3) {
        return str + "-" + str2 + "-" + str3;
    }

    /* JADX INFO: renamed from: b */
    public List<List<byte[]>> m87593b() {
        return this.f92208d;
    }

    /* JADX INFO: renamed from: c */
    public int m87594c() {
        return this.f92209e;
    }

    /* JADX INFO: renamed from: d */
    public String m87595d() {
        return this.f92210f;
    }

    /* JADX INFO: renamed from: e */
    public String m87596e() {
        return this.f92205a;
    }

    /* JADX INFO: renamed from: f */
    public String m87597f() {
        return this.f92206b;
    }

    /* JADX INFO: renamed from: g */
    public String m87598g() {
        return this.f92207c;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f92205a + ", mProviderPackage: " + this.f92206b + ", mQuery: " + this.f92207c + ", mCertificates:");
        for (int i10 = 0; i10 < this.f92208d.size(); i10++) {
            sb2.append(" [");
            List<byte[]> list = this.f92208d.get(i10);
            for (int i11 = 0; i11 < list.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
        }
        sb2.append("}");
        sb2.append("mCertificatesArray: " + this.f92209e);
        return sb2.toString();
    }
}
