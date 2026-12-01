package com.baidu.mapapi.map;

import android.os.Bundle;
import android.util.Log;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.bmsdk.BmDrawItem;
import com.baidu.platform.comapi.bmsdk.BmIconMarker;
import com.baidu.platform.comapi.bmsdk.BmLayer;
import com.baidu.platform.comapi.bmsdk.C7591b;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Overlay {
    protected static GeoPoint mcLocation;

    /* JADX INFO: renamed from: a */
    String f18755a = System.currentTimeMillis() + JNISearchConst.LAYER_ID_DIVIDER + hashCode();

    /* JADX INFO: renamed from: b */
    EncodePointType f18756b;

    /* JADX INFO: renamed from: c */
    int f18757c;

    /* JADX INFO: renamed from: d */
    boolean f18758d;

    /* JADX INFO: renamed from: e */
    Bundle f18759e;

    /* JADX INFO: renamed from: f */
    BmLayer f18760f;
    protected InterfaceC3813a listener;
    protected BmDrawItem mDrawItem;
    public EnumC4085d type;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.Overlay$a */
    public interface InterfaceC3813a {
        /* JADX INFO: renamed from: a */
        void mo16697a(Overlay overlay);

        /* JADX INFO: renamed from: b */
        boolean mo16698b(Overlay overlay);

        /* JADX INFO: renamed from: c */
        void mo16699c(Overlay overlay);

        /* JADX INFO: renamed from: d */
        LatLngBounds mo16700d(Overlay overlay);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m16849a(List<CircleHoleOptions> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            LatLng holeCenter = list.get(i10).getHoleCenter();
            int holeRadius = list.get(i10).getHoleRadius();
            if (holeCenter == null || holeRadius <= 0) {
                return false;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(holeCenter);
            dArr[i10] = geoPointLl2mc.getLongitudeE6();
            dArr2[i10] = geoPointLl2mc.getLatitudeE6();
            iArr[i10] = holeRadius;
            iArr2[i10] = i10;
        }
        bundle.putDoubleArray("circle_hole_x_array", dArr);
        bundle.putDoubleArray("circle_hole_y_array", dArr2);
        bundle.putIntArray("circle_hole_radius_array", iArr);
        bundle.putIntArray("circle_hole_index_array", iArr2);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m16851b(List<HoleOptions> list, Bundle bundle) {
        boolean zM16849a;
        boolean zM16855d;
        if (list == null || list.size() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (HoleOptions holeOptions : list) {
            if (holeOptions instanceof CircleHoleOptions) {
                arrayList.add((CircleHoleOptions) holeOptions);
            } else if (holeOptions instanceof PolygonHoleOptions) {
                arrayList2.add((PolygonHoleOptions) holeOptions);
            }
        }
        if (arrayList.size() != 0) {
            zM16849a = m16849a(arrayList, bundle);
            bundle.putInt("has_circle_hole", zM16849a ? 1 : 0);
        } else {
            bundle.putInt("has_circle_hole", 0);
            zM16849a = false;
        }
        if (arrayList2.size() != 0) {
            zM16855d = m16855d(arrayList2, bundle);
            bundle.putInt("has_polygon_hole", zM16855d ? 1 : 0);
        } else {
            bundle.putInt("has_polygon_hole", 0);
            zM16855d = false;
        }
        return zM16849a || zM16855d;
    }

    /* JADX INFO: renamed from: c */
    public static void m16852c(int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i10 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i10 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i10 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i10 >>> 24) / 255.0f);
        bundle.putBundle("m_side_color", bundle2);
    }

    public static List<List<C7591b>> circleHoleInfo2BmGeo(List<CircleHoleOptions> list) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            LatLng holeCenter = list.get(i10).getHoleCenter();
            int holeRadius = list.get(i10).getHoleRadius();
            if (holeCenter == null || holeRadius <= 0) {
                return null;
            }
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(holeCenter);
            dArr[i10] = geoPointLl2mc.getLongitudeE6();
            dArr2[i10] = geoPointLl2mc.getLatitudeE6();
            iArr[i10] = holeRadius;
            iArr2[i10] = i10;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < size) {
            double d10 = dArr[i11];
            double d11 = dArr2[i11];
            ArrayList arrayList2 = new ArrayList();
            int i12 = 0;
            while (i12 < 360) {
                int i13 = i11;
                int i14 = size;
                double d12 = ((((double) i12) * 3.141592653589793d) * 2.0d) / ((double) 360);
                arrayList2.add(new C7591b((((double) iArr[i13]) * Math.cos(d12)) + (d10 - mcLocation.getLongitudeE6()) + mcLocation.getLongitudeE6(), (Math.sin(d12) * ((double) iArr[i13])) + (d11 - mcLocation.getLatitudeE6()) + mcLocation.getLatitudeE6()));
                i12++;
                i11 = i13;
                dArr2 = dArr2;
                size = i14;
                dArr = dArr;
            }
            int i15 = size;
            int i16 = i11;
            int i17 = iArr2[i16];
            arrayList.add(arrayList2);
            i11 = i16 + 1;
            size = i15;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m16855d(List<PolygonHoleOptions> list, Bundle bundle) {
        int size = list.size();
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            List<LatLng> holePoints = list.get(i10).getHolePoints();
            if (holePoints == null) {
                return false;
            }
            arrayList.addAll(holePoints);
            iArr[i10] = holePoints.size();
            iArr2[i10] = i10;
        }
        int size2 = arrayList.size();
        if (size2 == 0) {
            return false;
        }
        bundle.putIntArray("polygon_hole_count_array", iArr);
        bundle.putIntArray("polygon_hole_index_array", iArr2);
        double[] dArr = new double[size2];
        double[] dArr2 = new double[size2];
        for (int i11 = 0; i11 < size2; i11++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc((LatLng) arrayList.get(i11));
            dArr[i11] = geoPointLl2mc.getLongitudeE6();
            dArr2[i11] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("polygon_hole_x_array", dArr);
        bundle.putDoubleArray("polygon_hole_y_array", dArr2);
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static void m16856e(int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i10 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i10 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i10 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i10 >>> 24) / 255.0f);
        bundle.putBundle("m_sideFaceColor", bundle2);
    }

    /* JADX INFO: renamed from: f */
    public static void m16857f(int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i10 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i10 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i10 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i10 >>> 24) / 255.0f);
        bundle.putBundle("m_topFaceColor", bundle2);
    }

    public static List<List<C7591b>> holeInfo2BmGeo(List<HoleOptions> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (HoleOptions holeOptions : list) {
            if (holeOptions instanceof CircleHoleOptions) {
                arrayList2.add((CircleHoleOptions) holeOptions);
            } else if (holeOptions instanceof PolygonHoleOptions) {
                arrayList3.add((PolygonHoleOptions) holeOptions);
            }
        }
        if (arrayList2.size() != 0) {
            arrayList.addAll(circleHoleInfo2BmGeo(arrayList2));
        }
        if (arrayList3.size() != 0) {
            arrayList.addAll(polygonHoleInfo2BmGeo(arrayList3));
        }
        return arrayList;
    }

    public static List<List<C7591b>> polygonHoleInfo2BmGeo(List<PolygonHoleOptions> list) {
        int size = list.size();
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < size; i10++) {
            List<LatLng> holePoints = list.get(i10).getHolePoints();
            if (holePoints == null) {
                return null;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator<LatLng> it = holePoints.iterator();
            while (it.hasNext()) {
                GeoPoint geoPointLl2mc = CoordUtil.ll2mc(it.next());
                arrayList3.add(new C7591b(geoPointLl2mc.getLongitudeE6(), geoPointLl2mc.getLatitudeE6()));
            }
            arrayList.addAll(holePoints);
            iArr[i10] = holePoints.size();
            iArr2[i10] = i10;
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }

    public BmLayer getBmLayer() {
        return this.f18760f;
    }

    public BmDrawItem getDrawItem() {
        return this.mDrawItem;
    }

    public Bundle getExtraInfo() {
        return this.f18759e;
    }

    public String getName() {
        return this.f18755a;
    }

    public LatLngBounds getOverlayLatLngBounds() {
        return this.listener.mo16700d(this);
    }

    public int getZIndex() {
        return this.f18757c;
    }

    public boolean isRemoved() {
        if (!OverlayUtil.isOverlayUpgrade()) {
            return this.listener.mo16698b(this);
        }
        BmLayer bmLayer = this.f18760f;
        return bmLayer == null || bmLayer.m40476a(getName()) == null;
    }

    public boolean isVisible() {
        return this.f18758d;
    }

    public void remove() {
        BmDrawItem bmDrawItem;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16697a(this);
            return;
        }
        BmLayer bmLayer = this.f18760f;
        if (bmLayer == null || (bmDrawItem = this.mDrawItem) == null) {
            return;
        }
        bmLayer.m40480a(bmDrawItem);
        this.f18760f.m40484b();
        BmDrawItem bmDrawItem2 = this.mDrawItem;
        if ((bmDrawItem2 instanceof BmIconMarker) && ((BmIconMarker) bmDrawItem2).m40472d() != null) {
            try {
                ((BmIconMarker) this.mDrawItem).m40472d().close();
            } catch (Exception unused) {
                Log.e("BmBitmapResource", "BmBitmapResource close failied");
            }
        }
        try {
            this.mDrawItem.close();
        } catch (Exception unused2) {
            Log.e("DrawItem", "DrawItem close failied");
        }
        this.mDrawItem = null;
    }

    public void setBmLayer(BmLayer bmLayer) {
        this.f18760f = bmLayer;
    }

    public void setDottedBitmapResource(BmLineStyle bmLineStyle, int i10) {
        String str;
        if (bmLineStyle == null) {
            return;
        }
        int i11 = 2;
        if (i10 == 1) {
            str = "CircleDashTexture.png";
        } else {
            str = i10 == 2 ? "lineDash_Rectangle.png" : "lineDashTexture.png";
            i11 = 1;
        }
        bmLineStyle.m40553b(i11);
        BitmapDescriptor bitmapDescriptorFromAsset = BitmapDescriptorFactory.fromAsset(str);
        if (bitmapDescriptorFromAsset != null) {
            bmLineStyle.m40552a(new BmBitmapResource(bitmapDescriptorFromAsset.getBitmap()));
        }
    }

    public void setDrawItem(BmDrawItem bmDrawItem) {
        this.mDrawItem = bmDrawItem;
    }

    public void setExtraInfo(Bundle bundle) {
        this.f18759e = bundle;
    }

    public void setVisible(boolean z10) {
        BmDrawItem bmDrawItem;
        this.f18758d = z10;
        if (!OverlayUtil.isOverlayUpgrade()) {
            this.listener.mo16699c(this);
        } else {
            if (this.f18760f == null || (bmDrawItem = this.mDrawItem) == null) {
                return;
            }
            bmDrawItem.m40451c(z10 ? 1 : 0);
            this.f18760f.m40484b();
        }
    }

    public void setZIndex(int i10) {
        this.f18757c = i10;
        this.listener.mo16699c(this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public BmDrawItem toDrawItem() {
        BmDrawItem bmDrawItem = this.mDrawItem;
        if (bmDrawItem == null) {
            return null;
        }
        bmDrawItem.setName(getName());
        this.mDrawItem.m40451c(this.f18758d ? 1 : 0);
        this.mDrawItem.m40452d(this.f18757c);
        return this.mDrawItem;
    }

    /* JADX INFO: renamed from: c */
    public static void m16853c(List<LatLng> list, Bundle bundle) {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        for (int i10 = 0; i10 < size; i10++) {
            GeoPoint geoPointLl2mc = CoordUtil.ll2mc(list.get(i10));
            dArr[i10] = geoPointLl2mc.getLongitudeE6();
            dArr2[i10] = geoPointLl2mc.getLatitudeE6();
        }
        bundle.putDoubleArray("x_array", dArr);
        bundle.putDoubleArray("y_array", dArr2);
    }

    /* JADX INFO: renamed from: a */
    public Bundle mo16858a() {
        Bundle bundle = new Bundle();
        bundle.putString("id", this.f18755a);
        bundle.putInt("type", this.type.ordinal());
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public Bundle mo16601a(Bundle bundle) {
        bundle.putString("id", this.f18755a);
        bundle.putInt("type", this.type.ordinal());
        bundle.putInt("visibility", this.f18758d ? 1 : 0);
        bundle.putInt("z_index", this.f18757c);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public static void m16848a(int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i10 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i10 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i10 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i10 >>> 24) / 255.0f);
        bundle.putBundle("m_floorColor", bundle2);
    }

    /* JADX INFO: renamed from: d */
    public static void m16854d(int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i10 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i10 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i10 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i10 >>> 24) / 255.0f);
        bundle.putBundle("color", bundle2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public BmDrawItem mo16859b() {
        BmDrawItem bmDrawItem = this.mDrawItem;
        if (bmDrawItem != null) {
            bmDrawItem.m40451c(this.f18758d ? 1 : 0);
            this.mDrawItem.m40452d(this.f18757c);
        }
        return this.mDrawItem;
    }

    /* JADX INFO: renamed from: b */
    public static void m16850b(int i10, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putFloat("red", ((i10 >> 16) & 255) / 255.0f);
        bundle2.putFloat("green", ((i10 >> 8) & 255) / 255.0f);
        bundle2.putFloat("blue", (i10 & 255) / 255.0f);
        bundle2.putFloat("alpha", (i10 >>> 24) / 255.0f);
        bundle.putBundle("m_center_color", bundle2);
    }
}
