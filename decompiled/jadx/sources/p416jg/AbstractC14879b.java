package p416jg;

import java.util.Iterator;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: jg.b */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC14879b<T> implements Iterator<T> {

    /* JADX INFO: renamed from: a */
    public a f81038a = a.NOT_READY;

    /* JADX INFO: renamed from: b */
    public T f81039b;

    /* JADX INFO: renamed from: jg.b$a */
    public enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo77243a();

    /* JADX INFO: renamed from: b */
    public final T m77244b() {
        this.f81038a = a.DONE;
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m77245c() {
        this.f81038a = a.FAILED;
        this.f81039b = mo77243a();
        if (this.f81038a == a.DONE) {
            return false;
        }
        this.f81038a = a.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C14892o.m77299q(this.f81038a != a.FAILED);
        int iOrdinal = this.f81038a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return m77245c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        this.f81038a = a.NOT_READY;
        T t10 = (T) C14887j.m77275a(this.f81039b);
        this.f81039b = null;
        return t10;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
