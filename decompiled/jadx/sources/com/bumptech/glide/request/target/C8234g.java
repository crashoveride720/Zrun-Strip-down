package com.bumptech.glide.request.target;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import org.bouncycastle.math.C17283a;

/* JADX INFO: renamed from: com.bumptech.glide.request.target.g */
/* JADX INFO: loaded from: classes3.dex */
public class C8234g {
    /* JADX INFO: renamed from: a */
    public <Z> AbstractC8238k<ImageView, Z> m43731a(ImageView imageView, Class<Z> cls) {
        if (Bitmap.class.equals(cls)) {
            return new C8229b(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C8232e(imageView);
        }
        C17283a.m84787a("Unhandled class: ", cls, ", try .as*(Class).transcode(ResourceTranscoder)");
        return null;
    }
}
