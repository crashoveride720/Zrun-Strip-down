package fo;

import java.io.Serializable;
import java.lang.Enum;
import p765yn.AbstractC20776d;
import p765yn.C20796n;

/* JADX INFO: renamed from: fo.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13783c<T extends Enum<T>> extends AbstractC20776d<T> implements InterfaceC13781a<T>, Serializable {

    /* JADX INFO: renamed from: b */
    public final T[] f76694b;

    public C13783c(T[] tArr) {
        tArr.getClass();
        this.f76694b = tArr;
    }

    @Override // p765yn.AbstractC20772b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return m73172h((Enum) obj);
        }
        return false;
    }

    @Override // p765yn.AbstractC20772b
    /* JADX INFO: renamed from: g */
    public int mo73171g() {
        return this.f76694b.length;
    }

    /* JADX INFO: renamed from: h */
    public boolean m73172h(T t10) {
        t10.getClass();
        return ((Enum) C20796n.m97670L(this.f76694b, t10.ordinal())) == t10;
    }

    @Override // p765yn.AbstractC20776d, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public T get(int i10) {
        AbstractC20776d.f101994a.m97573b(i10, this.f76694b.length);
        return this.f76694b[i10];
    }

    @Override // p765yn.AbstractC20776d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return m73174j((Enum) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public int m73174j(T t10) {
        t10.getClass();
        int iOrdinal = t10.ordinal();
        if (((Enum) C20796n.m97670L(this.f76694b, iOrdinal)) == t10) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // p765yn.AbstractC20776d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return m73175o((Enum) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: o */
    public int m73175o(T t10) {
        t10.getClass();
        return m73174j(t10);
    }
}
