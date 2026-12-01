package nl;

import com.zijun.zrun.R;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C16514m {

    /* JADX INFO: renamed from: a */
    public final int f86127a;

    /* JADX INFO: renamed from: b */
    public String f86128b;

    /* JADX INFO: renamed from: c */
    public int f86129c;

    /* JADX INFO: renamed from: d */
    public int f86130d;

    /* JADX INFO: renamed from: e */
    public int f86131e;

    /* JADX INFO: renamed from: f */
    public boolean f86132f;

    public C16514m(int i10, String str, int i11, int i12, int i13, boolean z10) {
        str.getClass();
        this.f86127a = i10;
        this.f86128b = str;
        this.f86129c = i11;
        this.f86130d = i12;
        this.f86131e = i13;
        this.f86132f = z10;
    }

    /* JADX INFO: renamed from: a */
    public final int m83019a() {
        return this.f86129c;
    }

    /* JADX INFO: renamed from: b */
    public final int m83020b() {
        return this.f86127a;
    }

    /* JADX INFO: renamed from: c */
    public final int m83021c() {
        return this.f86130d;
    }

    /* JADX INFO: renamed from: d */
    public final String m83022d() {
        return this.f86128b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: e */
    public final int m83023e() {
        String str = this.f86128b;
        switch (str.hashCode()) {
            case 270581235:
                if (str.equals("drink_type_1")) {
                    return R.string.drink_type_1;
                }
                break;
            case 270581236:
                if (str.equals("drink_type_2")) {
                    return R.string.drink_type_2;
                }
                break;
            case 270581237:
                if (str.equals("drink_type_3")) {
                    return R.string.drink_type_3;
                }
                break;
            case 270581238:
                if (str.equals("drink_type_4")) {
                    return R.string.drink_type_4;
                }
                break;
            case 270581239:
                if (str.equals("drink_type_5")) {
                    return R.string.drink_type_5;
                }
                break;
            case 270581240:
                if (str.equals("drink_type_6")) {
                    return R.string.drink_type_6;
                }
                break;
            case 270581241:
                if (str.equals("drink_type_7")) {
                    return R.string.drink_type_7;
                }
                break;
            case 270581242:
                if (str.equals("drink_type_8")) {
                    return R.string.drink_type_8;
                }
                break;
        }
        return R.string.drink_type_1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16514m)) {
            return false;
        }
        C16514m c16514m = (C16514m) obj;
        return this.f86127a == c16514m.f86127a && C15526s.m79938b(this.f86128b, c16514m.f86128b) && this.f86129c == c16514m.f86129c && this.f86130d == c16514m.f86130d && this.f86131e == c16514m.f86131e && this.f86132f == c16514m.f86132f;
    }

    /* JADX INFO: renamed from: f */
    public final int m83024f() {
        return this.f86131e;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m83025g() {
        return this.f86132f;
    }

    /* JADX INFO: renamed from: h */
    public final void m83026h(int i10) {
        this.f86129c = i10;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.f86127a) * 31) + this.f86128b.hashCode()) * 31) + Integer.hashCode(this.f86129c)) * 31) + Integer.hashCode(this.f86130d)) * 31) + Integer.hashCode(this.f86131e)) * 31) + Boolean.hashCode(this.f86132f);
    }

    /* JADX INFO: renamed from: i */
    public final void m83027i(int i10) {
        this.f86130d = i10;
    }

    /* JADX INFO: renamed from: j */
    public final void m83028j(boolean z10) {
        this.f86132f = z10;
    }

    /* JADX INFO: renamed from: k */
    public final void m83029k(int i10) {
        this.f86131e = i10;
    }

    public String toString() {
        return "DrinkRemindEntity(id=" + this.f86127a + ", nameKey=" + this.f86128b + ", hour=" + this.f86129c + ", minute=" + this.f86130d + ", repeat=" + this.f86131e + ", isOpen=" + this.f86132f + ")";
    }
}
