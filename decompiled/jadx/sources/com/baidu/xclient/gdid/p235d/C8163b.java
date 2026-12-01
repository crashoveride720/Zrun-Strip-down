package com.baidu.xclient.gdid.p235d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.xclient.gdid.C8161d;
import com.baidu.xclient.gdid.p238j.C8173d;
import com.baidu.xclient.gdid.p238j.HandlerThreadC8171b;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.d.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8163b extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static String f39556a = "action_tir_mshield";

    /* JADX INFO: renamed from: b */
    public boolean f39557b = true;

    /* JADX INFO: renamed from: com.baidu.xclient.gdid.d.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Intent f39558a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f39559b;

        public a(Intent intent, Context context) {
            this.f39558a = intent;
            this.f39559b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Intent intent = this.f39558a;
                if (intent == null) {
                    return;
                }
                String action = intent.getAction();
                if (C8163b.f39556a.equals(action)) {
                    C8161d.m43120a().m43132a(false, true);
                    return;
                }
                if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    if (C8163b.this.f39557b) {
                        C8163b.this.f39557b = false;
                    } else if (C8173d.m43263a(this.f39559b)) {
                        C8161d.m43120a().m43132a(false, false);
                    }
                }
            } catch (Throwable th2) {
                C8173d.m43262a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m43149a(Context context, Intent intent) {
        HandlerThreadC8171b.m43254a().m43257a(new a(intent, context));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            m43149a(context, intent);
        } catch (Throwable th2) {
            C8173d.m43262a(th2);
        }
    }
}
