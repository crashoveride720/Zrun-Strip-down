package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.h */
/* JADX INFO: loaded from: classes3.dex */
public class C8221h extends AbstractC8215b<AssetFileDescriptor> {
    public C8221h(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: a */
    public Class<AssetFileDescriptor> mo43683a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC8215b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo43689c(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8215b
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AssetFileDescriptor mo43692f(AssetManager assetManager, String str) throws IOException {
        return assetManager.openFd(str);
    }
}
