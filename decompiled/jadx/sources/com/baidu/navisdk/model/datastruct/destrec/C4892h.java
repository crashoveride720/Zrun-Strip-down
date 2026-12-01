package com.baidu.navisdk.model.datastruct.destrec;

import com.baidu.entity.pb.RecParkingSpace;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.google.protobuf.micro.ByteStringMicro;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C4892h {

    /* JADX INFO: renamed from: g */
    public static final a f23255g = new a(null);

    /* JADX INFO: renamed from: a */
    private String f23256a;

    /* JADX INFO: renamed from: b */
    private String f23257b;

    /* JADX INFO: renamed from: c */
    private String f23258c;

    /* JADX INFO: renamed from: d */
    private C7505c f23259d;

    /* JADX INFO: renamed from: e */
    private GeoPoint f23260e;

    /* JADX INFO: renamed from: f */
    private String f23261f;

    /* JADX INFO: renamed from: a */
    public final String m22296a() {
        return this.f23258c;
    }

    /* JADX INFO: renamed from: b */
    public final void m22301b(String str) {
        this.f23256a = str;
    }

    /* JADX INFO: renamed from: c */
    public final String m22302c() {
        return this.f23256a;
    }

    /* JADX INFO: renamed from: d */
    public final void m22305d(String str) {
        this.f23257b = str;
    }

    /* JADX INFO: renamed from: e */
    public final C7505c m22306e() {
        return this.f23259d;
    }

    /* JADX INFO: renamed from: f */
    public final String m22307f() {
        return this.f23257b;
    }

    public String toString() {
        return "DestRecParkingSpace(name=" + this.f23256a + ", uid=" + this.f23257b + ", bid=" + this.f23258c + ", point=" + this.f23259d + ", geoPoint=" + this.f23260e + ')';
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.model.datastruct.destrec.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4892h m22308a(RecParkingSpace recParkingSpace, String str) {
            if (recParkingSpace == null) {
                return null;
            }
            C4892h c4892h = new C4892h();
            ByteStringMicro name = recParkingSpace.getName();
            c4892h.m22301b(name != null ? name.toStringUtf8() : null);
            ByteStringMicro uid = recParkingSpace.getUid();
            c4892h.m22305d(uid != null ? uid.toStringUtf8() : null);
            ByteStringMicro bid = recParkingSpace.getBid();
            c4892h.m22299a(bid != null ? bid.toStringUtf8() : null);
            c4892h.m22298a(new C7505c(recParkingSpace.getX(), recParkingSpace.getY()));
            c4892h.m22297a(C7286r.m38257a(c4892h.m22306e()));
            c4892h.m22303c(str);
            return c4892h;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m22299a(String str) {
        this.f23258c = str;
    }

    /* JADX INFO: renamed from: b */
    public final GeoPoint m22300b() {
        return this.f23260e;
    }

    /* JADX INFO: renamed from: c */
    public final void m22303c(String str) {
        this.f23261f = str;
    }

    /* JADX INFO: renamed from: d */
    public final String m22304d() {
        return this.f23261f;
    }

    /* JADX INFO: renamed from: a */
    public final void m22298a(C7505c c7505c) {
        this.f23259d = c7505c;
    }

    /* JADX INFO: renamed from: a */
    public final void m22297a(GeoPoint geoPoint) {
        this.f23260e = geoPoint;
    }
}
