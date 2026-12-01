package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.m */
/* JADX INFO: loaded from: classes3.dex */
public class C8226m extends AbstractC8215b<InputStream> {
    public C8226m(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: a */
    public Class<InputStream> mo43683a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC8215b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo43689c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8215b
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public InputStream mo43692f(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }
}
