package com.bumptech.glide.load.data;

import com.bumptech.glide.EnumC8205g;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.d */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8217d<T> {

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.d$a */
    public interface a<T> {
        /* JADX INFO: renamed from: c */
        void mo43696c(Exception exc);

        /* JADX INFO: renamed from: f */
        void mo43697f(T t10);
    }

    /* JADX INFO: renamed from: a */
    Class<T> mo43683a();

    /* JADX INFO: renamed from: b */
    void mo43688b();

    void cancel();

    /* JADX INFO: renamed from: d */
    EnumC15919a mo43690d();

    /* JADX INFO: renamed from: e */
    void mo43691e(EnumC8205g enumC8205g, a<? super T> aVar);
}
