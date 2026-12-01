package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.FirstParkingSpace;
import com.baidu.entity.pb.IdssPoint;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4885a {

    /* JADX INFO: renamed from: e */
    public static final a f23207e = new a(null);

    /* JADX INFO: renamed from: a */
    private final ArrayList<C7505c> f23208a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private final ArrayList<GeoPoint> f23209b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    private C7505c f23210c;

    /* JADX INFO: renamed from: d */
    private GeoPoint f23211d;

    /* JADX INFO: renamed from: a */
    public final ArrayList<GeoPoint> m22228a() {
        return this.f23209b;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<C7505c> m22231b() {
        return this.f23208a;
    }

    public String toString() {
        return "DestFirstParkingSpace(linkPointList=" + this.f23208a + ", linkGeoPointList=" + this.f23209b + ", parkingSpacePoint=" + this.f23210c + ", parkingSpaceGeoPoint=" + this.f23211d + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4885a m22232a(FirstParkingSpace firstParkingSpace) {
            if (firstParkingSpace == null) {
                return null;
            }
            C4885a c4885a = new C4885a();
            int linkPointCount = firstParkingSpace.getLinkPointCount();
            for (int i10 = 0; i10 < linkPointCount; i10++) {
                IdssPoint linkPoint = firstParkingSpace.getLinkPoint(i10);
                if (linkPoint != null) {
                    C7505c c7505c = new C7505c(linkPoint.getX(), linkPoint.getY());
                    c4885a.m22231b().add(c7505c);
                    c4885a.m22228a().add(C7286r.m38257a(c7505c));
                }
            }
            IdssPoint parkingSpacePt = firstParkingSpace.getParkingSpacePt();
            if (parkingSpacePt != null) {
                C7505c c7505c2 = new C7505c(parkingSpacePt.getX(), parkingSpacePt.getY());
                c4885a.m22230a(c7505c2);
                c4885a.m22229a(C7286r.m38257a(c7505c2));
            }
            return c4885a;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22230a(C7505c c7505c) {
        this.f23210c = c7505c;
    }

    /* JADX INFO: renamed from: a */
    public final void m22229a(GeoPoint geoPoint) {
        this.f23211d = geoPoint;
    }
}
