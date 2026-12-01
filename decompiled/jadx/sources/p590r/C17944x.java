package p590r;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p022b0.AbstractC1400o0;
import p022b0.C1396n0;
import p022b0.InterfaceC1359e0;
import p022b0.InterfaceC1368g0;
import p490n6.C16412h0;
import p615s.C18277g;
import p615s.C18294o0;
import p689w.C19641a;
import p742y.C20295f1;
import p742y.C20303h1;
import p742y.C20345u;
import p742y.C20351w;
import p768z.InterfaceC20931a;

/* JADX INFO: renamed from: r.x */
/* JADX INFO: loaded from: classes.dex */
public final class C17944x implements InterfaceC1359e0 {

    /* JADX INFO: renamed from: a */
    public final Context f92134a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC20931a f92135b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1400o0 f92136c;

    /* JADX INFO: renamed from: d */
    public final C1396n0 f92137d;

    /* JADX INFO: renamed from: e */
    public final C18294o0 f92138e;

    /* JADX INFO: renamed from: f */
    public final List<String> f92139f;

    /* JADX INFO: renamed from: g */
    public final C17850h3 f92140g;

    /* JADX INFO: renamed from: h */
    public final long f92141h;

    /* JADX INFO: renamed from: i */
    public final Map<String, C17927u0> f92142i = new HashMap();

    public C17944x(Context context, AbstractC1400o0 abstractC1400o0, C20345u c20345u, long j10) throws C20295f1 {
        this.f92134a = context;
        this.f92136c = abstractC1400o0;
        C18294o0 c18294o0M88858b = C18294o0.m88858b(context, abstractC1400o0.mo7199c());
        this.f92138e = c18294o0M88858b;
        this.f92140g = C17850h3.m87211c(context);
        this.f92139f = m87547e(C17899p2.m87421b(this, c20345u));
        C19641a c19641a = new C19641a(c18294o0M88858b);
        this.f92135b = c19641a;
        C1396n0 c1396n0 = new C1396n0(c19641a, 1);
        this.f92137d = c1396n0;
        c19641a.mo94015c(c1396n0);
        this.f92141h = j10;
    }

    @Override // p022b0.InterfaceC1359e0
    /* JADX INFO: renamed from: a */
    public InterfaceC1368g0 mo7262a(String str) throws C20351w {
        if (this.f92139f.contains(str)) {
            return new C17885n0(this.f92134a, this.f92138e, str, m87548f(str), this.f92135b, this.f92137d, this.f92136c.mo7198b(), this.f92136c.mo7199c(), this.f92140g, this.f92141h);
        }
        C16412h0.m82600a("The given camera id is not on the available camera id list.");
        return null;
    }

    @Override // p022b0.InterfaceC1359e0
    /* JADX INFO: renamed from: b */
    public Set<String> mo7263b() {
        return new LinkedHashSet(this.f92139f);
    }

    @Override // p022b0.InterfaceC1359e0
    /* JADX INFO: renamed from: d */
    public InterfaceC20931a mo7265d() {
        return this.f92135b;
    }

    /* JADX INFO: renamed from: e */
    public final List<String> m87547e(List<String> list) throws C20295f1 {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals("0") || str.equals("1")) {
                arrayList.add(str);
            } else if (C17893o2.m87409a(this.f92138e, str)) {
                arrayList.add(str);
            } else {
                C20303h1.m95784a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public C17927u0 m87548f(String str) throws C20351w {
        try {
            C17927u0 c17927u0 = this.f92142i.get(str);
            if (c17927u0 != null) {
                return c17927u0;
            }
            C17927u0 c17927u1 = new C17927u0(str, this.f92138e);
            this.f92142i.put(str, c17927u1);
            return c17927u1;
        } catch (C18277g e10) {
            throw C17911r2.m87426a(e10);
        }
    }

    @Override // p022b0.InterfaceC1359e0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C18294o0 mo7264c() {
        return this.f92138e;
    }
}
