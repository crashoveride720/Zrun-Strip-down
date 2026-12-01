package pa;

import java.util.concurrent.ConcurrentLinkedQueue;
import p391ia.AbstractC14578c;

/* JADX INFO: renamed from: pa.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C17443l extends ConcurrentLinkedQueue<AbstractC14578c> {
    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof AbstractC14578c) {
            return m85306e((AbstractC14578c) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public /* bridge */ boolean m85306e(AbstractC14578c abstractC14578c) {
        return super.contains(abstractC14578c);
    }

    /* JADX INFO: renamed from: g */
    public /* bridge */ int m85307g() {
        return super.size();
    }

    /* JADX INFO: renamed from: h */
    public /* bridge */ boolean m85308h(AbstractC14578c abstractC14578c) {
        return super.remove(abstractC14578c);
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof AbstractC14578c) {
            return m85308h((AbstractC14578c) obj);
        }
        return false;
    }

    @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return m85307g();
    }
}
