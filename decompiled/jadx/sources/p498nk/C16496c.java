package p498nk;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.baidu.mapapi.map.BaiduMap;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.map.BitmapDescriptorFactory;
import com.baidu.mapapi.map.LogoPosition;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.MapStatusUpdateFactory;
import com.baidu.mapapi.map.MapView;
import com.baidu.mapapi.map.MarkerOptions;
import com.baidu.mapapi.map.MyLocationConfiguration;
import com.baidu.mapapi.map.MyLocationData;
import com.baidu.mapapi.map.Overlay;
import com.baidu.mapapi.map.PolylineOptions;
import com.baidu.mapapi.map.UiSettings;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapapi.utils.CoordinateConverter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p467lq.C15836a;
import p610rk.C18163l;
import p610rk.InterfaceC18155d;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20804s;

/* JADX INFO: renamed from: nk.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C16496c implements InterfaceC18155d {

    /* JADX INFO: renamed from: o */
    public static final a f86008o = new a(null);

    /* JADX INFO: renamed from: p */
    public static final CoordinateConverter.CoordType f86009p = CoordinateConverter.CoordType.GPS;

    /* JADX INFO: renamed from: a */
    public MapView f86010a;

    /* JADX INFO: renamed from: b */
    public BaiduMap f86011b;

    /* JADX INFO: renamed from: d */
    public boolean f86013d;

    /* JADX INFO: renamed from: e */
    public boolean f86014e;

    /* JADX INFO: renamed from: f */
    public boolean f86015f;

    /* JADX INFO: renamed from: h */
    public C18163l f86017h;

    /* JADX INFO: renamed from: j */
    public LatLng f86019j;

    /* JADX INFO: renamed from: k */
    public Overlay f86020k;

    /* JADX INFO: renamed from: l */
    public List<LatLng> f86021l;

    /* JADX INFO: renamed from: c */
    public int f86012c = -34235;

    /* JADX INFO: renamed from: g */
    public final ArrayList<C18163l> f86016g = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    public final ArrayList<LatLng> f86018i = new ArrayList<>();

    /* JADX INFO: renamed from: m */
    public final InterfaceC20227i f86022m = C20228j.m95603a(new InterfaceC16556a() { // from class: nk.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C16496c.m82876j(this.f86006a);
        }
    });

    /* JADX INFO: renamed from: n */
    public final InterfaceC20227i f86023n = C20228j.m95603a(new InterfaceC16556a() { // from class: nk.b
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C16496c.m82877k(this.f86007a);
        }
    });

    /* JADX INFO: renamed from: j */
    public static BitmapDescriptor m82876j(C16496c c16496c) {
        return BitmapDescriptorFactory.fromBitmap(c16496c.m82892q("起", -16139513));
    }

    /* JADX INFO: renamed from: k */
    public static BitmapDescriptor m82877k(C16496c c16496c) {
        return BitmapDescriptorFactory.fromBitmap(c16496c.m82892q("终", -707777));
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: a */
    public void mo82881a(ViewGroup viewGroup, int i10) {
        viewGroup.getClass();
        this.f86012c = i10;
        try {
            MapView mapView = new MapView(viewGroup.getContext());
            viewGroup.addView(mapView, -1, -1);
            this.f86010a = mapView;
            mapView.setLogoPosition(LogoPosition.logoPostionleftBottom);
            BaiduMap map = mapView.getMap();
            map.setMyLocationEnabled(true);
            map.setMyLocationConfiguration(new MyLocationConfiguration(MyLocationConfiguration.LocationMode.NORMAL, true, null));
            map.getUiSettings().setCompassEnabled(false);
            map.getUiSettings().setZoomGesturesEnabled(true);
            map.setOnMapStatusChangeListener(new b());
            this.f86011b = map;
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("BaiduSportMap").mo80955c(e10, "attach 百度地图失败", new Object[0]);
        }
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: b */
    public void mo82882b(List<C18163l> list) {
        list.getClass();
        this.f86021l = list.isEmpty() ? null : m82893r(list);
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap == null) {
            return;
        }
        baiduMap.clear();
        this.f86020k = null;
        m82894s(baiduMap);
        if (this.f86016g.size() >= 2) {
            PolylineOptions polylineOptions = new PolylineOptions();
            ArrayList<C18163l> arrayList = this.f86016g;
            ArrayList arrayList2 = new ArrayList(C20804s.m97735v(arrayList, 10));
            for (C18163l c18163l : arrayList) {
                arrayList2.add(new LatLng(c18163l.m88476a(), c18163l.m88477b()));
            }
            baiduMap.addOverlay(polylineOptions.points(arrayList2).color(this.f86012c).width(10));
            m82891p(this.f86016g);
        }
        C18163l c18163l2 = (C18163l) C20771a0.m97545k0(this.f86016g);
        if (c18163l2 != null) {
            this.f86017h = c18163l2;
            this.f86019j = new LatLng(c18163l2.m88476a(), c18163l2.m88477b());
            this.f86018i.clear();
        }
        List<LatLng> list2 = this.f86021l;
        if (list2 != null) {
            List<LatLng> list3 = list2.isEmpty() ? null : list2;
            if (list3 != null) {
                this.f86015f = true;
                baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom((LatLng) C20771a0.m97532X(list3), 19.0f));
            }
        }
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: c */
    public void mo82883c(C18163l c18163l) {
        c18163l.getClass();
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap == null) {
            return;
        }
        baiduMap.setMyLocationData(new MyLocationData.Builder().latitude(c18163l.m88476a()).longitude(c18163l.m88477b()).build());
        if (this.f86021l != null) {
            return;
        }
        if (this.f86013d && this.f86014e) {
            return;
        }
        this.f86013d = true;
        this.f86015f = true;
        baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(new LatLng(c18163l.m88476a(), c18163l.m88477b()), 19.0f));
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: d */
    public void mo82884d(List<C18163l> list) {
        list.getClass();
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap == null || list.isEmpty()) {
            return;
        }
        this.f86016g.clear();
        this.f86016g.addAll(list);
        this.f86017h = (C18163l) C20771a0.m97544j0(list);
        this.f86019j = new LatLng(((C18163l) C20771a0.m97544j0(list)).m88476a(), ((C18163l) C20771a0.m97544j0(list)).m88477b());
        this.f86018i.clear();
        if (list.size() >= 2) {
            baiduMap.clear();
            this.f86020k = null;
            m82894s(baiduMap);
            PolylineOptions polylineOptions = new PolylineOptions();
            List<C18163l> list2 = list;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
            for (C18163l c18163l : list2) {
                arrayList.add(new LatLng(c18163l.m88476a(), c18163l.m88477b()));
            }
            baiduMap.addOverlay(polylineOptions.points(arrayList).color(this.f86012c).width(10));
            m82891p(list);
        }
        mo82883c((C18163l) C20771a0.m97544j0(list));
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: e */
    public void mo82885e(C18163l c18163l) {
        c18163l.getClass();
        LatLng latLngConvert = new CoordinateConverter().from(f86009p).coord(new LatLng(c18163l.m88476a(), c18163l.m88477b())).convert();
        C15836a.f84054a.m80962q("BaiduSportMap").mo80953a("锚定蓝点到参考轨迹起点 wgs=(%f,%f) -> bd=(%f,%f)", Double.valueOf(c18163l.m88476a()), Double.valueOf(c18163l.m88477b()), Double.valueOf(latLngConvert.latitude), Double.valueOf(latLngConvert.longitude));
        mo82883c(new C18163l(latLngConvert.latitude, latLngConvert.longitude, c18163l.m88478c()));
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: f */
    public void mo82886f(C18163l c18163l) {
        c18163l.getClass();
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap == null) {
            return;
        }
        LatLng latLng = new LatLng(c18163l.m88476a(), c18163l.m88477b());
        C18163l c18163l2 = this.f86017h;
        this.f86017h = c18163l;
        this.f86016g.add(c18163l);
        if (c18163l2 == null) {
            this.f86019j = latLng;
            return;
        }
        if (this.f86019j == null) {
            this.f86019j = new LatLng(c18163l2.m88476a(), c18163l2.m88477b());
        }
        this.f86018i.add(latLng);
        if (this.f86018i.size() >= 10) {
            m82895t(baiduMap);
        } else {
            m82898w(baiduMap);
        }
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: g */
    public void mo82887g(boolean z10) {
        UiSettings uiSettings;
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap != null && (uiSettings = baiduMap.getUiSettings()) != null) {
            uiSettings.setScrollGesturesEnabled(!z10);
            uiSettings.setZoomGesturesEnabled(!z10);
            uiSettings.setRotateGesturesEnabled(!z10);
            uiSettings.setOverlookingGesturesEnabled(!z10);
        }
        MapView mapView = this.f86010a;
        if (mapView != null) {
            mapView.showZoomControls(!z10);
        }
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: h */
    public void mo82888h() {
        MyLocationData locationData;
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap == null || (locationData = baiduMap.getLocationData()) == null) {
            return;
        }
        this.f86014e = false;
        this.f86015f = true;
        baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(new LatLng(locationData.latitude, locationData.longitude), 19.0f));
    }

    @Override // p610rk.InterfaceC18155d
    /* JADX INFO: renamed from: i */
    public void mo82889i(List<C18163l> list) {
        list.getClass();
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap == null) {
            return;
        }
        baiduMap.clear();
        this.f86014e = true;
        if (list.isEmpty()) {
            return;
        }
        if (list.size() >= 2) {
            PolylineOptions polylineOptions = new PolylineOptions();
            List<C18163l> list2 = list;
            ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
            for (C18163l c18163l : list2) {
                arrayList.add(new LatLng(c18163l.m88476a(), c18163l.m88477b()));
            }
            baiduMap.addOverlay(polylineOptions.points(arrayList).color(this.f86012c).width(10));
        }
        m82891p(list);
        m82890o(list);
        this.f86015f = true;
        try {
            LatLngBounds.Builder builder = new LatLngBounds.Builder();
            for (C18163l c18163l2 : list) {
                builder.include(new LatLng(c18163l2.m88476a(), c18163l2.m88477b()));
            }
            baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngBounds(builder.build(), 80, 80, 80, 80));
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("BaiduSportMap").mo80960o(e10, "轨迹范围适配失败，退化为单点定位", new Object[0]);
            C18163l c18163l3 = (C18163l) C20771a0.m97532X(list);
            baiduMap.animateMapStatus(MapStatusUpdateFactory.newLatLngZoom(new LatLng(c18163l3.m88476a(), c18163l3.m88477b()), 19.0f));
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m82890o(List<C18163l> list) {
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap != null && list.size() >= 2) {
            C18163l c18163l = (C18163l) C20771a0.m97544j0(list);
            baiduMap.addOverlay(new MarkerOptions().position(new LatLng(c18163l.m88476a(), c18163l.m88477b())).icon(m82896u()).anchor(0.5f, 0.5f).zIndex(5));
        }
    }

    @Override // p610rk.InterfaceC18155d
    public void onDestroy() {
        try {
            BaiduMap baiduMap = this.f86011b;
            if (baiduMap != null) {
                baiduMap.setMyLocationEnabled(false);
            }
            MapView mapView = this.f86010a;
            if (mapView != null) {
                mapView.onDestroy();
            }
        } catch (Exception e10) {
            C15836a.f84054a.m80962q("BaiduSportMap").mo80955c(e10, "销毁百度地图异常", new Object[0]);
        }
        this.f86010a = null;
        this.f86011b = null;
    }

    @Override // p610rk.InterfaceC18155d
    public void onPause() {
        MapView mapView = this.f86010a;
        if (mapView != null) {
            mapView.onPause();
        }
    }

    @Override // p610rk.InterfaceC18155d
    public void onResume() {
        MapView mapView = this.f86010a;
        if (mapView != null) {
            mapView.onResume();
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m82891p(List<C18163l> list) {
        C18163l c18163l;
        BaiduMap baiduMap = this.f86011b;
        if (baiduMap == null || (c18163l = (C18163l) C20771a0.m97534Z(list)) == null) {
            return;
        }
        baiduMap.addOverlay(new MarkerOptions().position(new LatLng(c18163l.m88476a(), c18163l.m88477b())).icon(m82897v()).anchor(0.5f, 0.5f).zIndex(5));
    }

    /* JADX INFO: renamed from: q */
    public final Bitmap m82892q(String str, int i10) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(72, 72, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f10 = 72 / 2.0f;
        Paint paint = new Paint(1);
        paint.setColor(-1);
        C20221e0 c20221e0 = C20221e0.f100007a;
        canvas.drawCircle(f10, f10, f10 - 2.0f, paint);
        Paint paint2 = new Paint(1);
        paint2.setColor(i10);
        canvas.drawCircle(f10, f10, f10 - 8.0f, paint2);
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        paint3.setTextSize(34.0f);
        paint3.setTextAlign(Paint.Align.CENTER);
        paint3.setFakeBoldText(true);
        canvas.drawText(str, f10, f10 - ((paint3.descent() + paint3.ascent()) / 2), paint3);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: r */
    public final List<LatLng> m82893r(List<C18163l> list) {
        CoordinateConverter coordinateConverterFrom = new CoordinateConverter().from(f86009p);
        List<C18163l> list2 = list;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list2, 10));
        for (C18163l c18163l : list2) {
            arrayList.add(coordinateConverterFrom.coord(new LatLng(c18163l.m88476a(), c18163l.m88477b())).convert());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public final void m82894s(BaiduMap baiduMap) {
        List<LatLng> list = this.f86021l;
        if (list != null && list.size() >= 2) {
            baiduMap.addOverlay(new PolylineOptions().points(list).color(-6543440).width(8).dottedLine(true));
            baiduMap.addOverlay(new MarkerOptions().position((LatLng) C20771a0.m97532X(list)).icon(m82897v()).anchor(0.5f, 0.5f).zIndex(5));
            baiduMap.addOverlay(new MarkerOptions().position((LatLng) C20771a0.m97544j0(list)).icon(m82896u()).anchor(0.5f, 0.5f).zIndex(5));
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m82895t(BaiduMap baiduMap) {
        LatLng latLng = this.f86019j;
        if (latLng == null || this.f86018i.isEmpty()) {
            return;
        }
        Overlay overlay = this.f86020k;
        if (overlay != null) {
            overlay.remove();
        }
        this.f86020k = null;
        ArrayList arrayList = new ArrayList(this.f86018i.size() + 1);
        arrayList.add(latLng);
        arrayList.addAll(this.f86018i);
        baiduMap.addOverlay(new PolylineOptions().points(arrayList).color(this.f86012c).width(10));
        this.f86019j = (LatLng) C20771a0.m97544j0(this.f86018i);
        this.f86018i.clear();
    }

    /* JADX INFO: renamed from: u */
    public final BitmapDescriptor m82896u() {
        Object value = this.f86023n.getValue();
        value.getClass();
        return (BitmapDescriptor) value;
    }

    /* JADX INFO: renamed from: v */
    public final BitmapDescriptor m82897v() {
        Object value = this.f86022m.getValue();
        value.getClass();
        return (BitmapDescriptor) value;
    }

    /* JADX INFO: renamed from: w */
    public final void m82898w(BaiduMap baiduMap) {
        LatLng latLng = this.f86019j;
        if (latLng == null || this.f86018i.isEmpty()) {
            return;
        }
        Overlay overlay = this.f86020k;
        if (overlay != null) {
            overlay.remove();
        }
        ArrayList arrayList = new ArrayList(this.f86018i.size() + 1);
        arrayList.add(latLng);
        arrayList.addAll(this.f86018i);
        this.f86020k = baiduMap.addOverlay(new PolylineOptions().points(arrayList).color(this.f86012c).width(10));
    }

    /* JADX INFO: renamed from: nk.c$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: nk.c$b */
    public static final class b implements BaiduMap.OnMapStatusChangeListener {
        public b() {
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
        public void onMapStatusChange(MapStatus mapStatus) {
            mapStatus.getClass();
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
        public void onMapStatusChangeFinish(MapStatus mapStatus) {
            mapStatus.getClass();
            C16496c.this.f86015f = false;
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
        public void onMapStatusChangeStart(MapStatus mapStatus) {
            mapStatus.getClass();
            if (C16496c.this.f86015f) {
                return;
            }
            C16496c.this.f86014e = true;
        }

        @Override // com.baidu.mapapi.map.BaiduMap.OnMapStatusChangeListener
        public void onMapStatusChangeStart(MapStatus mapStatus, int i10) {
            mapStatus.getClass();
            if (C16496c.this.f86015f) {
                return;
            }
            C16496c.this.f86014e = true;
        }
    }
}
