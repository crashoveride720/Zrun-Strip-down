package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import p604rd.AbstractC18093b;

/* JADX INFO: loaded from: classes4.dex */
public final class n70 extends AbstractC18093b {

    /* JADX INFO: renamed from: a */
    public final l70 f53153a;

    /* JADX INFO: renamed from: b */
    public final List f53154b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public String f53155c;

    public n70(l70 l70Var) {
        t70 r70Var;
        this.f53153a = l70Var;
        try {
            this.f53155c = l70Var.mo46854k();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            this.f53155c = "";
        }
        try {
            for (Object obj : l70Var.mo46855p()) {
                if (obj instanceof IBinder) {
                    IBinder iBinder = (IBinder) obj;
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
                    r70Var = iInterfaceQueryLocalInterface instanceof t70 ? (t70) iInterfaceQueryLocalInterface : new r70(iBinder);
                } else {
                    r70Var = null;
                }
                if (r70Var != null) {
                    this.f53154b.add(new u70(r70Var));
                }
            }
        } catch (RemoteException e11) {
            C0195o.m905d("", e11);
        }
    }
}
