package p732xg;

import java.util.List;

/* JADX INFO: renamed from: xg.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C20168e {

    /* JADX INFO: renamed from: a */
    public final byte[] f99841a;

    /* JADX INFO: renamed from: b */
    public int f99842b;

    /* JADX INFO: renamed from: c */
    public final String f99843c;

    /* JADX INFO: renamed from: d */
    public final List<byte[]> f99844d;

    /* JADX INFO: renamed from: e */
    public final String f99845e;

    /* JADX INFO: renamed from: f */
    public Integer f99846f;

    /* JADX INFO: renamed from: g */
    public Integer f99847g;

    /* JADX INFO: renamed from: h */
    public Object f99848h;

    /* JADX INFO: renamed from: i */
    public final int f99849i;

    /* JADX INFO: renamed from: j */
    public final int f99850j;

    public C20168e(byte[] bArr, String str, List<byte[]> list, String str2, int i10, int i11) {
        this.f99841a = bArr;
        this.f99842b = bArr == null ? 0 : bArr.length * 8;
        this.f99843c = str;
        this.f99844d = list;
        this.f99845e = str2;
        this.f99849i = i11;
        this.f99850j = i10;
    }

    /* JADX INFO: renamed from: a */
    public List<byte[]> m95436a() {
        return this.f99844d;
    }

    /* JADX INFO: renamed from: b */
    public String m95437b() {
        return this.f99845e;
    }

    /* JADX INFO: renamed from: c */
    public int m95438c() {
        return this.f99842b;
    }

    /* JADX INFO: renamed from: d */
    public Object m95439d() {
        return this.f99848h;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m95440e() {
        return this.f99841a;
    }

    /* JADX INFO: renamed from: f */
    public int m95441f() {
        return this.f99849i;
    }

    /* JADX INFO: renamed from: g */
    public int m95442g() {
        return this.f99850j;
    }

    /* JADX INFO: renamed from: h */
    public String m95443h() {
        return this.f99843c;
    }

    /* JADX INFO: renamed from: i */
    public boolean m95444i() {
        return this.f99849i >= 0 && this.f99850j >= 0;
    }

    /* JADX INFO: renamed from: j */
    public void m95445j(Integer num) {
        this.f99847g = num;
    }

    /* JADX INFO: renamed from: k */
    public void m95446k(Integer num) {
        this.f99846f = num;
    }

    /* JADX INFO: renamed from: l */
    public void m95447l(int i10) {
        this.f99842b = i10;
    }

    /* JADX INFO: renamed from: m */
    public void m95448m(Object obj) {
        this.f99848h = obj;
    }

    public C20168e(byte[] bArr, String str, List<byte[]> list, String str2) {
        this(bArr, str, list, str2, -1, -1);
    }
}
