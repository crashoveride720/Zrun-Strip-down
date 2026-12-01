package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import p031b9.InterfaceC1562l;
import p302e9.InterfaceC13314e;
import p327f9.InterfaceC13632f;

/* JADX INFO: loaded from: classes3.dex */
public interface Target<R> extends InterfaceC1562l {
    InterfaceC13314e getRequest();

    void getSize(InterfaceC8237j interfaceC8237j);

    void onLoadCleared(Drawable drawable);

    void onLoadFailed(Drawable drawable);

    void onLoadStarted(Drawable drawable);

    void onResourceReady(R r10, InterfaceC13632f<? super R> interfaceC13632f);

    void removeCallback(InterfaceC8237j interfaceC8237j);

    void setRequest(InterfaceC13314e interfaceC13314e);
}
