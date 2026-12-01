package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import com.baidu.p057b.p058a.C3531m;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.recyclerview.widget.d */
/* JADX INFO: loaded from: classes.dex */
public class C1157d<T> {

    /* JADX INFO: renamed from: h */
    public static final Executor f5234h = new c();

    /* JADX INFO: renamed from: a */
    public final InterfaceC1173r f5235a;

    /* JADX INFO: renamed from: b */
    public final C1155c<T> f5236b;

    /* JADX INFO: renamed from: c */
    public Executor f5237c;

    /* JADX INFO: renamed from: e */
    public List<T> f5239e;

    /* JADX INFO: renamed from: g */
    public int f5241g;

    /* JADX INFO: renamed from: d */
    public final List<b<T>> f5238d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: f */
    public List<T> f5240f = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f5242a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f5243b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f5244c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Runnable f5245d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        public class C21424a extends C1163h.b {
            public C21424a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C1163h.b
            public boolean areContentsTheSame(int i10, int i11) {
                Object obj = a.this.f5242a.get(i10);
                Object obj2 = a.this.f5243b.get(i11);
                if (obj != null && obj2 != null) {
                    return C1157d.this.f5236b.m6169b().mo6272a(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                C3531m.m15300a();
                return false;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C1163h.b
            public boolean areItemsTheSame(int i10, int i11) {
                Object obj = a.this.f5242a.get(i10);
                Object obj2 = a.this.f5243b.get(i11);
                if (obj == null || obj2 == null) {
                    return obj == null && obj2 == null;
                }
                return C1157d.this.f5236b.m6169b().mo6273b(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C1163h.b
            public Object getChangePayload(int i10, int i11) {
                Object obj = a.this.f5242a.get(i10);
                Object obj2 = a.this.f5243b.get(i11);
                if (obj != null && obj2 != null) {
                    return C1157d.this.f5236b.m6169b().m6274c(obj, obj2);
                }
                C3531m.m15300a();
                return null;
            }

            @Override // androidx.recyclerview.widget.C1163h.b
            public int getNewListSize() {
                return a.this.f5243b.size();
            }

            @Override // androidx.recyclerview.widget.C1163h.b
            public int getOldListSize() {
                return a.this.f5242a.size();
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$b */
        public class b implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C1163h.e f5248a;

            public b(C1163h.e eVar) {
                this.f5248a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                C1157d c1157d = C1157d.this;
                if (c1157d.f5241g == aVar.f5244c) {
                    c1157d.m6183c(aVar.f5243b, this.f5248a, aVar.f5245d);
                }
            }
        }

        public a(List list, List list2, int i10, Runnable runnable) {
            this.f5242a = list;
            this.f5243b = list2;
            this.f5244c = i10;
            this.f5245d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1157d.this.f5237c.execute(new b(C1163h.m6255b(new C21424a())));
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$b */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        void mo6187a(List<T> list, List<T> list2);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.d$c */
    public static class c implements Executor {

        /* JADX INFO: renamed from: a */
        public final Handler f5250a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f5250a.post(runnable);
        }
    }

    public C1157d(InterfaceC1173r interfaceC1173r, C1155c<T> c1155c) {
        this.f5235a = interfaceC1173r;
        this.f5236b = c1155c;
        if (c1155c.m6170c() != null) {
            this.f5237c = c1155c.m6170c();
        } else {
            this.f5237c = f5234h;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m6181a(b<T> bVar) {
        this.f5238d.add(bVar);
    }

    /* JADX INFO: renamed from: b */
    public List<T> m6182b() {
        return this.f5240f;
    }

    /* JADX INFO: renamed from: c */
    public void m6183c(List<T> list, C1163h.e eVar, Runnable runnable) {
        List<T> list2 = this.f5240f;
        this.f5239e = list;
        this.f5240f = Collections.unmodifiableList(list);
        eVar.m6267b(this.f5235a);
        m6184d(list2, runnable);
    }

    /* JADX INFO: renamed from: d */
    public final void m6184d(List<T> list, Runnable runnable) {
        Iterator<b<T>> it = this.f5238d.iterator();
        while (it.hasNext()) {
            it.next().mo6187a(list, this.f5240f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m6185e(List<T> list) {
        m6186f(list, null);
    }

    /* JADX INFO: renamed from: f */
    public void m6186f(List<T> list, Runnable runnable) {
        int i10 = this.f5241g + 1;
        this.f5241g = i10;
        List<T> list2 = this.f5239e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f5240f;
        if (list == null) {
            int size = list2.size();
            this.f5239e = null;
            this.f5240f = Collections.EMPTY_LIST;
            this.f5235a.mo6144b(0, size);
            m6184d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f5236b.m6168a().execute(new a(list2, list, i10, runnable));
            return;
        }
        this.f5239e = list;
        this.f5240f = Collections.unmodifiableList(list);
        this.f5235a.mo6143a(0, list.size());
        m6184d(list3, runnable);
    }
}
