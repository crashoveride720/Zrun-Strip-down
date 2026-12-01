package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.ads.internal.client.zzfp;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;
import p515od.EnumC16748c;
import p680vd.C19327a0;
import p680vd.InterfaceC19328a1;
import p680vd.InterfaceC19342c1;
import se.InterfaceC18466e;

/* JADX INFO: loaded from: classes4.dex */
public final class pf3 {

    /* JADX INFO: renamed from: a */
    public final Context f54460a;

    /* JADX INFO: renamed from: b */
    public final VersionInfoParcel f54461b;

    /* JADX INFO: renamed from: c */
    public final ScheduledExecutorService f54462c;

    /* JADX INFO: renamed from: d */
    public final l93 f54463d;

    /* JADX INFO: renamed from: e */
    public final ClientApi f54464e = new ClientApi();

    /* JADX INFO: renamed from: f */
    public final q63 f54465f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18466e f54466g;

    /* JADX INFO: renamed from: h */
    public final zd3 f54467h;

    /* JADX INFO: renamed from: i */
    public final pe3 f54468i;

    public pf3(Context context, VersionInfoParcel versionInfoParcel, ScheduledExecutorService scheduledExecutorService, l93 l93Var, q63 q63Var, InterfaceC18466e interfaceC18466e, zd3 zd3Var, pe3 pe3Var) {
        this.f54460a = context;
        this.f54461b = versionInfoParcel;
        this.f54462c = scheduledExecutorService;
        this.f54463d = l93Var;
        this.f54466g = interfaceC18466e;
        this.f54465f = q63Var;
        this.f54467h = zd3Var;
        this.f54468i = pe3Var;
    }

    /* JADX INFO: renamed from: a */
    public final of3 m54251a(zzfp zzfpVar, InterfaceC19328a1 interfaceC19328a1) {
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(zzfpVar.zzb);
        if (enumC16748cM83871a == null) {
            return null;
        }
        int iOrdinal = enumC16748cM83871a.ordinal();
        if (iOrdinal == 1) {
            ClientApi clientApi = this.f54464e;
            Context context = this.f54460a;
            VersionInfoParcel versionInfoParcel = this.f54461b;
            return new me3(clientApi, context, versionInfoParcel.clientJarVersion, this.f54465f, zzfpVar, interfaceC19328a1, this.f54462c, this.f54463d, m54253c(), this.f54466g);
        }
        if (iOrdinal == 2) {
            ClientApi clientApi2 = this.f54464e;
            Context context2 = this.f54460a;
            VersionInfoParcel versionInfoParcel2 = this.f54461b;
            return new uf3(clientApi2, context2, versionInfoParcel2.clientJarVersion, this.f54465f, zzfpVar, interfaceC19328a1, this.f54462c, this.f54463d, m54253c(), this.f54466g);
        }
        if (iOrdinal != 5) {
            return null;
        }
        ClientApi clientApi3 = this.f54464e;
        Context context3 = this.f54460a;
        VersionInfoParcel versionInfoParcel3 = this.f54461b;
        return new he3(clientApi3, context3, versionInfoParcel3.clientJarVersion, this.f54465f, zzfpVar, interfaceC19328a1, this.f54462c, this.f54463d, m54253c(), this.f54466g);
    }

    /* JADX INFO: renamed from: b */
    public final of3 m54252b(String str, zzfp zzfpVar, InterfaceC19342c1 interfaceC19342c1) {
        EnumC16748c enumC16748cM83871a = EnumC16748c.m83871a(zzfpVar.zzb);
        if (enumC16748cM83871a == null) {
            return null;
        }
        int iOrdinal = enumC16748cM83871a.ordinal();
        if (iOrdinal == 1) {
            ClientApi clientApi = this.f54464e;
            Context context = this.f54460a;
            VersionInfoParcel versionInfoParcel = this.f54461b;
            return new me3(str, clientApi, context, versionInfoParcel.clientJarVersion, this.f54465f, zzfpVar, interfaceC19342c1, this.f54462c, this.f54463d, m54253c(), this.f54466g, this.f54467h);
        }
        if (iOrdinal == 2) {
            ClientApi clientApi2 = this.f54464e;
            Context context2 = this.f54460a;
            VersionInfoParcel versionInfoParcel2 = this.f54461b;
            return new uf3(str, clientApi2, context2, versionInfoParcel2.clientJarVersion, this.f54465f, zzfpVar, interfaceC19342c1, this.f54462c, this.f54463d, m54253c(), this.f54466g, this.f54467h);
        }
        if (iOrdinal != 5) {
            return null;
        }
        ClientApi clientApi3 = this.f54464e;
        Context context3 = this.f54460a;
        VersionInfoParcel versionInfoParcel3 = this.f54461b;
        return new he3(str, clientApi3, context3, versionInfoParcel3.clientJarVersion, this.f54465f, zzfpVar, interfaceC19342c1, this.f54462c, this.f54463d, m54253c(), this.f54466g, this.f54467h);
    }

    /* JADX INFO: renamed from: c */
    public final ie3 m54253c() {
        return new ie3(((Long) C19327a0.m93451c().m58502d(b40.f43503J)).longValue(), 2.0d, ((Long) C19327a0.m93451c().m58502d(b40.f43520K)).longValue(), 0.2d, this.f54466g, this.f54468i);
    }
}
