package p789zl;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Geocoder$GeocodeListener;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import bo.InterfaceC2014e;
import co.C2523b;
import co.C2524c;
import com.hjq.permissions.Permission;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.C15504g0;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.C13437h;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p402j1.C14715a;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20228j;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20803r;
import p766yo.AbstractC20875m2;
import p766yo.C20834e1;
import p766yo.C20841f3;
import p766yo.C20852i;
import p766yo.C20876n;
import p766yo.C20881o0;
import p766yo.C20917x0;
import p766yo.InterfaceC20820b2;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: zl.i0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21296i0 {

    /* JADX INFO: renamed from: g */
    public static final a f103125g = new a(null);

    /* JADX INFO: renamed from: h */
    public static volatile C21296i0 f103126h;

    /* JADX INFO: renamed from: a */
    public final Context f103127a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20227i f103128b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC20227i f103129c;

    /* JADX INFO: renamed from: d */
    public LocationListener f103130d;

    /* JADX INFO: renamed from: e */
    public boolean f103131e;

    /* JADX INFO: renamed from: f */
    public InterfaceC20820b2 f103132f;

    /* JADX INFO: renamed from: zl.i0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo86973a(double d10, double d11, String str);

        /* JADX INFO: renamed from: b */
        void mo86974b(String str);
    }

    /* JADX INFO: renamed from: zl.i0$c */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.LocationUtil$getAddressFromLocation$1", m71961f = "LocationUtil.kt", m71962l = {373, 396}, m71963m = "invokeSuspend")
    public static final class c extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public Object f103133h;

        /* JADX INFO: renamed from: i */
        public int f103134i;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ double f103136k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ double f103137l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC16567l<String, C20221e0> f103138m;

        /* JADX INFO: renamed from: zl.i0$c$a */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.LocationUtil$getAddressFromLocation$1$1", m71961f = "LocationUtil.kt", m71962l = {}, m71963m = "invokeSuspend")
        public static final class a extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

            /* JADX INFO: renamed from: h */
            public int f103139h;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC16567l<String, C20221e0> f103140i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f103141j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC16567l<? super String, C20221e0> interfaceC16567l, String str, InterfaceC2014e<? super a> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f103140i = interfaceC16567l;
                this.f103141j = str;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new a(this.f103140i, this.f103141j, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
                return ((a) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                C2524c.m10689f();
                if (this.f103139h != 0) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
                this.f103140i.invoke(this.f103141j);
                return C20221e0.f100007a;
            }
        }

        /* JADX INFO: renamed from: zl.i0$c$b */
        @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.LocationUtil$getAddressFromLocation$1$address$1", m71961f = "LocationUtil.kt", m71962l = {520}, m71963m = "invokeSuspend")
        public static final class b extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super String>, Object> {

            /* JADX INFO: renamed from: h */
            public Object f103142h;

            /* JADX INFO: renamed from: i */
            public double f103143i;

            /* JADX INFO: renamed from: j */
            public double f103144j;

            /* JADX INFO: renamed from: k */
            public int f103145k;

            /* JADX INFO: renamed from: l */
            public int f103146l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ C21296i0 f103147m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ double f103148n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ double f103149o;

            /* JADX INFO: renamed from: zl.i0$c$b$a */
            public static final class a implements Geocoder$GeocodeListener {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C21296i0 f103150a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC20867l<String> f103151b;

                /* JADX WARN: Multi-variable type inference failed */
                public a(C21296i0 c21296i0, InterfaceC20867l<? super String> interfaceC20867l) {
                    this.f103150a = c21296i0;
                    this.f103151b = interfaceC20867l;
                }

                public final void onGeocode(List<Address> list) {
                    String strM99230j;
                    list.getClass();
                    if (list.isEmpty()) {
                        strM99230j = null;
                    } else {
                        C21296i0 c21296i0 = this.f103150a;
                        Address address = list.get(0);
                        address.getClass();
                        strM99230j = c21296i0.m99230j(address);
                    }
                    if (this.f103151b.isActive()) {
                        this.f103151b.resumeWith(C20233o.m95611b(strM99230j));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C21296i0 c21296i0, double d10, double d11, InterfaceC2014e<? super b> interfaceC2014e) {
                super(2, interfaceC2014e);
                this.f103147m = c21296i0;
                this.f103148n = d10;
                this.f103149o = d11;
            }

            @Override // p314eo.AbstractC13430a
            public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
                return new b(this.f103147m, this.f103148n, this.f103149o, interfaceC2014e);
            }

            @Override // no.InterfaceC16571p
            public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super String> interfaceC2014e) {
                return ((b) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
            }

            @Override // p314eo.AbstractC13430a
            public final Object invokeSuspend(Object obj) throws Throwable {
                String strM99230j;
                Object objM10689f = C2524c.m10689f();
                int i10 = this.f103146l;
                if (i10 != 0) {
                    if (i10 != 1) {
                        C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    C20234p.m95621b(obj);
                    return obj;
                }
                C20234p.m95621b(obj);
                C21296i0 c21296i0 = this.f103147m;
                double d10 = this.f103148n;
                double d11 = this.f103149o;
                this.f103142h = c21296i0;
                this.f103143i = d10;
                this.f103144j = d11;
                this.f103145k = 0;
                this.f103146l = 1;
                C20876n c20876n = new C20876n(C2523b.m10686c(this), 1);
                c20876n.m97993G();
                try {
                    if (Build.VERSION.SDK_INT >= 33) {
                        c21296i0.m99233m().getFromLocation(d10, d11, 1, C21298j0.m99244a(new a(c21296i0, c20876n)));
                    } else {
                        List<Address> fromLocation = c21296i0.m99233m().getFromLocation(d10, d11, 1);
                        List<Address> list = fromLocation;
                        if (list == null || list.isEmpty()) {
                            strM99230j = null;
                        } else {
                            Address address = fromLocation.get(0);
                            address.getClass();
                            strM99230j = c21296i0.m99230j(address);
                        }
                        if (c20876n.isActive()) {
                            c20876n.resumeWith(C20233o.m95611b(strM99230j));
                        }
                    }
                } catch (Exception unused) {
                    if (c20876n.isActive()) {
                        c20876n.resumeWith(C20233o.m95611b(null));
                    }
                }
                Object objM97990A = c20876n.m97990A();
                if (objM97990A == C2524c.m10689f()) {
                    C13437h.m71971c(this);
                }
                return objM97990A == objM10689f ? objM10689f : objM97990A;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(double d10, double d11, InterfaceC16567l<? super String, C20221e0> interfaceC16567l, InterfaceC2014e<? super c> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f103136k = d10;
            this.f103137l = d11;
            this.f103138m = interfaceC16567l;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return C21296i0.this.new c(this.f103136k, this.f103137l, this.f103138m, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((c) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
        
            if (p766yo.C20842g.m97842g(r1, r3, r11) == r0) goto L15;
         */
        @Override // p314eo.AbstractC13430a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103134i;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                b bVar = new b(C21296i0.this, this.f103136k, this.f103137l, null);
                this.f103134i = 1;
                obj = C20841f3.m97835e(3000L, bVar, this);
                if (obj != objM10689f) {
                }
                return objM10689f;
            }
            if (i10 == 1) {
                C20234p.m95621b(obj);
            } else {
                if (i10 != 2) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            return C20221e0.f100007a;
            String str = (String) obj;
            AbstractC20875m2 abstractC20875m2M97805c = C20834e1.m97805c();
            a aVar = new a(this.f103138m, str, null);
            this.f103133h = C13441l.m71974a(str);
            this.f103134i = 2;
        }
    }

    /* JADX INFO: renamed from: zl.i0$d */
    public static final class d implements LocationListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15504g0 f103152a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C21296i0 f103153b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ b f103154c;

        public d(C15504g0 c15504g0, C21296i0 c21296i0, b bVar) {
            this.f103152a = c15504g0;
            this.f103153b = c21296i0;
            this.f103154c = bVar;
        }

        /* JADX INFO: renamed from: a */
        public static C20221e0 m99241a(C21296i0 c21296i0, b bVar, Location location, String str) {
            c21296i0.f103131e = false;
            bVar.mo86973a(location.getLatitude(), location.getLongitude(), str);
            return C20221e0.f100007a;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(final Location location) {
            location.getClass();
            C15504g0 c15504g0 = this.f103152a;
            if (c15504g0.f83328a) {
                return;
            }
            c15504g0.f83328a = true;
            this.f103153b.m99239s();
            InterfaceC20820b2 interfaceC20820b2 = this.f103153b.f103132f;
            if (interfaceC20820b2 != null) {
                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
            }
            C21296i0 c21296i0 = this.f103153b;
            double latitude = location.getLatitude();
            double longitude = location.getLongitude();
            final C21296i0 c21296i1 = this.f103153b;
            final b bVar = this.f103154c;
            c21296i0.m99231k(latitude, longitude, new InterfaceC16567l() { // from class: zl.l0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C21296i0.d.m99241a(c21296i1, bVar, location, (String) obj);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
            str.getClass();
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
            str.getClass();
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i10, Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: zl.i0$e */
    @InterfaceC13435f(m71960c = "com.zijun.zrun.core.utils.LocationUtil$getCurrentLocationWithManager$3", m71961f = "LocationUtil.kt", m71962l = {239}, m71963m = "invokeSuspend")
    public static final class e extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {

        /* JADX INFO: renamed from: h */
        public int f103155h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ C15504g0 f103156i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C21296i0 f103157j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ b f103158k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C15504g0 c15504g0, C21296i0 c21296i0, b bVar, InterfaceC2014e<? super e> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.f103156i = c15504g0;
            this.f103157j = c21296i0;
            this.f103158k = bVar;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return new e(this.f103156i, this.f103157j, this.f103158k, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
            return ((e) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM10689f = C2524c.m10689f();
            int i10 = this.f103155h;
            if (i10 == 0) {
                C20234p.m95621b(obj);
                this.f103155h = 1;
                if (C20917x0.m98062a(12000L, this) == objM10689f) {
                    return objM10689f;
                }
            } else {
                if (i10 != 1) {
                    C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                C20234p.m95621b(obj);
            }
            C15504g0 c15504g0 = this.f103156i;
            if (!c15504g0.f83328a) {
                c15504g0.f83328a = true;
                this.f103157j.m99239s();
                this.f103157j.f103131e = false;
                this.f103158k.mo86974b("定位超时");
            }
            return C20221e0.f100007a;
        }
    }

    public C21296i0(Context context) {
        this.f103127a = context;
        this.f103128b = C20228j.m95603a(new InterfaceC16556a() { // from class: zl.f0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C21296i0.m99222b(this.f103109a);
            }
        });
        this.f103129c = C20228j.m95603a(new InterfaceC16556a() { // from class: zl.g0
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C21296i0.m99223c(this.f103112a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static C20221e0 m99221a(C21296i0 c21296i0, b bVar, Location location, String str) {
        c21296i0.f103131e = false;
        bVar.mo86973a(location.getLatitude(), location.getLongitude(), str);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static LocationManager m99222b(C21296i0 c21296i0) {
        Object systemService = c21296i0.f103127a.getSystemService((Class<Object>) LocationManager.class);
        systemService.getClass();
        return (LocationManager) systemService;
    }

    /* JADX INFO: renamed from: c */
    public static Geocoder m99223c(C21296i0 c21296i0) {
        return new Geocoder(c21296i0.f103127a, Locale.getDefault());
    }

    /* JADX INFO: renamed from: j */
    public final String m99230j(Address address) {
        ArrayList arrayList = new ArrayList();
        String adminArea = address.getAdminArea();
        if (adminArea != null) {
            arrayList.add(adminArea);
        }
        String locality = address.getLocality();
        if (locality != null) {
            arrayList.add(locality);
        }
        if (!arrayList.isEmpty()) {
            return C20771a0.m97542h0(arrayList, ", ", null, null, 0, null, null, 62, null);
        }
        String addressLine = address.getAddressLine(0);
        return addressLine == null ? "未知地址" : addressLine;
    }

    /* JADX INFO: renamed from: k */
    public final void m99231k(double d10, double d11, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        C20852i.m97865d(C20881o0.m98017a(C20834e1.m97804b()), null, null, new c(d10, d11, interfaceC16567l, null), 3, null);
    }

    /* JADX INFO: renamed from: l */
    public final void m99232l(final b bVar) {
        bVar.getClass();
        if (!m99235o()) {
            bVar.mo86974b("缺少定位权限");
            return;
        }
        if (this.f103131e) {
            C15836a.f84054a.m80962q("LocationUtil").mo80953a("定位请求已在进行中，忽略重复调用", new Object[0]);
            bVar.mo86974b("定位请求已在进行中");
            return;
        }
        this.f103131e = true;
        final Location locationM99238r = m99238r();
        if (locationM99238r != null) {
            C15836a.f84054a.m80962q("LocationUtil").mo80953a("快路径命中 last-known: lat=" + locationM99238r.getLatitude() + ", lon=" + locationM99238r.getLongitude(), new Object[0]);
            m99231k(locationM99238r.getLatitude(), locationM99238r.getLongitude(), new InterfaceC16567l() { // from class: zl.h0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C21296i0.m99221a(this.f103120a, bVar, locationM99238r, (String) obj);
                }
            });
            return;
        }
        C15504g0 c15504g0 = new C15504g0();
        try {
            ArrayList<String> arrayList = new ArrayList();
            if (m99236p()) {
                arrayList.add("gps");
            }
            if (m99237q()) {
                arrayList.add("network");
            }
            if (arrayList.isEmpty()) {
                this.f103131e = false;
                bVar.mo86974b("没有可用的定位服务");
                return;
            }
            this.f103130d = new d(c15504g0, this, bVar);
            for (String str : arrayList) {
                LocationManager locationManagerM99234n = m99234n();
                LocationListener locationListener = this.f103130d;
                locationListener.getClass();
                locationManagerM99234n.requestLocationUpdates(str, 1000L, 10.0f, locationListener, Looper.getMainLooper());
            }
            this.f103132f = C20852i.m97865d(C20881o0.m98017a(C20834e1.m97805c()), null, null, new e(c15504g0, this, bVar, null), 3, null);
        } catch (SecurityException e10) {
            this.f103131e = false;
            InterfaceC20820b2 interfaceC20820b2 = this.f103132f;
            if (interfaceC20820b2 != null) {
                InterfaceC20820b2.a.m97774a(interfaceC20820b2, null, 1, null);
            }
            bVar.mo86974b("权限异常: " + e10.getMessage());
        } catch (Exception e11) {
            this.f103131e = false;
            InterfaceC20820b2 interfaceC20820b3 = this.f103132f;
            if (interfaceC20820b3 != null) {
                InterfaceC20820b2.a.m97774a(interfaceC20820b3, null, 1, null);
            }
            bVar.mo86974b("定位异常: " + e11.getMessage());
        }
    }

    /* JADX INFO: renamed from: m */
    public final Geocoder m99233m() {
        return (Geocoder) this.f103129c.getValue();
    }

    /* JADX INFO: renamed from: n */
    public final LocationManager m99234n() {
        return (LocationManager) this.f103128b.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m99235o() {
        return C14715a.m76420a(this.f103127a, Permission.ACCESS_FINE_LOCATION) == 0 || C14715a.m76420a(this.f103127a, Permission.ACCESS_COARSE_LOCATION) == 0;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m99236p() {
        return m99234n().isProviderEnabled("gps");
    }

    /* JADX INFO: renamed from: q */
    public final boolean m99237q() {
        return m99234n().isProviderEnabled("network");
    }

    /* JADX INFO: renamed from: r */
    public final Location m99238r() {
        Location location = null;
        if (!m99235o()) {
            return null;
        }
        List<String> listM97728o = C20803r.m97728o("gps", "network", "passive");
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (String str : listM97728o) {
            if (m99234n().isProviderEnabled(str)) {
                try {
                    Location lastKnownLocation = m99234n().getLastKnownLocation(str);
                    if (lastKnownLocation != null && (lastKnownLocation.getLatitude() != 0.0d || lastKnownLocation.getLongitude() != 0.0d)) {
                        if (jCurrentTimeMillis - lastKnownLocation.getTime() <= 600000 && (location == null || lastKnownLocation.getAccuracy() < location.getAccuracy())) {
                            location = lastKnownLocation;
                        }
                    }
                } catch (SecurityException unused) {
                }
            }
        }
        return location;
    }

    /* JADX INFO: renamed from: s */
    public final void m99239s() {
        try {
            LocationListener locationListener = this.f103130d;
            if (locationListener != null) {
                m99234n().removeUpdates(locationListener);
                this.f103130d = null;
            }
        } catch (SecurityException unused) {
        }
    }

    /* JADX INFO: renamed from: zl.i0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C21296i0 m99240a(Context context) {
            C21296i0 c21296i0;
            context.getClass();
            C21296i0 c21296i1 = C21296i0.f103126h;
            if (c21296i1 != null) {
                return c21296i1;
            }
            synchronized (this) {
                c21296i0 = C21296i0.f103126h;
                if (c21296i0 == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    c21296i0 = new C21296i0(applicationContext, null);
                    C21296i0.f103126h = c21296i0;
                }
            }
            return c21296i0;
        }

        public a() {
        }
    }

    public /* synthetic */ C21296i0(Context context, C15509j c15509j) {
        this(context);
    }
}
