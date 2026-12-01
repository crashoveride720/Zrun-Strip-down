package p456ld;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: ld.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C15694i<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a */
    public final Object f83799a = new Object();

    /* JADX INFO: renamed from: b */
    public final Map<E, Integer> f83800b = new HashMap();

    /* JADX INFO: renamed from: c */
    public Set<E> f83801c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d */
    public List<E> f83802d = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: e */
    public void m80526e(E e10) {
        synchronized (this.f83799a) {
            try {
                ArrayList arrayList = new ArrayList(this.f83802d);
                arrayList.add(e10);
                this.f83802d = Collections.unmodifiableList(arrayList);
                Integer num = this.f83800b.get(e10);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f83801c);
                    hashSet.add(e10);
                    this.f83801c = Collections.unmodifiableSet(hashSet);
                }
                this.f83800b.put(e10, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public int m80527g(E e10) {
        int iIntValue;
        synchronized (this.f83799a) {
            try {
                iIntValue = this.f83800b.containsKey(e10) ? this.f83800b.get(e10).intValue() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: h */
    public void m80528h(E e10) {
        synchronized (this.f83799a) {
            try {
                Integer num = this.f83800b.get(e10);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f83802d);
                arrayList.remove(e10);
                this.f83802d = Collections.unmodifiableList(arrayList);
                int iIntValue = num.intValue();
                Map<E, Integer> map = this.f83800b;
                if (iIntValue == 1) {
                    map.remove(e10);
                    HashSet hashSet = new HashSet(this.f83801c);
                    hashSet.remove(e10);
                    this.f83801c = Collections.unmodifiableSet(hashSet);
                } else {
                    map.put(e10, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f83799a) {
            it = this.f83802d.iterator();
        }
        return it;
    }

    /* JADX INFO: renamed from: l */
    public Set<E> m80529l() {
        Set<E> set;
        synchronized (this.f83799a) {
            set = this.f83801c;
        }
        return set;
    }
}
