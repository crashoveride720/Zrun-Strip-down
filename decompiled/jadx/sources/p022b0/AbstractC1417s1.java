package p022b0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: b0.s1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1417s1<C> {

    /* JADX INFO: renamed from: a */
    public Set<C> f6536a = new HashSet();

    /* JADX INFO: renamed from: a */
    public void m7573a(List<C> list) {
        this.f6536a.addAll(list);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC1417s1<C> clone();

    /* JADX INFO: renamed from: c */
    public List<C> m7575c() {
        return Collections.unmodifiableList(new ArrayList(this.f6536a));
    }
}
