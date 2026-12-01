package com.baidu.mshield.p102x0.p112k;

import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.p088b.p091c.C4134a;
import com.baidu.mshield.p102x0.p103c.C4173a;
import com.baidu.mshield.p102x0.p103c.C4175c;
import com.baidu.mshield.p102x0.p104d.C4177b;
import com.baidu.mshield.p102x0.p104d.C4179d;
import com.baidu.mshield.p102x0.p111j.C4196a;
import com.baidu.mshield.p102x0.p113l.C4198a;

/* JADX INFO: renamed from: com.baidu.mshield.x0.k.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4197a {

    /* JADX INFO: renamed from: com.baidu.mshield.x0.k.a$a */
    public static class a implements C4196a.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f20832a;

        public a(Context context) {
            this.f20832a = context;
        }

        @Override // com.baidu.mshield.p102x0.p111j.C4196a.b
        /* JADX INFO: renamed from: a */
        public void mo18375a(int i10) {
            C4177b.m18249a(this.f20832a, (C4198a) null);
            C4173a.m18240a(this.f20832a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX INFO: renamed from: a */
    public static void m18378a(Context context, String str) {
        byte b10;
        if (str == null) {
            return;
        }
        try {
            C4134a.m17967b("secac=".concat(str));
            int iHashCode = str.hashCode();
            if (iHashCode != 1083937949) {
                if (iHashCode == 1278732294 && str.equals("com.baidu.mshield.x0.detect.app.fr")) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("com.baidu.mshield.x0.timer.pp.action")) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                m18376a(context);
            } else {
                if (b10 != 1) {
                    return;
                }
                C4175c.m18246a(context);
                C4177b.m18253c(context);
            }
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m18377a(Context context, Intent intent) {
    }

    /* JADX INFO: renamed from: a */
    public static void m18376a(Context context) {
        try {
            C4196a.m18365a(context).m18367a((C4196a.b) new a(context), true);
        } catch (Throwable th2) {
            C4179d.m18270a(th2);
        }
    }
}
