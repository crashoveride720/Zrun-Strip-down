package p022b0;

import android.util.Size;
import com.baidu.p057b.C3582i;
import java.util.Map;

/* JADX INFO: renamed from: b0.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1387l extends AbstractC1430v2 {

    /* JADX INFO: renamed from: a */
    public final Size f6397a;

    /* JADX INFO: renamed from: b */
    public final Map<Integer, Size> f6398b;

    /* JADX INFO: renamed from: c */
    public final Size f6399c;

    /* JADX INFO: renamed from: d */
    public final Map<Integer, Size> f6400d;

    /* JADX INFO: renamed from: e */
    public final Size f6401e;

    /* JADX INFO: renamed from: f */
    public final Map<Integer, Size> f6402f;

    /* JADX INFO: renamed from: g */
    public final Map<Integer, Size> f6403g;

    public C1387l(Size size, Map<Integer, Size> map, Size size2, Map<Integer, Size> map2, Size size3, Map<Integer, Size> map3, Map<Integer, Size> map4) {
        if (size == null) {
            C3582i.m15514a("Null analysisSize");
            throw null;
        }
        this.f6397a = size;
        if (map == null) {
            C3582i.m15514a("Null s720pSizeMap");
            throw null;
        }
        this.f6398b = map;
        if (size2 == null) {
            C3582i.m15514a("Null previewSize");
            throw null;
        }
        this.f6399c = size2;
        if (map2 == null) {
            C3582i.m15514a("Null s1440pSizeMap");
            throw null;
        }
        this.f6400d = map2;
        if (size3 == null) {
            C3582i.m15514a("Null recordSize");
            throw null;
        }
        this.f6401e = size3;
        if (map3 == null) {
            C3582i.m15514a("Null maximumSizeMap");
            throw null;
        }
        this.f6402f = map3;
        if (map4 != null) {
            this.f6403g = map4;
        } else {
            C3582i.m15514a("Null ultraMaximumSizeMap");
            throw null;
        }
    }

    @Override // p022b0.AbstractC1430v2
    /* JADX INFO: renamed from: b */
    public Size mo7394b() {
        return this.f6397a;
    }

    @Override // p022b0.AbstractC1430v2
    /* JADX INFO: renamed from: d */
    public Map<Integer, Size> mo7395d() {
        return this.f6402f;
    }

    @Override // p022b0.AbstractC1430v2
    /* JADX INFO: renamed from: e */
    public Size mo7396e() {
        return this.f6399c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1430v2) {
            AbstractC1430v2 abstractC1430v2 = (AbstractC1430v2) obj;
            if (this.f6397a.equals(abstractC1430v2.mo7394b()) && this.f6398b.equals(abstractC1430v2.mo7399j()) && this.f6399c.equals(abstractC1430v2.mo7396e()) && this.f6400d.equals(abstractC1430v2.mo7398h()) && this.f6401e.equals(abstractC1430v2.mo7397f()) && this.f6402f.equals(abstractC1430v2.mo7395d()) && this.f6403g.equals(abstractC1430v2.mo7400l())) {
                return true;
            }
        }
        return false;
    }

    @Override // p022b0.AbstractC1430v2
    /* JADX INFO: renamed from: f */
    public Size mo7397f() {
        return this.f6401e;
    }

    @Override // p022b0.AbstractC1430v2
    /* JADX INFO: renamed from: h */
    public Map<Integer, Size> mo7398h() {
        return this.f6400d;
    }

    public int hashCode() {
        return ((((((((((((this.f6397a.hashCode() ^ 1000003) * 1000003) ^ this.f6398b.hashCode()) * 1000003) ^ this.f6399c.hashCode()) * 1000003) ^ this.f6400d.hashCode()) * 1000003) ^ this.f6401e.hashCode()) * 1000003) ^ this.f6402f.hashCode()) * 1000003) ^ this.f6403g.hashCode();
    }

    @Override // p022b0.AbstractC1430v2
    /* JADX INFO: renamed from: j */
    public Map<Integer, Size> mo7399j() {
        return this.f6398b;
    }

    @Override // p022b0.AbstractC1430v2
    /* JADX INFO: renamed from: l */
    public Map<Integer, Size> mo7400l() {
        return this.f6403g;
    }

    public String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f6397a + ", s720pSizeMap=" + this.f6398b + ", previewSize=" + this.f6399c + ", s1440pSizeMap=" + this.f6400d + ", recordSize=" + this.f6401e + ", maximumSizeMap=" + this.f6402f + ", ultraMaximumSizeMap=" + this.f6403g + "}";
    }
}
