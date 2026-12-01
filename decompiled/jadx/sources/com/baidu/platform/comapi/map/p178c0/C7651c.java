package com.baidu.platform.comapi.map.p178c0;

import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.MapViewInterface;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.IllegalFormatException;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7651c {

    /* JADX INFO: renamed from: a */
    private float f37025a;

    /* JADX INFO: renamed from: b */
    private StringBuffer f37026b = new StringBuffer();

    /* JADX INFO: renamed from: c */
    private StringBuffer f37027c = new StringBuffer();

    /* JADX INFO: renamed from: d */
    private MapController f37028d;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f37029a;

        static {
            int[] iArr = new int[b.values().length];
            f37029a = iArr;
            try {
                iArr[b.MOVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37029a[b.FLING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37029a[b.ZOOM_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37029a[b.ZOOM_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37029a[b.ROTATE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37029a[b.DOUBLE_CLICK_ZOOM_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37029a[b.TWO_CLICK_ZOOM_OUT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37029a[b.MOVE_OVERLOOK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.c$b */
    public enum b {
        ZOOM_OUT,
        ZOOM_IN,
        FLING,
        MOVE,
        ROTATE,
        DOUBLE_CLICK_ZOOM_IN,
        TWO_CLICK_ZOOM_OUT,
        MOVE_OVERLOOK
    }

    public C7651c(MapController mapController) {
        this.f37028d = mapController;
    }

    /* JADX INFO: renamed from: a */
    private void m40793a(b bVar) {
        MapViewInterface mapView;
        String strM40794b;
        MapController mapController = this.f37028d;
        if (mapController == null || (mapView = mapController.getMapView()) == null) {
            return;
        }
        GeoPoint mapCenter = mapView.getMapCenter();
        try {
            strM40794b = String.format("(%s,%d,%d,%d,%d)", m40794b(bVar), Double.valueOf(mapCenter.getLongitudeE6()), Double.valueOf(mapCenter.getLatitudeE6()), Integer.valueOf((int) mapView.getZoomLevel()), Long.valueOf(System.currentTimeMillis()));
        } catch (IllegalFormatException unused) {
            strM40794b = m40794b(bVar);
        }
        StringBuffer stringBuffer = this.f37026b;
        if (stringBuffer == null) {
            return;
        }
        stringBuffer.append(strM40794b);
        StringBuffer stringBuffer2 = this.f37027c;
        if (stringBuffer2 == null) {
            return;
        }
        stringBuffer2.append(m40794b(bVar));
    }

    /* JADX INFO: renamed from: b */
    private String m40794b(b bVar) {
        switch (a.f37029a[bVar.ordinal()]) {
            case 1:
            case 2:
                return "0";
            case 3:
                return "1";
            case 4:
                return SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            case 5:
                return "3";
            case 6:
                return "4";
            case 7:
                return "5";
            case 8:
                return "6";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m40796e(float f10) {
        return f10 < this.f37025a;
    }

    /* JADX INFO: renamed from: f */
    private boolean m40797f(float f10) {
        return f10 > this.f37025a;
    }

    /* JADX INFO: renamed from: c */
    public void m40803c(float f10) {
        if (m40797f(f10)) {
            m40793a(b.ZOOM_OUT);
        }
        if (m40796e(f10)) {
            m40793a(b.ZOOM_IN);
        }
        m40795d(f10);
    }

    /* JADX INFO: renamed from: d */
    public void m40804d() {
        m40793a(b.MOVE);
    }

    /* JADX INFO: renamed from: d */
    private void m40795d(float f10) {
        this.f37025a = f10;
    }

    /* JADX INFO: renamed from: c */
    public void m40802c() {
        m40793a(b.ROTATE);
    }

    /* JADX INFO: renamed from: b */
    public void m40800b() {
        m40793a(b.MOVE_OVERLOOK);
    }

    /* JADX INFO: renamed from: b */
    public void m40801b(float f10) {
        m40793a(b.TWO_CLICK_ZOOM_OUT);
        m40795d(f10);
    }

    /* JADX INFO: renamed from: a */
    public void m40799a(float f10) {
        m40793a(b.DOUBLE_CLICK_ZOOM_IN);
        m40795d(f10);
    }

    /* JADX INFO: renamed from: a */
    public void m40798a() {
        m40793a(b.FLING);
    }
}
