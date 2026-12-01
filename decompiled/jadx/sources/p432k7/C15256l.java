package p432k7;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p572q7.C17625j;

/* JADX INFO: renamed from: k7.l */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public class C15256l implements InterfaceC15257m, InterfaceC15254j {

    /* JADX INFO: renamed from: d */
    public final String f82471d;

    /* JADX INFO: renamed from: f */
    public final C17625j f82473f;

    /* JADX INFO: renamed from: a */
    public final Path f82468a = new Path();

    /* JADX INFO: renamed from: b */
    public final Path f82469b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f82470c = new Path();

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC15257m> f82472e = new ArrayList();

    /* JADX INFO: renamed from: k7.l$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f82474a;

        static {
            int[] iArr = new int[C17625j.a.values().length];
            f82474a = iArr;
            try {
                iArr[C17625j.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82474a[C17625j.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f82474a[C17625j.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f82474a[C17625j.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f82474a[C17625j.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C15256l(C17625j c17625j) {
        this.f82471d = c17625j.m86069c();
        this.f82473f = c17625j;
    }

    /* JADX INFO: renamed from: a */
    public final void m78921a() {
        for (int i10 = 0; i10 < this.f82472e.size(); i10++) {
            this.f82470c.addPath(this.f82472e.get(i10).getPath());
        }
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        for (int i10 = 0; i10 < this.f82472e.size(); i10++) {
            this.f82472e.get(i10).mo78894b(list, list2);
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: c */
    public final void m78922c(Path.Op op2) {
        List<InterfaceC15257m> list;
        this.f82469b.reset();
        this.f82468a.reset();
        int size = this.f82472e.size() - 1;
        while (true) {
            list = this.f82472e;
            if (size < 1) {
                break;
            }
            InterfaceC15257m interfaceC15257m = list.get(size);
            if (interfaceC15257m instanceof C15248d) {
                C15248d c15248d = (C15248d) interfaceC15257m;
                List<InterfaceC15257m> listM78908l = c15248d.m78908l();
                for (int size2 = listM78908l.size() - 1; size2 >= 0; size2--) {
                    Path path = listM78908l.get(size2).getPath();
                    path.transform(c15248d.m78909m());
                    this.f82469b.addPath(path);
                }
            } else {
                this.f82469b.addPath(interfaceC15257m.getPath());
            }
            size--;
        }
        InterfaceC15257m interfaceC15257m2 = list.get(0);
        if (interfaceC15257m2 instanceof C15248d) {
            C15248d c15248d2 = (C15248d) interfaceC15257m2;
            List<InterfaceC15257m> listM78908l2 = c15248d2.m78908l();
            for (int i10 = 0; i10 < listM78908l2.size(); i10++) {
                Path path2 = listM78908l2.get(i10).getPath();
                path2.transform(c15248d2.m78909m());
                this.f82468a.addPath(path2);
            }
        } else {
            this.f82468a.set(interfaceC15257m2.getPath());
        }
        this.f82470c.op(this.f82468a, this.f82469b, op2);
    }

    @Override // p432k7.InterfaceC15257m
    public Path getPath() {
        this.f82470c.reset();
        if (this.f82473f.m86070d()) {
            return this.f82470c;
        }
        int i10 = a.f82474a[this.f82473f.m86068b().ordinal()];
        if (i10 == 1) {
            m78921a();
        } else if (i10 == 2) {
            m78922c(Path.Op.UNION);
        } else if (i10 == 3) {
            m78922c(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            m78922c(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            m78922c(Path.Op.XOR);
        }
        return this.f82470c;
    }

    @Override // p432k7.InterfaceC15254j
    /* JADX INFO: renamed from: h */
    public void mo78920h(ListIterator<InterfaceC15247c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC15247c interfaceC15247cPrevious = listIterator.previous();
            if (interfaceC15247cPrevious instanceof InterfaceC15257m) {
                this.f82472e.add((InterfaceC15257m) interfaceC15247cPrevious);
                listIterator.remove();
            }
        }
    }
}
