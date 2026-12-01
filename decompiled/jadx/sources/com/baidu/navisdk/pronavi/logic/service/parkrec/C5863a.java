package com.baidu.navisdk.pronavi.logic.service.parkrec;

import com.baidu.navisdk.model.datastruct.destrec.C4888d;
import com.baidu.navisdk.model.datastruct.destrec.C4892h;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.service.parkrec.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5863a {

    /* JADX INFO: renamed from: a */
    private final boolean f27981a;

    /* JADX INFO: renamed from: b */
    private final boolean f27982b;

    /* JADX INFO: renamed from: c */
    private final boolean f27983c;

    /* JADX INFO: renamed from: d */
    private final C4888d f27984d;

    public C5863a(boolean z10, boolean z11, boolean z12, C4888d c4888d) {
        this.f27981a = z10;
        this.f27982b = z11;
        this.f27983c = z12;
        this.f27984d = c4888d;
    }

    /* JADX INFO: renamed from: a */
    public final C4888d m28557a() {
        return this.f27984d;
    }

    /* JADX INFO: renamed from: b */
    public final C4892h m28558b() {
        ArrayList<C4893i> arrayListM22278b;
        C4888d c4888d = this.f27984d;
        if (c4888d == null || (arrayListM22278b = c4888d.m22278b()) == null || arrayListM22278b.isEmpty()) {
            return null;
        }
        return arrayListM22278b.get(0).m22326l();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m28559c() {
        return this.f27981a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m28560d() {
        return this.f27982b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5863a)) {
            return false;
        }
        C5863a c5863a = (C5863a) obj;
        return this.f27981a == c5863a.f27981a && this.f27982b == c5863a.f27982b && this.f27983c == c5863a.f27983c && C15526s.m79938b(this.f27984d, c5863a.f27984d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        boolean z10 = this.f27981a;
        ?? r10 = z10;
        if (z10) {
            r10 = 1;
        }
        int i10 = r10 * 31;
        boolean z11 = this.f27982b;
        ?? r11 = z11;
        if (z11) {
            r11 = 1;
        }
        int i11 = (i10 + r11) * 31;
        boolean z12 = this.f27983c;
        int i12 = (i11 + (z12 ? 1 : z12)) * 31;
        C4888d c4888d = this.f27984d;
        return i12 + (c4888d == null ? 0 : c4888d.hashCode());
    }

    public String toString() {
        return "DestRecDrivingDataWrapper(startParkRec=" + this.f27981a + ", startParkSpaceRecOrNav=" + this.f27982b + ", startParkSpaceNav=" + this.f27983c + ", destRecDrivingData=" + this.f27984d + ')';
    }
}
