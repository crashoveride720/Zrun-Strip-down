package com.artillery.wechat.helper;

import com.artillery.wechat.helper.C2772c0;
import com.blankj.utilcode.util.C8193e;
import java.io.IOException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.nio.channels.UnresolvedAddressException;
import java.util.Iterator;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p666uo.C19134r;
import p666uo.InterfaceC19125i;
import p687vo.C19614g0;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: com.artillery.wechat.helper.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2772c0 {

    /* JADX INFO: renamed from: a */
    public static final C2772c0 f13164a = new C2772c0();

    /* JADX INFO: renamed from: a */
    public final EnumC2774d0 m12046a(Throwable th2, Boolean bool) {
        Object next;
        th2.getClass();
        Iterator it = m12048a(th2).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!f13164a.m12050c((Throwable) next));
        Throwable th3 = (Throwable) next;
        if (th3 != null) {
            th2 = th3;
        }
        if (C15526s.m79938b(bool, Boolean.FALSE) && m12050c(th2)) {
            return EnumC2774d0.NO_NETWORK;
        }
        if ((th2 instanceof UnknownHostException) || (th2 instanceof UnresolvedAddressException)) {
            return EnumC2774d0.DNS;
        }
        if ((th2 instanceof SSLHandshakeException) || (th2 instanceof SSLException)) {
            return EnumC2774d0.TLS;
        }
        if ((th2 instanceof ConnectException) || (th2 instanceof NoRouteToHostException)) {
            return EnumC2774d0.CONNECT_FAILED;
        }
        if (!(th2 instanceof SocketTimeoutException)) {
            if (th2 instanceof SocketException) {
                return EnumC2774d0.CONNECT_FAILED;
            }
            return th2 instanceof IOException ? EnumC2774d0.NETWORK_IO : EnumC2774d0.UNKNOWN;
        }
        String message = th2.getMessage();
        if (message == null) {
            message = "";
        }
        return C19614g0.m93891Y(message, "connect", true) ? EnumC2774d0.CONNECT_TIMEOUT : EnumC2774d0.READ_TIMEOUT;
    }

    /* JADX INFO: renamed from: b */
    public final String m12049b(Throwable th2, Boolean bool) {
        th2.getClass();
        EnumC2774d0 enumC2774d0M12046a = m12046a(th2, bool);
        String simpleName = th2.getClass().getSimpleName();
        String message = th2.getMessage();
        if (message == null) {
            message = "";
        }
        return "category=" + enumC2774d0M12046a + " exception=" + simpleName + " message=" + message;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12050c(Throwable th2) {
        return (th2 instanceof IOException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnresolvedAddressException) || (th2 instanceof SSLException);
    }

    /* JADX INFO: renamed from: b */
    public static final Throwable m12045b(Throwable th2) {
        th2.getClass();
        return th2.getCause();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m12044a(C2772c0 c2772c0, Throwable th2, Boolean bool, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = c2772c0.m12047a();
        }
        return c2772c0.m12049b(th2, bool);
    }

    /* JADX INFO: renamed from: a */
    public final Boolean m12047a() {
        Object objM95611b;
        try {
            C20233o.a aVar = C20233o.f100018b;
            objM95611b = C20233o.m95611b(Boolean.valueOf(C8193e.m43453c()));
        } catch (Throwable th2) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
        }
        if (C20233o.m95616g(objM95611b)) {
            objM95611b = null;
        }
        return (Boolean) objM95611b;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC19125i m12048a(Throwable th2) {
        return C19134r.m92588n(th2, new InterfaceC16567l() { // from class: i8.b
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return C2772c0.m12045b((Throwable) obj);
            }
        });
    }
}
