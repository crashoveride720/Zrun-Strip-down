package p299e6;

import java.util.ArrayList;
import java.util.List;
import p276d6.InterfaceC13016a;
import p324f6.AbstractC13579d;
import p362h6.C14170p;

/* JADX INFO: renamed from: e6.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13284c<T> implements InterfaceC13016a<T> {

    /* JADX INFO: renamed from: a */
    public final List<String> f74895a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public T f74896b;

    /* JADX INFO: renamed from: c */
    public AbstractC13579d<T> f74897c;

    /* JADX INFO: renamed from: d */
    public a f74898d;

    /* JADX INFO: renamed from: e6.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo70160a(List<String> list);

        /* JADX INFO: renamed from: b */
        void mo70161b(List<String> list);
    }

    public AbstractC13284c(AbstractC13579d<T> abstractC13579d) {
        this.f74897c = abstractC13579d;
    }

    @Override // p276d6.InterfaceC13016a
    /* JADX INFO: renamed from: a */
    public void mo70155a(T t10) {
        this.f74896b = t10;
        m71550h(this.f74898d, t10);
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo71542b(C14170p c14170p);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo71543c(T t10);

    /* JADX INFO: renamed from: d */
    public boolean m71546d(String str) {
        T t10 = this.f74896b;
        return t10 != null && mo71543c(t10) && this.f74895a.contains(str);
    }

    /* JADX INFO: renamed from: e */
    public void m71547e(Iterable<C14170p> iterable) {
        this.f74895a.clear();
        for (C14170p c14170p : iterable) {
            if (mo71542b(c14170p)) {
                this.f74895a.add(c14170p.f78223a);
            }
        }
        boolean zIsEmpty = this.f74895a.isEmpty();
        AbstractC13579d<T> abstractC13579d = this.f74897c;
        if (zIsEmpty) {
            abstractC13579d.m72681c(this);
        } else {
            abstractC13579d.m72680a(this);
        }
        m71550h(this.f74898d, this.f74896b);
    }

    /* JADX INFO: renamed from: f */
    public void m71548f() {
        if (this.f74895a.isEmpty()) {
            return;
        }
        this.f74895a.clear();
        this.f74897c.m72681c(this);
    }

    /* JADX INFO: renamed from: g */
    public void m71549g(a aVar) {
        if (this.f74898d != aVar) {
            this.f74898d = aVar;
            m71550h(aVar, this.f74896b);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m71550h(a aVar, T t10) {
        if (this.f74895a.isEmpty() || aVar == null) {
            return;
        }
        if (t10 == null || mo71543c(t10)) {
            aVar.mo70161b(this.f74895a);
        } else {
            aVar.mo70160a(this.f74895a);
        }
    }
}
