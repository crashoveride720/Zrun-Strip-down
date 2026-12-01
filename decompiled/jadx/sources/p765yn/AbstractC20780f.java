package p765yn;

import java.util.AbstractList;
import java.util.List;
import p527oo.InterfaceC17002d;

/* JADX INFO: renamed from: yn.f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20780f<E> extends AbstractList<E> implements List<E>, InterfaceC17002d {
    /* JADX INFO: renamed from: e */
    public abstract int mo97591e();

    /* JADX INFO: renamed from: g */
    public abstract E mo97592g(int i10);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ E remove(int i10) {
        return mo97592g(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return mo97591e();
    }
}
