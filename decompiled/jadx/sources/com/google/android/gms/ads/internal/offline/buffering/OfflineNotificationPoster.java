package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.ads.ig0;
import com.google.android.gms.internal.ads.uj0;
import p658ue.BinderC19072b;
import p680vd.C19466x;

/* JADX INFO: loaded from: classes3.dex */
public class OfflineNotificationPoster extends Worker {

    /* JADX INFO: renamed from: g */
    public final uj0 f42169g;

    public OfflineNotificationPoster(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f42169g = C19466x.m93623b().m93605j(context, new ig0());
    }

    @Override // androidx.work.Worker
    public final ListenableWorker.AbstractC1281a doWork() {
        try {
            this.f42169g.mo47749Y5(BinderC19072b.m92462n1(getApplicationContext()), new zza(getInputData().m6842i("uri"), getInputData().m6842i("gws_query_id"), getInputData().m6842i("image_url")));
            return ListenableWorker.AbstractC1281a.m6801c();
        } catch (RemoteException unused) {
            return ListenableWorker.AbstractC1281a.m6799a();
        }
    }
}
