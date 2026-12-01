package com.google.android.gms.ads.internal.client;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.ig0;
import com.google.android.gms.internal.ads.mg0;
import p680vd.AbstractBinderC19438s1;

/* JADX INFO: loaded from: classes3.dex */
public class LiteSdkInfo extends AbstractBinderC19438s1 {
    public LiteSdkInfo(Context context) {
    }

    @Override // p680vd.InterfaceC19444t1
    public mg0 getAdapterCreator() {
        return new ig0();
    }

    @Override // p680vd.InterfaceC19444t1
    public zzez getLiteSdkVersion() {
        return new zzez(ModuleDescriptor.MODULE_VERSION, ModuleDescriptor.MODULE_VERSION, "25.5.0");
    }
}
