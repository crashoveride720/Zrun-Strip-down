package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ga */
/* JADX INFO: loaded from: classes4.dex */
public final class C8999ga implements InterfaceC9486td {

    /* JADX INFO: renamed from: a */
    public final String f48236a;

    /* JADX INFO: renamed from: b */
    public final String f48237b;

    public C8999ga(String str, String str2) {
        this.f48236a = o54.m53736b(str);
        this.f48237b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.InterfaceC9486td
    /* JADX INFO: renamed from: a */
    public final void mo46891a(C9409rb c9409rb) {
        Integer numM49201g;
        Integer numM49201g2;
        Integer numM49201g3;
        Integer numM49201g4;
        String str = this.f48236a;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS") && (numM49201g = fd4.m49201g(this.f48237b, 10)) != null) {
                    c9409rb.m55037G(numM49201g);
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS") && (numM49201g2 = fd4.m49201g(this.f48237b, 10)) != null) {
                    c9409rb.m55049S(numM49201g2);
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER") && (numM49201g3 = fd4.m49201g(this.f48237b, 10)) != null) {
                    c9409rb.m55036F(numM49201g3);
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c9409rb.m55032B(this.f48237b);
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c9409rb.m55050T(this.f48237b);
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c9409rb.m55081z(this.f48237b);
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c9409rb.m55034D(this.f48237b);
                }
                break;
            case 905239725:
                if (str.equals("DISCSUBTITLE")) {
                    c9409rb.m55047Q(this.f48237b);
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER") && (numM49201g4 = fd4.m49201g(this.f48237b, 10)) != null) {
                    c9409rb.m55048R(numM49201g4);
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c9409rb.m55033C(this.f48237b);
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c9409rb.m55031A(this.f48237b);
                }
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8999ga.class == obj.getClass()) {
            C8999ga c8999ga = (C8999ga) obj;
            if (this.f48236a.equals(c8999ga.f48236a) && this.f48237b.equals(c8999ga.f48237b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f48236a.hashCode() + 527) * 31) + this.f48237b.hashCode();
    }

    public final String toString() {
        String str = this.f48236a;
        int length = String.valueOf(str).length();
        String str2 = this.f48237b;
        StringBuilder sb2 = new StringBuilder(length + 5 + String.valueOf(str2).length());
        sb2.append("VC: ");
        sb2.append(str);
        sb2.append("=");
        sb2.append(str2);
        return sb2.toString();
    }
}
