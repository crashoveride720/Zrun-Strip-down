package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends AbstractC0890e {

    /* JADX INFO: renamed from: a */
    public Set<Class<? extends AbstractC0890e>> f3899a = new HashSet();

    /* JADX INFO: renamed from: b */
    public List<AbstractC0890e> f3900b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    public List<String> f3901c = new CopyOnWriteArrayList();

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: b */
    public AbstractC0901o mo4463b(InterfaceC0891f interfaceC0891f, View view, int i10) {
        Iterator<AbstractC0890e> it = this.f3900b.iterator();
        while (it.hasNext()) {
            AbstractC0901o abstractC0901oMo4463b = it.next().mo4463b(interfaceC0891f, view, i10);
            if (abstractC0901oMo4463b != null) {
                return abstractC0901oMo4463b;
            }
        }
        if (m4467f()) {
            return mo4463b(interfaceC0891f, view, i10);
        }
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: c */
    public AbstractC0901o mo4464c(InterfaceC0891f interfaceC0891f, View[] viewArr, int i10) {
        Iterator<AbstractC0890e> it = this.f3900b.iterator();
        while (it.hasNext()) {
            AbstractC0901o abstractC0901oMo4464c = it.next().mo4464c(interfaceC0891f, viewArr, i10);
            if (abstractC0901oMo4464c != null) {
                return abstractC0901oMo4464c;
            }
        }
        if (m4467f()) {
            return mo4464c(interfaceC0891f, viewArr, i10);
        }
        return null;
    }

    @Override // androidx.databinding.AbstractC0890e
    /* JADX INFO: renamed from: d */
    public int mo4465d(String str) {
        Iterator<AbstractC0890e> it = this.f3900b.iterator();
        while (it.hasNext()) {
            int iMo4465d = it.next().mo4465d(str);
            if (iMo4465d != 0) {
                return iMo4465d;
            }
        }
        if (m4467f()) {
            return mo4465d(str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public void m4466e(AbstractC0890e abstractC0890e) {
        if (this.f3899a.add((Class<? extends AbstractC0890e>) abstractC0890e.getClass())) {
            this.f3900b.add(abstractC0890e);
            Iterator<AbstractC0890e> it = abstractC0890e.mo4500a().iterator();
            while (it.hasNext()) {
                m4466e(it.next());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m4467f() {
        boolean z10 = false;
        for (String str : this.f3901c) {
            try {
                Class<?> cls = Class.forName(str);
                if (AbstractC0890e.class.isAssignableFrom(cls)) {
                    m4466e((AbstractC0890e) cls.newInstance());
                    this.f3901c.remove(str);
                    z10 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e10) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e10);
            } catch (InstantiationException e11) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e11);
            }
        }
        return z10;
    }
}
