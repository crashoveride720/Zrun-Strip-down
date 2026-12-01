package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.watchchat.whatsapp.sdk.WaTypes;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.r0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12122r0 implements WaTypes.MediaSource {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ File f69132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f69133b;

    public C12122r0(File file, String str) {
        this.f69132a = file;
        this.f69133b = str;
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final long contentLength() {
        return this.f69132a.length();
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final String fileName() {
        return this.f69132a.getName();
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final String mimeType() {
        return this.f69133b;
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final InputStream openStream() {
        return new FileInputStream(this.f69132a);
    }
}
