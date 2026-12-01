package p580qg;

import gh.C13980p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kh.C15410b;
import p013ah.C0225a;
import p307eh.C13369a;
import p606rg.C18139b;
import ph.C17461a;

/* JADX INFO: renamed from: qg.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C17676k implements InterfaceC17681p {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC17681p[] f90321c = new InterfaceC17681p[0];

    /* JADX INFO: renamed from: a */
    public Map<EnumC17670e, ?> f90322a;

    /* JADX INFO: renamed from: b */
    public InterfaceC17681p[] f90323b;

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: a */
    public C17683r mo1149a(C17668c c17668c) throws C17678m {
        m86250e(null);
        return m86248c(c17668c);
    }

    @Override // p580qg.InterfaceC17681p
    /* JADX INFO: renamed from: b */
    public C17683r mo1150b(C17668c c17668c, Map<EnumC17670e, ?> map) throws C17678m {
        m86250e(map);
        return m86248c(c17668c);
    }

    /* JADX INFO: renamed from: c */
    public final C17683r m86248c(C17668c c17668c) throws C17678m {
        InterfaceC17681p[] interfaceC17681pArr = this.f90323b;
        if (interfaceC17681pArr != null) {
            for (InterfaceC17681p interfaceC17681p : interfaceC17681pArr) {
                try {
                    return interfaceC17681p.mo1150b(c17668c, this.f90322a);
                } catch (AbstractC17682q unused) {
                }
            }
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: d */
    public C17683r m86249d(C17668c c17668c) throws C17678m {
        if (this.f90323b == null) {
            m86250e(null);
        }
        return m86248c(c17668c);
    }

    /* JADX INFO: renamed from: e */
    public void m86250e(Map<EnumC17670e, ?> map) {
        this.f90322a = map;
        boolean z10 = map != null && map.containsKey(EnumC17670e.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(EnumC17670e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z11 = collection.contains(EnumC17666a.UPC_A) || collection.contains(EnumC17666a.UPC_E) || collection.contains(EnumC17666a.EAN_13) || collection.contains(EnumC17666a.EAN_8) || collection.contains(EnumC17666a.CODABAR) || collection.contains(EnumC17666a.CODE_39) || collection.contains(EnumC17666a.CODE_93) || collection.contains(EnumC17666a.CODE_128) || collection.contains(EnumC17666a.ITF) || collection.contains(EnumC17666a.RSS_14) || collection.contains(EnumC17666a.RSS_EXPANDED);
            if (z11 && !z10) {
                arrayList.add(new C13980p(map));
            }
            if (collection.contains(EnumC17666a.QR_CODE)) {
                arrayList.add(new C17461a());
            }
            if (collection.contains(EnumC17666a.DATA_MATRIX)) {
                arrayList.add(new C0225a());
            }
            if (collection.contains(EnumC17666a.AZTEC)) {
                arrayList.add(new C18139b());
            }
            if (collection.contains(EnumC17666a.PDF_417)) {
                arrayList.add(new C15410b());
            }
            if (collection.contains(EnumC17666a.MAXICODE)) {
                arrayList.add(new C13369a());
            }
            if (z11 && z10) {
                arrayList.add(new C13980p(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z10) {
                arrayList.add(new C13980p(map));
            }
            arrayList.add(new C17461a());
            arrayList.add(new C0225a());
            arrayList.add(new C18139b());
            arrayList.add(new C15410b());
            arrayList.add(new C13369a());
            if (z10) {
                arrayList.add(new C13980p(map));
            }
        }
        this.f90323b = (InterfaceC17681p[]) arrayList.toArray(f90321c);
    }

    @Override // p580qg.InterfaceC17681p
    public void reset() {
        InterfaceC17681p[] interfaceC17681pArr = this.f90323b;
        if (interfaceC17681pArr != null) {
            for (InterfaceC17681p interfaceC17681p : interfaceC17681pArr) {
                interfaceC17681p.reset();
            }
        }
    }
}
