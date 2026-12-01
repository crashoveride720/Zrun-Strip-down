package com.baidu.mapapi.utils;

import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.CoordTrans;

/* JADX INFO: loaded from: classes2.dex */
public class CoordinateConverter {

    /* JADX INFO: renamed from: a */
    private LatLng f19707a;

    /* JADX INFO: renamed from: b */
    private CoordType f19708b;

    public enum CoordType {
        GPS,
        COMMON,
        BD09LL,
        BD09MC
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.utils.CoordinateConverter$a */
    public static /* synthetic */ class C3914a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f19709a;

        static {
            int[] iArr = new int[CoordType.values().length];
            f19709a = iArr;
            try {
                iArr[CoordType.COMMON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19709a[CoordType.GPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19709a[CoordType.BD09LL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19709a[CoordType.BD09MC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static LatLng m17131a(LatLng latLng, String str) {
        if (latLng == null) {
            return null;
        }
        return CoordUtil.Coordinate_encryptEx((float) latLng.longitude, (float) latLng.latitude, str);
    }

    /* JADX INFO: renamed from: b */
    private static LatLng m17132b(LatLng latLng) {
        return m17131a(latLng, "bd09mc");
    }

    /* JADX INFO: renamed from: c */
    private static LatLng m17133c(LatLng latLng) {
        return m17131a(latLng, "gcj02");
    }

    /* JADX INFO: renamed from: d */
    private static LatLng m17134d(LatLng latLng) {
        return m17131a(latLng, "wgs84");
    }

    public LatLng convert() {
        if (this.f19707a == null) {
            return null;
        }
        if (this.f19708b == null) {
            this.f19708b = CoordType.GPS;
        }
        int i10 = C3914a.f19709a[this.f19708b.ordinal()];
        if (i10 == 1) {
            return m17133c(this.f19707a);
        }
        if (i10 == 2) {
            return m17134d(this.f19707a);
        }
        if (i10 == 3) {
            return m17130a(this.f19707a);
        }
        if (i10 != 4) {
            return null;
        }
        return m17132b(this.f19707a);
    }

    public CoordinateConverter coord(LatLng latLng) {
        this.f19707a = latLng;
        return this;
    }

    public CoordinateConverter from(CoordType coordType) {
        this.f19708b = coordType;
        return this;
    }

    /* JADX INFO: renamed from: a */
    private static LatLng m17130a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return CoordTrans.baiduToGcj(latLng);
    }
}
