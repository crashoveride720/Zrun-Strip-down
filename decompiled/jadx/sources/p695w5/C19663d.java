package p695w5;

import androidx.room.C1205k0;
import java.util.Objects;

/* JADX INFO: renamed from: w5.d */
/* JADX INFO: loaded from: classes.dex */
public class C19663d {

    /* JADX INFO: renamed from: a */
    public final AbstractC19664e[] f98276a;

    /* JADX INFO: renamed from: b */
    public final String f98277b;

    /* JADX INFO: renamed from: c */
    public final byte[] f98278c;

    /* JADX INFO: renamed from: d */
    public final int f98279d;

    public C19663d(byte[] bArr, AbstractC19664e[] abstractC19664eArr) {
        Objects.requireNonNull(bArr);
        this.f98278c = bArr;
        this.f98277b = null;
        this.f98276a = abstractC19664eArr;
        this.f98279d = 1;
    }

    /* JADX INFO: renamed from: a */
    public final void m94082a(int i10) {
        if (i10 == this.f98279d) {
            return;
        }
        C1205k0.m6521a("Wrong data accessor type detected. ", m94084c(this.f98279d), " expected, but got ", m94084c(i10));
    }

    /* JADX INFO: renamed from: b */
    public String m94083b() {
        m94082a(0);
        return this.f98277b;
    }

    /* JADX INFO: renamed from: c */
    public final String m94084c(int i10) {
        if (i10 != 0) {
            return i10 != 1 ? "Unknown" : "ArrayBuffer";
        }
        return "String";
    }

    public C19663d(String str, AbstractC19664e[] abstractC19664eArr) {
        this.f98277b = str;
        this.f98278c = null;
        this.f98276a = abstractC19664eArr;
        this.f98279d = 0;
    }
}
