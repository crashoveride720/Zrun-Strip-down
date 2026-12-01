package com.baidu.navisdk.pronavi.logic.func.multimap.params;

import com.baidu.navisdk.pronavi.logic.func.multimap.enums.EnumC5770b;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.func.multimap.params.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C5782e {

    /* JADX INFO: renamed from: a */
    private final EnumC5770b f27767a;

    /* JADX INFO: renamed from: b */
    private final C5781d f27768b;

    /* JADX INFO: renamed from: c */
    private final int f27769c;

    /* JADX INFO: renamed from: d */
    private final C5778a f27770d;

    /* JADX INFO: renamed from: e */
    private final C5779b f27771e;

    public /* synthetic */ C5782e(EnumC5770b enumC5770b, C5781d c5781d, int i10, C5778a c5778a, C5779b c5779b, int i11, C15509j c15509j) {
        this(enumC5770b, (i11 & 2) != 0 ? null : c5781d, (i11 & 4) != 0 ? 1 : i10, (i11 & 8) != 0 ? null : c5778a, (i11 & 16) != 0 ? null : c5779b);
    }

    /* JADX INFO: renamed from: a */
    public final C5778a m28210a() {
        return this.f27770d;
    }

    /* JADX INFO: renamed from: b */
    public final C5779b m28211b() {
        return this.f27771e;
    }

    /* JADX INFO: renamed from: c */
    public final C5781d m28212c() {
        return this.f27768b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m28213d() {
        C5778a c5778a = this.f27770d;
        return c5778a != null && c5778a.m28201c() > 0;
    }

    /* JADX INFO: renamed from: e */
    public final int m28214e() {
        return this.f27769c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5782e)) {
            return false;
        }
        C5782e c5782e = (C5782e) obj;
        return this.f27767a == c5782e.f27767a && C15526s.m79938b(this.f27768b, c5782e.f27768b) && this.f27769c == c5782e.f27769c && C15526s.m79938b(this.f27770d, c5782e.f27770d) && C15526s.m79938b(this.f27771e, c5782e.f27771e);
    }

    /* JADX INFO: renamed from: f */
    public final EnumC5770b m28215f() {
        return this.f27767a;
    }

    public int hashCode() {
        int iHashCode = this.f27767a.hashCode() * 31;
        C5781d c5781d = this.f27768b;
        int iHashCode2 = (((iHashCode + (c5781d == null ? 0 : c5781d.hashCode())) * 31) + Integer.hashCode(this.f27769c)) * 31;
        C5778a c5778a = this.f27770d;
        int iHashCode3 = (iHashCode2 + (c5778a == null ? 0 : c5778a.hashCode())) * 31;
        C5779b c5779b = this.f27771e;
        return iHashCode3 + (c5779b != null ? c5779b.hashCode() : 0);
    }

    public String toString() {
        return "SwitchParams(state=" + this.f27767a + ", d3Map=" + this.f27768b + ", orientation=" + this.f27769c + ", anim=" + this.f27770d + ", container=" + this.f27771e + ')';
    }

    public C5782e(EnumC5770b enumC5770b, C5781d c5781d, int i10, C5778a c5778a, C5779b c5779b) {
        enumC5770b.getClass();
        this.f27767a = enumC5770b;
        this.f27768b = c5781d;
        this.f27769c = i10;
        this.f27770d = c5778a;
        this.f27771e = c5779b;
    }
}
