package p022b0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1395n {

    /* JADX INFO: renamed from: b0.n$a */
    public static final class a extends AbstractC1391m {

        /* JADX INFO: renamed from: a */
        public final List<AbstractC1391m> f6412a = new ArrayList();

        public a(List<AbstractC1391m> list) {
            for (AbstractC1391m abstractC1391m : list) {
                if (!(abstractC1391m instanceof b)) {
                    this.f6412a.add(abstractC1391m);
                }
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: a */
        public void mo7404a(int i10) {
            Iterator<AbstractC1391m> it = this.f6412a.iterator();
            while (it.hasNext()) {
                it.next().mo7404a(i10);
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: b */
        public void mo3109b(int i10, InterfaceC1431w interfaceC1431w) {
            Iterator<AbstractC1391m> it = this.f6412a.iterator();
            while (it.hasNext()) {
                it.next().mo3109b(i10, interfaceC1431w);
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: c */
        public void mo7405c(int i10, C1399o c1399o) {
            Iterator<AbstractC1391m> it = this.f6412a.iterator();
            while (it.hasNext()) {
                it.next().mo7405c(i10, c1399o);
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: d */
        public void mo188d(int i10, int i11) {
            Iterator<AbstractC1391m> it = this.f6412a.iterator();
            while (it.hasNext()) {
                it.next().mo188d(i10, i11);
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: e */
        public void mo189e(int i10) {
            Iterator<AbstractC1391m> it = this.f6412a.iterator();
            while (it.hasNext()) {
                it.next().mo189e(i10);
            }
        }

        /* JADX INFO: renamed from: f */
        public List<AbstractC1391m> m7410f() {
            return this.f6412a;
        }
    }

    /* JADX INFO: renamed from: b0.n$b */
    public static final class b extends AbstractC1391m {
        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: b */
        public void mo3109b(int i10, InterfaceC1431w interfaceC1431w) {
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: c */
        public void mo7405c(int i10, C1399o c1399o) {
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: e */
        public void mo189e(int i10) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC1391m m7407a(List<AbstractC1391m> list) {
        if (list.isEmpty()) {
            return m7409c();
        }
        return list.size() == 1 ? list.get(0) : new a(list);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1391m m7408b(AbstractC1391m... abstractC1391mArr) {
        return m7407a(Arrays.asList(abstractC1391mArr));
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1391m m7409c() {
        return new b();
    }
}
