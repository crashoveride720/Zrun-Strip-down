package com.google.android.gms.internal.ads;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;
import p781zd.InterfaceC21190o1;

/* JADX INFO: loaded from: classes4.dex */
public final class vd1 {

    /* JADX INFO: renamed from: a */
    public final ia3 f58410a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f58411b;

    /* JADX INFO: renamed from: c */
    public final ApplicationInfo f58412c;

    /* JADX INFO: renamed from: d */
    public final String f58413d;

    /* JADX INFO: renamed from: e */
    public final List f58414e;

    /* JADX INFO: renamed from: f */
    public final PackageInfo f58415f;

    /* JADX INFO: renamed from: g */
    public final lh5 f58416g;

    /* JADX INFO: renamed from: h */
    public final String f58417h;

    /* JADX INFO: renamed from: i */
    public final zw2 f58418i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC21190o1 f58419j;

    /* JADX INFO: renamed from: k */
    public final t53 f58420k;

    /* JADX INFO: renamed from: l */
    public final pk1 f58421l;

    public vd1(ia3 ia3Var, VersionInfoParcel versionInfoParcel, ApplicationInfo applicationInfo, String str, List list, PackageInfo packageInfo, lh5 lh5Var, InterfaceC21190o1 interfaceC21190o1, String str2, zw2 zw2Var, t53 t53Var, pk1 pk1Var) {
        this.f58410a = ia3Var;
        this.f58411b = versionInfoParcel;
        this.f58412c = applicationInfo;
        this.f58413d = str;
        this.f58414e = list;
        this.f58415f = packageInfo;
        this.f58416g = lh5Var;
        this.f58417h = str2;
        this.f58418i = zw2Var;
        this.f58419j = interfaceC21190o1;
        this.f58420k = t53Var;
        this.f58421l = pk1Var;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n m56932a(Bundle bundle) {
        this.f58421l.mo52762k();
        ca3 ca3Var = ca3.SIGNALS;
        ia3 ia3Var = this.f58410a;
        Objects.requireNonNull(ia3Var);
        return t93.m56051a(this.f58418i.m58816a(new Bundle(), bundle), ca3Var, ia3Var).m58573i();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceFutureC16850n m56933b() {
        final Bundle bundle = new Bundle();
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue()) {
            Bundle bundle2 = this.f58420k.f56843t;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean("ls", false);
        }
        final InterfaceFutureC16850n interfaceFutureC16850nM56932a = m56932a(bundle);
        return this.f58410a.m46129b(ca3.REQUEST_PARCEL, interfaceFutureC16850nM56932a, (InterfaceFutureC16850n) this.f58416g.m52294p()).m55006a(new Callable() { // from class: com.google.android.gms.internal.ads.ud1
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f57891a.m56934c(interfaceFutureC16850nM56932a, bundle);
            }
        }).m58573i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ zzcch m56934c(InterfaceFutureC16850n interfaceFutureC16850n, Bundle bundle) {
        Bundle bundle2 = (Bundle) interfaceFutureC16850n.get();
        String str = (String) ((InterfaceFutureC16850n) this.f58416g.m52294p()).get();
        boolean z10 = false;
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43980k8)).booleanValue() && this.f58419j.mo98918R0()) {
            z10 = true;
        }
        boolean z11 = z10;
        String str2 = this.f58417h;
        PackageInfo packageInfo = this.f58415f;
        List list = this.f58414e;
        String str3 = this.f58413d;
        return new zzcch(bundle2, this.f58411b, this.f58412c, str3, list, packageInfo, str, str2, null, null, z11, this.f58420k.m56016a(), bundle);
    }
}
