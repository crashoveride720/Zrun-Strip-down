package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import p302e9.InterfaceC13314e;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.a */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class AbstractC8228a<Z> implements Target<Z> {
    private InterfaceC13314e request;

    @Override // com.bumptech.glide.request.target.Target
    public InterfaceC13314e getRequest() {
        return this.request;
    }

    @Override // p031b9.InterfaceC1562l
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadCleared(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadFailed(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void onLoadStarted(Drawable drawable) {
    }

    @Override // p031b9.InterfaceC1562l
    public void onStart() {
    }

    @Override // p031b9.InterfaceC1562l
    public void onStop() {
    }

    @Override // com.bumptech.glide.request.target.Target
    public void setRequest(InterfaceC13314e interfaceC13314e) {
        this.request = interfaceC13314e;
    }
}
