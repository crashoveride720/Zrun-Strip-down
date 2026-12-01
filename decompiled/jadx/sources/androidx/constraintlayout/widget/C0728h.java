package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.h */
/* JADX INFO: loaded from: classes.dex */
public class C0728h {

    /* JADX INFO: renamed from: a */
    public SparseIntArray f3607a = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    public HashMap<Integer, HashSet<WeakReference<a>>> f3608b = new HashMap<>();

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.h$a */
    public interface a {
    }

    /* JADX INFO: renamed from: a */
    public void m3647a(int i10, a aVar) {
        HashSet<WeakReference<a>> hashSet = this.f3608b.get(Integer.valueOf(i10));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.f3608b.put(Integer.valueOf(i10), hashSet);
        }
        hashSet.add(new WeakReference<>(aVar));
    }
}
