package p687vo;

import java.util.Iterator;
import kotlin.jvm.internal.C15509j;
import p527oo.InterfaceC16999a;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: vo.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C19615h implements Iterator<String>, InterfaceC16999a {

    /* JADX INFO: renamed from: f */
    public static final a f98175f = new a(null);

    /* JADX INFO: renamed from: a */
    public final CharSequence f98176a;

    /* JADX INFO: renamed from: b */
    public int f98177b;

    /* JADX INFO: renamed from: c */
    public int f98178c;

    /* JADX INFO: renamed from: d */
    public int f98179d;

    /* JADX INFO: renamed from: e */
    public int f98180e;

    public C19615h(CharSequence charSequence) {
        charSequence.getClass();
        this.f98176a = charSequence;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        this.f98177b = 0;
        int i10 = this.f98179d;
        int i11 = this.f98178c;
        this.f98178c = this.f98180e + i10;
        return this.f98176a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.f98177b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.f98180e < 0) {
            this.f98177b = 2;
            return false;
        }
        int length = this.f98176a.length();
        int length2 = this.f98176a.length();
        for (int i13 = this.f98178c; i13 < length2; i13++) {
            char cCharAt = this.f98176a.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < this.f98176a.length() && this.f98176a.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.f98177b = 1;
                this.f98180e = i10;
                this.f98179d = length;
                return true;
            }
        }
        i10 = -1;
        this.f98177b = 1;
        this.f98180e = i10;
        this.f98179d = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: vo.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
