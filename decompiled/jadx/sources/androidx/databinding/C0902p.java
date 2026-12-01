package androidx.databinding;

import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: androidx.databinding.p */
/* JADX INFO: loaded from: classes.dex */
public class C0902p<T> extends WeakReference<AbstractC0901o> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0897l<T> f3950a;

    /* JADX INFO: renamed from: b */
    public final int f3951b;

    /* JADX INFO: renamed from: c */
    public T f3952c;

    public C0902p(AbstractC0901o abstractC0901o, int i10, InterfaceC0897l<T> interfaceC0897l, ReferenceQueue<AbstractC0901o> referenceQueue) {
        super(abstractC0901o, referenceQueue);
        this.f3951b = i10;
        this.f3950a = interfaceC0897l;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC0901o m4576a() {
        AbstractC0901o abstractC0901o = (AbstractC0901o) get();
        if (abstractC0901o == null) {
            m4580e();
        }
        return abstractC0901o;
    }

    /* JADX INFO: renamed from: b */
    public T m4577b() {
        return this.f3952c;
    }

    /* JADX INFO: renamed from: c */
    public void m4578c(LifecycleOwner lifecycleOwner) {
        this.f3950a.mo4516a(lifecycleOwner);
    }

    /* JADX INFO: renamed from: d */
    public void m4579d(T t10) {
        m4580e();
        this.f3952c = t10;
        if (t10 != null) {
            this.f3950a.mo4518c(t10);
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m4580e() {
        boolean z10;
        T t10 = this.f3952c;
        if (t10 != null) {
            this.f3950a.mo4517b(t10);
            z10 = true;
        } else {
            z10 = false;
        }
        this.f3952c = null;
        return z10;
    }
}
