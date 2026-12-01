package p628t;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import p630t1.C18595i;
import p742y.C20286d0;

/* JADX INFO: renamed from: t.i */
/* JADX INFO: loaded from: classes.dex */
public class C18555i implements C18553g.a {

    /* JADX INFO: renamed from: a */
    public static final C18553g f94349a = new C18553g(new C18555i());

    /* JADX INFO: renamed from: b */
    public static final Set<C20286d0> f94350b = Collections.singleton(C20286d0.f100103d);

    @Override // p628t.C18553g.a
    /* JADX INFO: renamed from: a */
    public DynamicRangeProfiles mo89935a() {
        return null;
    }

    @Override // p628t.C18553g.a
    /* JADX INFO: renamed from: b */
    public Set<C20286d0> mo89936b(C20286d0 c20286d0) {
        C18595i.m90002b(C20286d0.f100103d.equals(c20286d0), "DynamicRange is not supported: " + c20286d0);
        return f94350b;
    }

    @Override // p628t.C18553g.a
    /* JADX INFO: renamed from: c */
    public Set<C20286d0> mo89937c() {
        return f94350b;
    }
}
