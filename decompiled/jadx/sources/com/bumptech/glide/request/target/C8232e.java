package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8232e extends AbstractC8233f<Drawable> {
    public C8232e(ImageView imageView) {
        super(imageView);
    }

    @Override // com.bumptech.glide.request.target.AbstractC8233f
    public void setResource(Drawable drawable) {
        ((ImageView) this.view).setImageDrawable(drawable);
    }

    @Deprecated
    public C8232e(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}
