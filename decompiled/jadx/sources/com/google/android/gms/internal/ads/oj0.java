package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.ads.nativead.NativeAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class oj0 extends NativeAd.AbstractC8606a {

    /* JADX INFO: renamed from: a */
    public final List f53919a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public String f53920b;

    public oj0(l70 l70Var) {
        try {
            this.f53920b = l70Var.mo46854k();
        } catch (RemoteException e10) {
            C0195o.m905d("", e10);
            this.f53920b = "";
        }
        try {
            for (Object obj : l70Var.mo46855p()) {
                t70 t70VarM55552a6 = obj instanceof IBinder ? s70.m55552a6((IBinder) obj) : null;
                if (t70VarM55552a6 != null) {
                    this.f53919a.add(new pj0(t70VarM55552a6));
                }
            }
        } catch (RemoteException e11) {
            C0195o.m905d("", e11);
        }
    }
}
