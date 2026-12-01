package p453l7;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p572q7.C17624i;
import p572q7.C17630o;

/* JADX INFO: renamed from: l7.h */
/* JADX INFO: loaded from: classes.dex */
public class C15644h {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC15637a<C17630o, Path>> f83670a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC15637a<Integer, Integer>> f83671b;

    /* JADX INFO: renamed from: c */
    public final List<C17624i> f83672c;

    public C15644h(List<C17624i> list) {
        this.f83672c = list;
        this.f83670a = new ArrayList(list.size());
        this.f83671b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f83670a.add(list.get(i10).m86064b().mo85148a());
            this.f83671b.add(list.get(i10).m86065c().mo85148a());
        }
    }

    /* JADX INFO: renamed from: a */
    public List<AbstractC15637a<C17630o, Path>> m80289a() {
        return this.f83670a;
    }

    /* JADX INFO: renamed from: b */
    public List<C17624i> m80290b() {
        return this.f83672c;
    }

    /* JADX INFO: renamed from: c */
    public List<AbstractC15637a<Integer, Integer>> m80291c() {
        return this.f83671b;
    }
}
