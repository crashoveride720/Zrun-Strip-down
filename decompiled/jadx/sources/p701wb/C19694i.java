package p701wb;

import p456ld.C15678a;
import p640tb.C18822o1;

/* JADX INFO: renamed from: wb.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C19694i {

    /* JADX INFO: renamed from: a */
    public final String f98381a;

    /* JADX INFO: renamed from: b */
    public final C18822o1 f98382b;

    /* JADX INFO: renamed from: c */
    public final C18822o1 f98383c;

    /* JADX INFO: renamed from: d */
    public final int f98384d;

    /* JADX INFO: renamed from: e */
    public final int f98385e;

    public C19694i(String str, C18822o1 c18822o1, C18822o1 c18822o2, int i10, int i11) {
        C15678a.m80389a(i10 == 0 || i11 == 0);
        this.f98381a = C15678a.m80392d(str);
        this.f98382b = (C18822o1) C15678a.m80393e(c18822o1);
        this.f98383c = (C18822o1) C15678a.m80393e(c18822o2);
        this.f98384d = i10;
        this.f98385e = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C19694i.class == obj.getClass()) {
            C19694i c19694i = (C19694i) obj;
            if (this.f98384d == c19694i.f98384d && this.f98385e == c19694i.f98385e && this.f98381a.equals(c19694i.f98381a) && this.f98382b.equals(c19694i.f98382b) && this.f98383c.equals(c19694i.f98383c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f98384d) * 31) + this.f98385e) * 31) + this.f98381a.hashCode()) * 31) + this.f98382b.hashCode()) * 31) + this.f98383c.hashCode();
    }
}
