package p022b0;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: renamed from: b0.w1 */
/* JADX INFO: loaded from: classes.dex */
public class C1433w1 extends C1434w2 {
    public C1433w1(Map<String, Object> map) {
        super(map);
    }

    /* JADX INFO: renamed from: g */
    public static C1433w1 m7613g() {
        return new C1433w1(new ArrayMap());
    }

    /* JADX INFO: renamed from: h */
    public static C1433w1 m7614h(C1434w2 c1434w2) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c1434w2.m7621e()) {
            arrayMap.put(str, c1434w2.m7620d(str));
        }
        return new C1433w1(arrayMap);
    }

    /* JADX INFO: renamed from: f */
    public void m7615f(C1434w2 c1434w2) {
        Map<String, Object> map;
        Map<String, Object> map2 = this.f6590a;
        if (map2 == null || (map = c1434w2.f6590a) == null) {
            return;
        }
        map2.putAll(map);
    }

    /* JADX INFO: renamed from: i */
    public void m7616i(String str, Object obj) {
        this.f6590a.put(str, obj);
    }
}
