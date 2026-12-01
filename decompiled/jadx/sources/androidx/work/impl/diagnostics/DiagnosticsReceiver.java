package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import p748y5.AbstractC20542j;
import p748y5.AbstractC20551s;
import p748y5.C20544l;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f6093a = AbstractC20542j.m96938f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        AbstractC20542j.m96936c().mo96939a(f6093a, "Requesting diagnostics", new Throwable[0]);
        try {
            AbstractC20551s.m96953d(context).m96957c(C20544l.m96944d(DiagnosticsWorker.class));
        } catch (IllegalStateException e10) {
            AbstractC20542j.m96936c().mo96940b(f6093a, "WorkManager is not initialized", e10);
        }
    }
}
