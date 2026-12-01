package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.watchchat.whatsapp.sdk.WaTypes;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.q0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12120q0 implements WaTypes.MediaSource {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ File f69130a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f69131b;

    public C12120q0(File file, int i10) {
        this.f69130a = file;
        this.f69131b = i10;
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final long contentLength() {
        return this.f69130a.length();
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final int durationSeconds() {
        return this.f69131b;
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final String fileName() {
        return this.f69130a.getName();
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final String mimeType() {
        return "application/octet-stream";
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final InputStream openStream() {
        return new FileInputStream(this.f69130a);
    }
}
