package com.jieli.jl_filebrowse.tool;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class CallbackRunnable<T> implements Runnable {

    /* JADX INFO: renamed from: a */
    public final ArrayList<T> f64879a;

    /* JADX INFO: renamed from: b */
    public final CallbackImpl<T> f64880b;

    public CallbackRunnable(ArrayList<T> arrayList, CallbackImpl<T> callbackImpl) {
        this.f64879a = arrayList;
        this.f64880b = callbackImpl;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList<T> arrayList = this.f64879a;
        if (arrayList == null || this.f64880b == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.f64879a);
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            this.f64880b.onCallback((T) obj);
        }
    }
}
