package com.baidu.mshield.p102x0.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p102x0.EngineImpl;
import com.baidu.mshield.p102x0.p104d.C4176a;
import com.baidu.mshield.p102x0.p104d.C4177b;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b;
import com.baidu.mshield.p102x0.p104d.p105h.C4186d;
import com.baidu.mshield.p102x0.p107f.C4189a;
import com.baidu.mshield.p102x0.p112k.C4197a;
import com.baidu.mshield.p102x0.p113l.C4198a;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ReceiverWork extends BroadcastReceiver {

    /* JADX INFO: renamed from: com.baidu.mshield.x0.receiver.ReceiverWork$a */
    public class C4201a extends AbstractC4184b {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f20847b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Intent f20848c;

        public C4201a(ReceiverWork receiverWork, Context context, Intent intent) {
            this.f20847b = context;
            this.f20848c = intent;
        }

        @Override // com.baidu.mshield.p102x0.p104d.p105h.AbstractC4184b
        /* JADX INFO: renamed from: a */
        public void mo18238a() {
            ReceiverWork.m18433b(this.f20847b, this.f20848c);
            ReceiverWork.m18432a(this.f20847b, this.f20848c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18432a(Context context, Intent intent) {
        try {
            if (EngineImpl.isUnload || intent == null || !"com.baidu.mshield.x0.alarm.action".equals(intent.getAction())) {
                return;
            }
            C4198a c4198a = new C4198a(context);
            long jM18252b = ((long) C4177b.m18252b(context)) * 60000;
            c4198a.m18401e(System.currentTimeMillis() + jM18252b);
            C4177b.m18248a(context, jM18252b);
            List<C4176a> listM18330a = C4189a.m18325a(context).m18330a();
            long jCurrentTimeMillis = System.currentTimeMillis() + 300000;
            for (C4176a c4176a : listM18330a) {
                C4134a.m17967b("rec t:" + C4179d.m18256a(c4176a.f20775c, "yyyy-MM-dd HH:mm:ss") + " ac:" + c4176a.f20773a);
                if (jCurrentTimeMillis >= c4176a.f20775c) {
                    C4197a.m18378a(context, c4176a.f20773a);
                }
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m18433b(Context context, Intent intent) {
        if (EngineImpl.isUnload) {
            return;
        }
        C4197a.m18377a(context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C4186d.m18317b().m18319a(new C4201a(this, context, intent));
    }
}
