package gh;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import p373hh.C14371e;
import p395ih.C14629d;
import p580qg.AbstractC17682q;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C13980p extends AbstractC13982r {

    /* JADX INFO: renamed from: b */
    public static final AbstractC13982r[] f77434b = new AbstractC13982r[0];

    /* JADX INFO: renamed from: a */
    public final AbstractC13982r[] f77435a;

    public C13980p(Map<EnumC17670e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(EnumC17670e.POSSIBLE_FORMATS);
        boolean z10 = (map == null || map.get(EnumC17670e.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(EnumC17666a.EAN_13) || collection.contains(EnumC17666a.UPC_A) || collection.contains(EnumC17666a.EAN_8) || collection.contains(EnumC17666a.UPC_E)) {
                arrayList.add(new C13981q(map));
            }
            if (collection.contains(EnumC17666a.CODE_39)) {
                arrayList.add(new C13969e(z10));
            }
            if (collection.contains(EnumC17666a.CODE_93)) {
                arrayList.add(new C13971g());
            }
            if (collection.contains(EnumC17666a.CODE_128)) {
                arrayList.add(new C13967c());
            }
            if (collection.contains(EnumC17666a.ITF)) {
                arrayList.add(new C13978n());
            }
            if (collection.contains(EnumC17666a.CODABAR)) {
                arrayList.add(new C13963a());
            }
            if (collection.contains(EnumC17666a.RSS_14)) {
                arrayList.add(new C14371e());
            }
            if (collection.contains(EnumC17666a.RSS_EXPANDED)) {
                arrayList.add(new C14629d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new C13981q(map));
            arrayList.add(new C13969e());
            arrayList.add(new C13963a());
            arrayList.add(new C13971g());
            arrayList.add(new C13967c());
            arrayList.add(new C13978n());
            arrayList.add(new C14371e());
            arrayList.add(new C14629d());
        }
        this.f77435a = (AbstractC13982r[]) arrayList.toArray(f77434b);
    }

    @Override // gh.AbstractC13982r
    /* JADX INFO: renamed from: c */
    public C17683r mo73792c(int i10, C20164a c20164a, Map<EnumC17670e, ?> map) throws C17678m {
        for (AbstractC13982r abstractC13982r : this.f77435a) {
            try {
                return abstractC13982r.mo73792c(i10, c20164a, map);
            } catch (AbstractC17682q unused) {
            }
        }
        throw C17678m.m86252a();
    }

    @Override // gh.AbstractC13982r, p580qg.InterfaceC17681p
    public void reset() {
        for (AbstractC13982r abstractC13982r : this.f77435a) {
            abstractC13982r.reset();
        }
    }
}
