package com.baidu.navisdk.model.datastruct;

import android.text.TextUtils;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.m */
/* JADX INFO: loaded from: classes2.dex */
public class C4907m {

    /* JADX INFO: renamed from: a */
    public int f23376a;

    /* JADX INFO: renamed from: b */
    public boolean f23377b;

    /* JADX INFO: renamed from: c */
    public b f23378c = new b();

    /* JADX INFO: renamed from: d */
    public a f23379d = new a();

    /* JADX INFO: renamed from: e */
    public c f23380e = new c();

    /* JADX INFO: renamed from: f */
    public d f23381f = new d();

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.m$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public String f23386a;

        /* JADX INFO: renamed from: b */
        public int f23387b;

        /* JADX INFO: renamed from: c */
        public String f23388c;

        /* JADX INFO: renamed from: d */
        public C7505c f23389d;

        /* JADX INFO: renamed from: e */
        public GeoPoint f23390e;

        /* JADX INFO: renamed from: f */
        public int f23391f = 0;

        /* JADX INFO: renamed from: g */
        public long f23392g;

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public b m99646clone() {
            b bVar = new b();
            bVar.f23386a = this.f23386a;
            bVar.f23387b = this.f23387b;
            bVar.f23388c = this.f23388c;
            C7505c c7505c = this.f23389d;
            bVar.f23389d = c7505c == null ? null : new C7505c(c7505c);
            bVar.f23390e = this.f23390e != null ? new GeoPoint(this.f23390e) : null;
            bVar.f23391f = this.f23391f;
            bVar.f23392g = this.f23392g;
            return bVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f23387b != bVar.f23387b || this.f23391f != bVar.f23391f || this.f23392g != bVar.f23392g) {
                    return false;
                }
                String str = this.f23386a;
                String str2 = bVar.f23386a;
                if (str == null ? str2 != null : !str.equals(str2)) {
                    return false;
                }
                String str3 = this.f23388c;
                String str4 = bVar.f23388c;
                if (str3 == null ? str4 != null : !str3.equals(str4)) {
                    return false;
                }
                C7505c c7505c = this.f23389d;
                C7505c c7505c2 = bVar.f23389d;
                if (c7505c == null ? c7505c2 != null : !c7505c.equals(c7505c2)) {
                    return false;
                }
                GeoPoint geoPoint = this.f23390e;
                GeoPoint geoPoint2 = bVar.f23390e;
                if (geoPoint != null) {
                    return geoPoint.equals(geoPoint2);
                }
                if (geoPoint2 == null) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            String str = this.f23386a;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f23388c;
            int iHashCode2 = (((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f23387b) * 31;
            C7505c c7505c = this.f23389d;
            int iHashCode3 = (iHashCode2 + (c7505c != null ? c7505c.hashCode() : 0)) * 31;
            GeoPoint geoPoint = this.f23390e;
            int iHashCode4 = (((iHashCode3 + (geoPoint != null ? geoPoint.hashCode() : 0)) * 31) + this.f23391f) * 31;
            long j10 = this.f23392g;
            return iHashCode4 + ((int) (j10 ^ (j10 >>> 32)));
        }

        public String toString() {
            return "LocationInfo{cityName='" + this.f23386a + ", cityRoadName='" + this.f23388c + ", cityId=" + this.f23387b + ", point=" + this.f23389d + ", geoPoint=" + this.f23390e + ", priority=" + this.f23391f + ", arriveTime=" + this.f23392g + '}';
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.m$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public String f23400a;

        /* JADX INFO: renamed from: b */
        public String f23401b;

        /* JADX INFO: renamed from: c */
        public String f23402c;

        /* JADX INFO: renamed from: d */
        public String f23403d;

        /* JADX INFO: renamed from: e */
        public boolean f23404e;

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public d m99648clone() {
            d dVar = new d();
            dVar.f23400a = this.f23400a;
            dVar.f23401b = this.f23401b;
            dVar.f23402c = this.f23402c;
            dVar.f23403d = this.f23403d;
            dVar.f23404e = this.f23404e;
            return dVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f23404e != dVar.f23404e) {
                    return false;
                }
                String str = this.f23400a;
                String str2 = dVar.f23400a;
                if (str == null ? str2 != null : !str.equals(str2)) {
                    return false;
                }
                String str3 = this.f23401b;
                String str4 = dVar.f23401b;
                if (str3 == null ? str4 != null : !str3.equals(str4)) {
                    return false;
                }
                String str5 = this.f23402c;
                String str6 = dVar.f23402c;
                if (str5 == null ? str6 != null : !str5.equals(str6)) {
                    return false;
                }
                String str7 = this.f23403d;
                String str8 = dVar.f23403d;
                if (str7 != null) {
                    return str7.equals(str8);
                }
                if (str8 == null) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return "WeatherInfo{climate='" + this.f23400a + ", temperature='" + this.f23401b + ", dayIconUrl='" + this.f23402c + ", nightIconUrl='" + this.f23403d + ", isCritical='" + this.f23404e + '}';
        }
    }

    /* JADX INFO: renamed from: a */
    public int m22383a() {
        a aVar = this.f23379d;
        if (aVar == null) {
            return -1;
        }
        return aVar.f23382a;
    }

    /* JADX INFO: renamed from: b */
    public void m22386b(int i10) {
        a aVar = this.f23379d;
        if (aVar != null) {
            aVar.f23385d = i10;
            aVar.m22393a();
        }
    }

    /* JADX INFO: renamed from: c */
    public String m22387c() {
        a aVar = this.f23379d;
        return aVar == null ? "" : aVar.f23383b;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public C4907m m99644clone() {
        C4907m c4907m = new C4907m();
        c4907m.f23376a = this.f23376a;
        b bVar = this.f23378c;
        c4907m.f23378c = bVar == null ? null : bVar.m99646clone();
        a aVar = this.f23379d;
        c4907m.f23379d = aVar == null ? null : aVar.m99645clone();
        c cVar = this.f23380e;
        c4907m.f23380e = cVar == null ? null : cVar.m99647clone();
        d dVar = this.f23381f;
        c4907m.f23381f = dVar != null ? dVar.m99648clone() : null;
        return c4907m;
    }

    /* JADX INFO: renamed from: d */
    public String m22388d() {
        a aVar = this.f23379d;
        return aVar == null ? "" : aVar.f23384c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m22389e() {
        return m22390f() || m22391g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4907m.class == obj.getClass()) {
            C4907m c4907m = (C4907m) obj;
            if (this.f23376a != c4907m.f23376a) {
                return false;
            }
            d dVar = this.f23381f;
            d dVar2 = c4907m.f23381f;
            if (dVar == null ? dVar2 != null : !dVar.equals(dVar2)) {
                return false;
            }
            b bVar = this.f23378c;
            b bVar2 = c4907m.f23378c;
            if (bVar == null ? bVar2 != null : !bVar.equals(bVar2)) {
                return false;
            }
            a aVar = this.f23379d;
            a aVar2 = c4907m.f23379d;
            if (aVar == null ? aVar2 != null : !aVar.equals(aVar2)) {
                return false;
            }
            c cVar = this.f23380e;
            c cVar2 = c4907m.f23380e;
            if (cVar != null) {
                return cVar.equals(cVar2);
            }
            if (cVar2 == null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m22390f() {
        c cVar = this.f23380e;
        return cVar != null && cVar.f23395c >= 4;
    }

    /* JADX INFO: renamed from: g */
    public boolean m22391g() {
        d dVar = this.f23381f;
        return dVar != null && dVar.f23404e;
    }

    /* JADX INFO: renamed from: h */
    public boolean m22392h() {
        c cVar = this.f23380e;
        if (cVar == null || cVar.f23395c < 4) {
            return false;
        }
        return (TextUtils.isEmpty(cVar.f23396d) && TextUtils.isEmpty(this.f23380e.f23397e)) ? false : true;
    }

    public int hashCode() {
        int i10 = this.f23376a * 31;
        d dVar = this.f23381f;
        int iHashCode = (i10 + (dVar != null ? dVar.hashCode() : 0)) * 31;
        b bVar = this.f23378c;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        a aVar = this.f23379d;
        int iHashCode3 = (iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31;
        c cVar = this.f23380e;
        return iHashCode3 + (cVar != null ? cVar.hashCode() : 0);
    }

    public String toString() {
        return "MeteorInfo{type=" + this.f23376a + ", isCityToPavement=" + this.f23377b + ", locationInfo=" + this.f23378c + ", distanceInfo=" + this.f23379d + ", pavementUgcInfo=" + this.f23380e + ",  weatherInfo=" + this.f23381f + "}";
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.m$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public long f23393a;

        /* JADX INFO: renamed from: b */
        public String f23394b;

        /* JADX INFO: renamed from: c */
        public int f23395c;

        /* JADX INFO: renamed from: d */
        public String f23396d;

        /* JADX INFO: renamed from: e */
        public String f23397e;

        /* JADX INFO: renamed from: f */
        public int f23398f;

        /* JADX INFO: renamed from: g */
        public boolean f23399g;

        public c(int i10, String str, String str2) {
            this.f23395c = i10;
            this.f23396d = str;
            this.f23397e = str2;
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public c m99647clone() {
            c cVar = new c();
            cVar.f23393a = this.f23393a;
            cVar.f23394b = this.f23394b;
            cVar.f23395c = this.f23395c;
            cVar.f23396d = this.f23396d;
            cVar.f23397e = this.f23397e;
            cVar.f23398f = this.f23398f;
            cVar.f23399g = this.f23399g;
            return cVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.f23393a != cVar.f23393a || this.f23395c != cVar.f23395c || this.f23398f != cVar.f23398f || this.f23399g != cVar.f23399g) {
                    return false;
                }
                String str = this.f23394b;
                String str2 = cVar.f23394b;
                if (str == null ? str2 != null : !str.equals(str2)) {
                    return false;
                }
                String str3 = this.f23397e;
                String str4 = cVar.f23397e;
                if (str3 == null ? str4 != null : !str3.equals(str4)) {
                    return false;
                }
                String str5 = this.f23396d;
                String str6 = cVar.f23396d;
                if (str5 != null) {
                    return str5.equals(str6);
                }
                if (str6 == null) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return "PavementUgcInfo{id=" + this.f23393a + ", roadName='" + this.f23394b + ", description='" + this.f23396d + ", visDescription='" + this.f23397e + ", severityType=" + this.f23395c + ", eventType=" + this.f23398f + ", isUsePavementIcon='" + this.f23399g + '}';
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22384a(int i10) {
        a aVar = this.f23379d;
        if (aVar != null) {
            aVar.m22394a(i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public int m22385b() {
        a aVar = this.f23379d;
        if (aVar == null) {
            return -1;
        }
        return aVar.f23385d;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.m$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f23382a;

        /* JADX INFO: renamed from: b */
        public String f23383b;

        /* JADX INFO: renamed from: c */
        public String f23384c;

        /* JADX INFO: renamed from: d */
        public int f23385d;

        /* JADX INFO: renamed from: a */
        public void m22393a() {
            StringBuilder sb2 = new StringBuilder();
            this.f23384c = C7283p0.m38212a(this.f23385d, sb2);
            if (sb2.length() > 1 && sb2.charAt(sb2.length() - 1) == '0' && sb2.charAt(sb2.length() - 2) == '.') {
                this.f23383b = sb2.substring(0, sb2.length() - 2);
            } else {
                this.f23383b = sb2.toString();
            }
        }

        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public a m99645clone() {
            a aVar = new a();
            aVar.f23382a = this.f23382a;
            aVar.f23383b = this.f23383b;
            aVar.f23384c = this.f23384c;
            aVar.f23385d = this.f23385d;
            return aVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && a.class == obj.getClass() && this.f23382a == ((a) obj).f23382a;
        }

        public int hashCode() {
            return this.f23382a;
        }

        public String toString() {
            return "DistanceInfo{distance=" + this.f23382a + ", remainDistStr='" + this.f23383b + ", remainDistUnit='" + this.f23384c + ", remainDist=" + this.f23385d + '}';
        }

        /* JADX INFO: renamed from: a */
        public void m22394a(int i10) {
            this.f23385d = this.f23382a - i10;
            m22393a();
        }
    }
}
