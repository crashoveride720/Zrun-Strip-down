package org.repackage.com.vivo.identifier;

import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class IdentifierIdObserver extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private static final String f88729a = "VMS_SDK_Observer";

    /* JADX INFO: renamed from: b */
    private String f88730b;

    /* JADX INFO: renamed from: c */
    private int f88731c;

    /* JADX INFO: renamed from: d */
    private IdentifierIdClient f88732d;

    public IdentifierIdObserver(IdentifierIdClient identifierIdClient, int i10, String str) {
        super(null);
        this.f88732d = identifierIdClient;
        this.f88731c = i10;
        this.f88730b = str;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        IdentifierIdClient identifierIdClient = this.f88732d;
        if (identifierIdClient != null) {
            identifierIdClient.m84913a(this.f88731c, this.f88730b);
        } else {
            Log.e(f88729a, "mIdentifierIdClient is null");
        }
    }
}
