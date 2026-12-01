package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import p043c5.ExecutorC2126m;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallReceiver$a */
    public class C1100a implements C1105c.c {
        public C1100a() {
        }

        @Override // androidx.profileinstaller.C1105c.c
        /* JADX INFO: renamed from: a */
        public void mo5784a(int i10, Object obj) {
            C1105c.f5039b.mo5784a(i10, obj);
            ProfileInstallReceiver.this.setResultCode(i10);
        }

        @Override // androidx.profileinstaller.C1105c.c
        /* JADX INFO: renamed from: b */
        public void mo5785b(int i10, Object obj) {
            C1105c.f5039b.mo5785b(i10, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5782a(int i10, C1105c.c cVar) {
        Process.sendSignal(i10, 10);
        cVar.mo5784a(12, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m5783b(C1105c.c cVar) {
        m5782a(Process.myPid(), cVar);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            C1105c.m5819j(context, new ExecutorC2126m(), new C1100a(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    C1105c.m5820k(context, new ExecutorC2126m(), new C1100a());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        C1105c.m5812c(context, new ExecutorC2126m(), new C1100a());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            m5783b(new C1100a());
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        C1100a c1100a = new C1100a();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            C1103a.m5794b(context, c1100a);
        } else if ("SAVE_PROFILE".equals(string2)) {
            m5782a(extras.getInt("EXTRA_PID", Process.myPid()), c1100a);
        } else {
            c1100a.mo5784a(16, null);
        }
    }
}
