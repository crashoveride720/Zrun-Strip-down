package p590r;

import p022b0.InterfaceC1362e3;

/* JADX INFO: renamed from: r.u4 */
/* JADX INFO: loaded from: classes.dex */
public class C17931u4 {

    /* JADX INFO: renamed from: r.u4$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f92093a;

        static {
            int[] iArr = new int[InterfaceC1362e3.b.values().length];
            f92093a = iArr;
            try {
                iArr[InterfaceC1362e3.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92093a[InterfaceC1362e3.b.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92093a[InterfaceC1362e3.b.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92093a[InterfaceC1362e3.b.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f92093a[InterfaceC1362e3.b.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m87488a(InterfaceC1362e3.b bVar, int i10) {
        int i11 = a.f92093a[bVar.ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? 1 : 3;
        }
        return i10 == 2 ? 5 : 2;
    }

    /* JADX INFO: renamed from: b */
    public static int m87489b(InterfaceC1362e3.b bVar, int i10) {
        int i11 = a.f92093a[bVar.ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? 1 : 3;
        }
        return i10 == 2 ? 5 : 1;
    }
}
