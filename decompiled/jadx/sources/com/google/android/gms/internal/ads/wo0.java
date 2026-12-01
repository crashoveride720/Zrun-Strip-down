package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class wo0 implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    public final String f59190a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ zo0 f59191b;

    public wo0(zo0 zo0Var, String str) {
        Objects.requireNonNull(zo0Var);
        this.f59191b = zo0Var;
        this.f59190a = str;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        zo0 zo0Var = this.f59191b;
        synchronized (zo0Var) {
            try {
                Iterator it = zo0Var.m58758d().iterator();
                while (it.hasNext()) {
                    ((xo0) it.next()).mo57919a(sharedPreferences, this.f59190a, str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
