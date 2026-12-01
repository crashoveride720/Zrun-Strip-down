package p580qg;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: renamed from: qg.r */
/* JADX INFO: loaded from: classes4.dex */
public final class C17683r {

    /* JADX INFO: renamed from: a */
    public final String f90338a;

    /* JADX INFO: renamed from: b */
    public final byte[] f90339b;

    /* JADX INFO: renamed from: c */
    public final int f90340c;

    /* JADX INFO: renamed from: d */
    public C17685t[] f90341d;

    /* JADX INFO: renamed from: e */
    public final EnumC17666a f90342e;

    /* JADX INFO: renamed from: f */
    public Map<EnumC17684s, Object> f90343f;

    /* JADX INFO: renamed from: g */
    public final long f90344g;

    public C17683r(String str, byte[] bArr, C17685t[] c17685tArr, EnumC17666a enumC17666a, long j10) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, c17685tArr, enumC17666a, j10);
    }

    /* JADX INFO: renamed from: a */
    public void m86254a(C17685t[] c17685tArr) {
        C17685t[] c17685tArr2 = this.f90341d;
        if (c17685tArr2 == null) {
            this.f90341d = c17685tArr;
            return;
        }
        if (c17685tArr == null || c17685tArr.length <= 0) {
            return;
        }
        C17685t[] c17685tArr3 = new C17685t[c17685tArr2.length + c17685tArr.length];
        System.arraycopy(c17685tArr2, 0, c17685tArr3, 0, c17685tArr2.length);
        System.arraycopy(c17685tArr, 0, c17685tArr3, c17685tArr2.length, c17685tArr.length);
        this.f90341d = c17685tArr3;
    }

    /* JADX INFO: renamed from: b */
    public EnumC17666a m86255b() {
        return this.f90342e;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m86256c() {
        return this.f90339b;
    }

    /* JADX INFO: renamed from: d */
    public Map<EnumC17684s, Object> m86257d() {
        return this.f90343f;
    }

    /* JADX INFO: renamed from: e */
    public C17685t[] m86258e() {
        return this.f90341d;
    }

    /* JADX INFO: renamed from: f */
    public String m86259f() {
        return this.f90338a;
    }

    /* JADX INFO: renamed from: g */
    public void m86260g(Map<EnumC17684s, Object> map) {
        if (map != null) {
            Map<EnumC17684s, Object> map2 = this.f90343f;
            if (map2 == null) {
                this.f90343f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m86261h(EnumC17684s enumC17684s, Object obj) {
        if (this.f90343f == null) {
            this.f90343f = new EnumMap(EnumC17684s.class);
        }
        this.f90343f.put(enumC17684s, obj);
    }

    public String toString() {
        return this.f90338a;
    }

    public C17683r(String str, byte[] bArr, C17685t[] c17685tArr, EnumC17666a enumC17666a) {
        this(str, bArr, c17685tArr, enumC17666a, System.currentTimeMillis());
    }

    public C17683r(String str, byte[] bArr, int i10, C17685t[] c17685tArr, EnumC17666a enumC17666a, long j10) {
        this.f90338a = str;
        this.f90339b = bArr;
        this.f90340c = i10;
        this.f90341d = c17685tArr;
        this.f90342e = enumC17666a;
        this.f90343f = null;
        this.f90344g = j10;
    }
}
