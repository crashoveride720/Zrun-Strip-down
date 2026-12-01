package com.watchchat.whatsapp.sdk.internal.obfuscated;

import com.watchchat.whatsapp.sdk.WaTypes;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.p0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12118p0 implements WaTypes.MediaSource {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ File f69128a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f69129b;

    public C12118p0(File file, long j10) {
        this.f69128a = file;
        this.f69129b = j10;
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final long contentLength() {
        return this.f69128a.length();
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final int durationSeconds() {
        return (int) this.f69129b;
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final String fileName() {
        return this.f69128a.getName();
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final String mimeType() {
        return "audio/ogg";
    }

    @Override // com.watchchat.whatsapp.sdk.WaTypes.MediaSource
    public final InputStream openStream() {
        return new FileInputStream(this.f69128a);
    }
}
