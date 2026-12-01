package p614rp;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.C15509j;
import kotlin.reflect.InterfaceC15538d;
import p765yn.C20771a0;
import p765yn.C20795m0;

/* JADX INFO: renamed from: rp.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C18247r {

    /* JADX INFO: renamed from: a */
    public final boolean f93380a;

    /* JADX INFO: renamed from: b */
    public final boolean f93381b;

    /* JADX INFO: renamed from: c */
    public final C18238m0 f93382c;

    /* JADX INFO: renamed from: d */
    public final Long f93383d;

    /* JADX INFO: renamed from: e */
    public final Long f93384e;

    /* JADX INFO: renamed from: f */
    public final Long f93385f;

    /* JADX INFO: renamed from: g */
    public final Long f93386g;

    /* JADX INFO: renamed from: h */
    public final Map<InterfaceC15538d<?>, Object> f93387h;

    public /* synthetic */ C18247r(boolean z10, boolean z11, C18238m0 c18238m0, Long l10, Long l11, Long l12, Long l13, Map map, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : c18238m0, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : l11, (i10 & 32) != 0 ? null : l12, (i10 & 64) != 0 ? null : l13, (i10 & 128) != 0 ? C20795m0.m97642h() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C18247r m88766b(C18247r c18247r, boolean z10, boolean z11, C18238m0 c18238m0, Long l10, Long l11, Long l12, Long l13, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = c18247r.f93380a;
        }
        if ((i10 & 2) != 0) {
            z11 = c18247r.f93381b;
        }
        if ((i10 & 4) != 0) {
            c18238m0 = c18247r.f93382c;
        }
        if ((i10 & 8) != 0) {
            l10 = c18247r.f93383d;
        }
        if ((i10 & 16) != 0) {
            l11 = c18247r.f93384e;
        }
        if ((i10 & 32) != 0) {
            l12 = c18247r.f93385f;
        }
        if ((i10 & 64) != 0) {
            l13 = c18247r.f93386g;
        }
        if ((i10 & 128) != 0) {
            map = c18247r.f93387h;
        }
        Long l14 = l13;
        Map map2 = map;
        Long l15 = l11;
        Long l16 = l12;
        return c18247r.m88767a(z10, z11, c18238m0, l10, l15, l16, l14, map2);
    }

    /* JADX INFO: renamed from: a */
    public final C18247r m88767a(boolean z10, boolean z11, C18238m0 c18238m0, Long l10, Long l11, Long l12, Long l13, Map<InterfaceC15538d<?>, ? extends Object> map) {
        map.getClass();
        return new C18247r(z10, z11, c18238m0, l10, l11, l12, l13, map);
    }

    /* JADX INFO: renamed from: c */
    public final Long m88768c() {
        return this.f93385f;
    }

    /* JADX INFO: renamed from: d */
    public final Long m88769d() {
        return this.f93383d;
    }

    /* JADX INFO: renamed from: e */
    public final C18238m0 m88770e() {
        return this.f93382c;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m88771f() {
        return this.f93381b;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f93380a) {
            arrayList.add("isRegularFile");
        }
        if (this.f93381b) {
            arrayList.add("isDirectory");
        }
        if (this.f93383d != null) {
            arrayList.add("byteCount=" + this.f93383d);
        }
        if (this.f93384e != null) {
            arrayList.add("createdAt=" + this.f93384e);
        }
        if (this.f93385f != null) {
            arrayList.add("lastModifiedAt=" + this.f93385f);
        }
        if (this.f93386g != null) {
            arrayList.add("lastAccessedAt=" + this.f93386g);
        }
        if (!this.f93387h.isEmpty()) {
            arrayList.add("extras=" + this.f93387h);
        }
        return C20771a0.m97542h0(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public C18247r(boolean z10, boolean z11, C18238m0 c18238m0, Long l10, Long l11, Long l12, Long l13, Map<InterfaceC15538d<?>, ? extends Object> map) {
        map.getClass();
        this.f93380a = z10;
        this.f93381b = z11;
        this.f93382c = c18238m0;
        this.f93383d = l10;
        this.f93384e = l11;
        this.f93385f = l12;
        this.f93386g = l13;
        this.f93387h = C20795m0.m97655u(map);
    }
}
