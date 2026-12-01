package com.baidu.mshield.p095rp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.artillery.ctc.uitls.TimeConstants;
import com.baidu.mshield.sharedpreferences.C4159a;
import com.baidu.mshield.utility.C4162a;
import com.baidu.mshield.utility.C4163b;

/* JADX INFO: loaded from: classes2.dex */
public class Receiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: com.baidu.mshield.rp.Receiver$a */
    public class RunnableC4151a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f20689a;

        public RunnableC4151a(Receiver receiver, Context context) {
            this.f20689a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4159a c4159aM18089a = C4159a.m18089a(this.f20689a);
            C4162a.m18180a(this.f20689a, c4159aM18089a.m18099J() * TimeConstants.HOUR);
            c4159aM18089a.m18113b(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18037a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            new Thread(new RunnableC4151a(this, context)).start();
            C4163b.m18196a(context).m18204d();
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && action.equals("com.b.r.p")) {
                m18037a(context, intent);
            }
        } catch (Throwable th2) {
            C4162a.m18186a(th2);
        }
    }
}
