package com.google.android.gms.internal.ads;

import android.os.AsyncTask;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fj3 extends AsyncTask {

    /* JADX INFO: renamed from: a */
    public gj3 f47609a;

    /* JADX INFO: renamed from: b */
    public final xi3 f47610b;

    public fj3(xi3 xi3Var) {
        this.f47610b = xi3Var;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        gj3 gj3Var = this.f47609a;
        if (gj3Var != null) {
            gj3Var.m49745b(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m49291b(gj3 gj3Var) {
        this.f47609a = gj3Var;
    }
}
