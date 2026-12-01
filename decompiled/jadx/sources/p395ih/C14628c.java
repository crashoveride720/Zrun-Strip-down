package p395ih;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: ih.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C14628c {

    /* JADX INFO: renamed from: a */
    public final List<C14627b> f80075a;

    /* JADX INFO: renamed from: b */
    public final int f80076b;

    /* JADX INFO: renamed from: c */
    public final boolean f80077c;

    public C14628c(List<C14627b> list, int i10, boolean z10) {
        this.f80075a = new ArrayList(list);
        this.f80076b = i10;
        this.f80077c = z10;
    }

    /* JADX INFO: renamed from: a */
    public List<C14627b> m76153a() {
        return this.f80075a;
    }

    /* JADX INFO: renamed from: b */
    public int m76154b() {
        return this.f80076b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m76155c(List<C14627b> list) {
        return this.f80075a.equals(list);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C14628c)) {
            return false;
        }
        C14628c c14628c = (C14628c) obj;
        return this.f80075a.equals(c14628c.f80075a) && this.f80077c == c14628c.f80077c;
    }

    public int hashCode() {
        return this.f80075a.hashCode() ^ Boolean.valueOf(this.f80077c).hashCode();
    }

    public String toString() {
        return "{ " + this.f80075a + " }";
    }
}
