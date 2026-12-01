package p572q7;

import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import com.airbnb.lottie.EnumC2548j0;
import p432k7.C15256l;
import p432k7.InterfaceC15247c;
import p598r7.AbstractC18014b;
import p676v7.C19220e;

/* JADX INFO: renamed from: q7.j */
/* JADX INFO: loaded from: classes.dex */
public class C17625j implements InterfaceC17618c {

    /* JADX INFO: renamed from: a */
    public final String f90082a;

    /* JADX INFO: renamed from: b */
    public final a f90083b;

    /* JADX INFO: renamed from: c */
    public final boolean f90084c;

    /* JADX INFO: renamed from: q7.j$a */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        /* JADX INFO: renamed from: b */
        public static a m86072b(int i10) {
            if (i10 == 1) {
                return MERGE;
            }
            if (i10 == 2) {
                return ADD;
            }
            if (i10 == 3) {
                return SUBTRACT;
            }
            if (i10 != 4) {
                return i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public C17625j(String str, a aVar, boolean z10) {
        this.f90082a = str;
        this.f90083b = aVar;
        this.f90084c = z10;
    }

    @Override // p572q7.InterfaceC17618c
    /* JADX INFO: renamed from: a */
    public InterfaceC15247c mo85157a(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b) {
        if (c2546i0.m10803h0(EnumC2548j0.MergePathsApi19)) {
            return new C15256l(this);
        }
        C19220e.m92798c("Animation contains merge paths but they are disabled.");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public a m86068b() {
        return this.f90083b;
    }

    /* JADX INFO: renamed from: c */
    public String m86069c() {
        return this.f90082a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m86070d() {
        return this.f90084c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f90083b + '}';
    }
}
