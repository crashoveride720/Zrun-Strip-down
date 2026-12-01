package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import p614rp.C18220e1;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.i */
/* JADX INFO: loaded from: classes3.dex */
public class C8222i extends AbstractC8225l<ParcelFileDescriptor> {
    public C8222i(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: a */
    public Class<ParcelFileDescriptor> mo43683a() {
        return ParcelFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC8225l
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo43684c(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        parcelFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC8225l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ParcelFileDescriptor mo43685f(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return assetFileDescriptorOpenAssetFileDescriptor.getParcelFileDescriptor();
        }
        C18220e1.m88572a("FileDescriptor is null for: ", uri);
        return null;
    }
}
