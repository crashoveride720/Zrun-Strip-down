package p615s;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;
import java.util.HashMap;
import java.util.Map;
import p668v.C19157m;
import p742y.C20303h1;

/* JADX INFO: renamed from: s.t0 */
/* JADX INFO: loaded from: classes.dex */
public class C18304t0 {

    /* JADX INFO: renamed from: a */
    public final a f93504a;

    /* JADX INFO: renamed from: b */
    public final C19157m f93505b;

    /* JADX INFO: renamed from: c */
    public final Map<Integer, Size[]> f93506c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Map<Integer, Size[]> f93507d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final Map<Class<?>, Size[]> f93508e = new HashMap();

    /* JADX INFO: renamed from: s.t0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        StreamConfigurationMap mo88886a();

        /* JADX INFO: renamed from: b */
        Size[] mo88887b(int i10);

        /* JADX INFO: renamed from: c */
        int[] mo88888c();

        /* JADX INFO: renamed from: d */
        Size[] mo88889d(int i10);
    }

    public C18304t0(StreamConfigurationMap streamConfigurationMap, C19157m c19157m) {
        this.f93504a = new C18306u0(streamConfigurationMap);
        this.f93505b = c19157m;
    }

    /* JADX INFO: renamed from: e */
    public static C18304t0 m88881e(StreamConfigurationMap streamConfigurationMap, C19157m c19157m) {
        return new C18304t0(streamConfigurationMap, c19157m);
    }

    /* JADX INFO: renamed from: a */
    public Size[] m88882a(int i10) {
        if (this.f93507d.containsKey(Integer.valueOf(i10))) {
            if (this.f93507d.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f93507d.get(Integer.valueOf(i10)).clone();
        }
        Size[] sizeArrMo88889d = this.f93504a.mo88889d(i10);
        if (sizeArrMo88889d != null && sizeArrMo88889d.length > 0) {
            sizeArrMo88889d = this.f93505b.m92643b(sizeArrMo88889d, i10);
        }
        this.f93507d.put(Integer.valueOf(i10), sizeArrMo88889d);
        if (sizeArrMo88889d != null) {
            return (Size[]) sizeArrMo88889d.clone();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int[] m88883b() {
        int[] iArrMo88888c = this.f93504a.mo88888c();
        if (iArrMo88888c == null) {
            return null;
        }
        return (int[]) iArrMo88888c.clone();
    }

    /* JADX INFO: renamed from: c */
    public Size[] m88884c(int i10) {
        if (this.f93506c.containsKey(Integer.valueOf(i10))) {
            if (this.f93506c.get(Integer.valueOf(i10)) == null) {
                return null;
            }
            return (Size[]) this.f93506c.get(Integer.valueOf(i10)).clone();
        }
        Size[] sizeArrMo88887b = this.f93504a.mo88887b(i10);
        if (sizeArrMo88887b != null && sizeArrMo88887b.length != 0) {
            Size[] sizeArrM92643b = this.f93505b.m92643b(sizeArrMo88887b, i10);
            this.f93506c.put(Integer.valueOf(i10), sizeArrM92643b);
            return (Size[]) sizeArrM92643b.clone();
        }
        C20303h1.m95795l("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i10);
        return sizeArrMo88887b;
    }

    /* JADX INFO: renamed from: d */
    public StreamConfigurationMap m88885d() {
        return this.f93504a.mo88886a();
    }
}
