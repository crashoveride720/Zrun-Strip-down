package to;

import kotlin.jvm.internal.C15526s;
import p765yn.AbstractC20800p;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: to.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C18906b extends AbstractC20800p {

    /* JADX INFO: renamed from: a */
    public final int f96115a;

    /* JADX INFO: renamed from: b */
    public final int f96116b;

    /* JADX INFO: renamed from: c */
    public boolean f96117c;

    /* JADX INFO: renamed from: d */
    public int f96118d;

    public C18906b(char c10, char c11, int i10) {
        this.f96115a = i10;
        this.f96116b = c11;
        boolean z10 = false;
        if (i10 <= 0 ? C15526s.m79939c(c10, c11) >= 0 : C15526s.m79939c(c10, c11) <= 0) {
            z10 = true;
        }
        this.f96117c = z10;
        this.f96118d = z10 ? c10 : c11;
    }

    @Override // p765yn.AbstractC20800p
    /* JADX INFO: renamed from: a */
    public char mo91878a() {
        int i10 = this.f96118d;
        if (i10 != this.f96116b) {
            this.f96118d = this.f96115a + i10;
        } else {
            if (!this.f96117c) {
                C18109a0.m88300a();
                return (char) 0;
            }
            this.f96117c = false;
        }
        return (char) i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f96117c;
    }
}
