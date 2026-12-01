package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.ads.internal.client.hsdp.InterfaceC8603a;
import com.google.android.gms.ads.internal.client.hsdp.InterfaceC8604b;
import com.google.android.gms.ads.internal.client.hsdp.InterfaceC8605c;
import java.util.List;
import p658ue.BinderC19072b;

/* JADX INFO: loaded from: classes4.dex */
public final class gd1 {

    /* JADX INFO: renamed from: a */
    public InterfaceC8603a f48277a;

    /* JADX INFO: renamed from: a */
    public final void m49690a(Context context, List list, InterfaceC8604b interfaceC8604b) throws Exception {
        InterfaceC8603a interfaceC8603aM49693d = m49693d(context);
        if (interfaceC8603aM49693d != null) {
            interfaceC8603aM49693d.prewarm(BinderC19072b.m92462n1(context), list, interfaceC8604b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m49691b(Context context, String str) throws Exception {
        InterfaceC8603a interfaceC8603aM49693d = m49693d(context);
        if (interfaceC8603aM49693d != null) {
            interfaceC8603aM49693d.endSession(BinderC19072b.m92462n1(context), str);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m49692c(Context context, String str, String str2, Bundle bundle, boolean z10, InterfaceC8605c interfaceC8605c) throws Exception {
        InterfaceC8603a interfaceC8603aM49693d = m49693d(context);
        if (interfaceC8603aM49693d != null) {
            interfaceC8603aM49693d.open(BinderC19072b.m92462n1(context), str, str2, bundle, z10, interfaceC8605c);
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized InterfaceC8603a m49693d(Context context) throws Exception {
        InterfaceC8603a interfaceC8603a = this.f48277a;
        if (interfaceC8603a != null) {
            return interfaceC8603a;
        }
        InterfaceC8603a interfaceC8603aAsInterface = InterfaceC8603a.a.asInterface((IBinder) context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.ads.internal.client.hsdp.HsdpDeepLinkServiceWrapper").getConstructor(null).newInstance(null));
        this.f48277a = interfaceC8603aAsInterface;
        return interfaceC8603aAsInterface;
    }
}
