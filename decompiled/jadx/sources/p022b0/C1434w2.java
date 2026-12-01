package p022b0;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: b0.w2 */
/* JADX INFO: loaded from: classes.dex */
public class C1434w2 {

    /* JADX INFO: renamed from: b */
    public static final C1434w2 f6589b = new C1434w2(new ArrayMap());

    /* JADX INFO: renamed from: a */
    public final Map<String, Object> f6590a;

    public C1434w2(Map<String, Object> map) {
        this.f6590a = map;
    }

    /* JADX INFO: renamed from: a */
    public static C1434w2 m7617a(Pair<String, Object> pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new C1434w2(arrayMap);
    }

    /* JADX INFO: renamed from: b */
    public static C1434w2 m7618b() {
        return f6589b;
    }

    /* JADX INFO: renamed from: c */
    public static C1434w2 m7619c(C1434w2 c1434w2) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : c1434w2.m7621e()) {
            arrayMap.put(str, c1434w2.m7620d(str));
        }
        return new C1434w2(arrayMap);
    }

    /* JADX INFO: renamed from: d */
    public Object m7620d(String str) {
        return this.f6590a.get(str);
    }

    /* JADX INFO: renamed from: e */
    public Set<String> m7621e() {
        return this.f6590a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
