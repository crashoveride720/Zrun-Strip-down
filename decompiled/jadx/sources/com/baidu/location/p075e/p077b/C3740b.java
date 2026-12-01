package com.baidu.location.p075e.p077b;

/* JADX INFO: renamed from: com.baidu.location.e.b.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3740b {

    /* JADX INFO: renamed from: a */
    private static int f17714a = -1;

    /* JADX INFO: renamed from: b */
    private static int f17715b = -1;

    /* JADX INFO: renamed from: c */
    private static int f17716c = -1;

    /* JADX INFO: renamed from: d */
    private static int f17717d = -1;

    /* JADX INFO: renamed from: e */
    private static int f17718e = -1;

    /* JADX INFO: renamed from: f */
    private static int f17719f = -1;

    /* JADX INFO: renamed from: com.baidu.location.e.b.b$1, reason: invalid class name */
    public class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.baidu.location.e.b.b$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f17720a;

        static {
            int[] iArr = new int[b.values().length];
            f17720a = iArr;
            try {
                iArr[b.SUBWAY_STATIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17720a[b.TRAFFIC_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17720a[b.VDR_INDOOR_SPEED_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17720a[b.INDOOR_POI_DATA_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17720a[b.OUTDOOR_POI_DATA_STATUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17720a[b.GPS_CHECKER_STATUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.location.e.b.b$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C3740b f17721a = new C3740b(null);
    }

    /* JADX INFO: renamed from: com.baidu.location.e.b.b$b */
    public enum b {
        SUBWAY_STATIC,
        TRAFFIC_STATUS,
        VDR_INDOOR_SPEED_STATUS,
        INDOOR_POI_DATA_STATUS,
        OUTDOOR_POI_DATA_STATUS,
        GPS_CHECKER_STATUS
    }

    private C3740b() {
    }

    /* JADX INFO: renamed from: a */
    public String m16440a(b bVar) {
        switch (AnonymousClass2.f17720a[bVar.ordinal()]) {
            case 1:
                if (f17714a == 0) {
                    return C3739a.e.f17711b;
                }
                return null;
            case 2:
                if (f17715b == 0) {
                    return C3739a.f.f17713b;
                }
                return null;
            case 3:
                if (f17716c == 0) {
                    return C3739a.c.f17707b;
                }
                return null;
            case 4:
                if (f17717d == 0) {
                    return C3739a.b.f17704a;
                }
                return null;
            case 5:
                if (f17718e == 0) {
                    return C3739a.d.f17708a;
                }
                return null;
            case 6:
                if (f17719f == 0) {
                    return C3739a.a.f17702a;
                }
                return null;
            default:
                return null;
        }
    }

    public /* synthetic */ C3740b(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static C3740b m16439a() {
        return a.f17721a;
    }
}
