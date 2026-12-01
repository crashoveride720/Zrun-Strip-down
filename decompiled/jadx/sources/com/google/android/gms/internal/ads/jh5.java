package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public abstract class jh5 {
    /* JADX INFO: renamed from: b */
    public static jh5 m51366b(Class cls) {
        return System.getProperty("java.vm.name").equalsIgnoreCase("Dalvik") ? new eh5(cls.getSimpleName()) : new gh5(cls.getSimpleName());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo48732a(String str);
}
