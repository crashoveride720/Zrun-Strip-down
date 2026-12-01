package com.baidu.navisdk.module.userclassification;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b;
import com.baidu.navisdk.util.worker.lite.C7424a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5366f {

    /* JADX INFO: renamed from: a */
    private final HashSet<InterfaceC5365e> f26213a;

    /* JADX INFO: renamed from: b */
    private final HashMap<String, JSONObject> f26214b;

    /* JADX INFO: renamed from: c */
    private final C5364d f26215c;

    /* JADX INFO: renamed from: d */
    private final C5361a f26216d;

    /* JADX INFO: renamed from: e */
    private final AtomicInteger f26217e;

    /* JADX INFO: renamed from: f */
    private JSONObject f26218f;

    /* JADX INFO: renamed from: g */
    private JSONObject f26219g;

    /* JADX INFO: renamed from: h */
    private volatile boolean f26220h;

    /* JADX INFO: renamed from: i */
    private long f26221i;

    /* JADX INFO: renamed from: j */
    private boolean f26222j;

    /* JADX INFO: renamed from: k */
    private Handler f26223k;

    /* JADX INFO: renamed from: l */
    private HandlerThread f26224l;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.f$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            C5366f.this.m25723a(message);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.f$d */
    public class d extends AbstractRunnableC7425b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC5365e f26231a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Set f26232b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f26233c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f26234d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ long f26235e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C5366f c5366f, String str, InterfaceC5365e interfaceC5365e, Set set, Map map, boolean z10, long j10) {
            super(str);
            this.f26231a = interfaceC5365e;
            this.f26232b = set;
            this.f26233c = map;
            this.f26234d = z10;
            this.f26235e = j10;
        }

        @Override // com.baidu.navisdk.util.worker.lite.AbstractRunnableC7425b, java.lang.Runnable
        public void run() {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(AbstractCallableC7422g.TAG, "notifyConfigsListener::thread --> listener = " + this.f26231a + ", configKeys = " + this.f26232b);
            }
            this.f26231a.mo22783a(this.f26233c, this.f26234d, this.f26235e);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.f$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        JSONObject f26236a;

        /* JADX INFO: renamed from: b */
        JSONObject f26237b;

        public e(JSONObject jSONObject, JSONObject jSONObject2) {
            this.f26236a = jSONObject;
            this.f26237b = jSONObject2;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.f$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        private static final C5366f f26238a = new C5366f(null);
    }

    private C5366f() {
        this.f26213a = new HashSet<>();
        this.f26214b = new HashMap<>();
        this.f26215c = new C5364d();
        this.f26216d = new C5361a();
        this.f26217e = new AtomicInteger(0);
        if (C4820j.m21708c()) {
            return;
        }
        HandlerThread handlerThread = new HandlerThread("UserClassConfigRepository");
        this.f26224l = handlerThread;
        handlerThread.start();
        this.f26223k = new a(this.f26224l.getLooper());
    }

    /* JADX INFO: renamed from: a */
    private void m25724a(InterfaceC5365e interfaceC5365e, boolean z10) {
        Map<String, JSONObject> map;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserClassConfigRepository", "notifyConfigsListener --> listener = " + interfaceC5365e + ", isUpdated = " + this.f26220h + ", isSync = " + z10);
        }
        if (interfaceC5365e == null || !this.f26220h) {
            return;
        }
        boolean z11 = this.f26222j;
        long j10 = this.f26221i;
        Set<String> setMo22782a = interfaceC5365e.mo22782a();
        if (setMo22782a == null || setMo22782a.isEmpty()) {
            map = new HashMap<>(this.f26214b);
        } else {
            map = new HashMap<>();
            for (String str : setMo22782a) {
                map.put(str, this.f26214b.get(str));
            }
        }
        Map<String, JSONObject> map2 = map;
        if (!z10) {
            C7424a.m39131a((AbstractRunnableC7425b) new d(this, "UserClassConfigRepository::notifyConfigListener", interfaceC5365e, setMo22782a, map2, z11, j10), 10002);
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.COMMON;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("UserClassConfigRepository", "notifyConfigsListener --> listener = " + interfaceC5365e + ", configKeys = " + setMo22782a);
        }
        interfaceC5365e.mo22783a(map2, z11, j10);
    }

    /* JADX INFO: renamed from: b */
    private void m25732b() {
        this.f26221i = System.currentTimeMillis();
        this.f26220h = true;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserClassConfigRepository", "notifyAllConfigsListener --> configsSize = " + this.f26214b.size() + ", mUpdateTime = " + this.f26221i + ", isFromOnline = " + this.f26222j);
        }
        for (InterfaceC5365e interfaceC5365e : this.f26213a) {
            if (interfaceC5365e != null) {
                m25735c(interfaceC5365e);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m25734c(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserClassConfigRepository", "registerConfigListenerInner --> message = " + message);
        }
        Object obj = message.obj;
        if (obj instanceof InterfaceC5365e) {
            this.f26213a.add((InterfaceC5365e) obj);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m25736d(Message message) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserClassConfigRepository", "unregisterConfigListenerInner --> message = " + message);
        }
        Object obj = message.obj;
        if (obj instanceof InterfaceC5365e) {
            this.f26213a.remove((InterfaceC5365e) obj);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m25735c(InterfaceC5365e interfaceC5365e) {
        m25724a(interfaceC5365e, false);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.f$b */
    public class b implements InterfaceC5362b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f26226a;

        public b(Context context) {
            this.f26226a = context;
        }

        @Override // com.baidu.navisdk.module.userclassification.InterfaceC5362b
        /* JADX INFO: renamed from: a */
        public void mo25701a(JSONObject jSONObject, JSONObject jSONObject2) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UserClassConfigRepository", "requestConfigs::onConfigsLoaded! userGroup = " + jSONObject2);
            }
            String strOptString = jSONObject.optString("etag", "");
            boolean zIsEmpty = TextUtils.isEmpty(strOptString);
            C5366f c5366f = C5366f.this;
            if (zIsEmpty) {
                c5366f.f26218f = null;
            } else {
                c5366f.f26218f = jSONObject;
            }
            C5366f.this.f26219g = jSONObject2;
            C5366f.this.m25722a(this.f26226a, strOptString);
        }

        @Override // com.baidu.navisdk.module.userclassification.InterfaceC5362b
        /* JADX INFO: renamed from: a */
        public void mo25700a(int i10, JSONObject jSONObject) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UserClassConfigRepository", "requestConfigs::onDataNotAvailable --> errorCode = " + i10 + ", userGroup = " + jSONObject);
            }
            C5366f.this.f26218f = null;
            C5366f.this.f26219g = jSONObject;
            C5366f.this.m25722a(this.f26226a, "");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.userclassification.f$c */
    public class c implements InterfaceC5362b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f26228a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f26229b;

        public c(Context context, String str) {
            this.f26228a = context;
            this.f26229b = str;
        }

        @Override // com.baidu.navisdk.module.userclassification.InterfaceC5362b
        /* JADX INFO: renamed from: a */
        public void mo25700a(int i10, JSONObject jSONObject) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UserClassConfigRepository", "requestCloudConfigs::onDataNotAvailable --> errorCode = " + i10 + ", userGroup = " + jSONObject);
            }
            C5366f c5366f = C5366f.this;
            if (i10 != 304) {
                c5366f.m25722a(this.f26228a, this.f26229b);
                return;
            }
            JSONObject jSONObject2 = c5366f.f26218f;
            if (jSONObject == null) {
                jSONObject = C5366f.this.f26219g;
            }
            c5366f.m25729a(jSONObject2, jSONObject, true);
        }

        @Override // com.baidu.navisdk.module.userclassification.InterfaceC5362b
        /* JADX INFO: renamed from: a */
        public void mo25701a(JSONObject jSONObject, JSONObject jSONObject2) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UserClassConfigRepository", "requestCloudConfigs::onConfigsLoaded! userGroup = " + jSONObject2);
            }
            C5366f c5366f = C5366f.this;
            if (jSONObject2 == null) {
                jSONObject2 = c5366f.f26219g;
            }
            c5366f.m25729a(jSONObject, jSONObject2, true);
        }
    }

    public /* synthetic */ C5366f(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: b */
    public void m25740b(InterfaceC5365e interfaceC5365e) {
        Handler handler;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserClassConfigRepository", "unregisterConfigListener --> listener = " + interfaceC5365e);
        }
        if (interfaceC5365e == null || (handler = this.f26223k) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage(2);
        messageObtainMessage.obj = interfaceC5365e;
        this.f26223k.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: renamed from: b */
    private void m25733b(Message message) {
        this.f26222j = message.arg1 == 0;
        this.f26214b.clear();
        Object obj = message.obj;
        if (!(obj instanceof e)) {
            m25732b();
            return;
        }
        e eVar = (e) obj;
        this.f26214b.put("usergroup", eVar.f26236a);
        JSONObject jSONObject = eVar.f26237b;
        if (jSONObject == null) {
            m25732b();
        } else {
            m25728a(jSONObject);
            m25732b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5366f m25719a() {
        return f.f26238a;
    }

    /* JADX INFO: renamed from: a */
    public void m25739a(InterfaceC5365e interfaceC5365e) {
        Handler handler;
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserClassConfigRepository", "registerConfigListener --> listener = " + interfaceC5365e);
        }
        if (interfaceC5365e == null || (handler = this.f26223k) == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage(1);
        messageObtainMessage.obj = interfaceC5365e;
        this.f26223k.sendMessage(messageObtainMessage);
        if (this.f26220h) {
            m25724a(interfaceC5365e, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25738a(Context context) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserClassConfigRepository", "requestConfigs --> context = " + context);
        }
        this.f26220h = false;
        this.f26221i = 0L;
        this.f26222j = false;
        this.f26217e.set(0);
        this.f26215c.m25718a(context, "", new b(context));
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m25737a(String str) {
        if (this.f26220h) {
            return (JSONObject) new HashMap(this.f26214b).get(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25722a(Context context, String str) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("requestCloudConfigs --> context = ");
            sb2.append(context);
            sb2.append(", etag = ");
            sb2.append(str);
            sb2.append(", onlineRequestCount = ");
            sb2.append(this.f26217e.get());
            sb2.append(", mLocalConfigsIsNull = ");
            sb2.append(this.f26218f == null);
            enumC7268i.m38122e("UserClassConfigRepository", sb2.toString());
        }
        if (this.f26217e.getAndIncrement() >= 3) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("UserClassConfigRepository", "requestCloudConfigs --> cloud request more than 3, and local configs is ".concat(this.f26218f == null ? "null" : "not null"));
            }
            m25729a(this.f26218f, this.f26219g, false);
            return;
        }
        this.f26216d.m25699a(context, str, new c(context, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25729a(JSONObject jSONObject, JSONObject jSONObject2, boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("UserClassConfigRepository", "parseConfigData --> configs = " + jSONObject + ", isFromOnline = " + z10);
        }
        Handler handler = this.f26223k;
        if (handler == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage(0);
        messageObtainMessage.arg1 = !z10 ? 1 : 0;
        messageObtainMessage.obj = new e(jSONObject2, jSONObject);
        this.f26223k.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25723a(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            m25733b(message);
        } else if (i10 == 1) {
            m25734c(message);
        } else {
            if (i10 != 2) {
                return;
            }
            m25736d(message);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25728a(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                this.f26214b.put(next, jSONObjectOptJSONObject);
            }
        }
    }
}
