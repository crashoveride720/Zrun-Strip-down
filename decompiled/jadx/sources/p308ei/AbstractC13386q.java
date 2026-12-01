package p308ei;

import android.graphics.Rect;
import android.util.Log;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p287di.C13112t;

/* JADX INFO: renamed from: ei.q */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC13386q {

    /* JADX INFO: renamed from: a */
    public static final String f75279a = "q";

    /* JADX INFO: renamed from: ei.q$a */
    public class a implements Comparator<C13112t> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C13112t f75280a;

        public a(C13112t c13112t) {
            this.f75280a = c13112t;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C13112t c13112t, C13112t c13112t2) {
            return Float.compare(AbstractC13386q.this.mo71895c(c13112t2, this.f75280a), AbstractC13386q.this.mo71895c(c13112t, this.f75280a));
        }
    }

    /* JADX INFO: renamed from: a */
    public List<C13112t> m71903a(List<C13112t> list, C13112t c13112t) {
        if (c13112t == null) {
            return list;
        }
        Collections.sort(list, new a(c13112t));
        return list;
    }

    /* JADX INFO: renamed from: b */
    public C13112t m71904b(List<C13112t> list, C13112t c13112t) {
        List<C13112t> listM71903a = m71903a(list, c13112t);
        String str = f75279a;
        Log.i(str, "Viewfinder size: " + c13112t);
        Log.i(str, "Preview in order of preference: " + listM71903a);
        return listM71903a.get(0);
    }

    /* JADX INFO: renamed from: c */
    public abstract float mo71895c(C13112t c13112t, C13112t c13112t2);

    /* JADX INFO: renamed from: d */
    public abstract Rect mo71896d(C13112t c13112t, C13112t c13112t2);
}
