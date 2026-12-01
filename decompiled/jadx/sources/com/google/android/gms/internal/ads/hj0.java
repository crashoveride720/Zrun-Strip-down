package com.google.android.gms.internal.ads;

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Environment;
import java.util.Objects;
import p657ud.C19070s;

/* JADX INFO: loaded from: classes4.dex */
public final class hj0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f49303a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49304b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ jj0 f49305c;

    public hj0(jj0 jj0Var, String str, String str2) {
        this.f49303a = str;
        this.f49304b = str2;
        Objects.requireNonNull(jj0Var);
        this.f49305c = jj0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        DownloadManager downloadManager = (DownloadManager) this.f49305c.m51371i().getSystemService("download");
        try {
            String str = this.f49303a;
            String str2 = this.f49304b;
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_PICTURES, str2);
            C19070s.m92441g();
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            downloadManager.enqueue(request);
        } catch (IllegalStateException unused) {
            this.f49305c.m52843b("Could not store picture.");
        }
    }
}
