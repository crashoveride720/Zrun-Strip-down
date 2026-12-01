package com.baidu.navisdk.util.common;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.baidu.platform.comapi.UIMsg;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.f0 */
/* JADX INFO: loaded from: classes3.dex */
public class C7263f0 {

    /* JADX INFO: renamed from: h */
    private static final Object f34703h = new Object();

    /* JADX INFO: renamed from: i */
    private static final SimpleDateFormat f34704i = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.getDefault());

    /* JADX INFO: renamed from: a */
    private final Context f34705a;

    /* JADX INFO: renamed from: b */
    private final String f34706b;

    /* JADX INFO: renamed from: c */
    private HandlerThread f34707c;

    /* JADX INFO: renamed from: d */
    private Handler f34708d;

    /* JADX INFO: renamed from: e */
    private final b<String, Long> f34709e;

    /* JADX INFO: renamed from: f */
    private final b<String, ArrayList<Long>> f34710f;

    /* JADX INFO: renamed from: g */
    private volatile boolean f34711g;

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.f0$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            String[] strArrSplit;
            int length;
            Object obj = message.obj;
            if (!(obj instanceof String) || (length = (strArrSplit = ((String) obj).split("::")).length) < 2) {
                return;
            }
            int i10 = length - 1;
            String[] strArr = new String[i10];
            String str = "null";
            for (int i11 = 0; i11 < length; i11++) {
                if (i11 == i10) {
                    str = strArrSplit[i10];
                } else {
                    strArr[i11] = strArrSplit[i11];
                }
            }
            try {
                long j10 = Long.parseLong(str);
                int i12 = message.what;
                if (i12 == -1) {
                    C7263f0.this.m38070a(j10);
                    return;
                }
                if (i12 == 0) {
                    C7263f0.this.m38076c(j10, strArr);
                } else if (i12 == 1) {
                    C7263f0.this.m38074b(j10, strArr);
                } else {
                    if (i12 != 2) {
                        return;
                    }
                    C7263f0.this.m38078d(j10, strArr);
                }
            } catch (Exception e10) {
                EnumC7268i.COMMON.m38122e("PerformanceMonitor", "handleMessage --> e = " + e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.util.common.f0$b */
    public static class b<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: a */
        private final int f34713a;

        public b(int i10) {
            super(((int) Math.ceil(((double) i10) / 0.75d)) + 1, 0.75f, false);
            this.f34713a = i10;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            return size() > this.f34713a;
        }
    }

    public C7263f0(Context context, String str) {
        this.f34707c = null;
        this.f34708d = null;
        this.f34709e = new b<>(UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE);
        this.f34710f = new b<>(200);
        this.f34711g = false;
        this.f34705a = context;
        this.f34706b = str;
        m38069a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38070a(long j10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            if (!this.f34711g) {
                enumC7268i.m38122e("PerformanceMonitor", "destroy --> performance monitor is not init!");
                return;
            }
            enumC7268i.m38122e("PerformanceMonitor", "destroy --> DestroyTime: destroy at " + f34704i.format(new Date(j10)) + " !");
            synchronized (f34703h) {
                try {
                    this.f34709e.clear();
                    this.f34710f.clear();
                    Handler handler = this.f34708d;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                    HandlerThread handlerThread = this.f34707c;
                    if (handlerThread != null) {
                        handlerThread.quit();
                    }
                    this.f34708d = null;
                    this.f34707c = null;
                    this.f34711g = false;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m38074b(long j10, String... strArr) {
        Long lRemove;
        Context context;
        if (EnumC7268i.COMMON.m38120d()) {
            int length = strArr == null ? 0 : strArr.length;
            StringBuilder sb2 = new StringBuilder();
            if (length == 0) {
                sb2.append("null");
            }
            for (int i10 = 0; i10 < length; i10++) {
                String str = strArr[i10];
                if (i10 != 0) {
                    sb2.append("::");
                }
                if (TextUtils.isEmpty(str)) {
                    str = "null";
                }
                sb2.append(str);
            }
            String string = sb2.toString();
            if (!this.f34711g) {
                EnumC7268i.COMMON.m38122e("PerformanceMonitor", "recordStart --> performance monitor is not init!");
                return;
            }
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            enumC7268i.m38122e("PerformanceMonitor", "recordEnd --> EndRecordTime: end execute \"" + string + "\" at " + f34704i.format(new Date(j10)) + " !");
            synchronized (f34703h) {
                try {
                    this.f34709e.put(string + "::end", Long.valueOf(j10));
                    ArrayList<Long> arrayList = this.f34710f.get(string + "::start");
                    lRemove = (arrayList == null || arrayList.isEmpty()) ? null : arrayList.remove(0);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (lRemove == null) {
                enumC7268i.m38122e("PerformanceMonitor", "CostTime: execute \"" + string + "\" can not find start time !!!");
                return;
            }
            long jLongValue = j10 - lRemove.longValue();
            if (jLongValue > 300 && (context = this.f34705a) != null) {
                try {
                    Toast.makeText(context, "WARNING!!! Execute \"" + string + "\" cost " + jLongValue + "ms!", 0).show();
                } catch (Exception e10) {
                    EnumC7268i.COMMON.m38122e("PerformanceMonitor", "recordEnd --> showToast exception, e = " + e10);
                }
            }
            EnumC7268i.COMMON.m38122e("PerformanceMonitor", "CostTime: execute \"" + string + "\" cost " + jLongValue + "ms !");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m38076c(long j10, String... strArr) {
        if (EnumC7268i.COMMON.m38120d()) {
            int length = strArr == null ? 0 : strArr.length;
            StringBuilder sb2 = new StringBuilder();
            if (length == 0) {
                sb2.append("null");
            }
            for (int i10 = 0; i10 < length; i10++) {
                String str = strArr[i10];
                if (i10 != 0) {
                    sb2.append("::");
                }
                if (TextUtils.isEmpty(str)) {
                    str = "null";
                }
                sb2.append(str);
            }
            sb2.append("::start");
            String string = sb2.toString();
            if (!this.f34711g) {
                EnumC7268i.COMMON.m38122e("PerformanceMonitor", "recordStart --> performance monitor is not init!");
                return;
            }
            EnumC7268i.COMMON.m38122e("PerformanceMonitor", "recordStart --> StartRecordTime: start execute \"" + string + "\" at " + f34704i.format(new Date(j10)) + " !");
            synchronized (f34703h) {
                try {
                    this.f34709e.put(string, Long.valueOf(j10));
                    ArrayList<Long> arrayList = this.f34710f.get(string);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.f34710f.put(string, arrayList);
                    }
                    arrayList.add(Long.valueOf(j10));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m38078d(long j10, String... strArr) {
        if (EnumC7268i.COMMON.m38120d()) {
            int length = strArr == null ? 0 : strArr.length;
            StringBuilder sb2 = new StringBuilder();
            if (length == 0) {
                sb2.append("null");
            }
            for (int i10 = 0; i10 < length; i10++) {
                String str = strArr[i10];
                if (i10 != 0) {
                    sb2.append("::");
                }
                if (TextUtils.isEmpty(str)) {
                    str = "null";
                }
                sb2.append(str);
            }
            String string = sb2.toString();
            if (!this.f34711g) {
                EnumC7268i.COMMON.m38122e("PerformanceMonitor", "removeRecord --> performance monitor is not init!");
                return;
            }
            EnumC7268i.COMMON.m38122e("PerformanceMonitor", "removeRecord --> RemoveRecordTime: remove \"" + string + "\" at " + f34704i.format(new Date(j10)) + " !");
            String strConcat = string.concat("::start");
            String strConcat2 = string.concat("::end");
            synchronized (f34703h) {
                this.f34710f.remove(strConcat);
                this.f34709e.remove(strConcat);
                this.f34709e.remove(strConcat2);
            }
        }
    }

    public C7263f0(Context context) {
        this(context, "BNPerformanceMonitorThread");
    }

    /* JADX INFO: renamed from: a */
    private void m38069a() {
        if (!EnumC7268i.COMMON.m38120d() || this.f34711g) {
            return;
        }
        synchronized (f34703h) {
            try {
                if (!this.f34711g) {
                    m38073b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38079a(String... strArr) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m38069a();
            String strM38068a = m38068a(jCurrentTimeMillis, strArr);
            if (TextUtils.isEmpty(strM38068a)) {
                enumC7268i.m38122e("PerformanceMonitor", "recordEnd --> key is null, return!");
                return;
            }
            Handler handler = this.f34708d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = 1;
                messageObtainMessage.obj = strM38068a;
                this.f34708d.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m38068a(long j10, String... strArr) {
        int length = strArr == null ? 0 : strArr.length;
        StringBuilder sb2 = new StringBuilder();
        if (length == 0) {
            sb2.append("null::");
            sb2.append(j10);
            return sb2.toString();
        }
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            if (i10 != 0) {
                sb2.append("::");
            }
            if (TextUtils.isEmpty(str)) {
                str = "null";
            }
            sb2.append(str);
        }
        sb2.append("::");
        sb2.append(j10);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    private void m38073b() {
        this.f34711g = true;
        HandlerThread handlerThread = new HandlerThread(this.f34706b);
        this.f34707c = handlerThread;
        handlerThread.start();
        this.f34708d = new a(this.f34707c.getLooper());
    }

    /* JADX INFO: renamed from: b */
    public void m38080b(String... strArr) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m38069a();
            String strM38068a = m38068a(jCurrentTimeMillis, strArr);
            if (TextUtils.isEmpty(strM38068a)) {
                enumC7268i.m38122e("PerformanceMonitor", "recordStart --> key is null, return!");
                return;
            }
            Handler handler = this.f34708d;
            if (handler != null) {
                Message messageObtainMessage = handler.obtainMessage();
                messageObtainMessage.what = 0;
                messageObtainMessage.obj = strM38068a;
                this.f34708d.sendMessage(messageObtainMessage);
            }
        }
    }
}
