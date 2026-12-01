package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8229b extends AbstractC8233f<Bitmap> {
    public C8229b(ImageView imageView) {
        super(imageView);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bumptech.glide.request.target.AbstractC8233f
    public void setResource(Bitmap bitmap) {
        ((ImageView) this.view).setImageBitmap(bitmap);
    }

    @Deprecated
    public C8229b(ImageView imageView, boolean z10) {
        super(imageView, z10);
    }
}
