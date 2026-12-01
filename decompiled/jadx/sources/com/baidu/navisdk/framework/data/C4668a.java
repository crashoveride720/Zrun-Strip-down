package com.baidu.navisdk.framework.data;

import android.os.Looper;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.data.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4668a {

    /* JADX INFO: renamed from: a */
    private final Object f22306a = new Object();

    /* JADX INFO: renamed from: b */
    private final Map<String, Object> f22307b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map<String, C1014a0<C4669b>> f22308c = new HashMap();

    /* JADX INFO: renamed from: d */
    private Thread f22309d;

    /* JADX INFO: renamed from: c */
    private boolean m21116c() {
        if (this.f22309d == null) {
            this.f22309d = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == this.f22309d;
    }

    /* JADX INFO: renamed from: a */
    public <T> T m21117a(String str) {
        T t10;
        synchronized (this.f22306a) {
            t10 = (T) this.f22307b.get(str);
        }
        if (t10 != null) {
            return t10;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public C4668a m21121b(String str, Object obj) {
        C1014a0<C4669b> c1014a0;
        EnumC7268i enumC7268i = EnumC7268i.F_BASE;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("DataCenter", str + SystemInfoUtil.COMMA + obj);
        }
        synchronized (this.f22306a) {
            this.f22307b.put(str, obj);
            c1014a0 = this.f22308c.get(str);
        }
        if (c1014a0 != null) {
            if (!m21116c()) {
                c1014a0.postValue(new C4669b(str, obj));
                return this;
            }
            c1014a0.setValue(new C4669b(str, obj));
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public <T> T m21118a(String str, T t10) {
        return !m21122c(str) ? t10 : (T) m21117a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m21119a() {
        synchronized (this.f22306a) {
            this.f22307b.clear();
            this.f22308c.clear();
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m21122c(String str) {
        boolean zContainsKey;
        synchronized (this.f22306a) {
            zContainsKey = this.f22307b.containsKey(str);
        }
        return zContainsKey;
    }

    /* JADX INFO: renamed from: b */
    public static C4668a m21115b() {
        return new C4668a();
    }

    /* JADX INFO: renamed from: b */
    public C1014a0<C4669b> m21120b(String str) {
        C1014a0<C4669b> c1014a0;
        synchronized (this.f22306a) {
            try {
                c1014a0 = this.f22308c.get(str);
                if (c1014a0 == null) {
                    c1014a0 = new C1014a0<>();
                    if (this.f22307b.containsKey(str)) {
                        c1014a0.setValue(new C4669b(str, this.f22307b.get(str)));
                    }
                    this.f22308c.put(str, c1014a0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c1014a0;
    }
}
