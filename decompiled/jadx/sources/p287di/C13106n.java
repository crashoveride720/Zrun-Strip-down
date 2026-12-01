package p287di;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;
import p580qg.C17676k;
import p580qg.EnumC17666a;
import p580qg.EnumC17670e;

/* JADX INFO: renamed from: di.n */
/* JADX INFO: loaded from: classes4.dex */
public class C13106n implements InterfaceC13103k {

    /* JADX INFO: renamed from: a */
    public Collection<EnumC17666a> f73791a;

    /* JADX INFO: renamed from: b */
    public Map<EnumC17670e, ?> f73792b;

    /* JADX INFO: renamed from: c */
    public String f73793c;

    /* JADX INFO: renamed from: d */
    public int f73794d;

    public C13106n(Collection<EnumC17666a> collection, Map<EnumC17670e, ?> map, String str, int i10) {
        this.f73791a = collection;
        this.f73792b = map;
        this.f73793c = str;
        this.f73794d = i10;
    }

    @Override // p287di.InterfaceC13103k
    /* JADX INFO: renamed from: a */
    public C13102j mo70444a(Map<EnumC17670e, ?> map) {
        EnumMap enumMap = new EnumMap(EnumC17670e.class);
        enumMap.putAll(map);
        Map<EnumC17670e, ?> map2 = this.f73792b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection<EnumC17666a> collection = this.f73791a;
        if (collection != null) {
            enumMap.put(EnumC17670e.POSSIBLE_FORMATS, collection);
        }
        String str = this.f73793c;
        if (str != null) {
            enumMap.put(EnumC17670e.CHARACTER_SET, str);
        }
        C17676k c17676k = new C17676k();
        c17676k.m86250e(enumMap);
        int i10 = this.f73794d;
        if (i10 == 0) {
            return new C13102j(c17676k);
        }
        if (i10 != 1) {
            return i10 != 2 ? new C13102j(c17676k) : new C13108p(c17676k);
        }
        return new C13107o(c17676k);
    }

    public C13106n() {
    }
}
