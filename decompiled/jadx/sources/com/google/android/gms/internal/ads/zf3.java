package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zf3 {
    /* JADX INFO: renamed from: e */
    public static zf3 m58696e(ag3 ag3Var, bg3 bg3Var) {
        si3.m55718a();
        return new dg3(ag3Var, bg3Var, UUID.randomUUID().toString());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo48203a();

    /* JADX INFO: renamed from: b */
    public abstract void mo48204b(View view);

    /* JADX INFO: renamed from: c */
    public abstract void mo48205c();

    /* JADX INFO: renamed from: d */
    public abstract void mo48206d(View view, jg3 jg3Var, String str);
}
