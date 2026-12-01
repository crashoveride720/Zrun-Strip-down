package p710wl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;
import java.util.Iterator;
import kotlin.jvm.internal.C15493b;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p467lq.C15836a;
import p739xn.C20221e0;
import p789zl.C21328y0;

/* JADX INFO: renamed from: wl.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C19738i extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final String f98444a = "SmsService";

    /* JADX INFO: renamed from: b */
    public InterfaceC16571p<? super String, ? super String, C20221e0> f98445b;

    /* JADX INFO: renamed from: a */
    public final void m94244a(InterfaceC16571p<? super String, ? super String, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f98445b = interfaceC16571p;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        context.getClass();
        if (intent == null || !C15526s.m79938b(intent.getAction(), "android.provider.Telephony.SMS_RECEIVED")) {
            return;
        }
        Bundle extras = intent.getExtras();
        Object[] objArr = (Object[]) (extras != null ? extras.get("pdus") : null);
        StringBuilder sb2 = new StringBuilder();
        if (objArr != null) {
            Iterator itM79878a = C15493b.m79878a(objArr);
            while (itM79878a.hasNext()) {
                Object next = itM79878a.next();
                next.getClass();
                SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) next);
                String messageBody = smsMessageCreateFromPdu.getMessageBody();
                sb2.append(messageBody);
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(this.f98444a).mo80953a("短信接受：" + messageBody, new Object[0]);
                String strM99413i = C21328y0.f103277a.m99413i(context, smsMessageCreateFromPdu.getOriginatingAddress());
                aVar.m80962q(this.f98444a).mo80953a("SmsService sender:" + strM99413i + "  content:" + ((Object) sb2) + "  ", new Object[0]);
                if (strM99413i != null && strM99413i.length() != 0) {
                    InterfaceC16571p<? super String, ? super String, C20221e0> interfaceC16571p = this.f98445b;
                    if (interfaceC16571p == null) {
                        C15526s.m79949m("callback");
                        interfaceC16571p = null;
                    }
                    interfaceC16571p.invoke(strM99413i, sb2.toString());
                }
            }
        }
    }
}
