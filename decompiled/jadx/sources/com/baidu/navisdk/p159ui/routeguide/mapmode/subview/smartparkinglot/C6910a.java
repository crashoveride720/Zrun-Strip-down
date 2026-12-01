package com.baidu.navisdk.p159ui.routeguide.mapmode.subview.smartparkinglot;

import com.baidu.navisdk.model.datastruct.destrec.C4889e;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.smartparkinglot.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6910a {

    /* JADX INFO: renamed from: a */
    private final String f33266a;

    /* JADX INFO: renamed from: b */
    private final String f33267b;

    /* JADX INFO: renamed from: c */
    private final int f33268c;

    /* JADX INFO: renamed from: d */
    private final ArrayList<C4889e> f33269d;

    /* JADX INFO: renamed from: e */
    private final ArrayList<C4889e> f33270e;

    /* JADX INFO: renamed from: f */
    private final ArrayList<C4889e> f33271f;

    /* JADX INFO: renamed from: g */
    private final ArrayList<C4889e> f33272g;

    /* JADX INFO: renamed from: h */
    private final String f33273h;

    /* JADX INFO: renamed from: i */
    private boolean f33274i;

    public C6910a(String str, String str2, int i10, ArrayList<C4889e> arrayList, ArrayList<C4889e> arrayList2, ArrayList<C4889e> arrayList3, ArrayList<C4889e> arrayList4, String str3, boolean z10) {
        arrayList.getClass();
        arrayList2.getClass();
        arrayList3.getClass();
        arrayList4.getClass();
        this.f33266a = str;
        this.f33267b = str2;
        this.f33268c = i10;
        this.f33269d = arrayList;
        this.f33270e = arrayList2;
        this.f33271f = arrayList3;
        this.f33272g = arrayList4;
        this.f33273h = str3;
        this.f33274i = z10;
    }

    /* JADX INFO: renamed from: a */
    public final String m36162a() {
        return this.f33273h;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<C4889e> m36164b() {
        return this.f33269d;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<C4889e> m36165c() {
        return this.f33270e;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<C4889e> m36166d() {
        return this.f33271f;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList<C4889e> m36167e() {
        return this.f33272g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6910a)) {
            return false;
        }
        C6910a c6910a = (C6910a) obj;
        return C15526s.m79938b(this.f33266a, c6910a.f33266a) && C15526s.m79938b(this.f33267b, c6910a.f33267b) && this.f33268c == c6910a.f33268c && C15526s.m79938b(this.f33269d, c6910a.f33269d) && C15526s.m79938b(this.f33270e, c6910a.f33270e) && C15526s.m79938b(this.f33271f, c6910a.f33271f) && C15526s.m79938b(this.f33272g, c6910a.f33272g) && C15526s.m79938b(this.f33273h, c6910a.f33273h) && this.f33274i == c6910a.f33274i;
    }

    /* JADX INFO: renamed from: f */
    public final String m36168f() {
        return this.f33267b;
    }

    /* JADX INFO: renamed from: g */
    public final int m36169g() {
        return this.f33268c;
    }

    /* JADX INFO: renamed from: h */
    public final String m36170h() {
        return this.f33266a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.f33266a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f33267b;
        int iHashCode2 = (((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.f33268c)) * 31) + this.f33269d.hashCode()) * 31) + this.f33270e.hashCode()) * 31) + this.f33271f.hashCode()) * 31) + this.f33272g.hashCode()) * 31;
        String str3 = this.f33273h;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        boolean z10 = this.f33274i;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        return iHashCode3 + r10;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m36171i() {
        return this.f33274i;
    }

    public String toString() {
        return "ParkingLotItemInfo(title=" + this.f33266a + ", highlightText=" + this.f33267b + ", highlightType=" + this.f33268c + ", elementDataList=" + this.f33269d + ", elementDataList2=" + this.f33270e + ", elementDataList3=" + this.f33271f + ", elementDataList4=" + this.f33272g + ", buttonText=" + this.f33273h + ", isChecked=" + this.f33274i + ')';
    }

    /* JADX INFO: renamed from: a */
    public final void m36163a(boolean z10) {
        this.f33274i = z10;
    }

    public /* synthetic */ C6910a(String str, String str2, int i10, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, String str3, boolean z10, int i11, C15509j c15509j) {
        this(str, str2, i10, arrayList, arrayList2, arrayList3, arrayList4, str3, (i11 & 256) != 0 ? false : z10);
    }
}
