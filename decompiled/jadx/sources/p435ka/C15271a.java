package p435ka;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import ca.C2158a;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16556a;
import p687vo.C19601a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: ka.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C15271a {

    /* JADX INFO: renamed from: a */
    public static final C15271a f82600a = new C15271a();

    /* JADX INFO: renamed from: b */
    public static boolean f82601b = true;

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20227i f82602c = C20228j.m95603a(b.f82605f);

    /* JADX INFO: renamed from: d */
    public static final DateFormat f82603d = new SimpleDateFormat("ddhhmmssSSS", Locale.US);

    /* JADX INFO: renamed from: e */
    public static final AtomicLong f82604e = new AtomicLong();

    /* JADX INFO: renamed from: ka.a$a */
    public static final class a extends Handler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper) {
            super(looper);
            looper.getClass();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            message.getClass();
            Bundle data = message.getData();
            if (data != null) {
                if (data.getInt("PARTS_COUNT", 0) > 20) {
                    try {
                        Thread.sleep(5L);
                    } catch (InterruptedException e10) {
                        C2158a.m9159b(e10);
                    }
                }
                String string = data.getString("VALUE");
                if (string == null) {
                    string = "null";
                }
                Log.v(data.getString("TAG"), string);
            }
        }
    }

    /* JADX INFO: renamed from: ka.a$b */
    public static final class b extends AbstractC15528u implements InterfaceC16556a<a> {

        /* JADX INFO: renamed from: f */
        public static final b f82605f = new b();

        public b() {
            super(0);
        }

        @Override // no.InterfaceC16556a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            HandlerThread handlerThread = new HandlerThread("OkHttpProfiler", 10);
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            looper.getClass();
            return new a(looper);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final synchronized String m79029b() {
        if (!f82601b) {
            return "";
        }
        String str = f82603d.format(new Date());
        str.getClass();
        long j10 = Long.parseLong(str);
        AtomicLong atomicLong = f82604e;
        long j11 = atomicLong.get();
        if (j10 <= j11) {
            j10 = 1 + j11;
        }
        atomicLong.set(j10);
        String string = Long.toString(j10, C19601a.m93794a(36));
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: f */
    public static final void m79030f(String str, long j10, Integer num, String str2, String str3) {
        str.getClass();
        if (f82601b) {
            C15271a c15271a = f82600a;
            c15271a.m79035d(str, EnumC15272b.RESPONSE_BODY, str2);
            c15271a.m79036e(str, EnumC15272b.RESPONSE_STATUS, String.valueOf(num), 0);
            c15271a.m79036e(str, EnumC15272b.RESPONSE_ERROR, str3, 0);
            c15271a.m79036e(str, EnumC15272b.RESPONSE_TIME, String.valueOf(System.currentTimeMillis() - j10), 0);
            c15271a.m79036e(str, EnumC15272b.RESPONSE_END, "-->", 0);
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m79031g(String str, String str2, String str3, Map<String, ? extends List<String>> map, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        map.getClass();
        if (f82601b) {
            C15271a c15271a = f82600a;
            c15271a.m79033a(str, EnumC15272b.REQUEST_METHOD, str3);
            c15271a.m79033a(str, EnumC15272b.REQUEST_URL, str2);
            c15271a.m79033a(str, EnumC15272b.REQUEST_TIME, String.valueOf(System.currentTimeMillis()));
            for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                String string = entry.getValue().toString();
                if (string.length() > 2) {
                    string = string.substring(1, string.length() - 1);
                }
                f82600a.m79033a(str, EnumC15272b.REQUEST_HEADER, key + ": " + string);
            }
            f82600a.m79035d(str, EnumC15272b.REQUEST_BODY, str4);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m79032h(String str, long j10, int i10, Map<String, ? extends List<String>> map, String str2) {
        str.getClass();
        map.getClass();
        if (f82601b) {
            C15271a c15271a = f82600a;
            c15271a.m79035d(str, EnumC15272b.RESPONSE_BODY, str2);
            c15271a.m79036e(str, EnumC15272b.RESPONSE_STATUS, String.valueOf(i10), 0);
            for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                String string = entry.getValue().toString();
                if (string.length() > 2) {
                    string = string.substring(1, string.length() - 1);
                }
                f82600a.m79036e(str, EnumC15272b.RESPONSE_HEADER, key + ':' + string, 0);
            }
            C15271a c15271a2 = f82600a;
            c15271a2.m79036e(str, EnumC15272b.RESPONSE_TIME, String.valueOf(System.currentTimeMillis() - j10), 0);
            c15271a2.m79036e(str, EnumC15272b.RESPONSE_END, "-->", 0);
        }
    }

    @SuppressLint({"LogNotTimber"})
    /* JADX INFO: renamed from: a */
    public final void m79033a(String str, EnumC15272b enumC15272b, String str2) {
        String str3 = "OKPRFL_" + str + '_' + enumC15272b.m79039b();
        if (str2 != null) {
            Log.v(str3, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public final a m79034c() {
        return (a) f82602c.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final void m79035d(String str, EnumC15272b enumC15272b, String str2) {
        if (str2 == null) {
            return;
        }
        int length = str2.length();
        int i10 = 0;
        if (length <= 4000) {
            m79036e(str, enumC15272b, str2, 0);
            return;
        }
        int i11 = length / 4000;
        if (i11 < 0) {
            return;
        }
        while (true) {
            int i12 = i10 * 4000;
            int i13 = i12 + 4000;
            if (i13 > length) {
                i13 = length;
            }
            m79036e(str, enumC15272b, str2.substring(i12, i13), i11);
            if (i10 == i11) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m79036e(String str, EnumC15272b enumC15272b, String str2, int i10) {
        if (str2 == null) {
            return;
        }
        Message messageObtainMessage = m79034c().obtainMessage();
        messageObtainMessage.getClass();
        String str3 = "OKPRFL_" + str + '_' + enumC15272b.m79039b();
        Bundle bundle = new Bundle();
        bundle.putString("TAG", str3);
        bundle.putString("VALUE", str2);
        bundle.putInt("PARTS_COUNT", i10);
        messageObtainMessage.setData(bundle);
        m79034c().sendMessage(messageObtainMessage);
    }
}
