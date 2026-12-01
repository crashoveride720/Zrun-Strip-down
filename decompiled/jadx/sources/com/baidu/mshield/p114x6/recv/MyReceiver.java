package com.baidu.mshield.p114x6.recv;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.baidu.mshield.p088b.p089a.C4129d;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p114x6.EngineImpl;
import com.baidu.mshield.p114x6.p115b.C4204b;
import com.baidu.mshield.p114x6.p118e.C4217h;
import com.baidu.mshield.p114x6.p119f.C4218a;
import com.baidu.mshield.p114x6.p119f.C4223f;
import com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a;
import com.baidu.mshield.p114x6.p119f.p120m.C4232c;

/* JADX INFO: loaded from: classes2.dex */
public class MyReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static boolean f20931a = true;

    /* JADX INFO: renamed from: com.baidu.mshield.x6.recv.MyReceiver$a */
    public class C4234a extends AbstractC4230a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f20932b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Intent f20933c;

        public C4234a(MyReceiver myReceiver, Context context, Intent intent) {
            this.f20932b = context;
            this.f20933c = intent;
        }

        @Override // com.baidu.mshield.p114x6.p119f.p120m.AbstractC4230a
        /* JADX INFO: renamed from: a */
        public void mo18603a() {
            MyReceiver.m18679d(this.f20932b, this.f20933c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18676a(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!EngineImpl.isUnload && intent.getPackage().equals(context.getPackageName())) {
                String action = intent.getAction();
                if (action.equals("com.baidu.mshield.x6.alarm.work.finger")) {
                    try {
                        C4217h.m18597a(context).m18601a(1, false);
                        C4134a.m17965a("report static alive for ALARM_WORK_DO_FINGER");
                        C4218a.m18605b(context);
                        return;
                    } catch (Throwable th2) {
                        C4223f.m18642b(th2);
                        return;
                    }
                }
                if (action.equals("com.baidu.mshield.x6.alarm.work.zid")) {
                    new C4204b(context).m18487g(false);
                    C4217h.m18597a(context).m18599a(1);
                    C4134a.m17965a("report static alive for ALARM_WORK_DO_ZID");
                    C4218a.m18606c(context);
                }
            }
        } catch (Throwable th3) {
            C4223f.m18642b(th3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m18677b(Context context, Intent intent) {
        if (EngineImpl.isUnload) {
            return;
        }
        try {
            if (C4129d.m17946b(context)) {
                if (!new C4204b(context).m18507n() && !C4217h.f20895b) {
                    C4217h.m18597a(context).m18599a(5);
                }
                C4217h.m18597a(context).m18601a(1, false);
            }
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m18678c(Context context, Intent intent) {
        try {
            if (EngineImpl.isUnload) {
                return;
            }
            C4217h.m18597a(context).m18602b();
        } catch (Throwable th2) {
            C4223f.m18642b(th2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m18679d(Context context, Intent intent) {
        if (EngineImpl.isUnload || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        action.getClass();
        if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            if (f20931a) {
                f20931a = false;
                return;
            } else {
                m18677b(context, intent);
                return;
            }
        }
        if (action.equals("android.intent.action.SIM_STATE_CHANGED")) {
            m18678c(context, intent);
        } else {
            m18676a(context, intent);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C4232c.m18672b().m18674a(new C4234a(this, context, intent));
    }
}
