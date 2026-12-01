package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import p302e9.InterfaceC13314e;
import p365h9.C14197l;
import p443ko.C15487a;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.c */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8230c<T> implements Target<T> {
    private final int height;
    private InterfaceC13314e request;
    private final int width;

    public AbstractC8230c(int i10, int i11) {
        if (!C14197l.m74679v(i10, i11)) {
            C15487a.m79852a("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", i10, " and height: ", i11);
            throw null;
        }
        this.width = i10;
        this.height = i11;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final InterfaceC13314e getRequest() {
        return this.request;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void getSize(InterfaceC8237j interfaceC8237j) {
        interfaceC8237j.mo43734e(this.width, this.height);
    }

    @Override // p031b9.InterfaceC1562l
    public void onDestroy() {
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
    public final void removeCallback(InterfaceC8237j interfaceC8237j) {
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void setRequest(InterfaceC13314e interfaceC13314e) {
        this.request = interfaceC13314e;
    }

    public AbstractC8230c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
