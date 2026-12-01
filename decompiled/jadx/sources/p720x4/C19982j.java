package p720x4;

import android.os.Build;
import androidx.media3.common.C1072a;
import java.util.Objects;
import kg.AbstractC15407z;
import kg.C15345a0;
import ng.C16475f;
import p567q2.C17549a0;
import p631t2.C18598a;

/* JADX INFO: renamed from: x4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C19982j {

    /* JADX INFO: renamed from: a */
    public static final C15345a0<b, c> f99128a;

    /* JADX INFO: renamed from: b */
    public static final c f99129b = new c("video/avc", 0, 0, 0);

    /* JADX INFO: renamed from: x4.j$b */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final b f99130c = new b("", "");

        /* JADX INFO: renamed from: a */
        public final String f99131a;

        /* JADX INFO: renamed from: b */
        public final String f99132b;

        public b(String str, String str2) {
            this.f99131a = str;
            this.f99132b = str2;
        }

        /* JADX INFO: renamed from: a */
        public static b m94841a() {
            return Build.VERSION.SDK_INT >= 31 ? new b(Build.SOC_MANUFACTURER, Build.SOC_MODEL) : f99130c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f99131a, bVar.f99131a) && Objects.equals(this.f99132b, bVar.f99132b);
        }

        public int hashCode() {
            return Objects.hash(this.f99131a, this.f99132b);
        }

        public String toString() {
            return String.format("Chipset(%s %s)", this.f99131a, this.f99132b);
        }
    }

    /* JADX INFO: renamed from: x4.j$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f99133a;

        /* JADX INFO: renamed from: b */
        public final int f99134b;

        /* JADX INFO: renamed from: c */
        public final int f99135c;

        /* JADX INFO: renamed from: d */
        public final int f99136d;

        public c(String str, int i10, int i11, int i12) {
            this.f99133a = str;
            this.f99134b = i10;
            this.f99135c = i11;
            this.f99136d = i12;
        }
    }

    static {
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        int i15 = 0;
        int i16 = 0;
        int i17 = 1;
        int i18 = 1;
        int i19 = 497664000;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        f99128a = C15345a0.m79314u().m79319f(new b("Google", "Tensor G2"), new c("video/hevc", i11, 37538929, i10)).m79319f(new b("Google", "Tensor G2"), new c("video/avc", i11, 32739600, i10)).m79319f(new b("Google", "Tensor G3"), new c("video/hevc", i11, 37538350, i10)).m79319f(new b("Google", "Tensor G3"), new c("video/avc", i11, 32750593, i10)).m79319f(new b("Google", "Tensor G4"), new c("video/av01", i11, 32844500, i10)).m79319f(new b("Google", "Tensor G4"), new c("video/hevc", i11, 51851802, i10)).m79319f(new b("Google", "Tensor G4"), new c("video/avc", i11, 44206216, i10)).m79319f(new b("Mediatek", "MT6761"), new c("video/avc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6762"), new c("video/avc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6765"), new c("video/avc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6769T"), new c("video/hevc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6769T"), new c("video/avc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6769Z"), new c("video/hevc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6769Z"), new c("video/avc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6785"), new c("video/hevc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6785"), new c("video/avc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6789V/CD"), new c("video/hevc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6789V/CD"), new c("video/avc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6833V/NZA"), new c("video/hevc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6833V/NZA"), new c("video/avc", i12, i13, i10)).m79319f(new b("Mediatek", "MT6893"), new c("video/hevc", i14, 34028841, i10)).m79319f(new b("Mediatek", "MT6893"), new c("video/avc", i14, 457499715, i10)).m79319f(new b("Mediatek", "MT6983"), new c("video/hevc", i14, 36134374, i10)).m79319f(new b("Mediatek", "MT6983"), new c("video/avc", i14, 189533581, i10)).m79319f(new b("QTI", "SDM450"), new c("video/avc", i15, i16, i10)).m79319f(new b("QTI", "SM4350"), new c("video/hevc", i15, i16, i10)).m79319f(new b("QTI", "SM4350"), new c("video/avc", i15, i16, i10)).m79319f(new b("QTI", "SM6125"), new c("video/hevc", i15, i16, i10)).m79319f(new b("QTI", "SM6125"), new c("video/avc", i15, i16, i10)).m79319f(new b("QTI", "SM6225"), new c("video/hevc", i15, i16, i10)).m79319f(new b("QTI", "SM6225"), new c("video/avc", i15, i16, i10)).m79319f(new b("QTI", "SM6375"), new c("video/hevc", i15, i16, i10)).m79319f(new b("QTI", "SM6375"), new c("video/avc", i15, i16, i10)).m79319f(new b("QTI", "SM8250"), new c("video/hevc", i15, i16, i10)).m79319f(new b("QTI", "SM8250"), new c("video/avc", i15, i16, i10)).m79319f(new b("QTI", "SM8350"), new c("video/hevc", i15, i16, i10)).m79319f(new b("QTI", "SM8350"), new c("video/avc", i15, i16, i10)).m79319f(new b("QTI", "SM8450"), new c("video/hevc", i18, i19, i17)).m79319f(new b("QTI", "SM8450"), new c("video/avc", i18, i19, i17)).m79319f(new b("QTI", "SM8475"), new c("video/hevc", i18, i19, i17)).m79319f(new b("QTI", "SM8475"), new c("video/avc", i18, i19, i17)).m79319f(new b("QTI", "SM8550"), new c("video/hevc", i18, i19, i17)).m79319f(new b("QTI", "SM8550"), new c("video/avc", i18, 110196681, i17)).m79319f(new b("QTI", "SM8650"), new c("video/hevc", i18, 34344411, i17)).m79319f(new b("QTI", "SM8650"), new c("video/avc", i18, 132451733, i17)).m79319f(new b("QTI", "SM8750"), new c("video/hevc", i18, 52435727, i17)).m79319f(new b("QTI", "SM8750"), new c("video/avc", i18, 159007069, i17)).m79319f(new b("Samsung", "Exynos 850"), new c("video/hevc", i21, i22, i20)).m79319f(new b("Samsung", "Exynos 850"), new c("video/avc", i21, i22, i20)).m79319f(new b("Samsung", "s5e8825"), new c("video/hevc", i21, i22, i20)).m79319f(new b("Samsung", "s5e8825"), new c("video/avc", i21, i22, i20)).m79319f(new b("Samsung", "s5e9925"), new c("video/hevc", 1, 51506898, i20)).m79319f(new b("Samsung", "s5e9925"), new c("video/avc", 2, 40856748, i20)).m79319f(new b("Spreadtrum", "SC9863A"), new c("video/avc", i23, i24, i20)).m79319f(new b("Spreadtrum", "SC9863A"), new c("video/hevc", i23, i24, i20)).m79319f(new b("Spreadtrum", "T606"), new c("video/avc", i23, i24, i20)).m79319f(new b("Spreadtrum", "T606"), new c("video/hevc", i23, i24, i20)).m79318e();
    }

    /* JADX INFO: renamed from: a */
    public static C19971g3 m94840a(C1072a c1072a) {
        c cVar;
        C18598a.m90013b(C17549a0.m85626o(c1072a.f4704o), "MIME must be a video MIME type.");
        b bVarM94841a = b.m94841a();
        C15345a0<b, c> c15345a0 = f99128a;
        if (!c15345a0.m79430n(bVarM94841a)) {
            return C19971g3.f99046l;
        }
        C19971g3.b bVar = new C19971g3.b();
        AbstractC15407z<c> abstractC15407z = c15345a0.get(bVarM94841a);
        int i10 = 0;
        while (true) {
            if (i10 >= abstractC15407z.size()) {
                cVar = null;
                break;
            }
            if (abstractC15407z.get(i10).f99133a.equals(c1072a.f4704o)) {
                cVar = abstractC15407z.get(i10);
                break;
            }
            i10++;
        }
        if (cVar == null) {
            return bVar.m94776a();
        }
        if (((c1072a.m5407e() == -1 || c1072a.f4715z == -1.0f) ? Integer.MAX_VALUE : C16475f.m82790m(Math.round(c1072a.m5407e() * c1072a.f4715z))) < cVar.f99135c) {
            bVar.m94779d(cVar.f99134b);
            if ((cVar.f99136d & 1) != 0) {
                bVar.m94780e(1, 2);
            }
        }
        return bVar.m94776a();
    }
}
