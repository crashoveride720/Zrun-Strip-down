package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class yn2 implements ww2 {

    /* JADX INFO: renamed from: a */
    public final tf4 f60371a;

    /* JADX INFO: renamed from: b */
    public final Context f60372b;

    /* JADX INFO: renamed from: c */
    public final t53 f60373c;

    /* JADX INFO: renamed from: d */
    public final View f60374d;

    public yn2(tf4 tf4Var, Context context, t53 t53Var, ViewGroup viewGroup) {
        this.f60371a = tf4Var;
        this.f60372b = context;
        this.f60373c = t53Var;
        this.f60374d = viewGroup;
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zn2 m58315a() {
        ArrayList arrayList = new ArrayList();
        View view = this.f60374d;
        while (view != null) {
            Object parent = view.getParent();
            if (parent == null) {
                break;
            }
            int iIndexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
            Bundle bundle = new Bundle();
            bundle.putString("type", parent.getClass().getName());
            bundle.putInt("index_of_child", iIndexOfChild);
            arrayList.add(bundle);
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return new zn2(this.f60372b, this.f60373c.f56829f, arrayList);
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: k */
    public final InterfaceFutureC16850n mo46735k() {
        b40.m46816a(this.f60372b);
        return this.f60371a.submit(new Callable() { // from class: com.google.android.gms.internal.ads.xn2
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f59817a.m58315a();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.ww2
    /* JADX INFO: renamed from: p */
    public final int mo46736p() {
        return 3;
    }
}
