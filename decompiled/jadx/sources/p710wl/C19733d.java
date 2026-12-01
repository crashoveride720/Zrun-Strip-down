package p710wl;

import android.content.ContentResolver;
import android.content.Context;
import android.telephony.PhoneStateListener;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p467lq.C15836a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: wl.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C19733d extends PhoneStateListener {

    /* JADX INFO: renamed from: e */
    public static final a f98434e = new a(null);

    /* JADX INFO: renamed from: a */
    public Context f98435a;

    /* JADX INFO: renamed from: b */
    public int f98436b;

    /* JADX INFO: renamed from: c */
    public ContentResolver f98437c;

    /* JADX INFO: renamed from: d */
    public InterfaceC16571p<? super Integer, ? super String, C20221e0> f98438d;

    public C19733d(Context context) {
        context.getClass();
        this.f98435a = context;
        this.f98437c = context.getContentResolver();
    }

    /* JADX INFO: renamed from: a */
    public final void m94243a(InterfaceC16571p<? super Integer, ? super String, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f98438d = interfaceC16571p;
    }

    @Override // android.telephony.PhoneStateListener
    public void onCallStateChanged(int i10, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        InterfaceC16571p<? super Integer, ? super String, C20221e0> interfaceC16571p = null;
        if (i10 == 0) {
            C15836a.f84054a.m80962q("AppManager/CallService").mo80953a("电话挂断！", new Object[0]);
            InterfaceC16571p<? super Integer, ? super String, C20221e0> interfaceC16571p2 = this.f98438d;
            if (interfaceC16571p2 == null) {
                C15526s.m79949m("callback");
            } else {
                interfaceC16571p = interfaceC16571p2;
            }
            interfaceC16571p.invoke(0, str);
        } else if (i10 == 1) {
            C15836a.f84054a.m80962q("AppManager/CallService").mo80953a("电话响铃！", new Object[0]);
            InterfaceC16571p<? super Integer, ? super String, C20221e0> interfaceC16571p3 = this.f98438d;
            if (interfaceC16571p3 == null) {
                C15526s.m79949m("callback");
            } else {
                interfaceC16571p = interfaceC16571p3;
            }
            interfaceC16571p.invoke(1, str);
        }
        this.f98436b = i10;
    }

    /* JADX INFO: renamed from: wl.d$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
