package p631t2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: t2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C18626o<E> implements Iterable<E> {

    /* JADX INFO: renamed from: a */
    public final Object f94485a = new Object();

    /* JADX INFO: renamed from: b */
    public final Map<E, Integer> f94486b = new HashMap();

    /* JADX INFO: renamed from: c */
    public Set<E> f94487c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d */
    public List<E> f94488d = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: e */
    public void m90219e(E e10) {
        synchronized (this.f94485a) {
            try {
                ArrayList arrayList = new ArrayList(this.f94488d);
                arrayList.add(e10);
                this.f94488d = Collections.unmodifiableList(arrayList);
                Integer num = this.f94486b.get(e10);
                if (num == null) {
                    HashSet hashSet = new HashSet(this.f94487c);
                    hashSet.add(e10);
                    this.f94487c = Collections.unmodifiableSet(hashSet);
                }
                this.f94486b.put(e10, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public int m90220g(E e10) {
        int iIntValue;
        synchronized (this.f94485a) {
            try {
                iIntValue = this.f94486b.containsKey(e10) ? this.f94486b.get(e10).intValue() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: h */
    public void m90221h(E e10) {
        synchronized (this.f94485a) {
            try {
                Integer num = this.f94486b.get(e10);
                if (num == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList(this.f94488d);
                arrayList.remove(e10);
                this.f94488d = Collections.unmodifiableList(arrayList);
                int iIntValue = num.intValue();
                Map<E, Integer> map = this.f94486b;
                if (iIntValue == 1) {
                    map.remove(e10);
                    HashSet hashSet = new HashSet(this.f94487c);
                    hashSet.remove(e10);
                    this.f94487c = Collections.unmodifiableSet(hashSet);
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
        synchronized (this.f94485a) {
            it = this.f94488d.iterator();
        }
        return it;
    }

    /* JADX INFO: renamed from: l */
    public Set<E> m90222l() {
        Set<E> set;
        synchronized (this.f94485a) {
            set = this.f94487c;
        }
        return set;
    }
}
