package p772z3;

import java.util.Arrays;
import p567q2.C17592y;
import p567q2.C17593z;

/* JADX INFO: renamed from: z3.c */
/* JADX INFO: loaded from: classes.dex */
public final class C21070c implements C17593z.a {

    /* JADX INFO: renamed from: a */
    public final byte[] f102403a;

    /* JADX INFO: renamed from: b */
    public final String f102404b;

    /* JADX INFO: renamed from: c */
    public final String f102405c;

    public C21070c(byte[] bArr, String str, String str2) {
        this.f102403a = bArr;
        this.f102404b = str;
        this.f102405c = str2;
    }

    @Override // p567q2.C17593z.a
    /* JADX INFO: renamed from: a */
    public void mo660a(C17592y.b bVar) {
        String str = this.f102404b;
        if (str != null) {
            bVar.m85978p0(str);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21070c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f102403a, ((C21070c) obj).f102403a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f102403a);
    }

    public String toString() {
        return String.format("ICY: title=\"%s\", url=\"%s\", rawMetadata.length=\"%s\"", this.f102404b, this.f102405c, Integer.valueOf(this.f102403a.length));
    }
}
