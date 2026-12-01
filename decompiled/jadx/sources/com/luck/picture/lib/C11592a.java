package com.luck.picture.lib;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.luck.picture.lib.a */
/* JADX INFO: loaded from: classes2.dex */
public class C11592a implements MediaScannerConnection.MediaScannerConnectionClient {

    /* JADX INFO: renamed from: a */
    public MediaScannerConnection f66033a;

    /* JADX INFO: renamed from: b */
    public String f66034b;

    /* JADX INFO: renamed from: c */
    public a f66035c;

    /* JADX INFO: renamed from: com.luck.picture.lib.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo63481a();
    }

    public C11592a(Context context, String str, a aVar) {
        this.f66035c = aVar;
        this.f66034b = str;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context.getApplicationContext(), this);
        this.f66033a = mediaScannerConnection;
        mediaScannerConnection.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        if (TextUtils.isEmpty(this.f66034b)) {
            return;
        }
        this.f66033a.scanFile(this.f66034b, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.f66033a.disconnect();
        a aVar = this.f66035c;
        if (aVar != null) {
            aVar.mo63481a();
        }
    }

    public C11592a(Context context, String str) {
        this.f66034b = str;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context.getApplicationContext(), this);
        this.f66033a = mediaScannerConnection;
        mediaScannerConnection.connect();
    }
}
