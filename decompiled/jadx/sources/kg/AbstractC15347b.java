package kg;

import p416jg.C14892o;
import retrofit2.C18109a0;

/* JADX INFO: renamed from: kg.b */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15347b<T> extends AbstractC15379l1<T> {

    /* JADX INFO: renamed from: a */
    public a f82924a = a.NOT_READY;

    /* JADX INFO: renamed from: b */
    public T f82925b;

    /* JADX INFO: renamed from: kg.b$a */
    public enum a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    /* JADX INFO: renamed from: a */
    public abstract T mo79328a();

    /* JADX INFO: renamed from: b */
    public final T m79329b() {
        this.f82924a = a.DONE;
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m79330c() {
        this.f82924a = a.FAILED;
        this.f82925b = mo79328a();
        if (this.f82924a == a.DONE) {
            return false;
        }
        this.f82924a = a.READY;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        C14892o.m77299q(this.f82924a != a.FAILED);
        int iOrdinal = this.f82924a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return m79330c();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final T next() {
        if (!hasNext()) {
            C18109a0.m88300a();
            return null;
        }
        this.f82924a = a.NOT_READY;
        T t10 = (T) C15396t0.m79684a(this.f82925b);
        this.f82925b = null;
        return t10;
    }
}
