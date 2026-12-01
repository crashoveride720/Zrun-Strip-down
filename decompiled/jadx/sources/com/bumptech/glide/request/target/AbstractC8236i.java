package com.bumptech.glide.request.target;

import p365h9.C14197l;
import retrofit2.C18130t;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.i */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class AbstractC8236i<Z> extends AbstractC8228a<Z> {
    private final int height;
    private final int width;

    public AbstractC8236i(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    @Override // com.bumptech.glide.request.target.Target
    public final void getSize(InterfaceC8237j interfaceC8237j) {
        boolean zM74679v = C14197l.m74679v(this.width, this.height);
        int i10 = this.width;
        if (zM74679v) {
            interfaceC8237j.mo43734e(i10, this.height);
        } else {
            C18130t.m88372a("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", i10, " and height: ", this.height, ", either provide dimensions in the constructor or call override()");
        }
    }

    @Override // com.bumptech.glide.request.target.Target
    public void removeCallback(InterfaceC8237j interfaceC8237j) {
    }

    public AbstractC8236i() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
