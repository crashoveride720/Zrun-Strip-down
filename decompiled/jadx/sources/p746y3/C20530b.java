package p746y3;

import ng.C16475f;
import p416jg.C14880c;
import p567q2.C17592y;
import p567q2.C17593z;

/* JADX INFO: renamed from: y3.b */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C20530b implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final String f101143a;

    /* JADX INFO: renamed from: b */
    public final String f101144b;

    public C20530b(String str, String str2) {
        this.f101143a = C14880c.m77252f(str);
        this.f101144b = str2;
    }

    @Override // p567q2.C17593z.a
    /* JADX INFO: renamed from: a */
    public void mo660a(C17592y.b bVar) {
        String str = this.f101143a;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numM82792o = C16475f.m82792o(this.f101144b);
                if (numM82792o != null) {
                    bVar.m85980r0(numM82792o);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numM82792o2 = C16475f.m82792o(this.f101144b);
                if (numM82792o2 != null) {
                    bVar.m85979q0(numM82792o2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numM82792o3 = C16475f.m82792o(this.f101144b);
                if (numM82792o3 != null) {
                    bVar.m85981s0(numM82792o3);
                    break;
                }
                break;
            case "ALBUM":
                bVar.m85952P(this.f101144b);
                break;
            case "GENRE":
                bVar.m85965c0(this.f101144b);
                break;
            case "TITLE":
                bVar.m85978p0(this.f101144b);
                break;
            case "DESCRIPTION":
                bVar.m85959W(this.f101144b);
                break;
            case "DISCNUMBER":
                Integer numM82792o4 = C16475f.m82792o(this.f101144b);
                if (numM82792o4 != null) {
                    bVar.m85960X(numM82792o4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                bVar.m85951O(this.f101144b);
                break;
            case "ARTIST":
                bVar.m85953Q(this.f101144b);
                break;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C20530b c20530b = (C20530b) obj;
            if (this.f101143a.equals(c20530b.f101143a) && this.f101144b.equals(c20530b.f101144b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f101143a.hashCode()) * 31) + this.f101144b.hashCode();
    }

    public String toString() {
        return "VC: " + this.f101143a + "=" + this.f101144b;
    }
}
