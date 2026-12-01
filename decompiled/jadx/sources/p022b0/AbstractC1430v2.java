package p022b0;

import android.util.Size;
import java.util.Map;

/* JADX INFO: renamed from: b0.v2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1430v2 {
    /* JADX INFO: renamed from: a */
    public static AbstractC1430v2 m7607a(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        return new C1387l(size, map, size2, map2, size3, map3, map4);
    }

    /* JADX INFO: renamed from: b */
    public abstract Size mo7394b();

    /* JADX INFO: renamed from: c */
    public Size m7608c(int i10) {
        return mo7395d().get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: d */
    public abstract Map<Integer, Size> mo7395d();

    /* JADX INFO: renamed from: e */
    public abstract Size mo7396e();

    /* JADX INFO: renamed from: f */
    public abstract Size mo7397f();

    /* JADX INFO: renamed from: g */
    public Size m7609g(int i10) {
        return mo7398h().get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: h */
    public abstract Map<Integer, Size> mo7398h();

    /* JADX INFO: renamed from: i */
    public Size m7610i(int i10) {
        return mo7399j().get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: j */
    public abstract Map<Integer, Size> mo7399j();

    /* JADX INFO: renamed from: k */
    public Size m7611k(int i10) {
        return mo7400l().get(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: l */
    public abstract Map<Integer, Size> mo7400l();
}
