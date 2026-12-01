package gh;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p580qg.AbstractC17682q;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.q */
/* JADX INFO: loaded from: classes4.dex */
public final class C13981q extends AbstractC13982r {

    /* JADX INFO: renamed from: b */
    public static final AbstractC13989y[] f77436b = new AbstractC13989y[0];

    /* JADX INFO: renamed from: a */
    public final AbstractC13989y[] f77437a;

    public C13981q(Map<EnumC17670e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC17670e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC17666a.EAN_13)) {
                arrayList.add(new C13973i());
            } else if (collection.contains(EnumC17666a.UPC_A)) {
                arrayList.add(new C13984t());
            }
            if (collection.contains(EnumC17666a.EAN_8)) {
                arrayList.add(new C13975k());
            }
            if (collection.contains(EnumC17666a.UPC_E)) {
                arrayList.add(new C13964a0());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C13973i());
            arrayList.add(new C13975k());
            arrayList.add(new C13964a0());
        }
        this.f77437a = (AbstractC13989y[]) arrayList.toArray(f77436b);
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m {
        int[] iArrM73860p = AbstractC13989y.m73860p(c20164a);
        for (AbstractC13989y abstractC13989y : this.f77437a) {
            try {
                C17683r c17683rMo73845m = abstractC13989y.mo73845m(i10, c20164a, iArrM73860p, map);
                boolean z10 = c17683rMo73845m.m86255b() == EnumC17666a.EAN_13 && c17683rMo73845m.m86259f().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(EnumC17670e.POSSIBLE_FORMATS);
                boolean z11 = collection == null || collection.contains(EnumC17666a.UPC_A);
                if (!z10 || !z11) {
                    return c17683rMo73845m;
                }
                C17683r c17683r = new C17683r(c17683rMo73845m.m86259f().substring(1), c17683rMo73845m.m86256c(), c17683rMo73845m.m86258e(), EnumC17666a.UPC_A);
                c17683r.m86260g(c17683rMo73845m.m86257d());
                return c17683r;
            } catch (AbstractC17682q unused) {
            }
        }
        throw C17678m.m86252a();
    }

    @Override // gh.AbstractC13982r, p580qg.InterfaceC17681p
    public void reset() {
        for (AbstractC13989y abstractC13989y : this.f77437a) {
            abstractC13989y.reset();
        }
    }
}
