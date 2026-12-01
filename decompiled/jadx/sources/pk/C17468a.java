package pk;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p687vo.C19601a;

/* JADX INFO: renamed from: pk.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C17468a {

    /* JADX INFO: renamed from: a */
    public final boolean f89056a;

    /* JADX INFO: renamed from: b */
    public final int f89057b;

    /* JADX INFO: renamed from: c */
    public final int f89058c;

    /* JADX INFO: renamed from: d */
    public final EnumC17470c f89059d;

    /* JADX INFO: renamed from: e */
    public final EnumC17471d f89060e;

    /* JADX INFO: renamed from: f */
    public final int f89061f;

    /* JADX INFO: renamed from: g */
    public final String f89062g;

    /* JADX INFO: renamed from: h */
    public final int f89063h;

    /* JADX INFO: renamed from: i */
    public final byte[] f89064i;

    /* JADX INFO: renamed from: j */
    public final String f89065j;

    public /* synthetic */ C17468a(boolean z10, int i10, int i11, EnumC17470c enumC17470c, EnumC17471d enumC17471d, int i12, String str, int i13, byte[] bArr, String str2, int i14, C15509j c15509j) {
        this(z10, (i14 & 2) != 0 ? 0 : i10, (i14 & 4) != 0 ? 0 : i11, (i14 & 8) != 0 ? EnumC17470c.SQUARE : enumC17470c, (i14 & 16) != 0 ? EnumC17471d.WATCH : enumC17471d, (i14 & 32) != 0 ? 0 : i12, (i14 & 64) != 0 ? "" : str, (i14 & 128) != 0 ? 0 : i13, (i14 & 256) != 0 ? new byte[0] : bArr, (i14 & 512) != 0 ? "" : str2);
    }

    /* JADX INFO: renamed from: a */
    public final EnumC17470c m85410a() {
        return this.f89059d;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC17471d m85411b() {
        return this.f89060e;
    }

    /* JADX INFO: renamed from: c */
    public final String m85412c() {
        return this.f89062g;
    }

    /* JADX INFO: renamed from: d */
    public final int m85413d() {
        return this.f89063h;
    }

    /* JADX INFO: renamed from: e */
    public final int m85414e() {
        return this.f89057b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C15526s.m79938b(C17468a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        C17468a c17468a = (C17468a) obj;
        return this.f89056a == c17468a.f89056a && this.f89057b == c17468a.f89057b && this.f89058c == c17468a.f89058c && this.f89059d == c17468a.f89059d && this.f89060e == c17468a.f89060e && this.f89061f == c17468a.f89061f && C15526s.m79938b(this.f89062g, c17468a.f89062g) && this.f89063h == c17468a.f89063h && Arrays.equals(this.f89064i, c17468a.f89064i) && C15526s.m79938b(this.f89065j, c17468a.f89065j);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m85415f() {
        return this.f89056a;
    }

    public int hashCode() {
        return (((((((((((((((((Boolean.hashCode(this.f89056a) * 31) + this.f89057b) * 31) + this.f89058c) * 31) + this.f89059d.hashCode()) * 31) + this.f89060e.hashCode()) * 31) + this.f89061f) * 31) + this.f89062g.hashCode()) * 31) + this.f89063h) * 31) + Arrays.hashCode(this.f89064i)) * 31) + this.f89065j.hashCode();
    }

    public String toString() {
        if (!this.f89056a) {
            return "BleAdvertisementData(isValid=false, errorMessage='" + this.f89065j + "')";
        }
        String string = Integer.toString(this.f89057b, C19601a.m93794a(16));
        string.getClass();
        Locale locale = Locale.ROOT;
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        String string2 = Integer.toString(this.f89058c, C19601a.m93794a(16));
        string2.getClass();
        String upperCase2 = string2.toUpperCase(locale);
        upperCase2.getClass();
        String strM85417b = this.f89059d.m85417b();
        String strName = this.f89059d.name();
        String strM85421b = this.f89060e.m85421b();
        String strName2 = this.f89060e.name();
        String string3 = Integer.toString(this.f89061f, C19601a.m93794a(16));
        string3.getClass();
        String upperCase3 = string3.toUpperCase(locale);
        upperCase3.getClass();
        return "BleAdvertisementData(shapeTag=0x" + upperCase + ", typeTag=0x" + upperCase2 + ", deviceShape=" + strM85417b + "(" + strName + "), deviceType=" + strM85421b + "(" + strName2 + "), prefix=0x" + upperCase3 + ", macAddress='" + this.f89062g + "', projectNumber=" + this.f89063h + ")";
    }

    public C17468a(boolean z10, int i10, int i11, EnumC17470c enumC17470c, EnumC17471d enumC17471d, int i12, String str, int i13, byte[] bArr, String str2) {
        enumC17470c.getClass();
        enumC17471d.getClass();
        str.getClass();
        bArr.getClass();
        str2.getClass();
        this.f89056a = z10;
        this.f89057b = i10;
        this.f89058c = i11;
        this.f89059d = enumC17470c;
        this.f89060e = enumC17471d;
        this.f89061f = i12;
        this.f89062g = str;
        this.f89063h = i13;
        this.f89064i = bArr;
        this.f89065j = str2;
    }
}
