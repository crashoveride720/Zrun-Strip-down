package com.baidu.tts;

import android.content.Context;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.tools.GetCUID;
import java.lang.ref.WeakReference;
import java.util.Hashtable;

/* JADX INFO: renamed from: com.baidu.tts.e3 */
/* JADX INFO: loaded from: classes3.dex */
public class C8011e3 implements InterfaceC8039i3 {

    /* JADX INFO: renamed from: d */
    public static volatile C8011e3 f38757d;

    /* JADX INFO: renamed from: a */
    public Hashtable<WeakReference<Context>, C8004d3> f38758a = new Hashtable<>();

    /* JADX INFO: renamed from: b */
    public WeakReference<Context> f38759b;

    /* JADX INFO: renamed from: c */
    public Hashtable<String, Object> f38760c;

    public C8011e3() {
        Hashtable<String, Object> hashtable = new Hashtable<>();
        this.f38760c = hashtable;
        hashtable.put(EnumC8088q2.CTP.m43022b(), "10");
    }

    /* JADX INFO: renamed from: e */
    public static C8011e3 m42903e() {
        if (f38757d == null) {
            synchronized (C8011e3.class) {
                try {
                    if (f38757d == null) {
                        f38757d = new C8011e3();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38757d;
    }

    /* JADX INFO: renamed from: b */
    public C8004d3 m42904b() {
        WeakReference<Context> weakReference = this.f38759b;
        if (weakReference == null) {
            return null;
        }
        C8004d3 c8004d3 = this.f38758a.get(weakReference);
        if (c8004d3 != null) {
            return c8004d3;
        }
        C8004d3 c8004d4 = new C8004d3(weakReference);
        this.f38758a.put(weakReference, c8004d4);
        return c8004d4;
    }

    /* JADX INFO: renamed from: c */
    public Context m42905c() {
        return this.f38759b.get();
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public String m42906d() {
        try {
            C8004d3 c8004d3M42904b = m42904b();
            if (c8004d3M42904b == null) {
                return null;
            }
            if (c8004d3M42904b.f38683b == null) {
                WeakReference<Context> weakReference = c8004d3M42904b.f38682a;
                c8004d3M42904b.f38683b = GetCUID.getCUID(weakReference == null ? null : weakReference.get());
            }
            return c8004d3M42904b.f38683b;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        Hashtable<WeakReference<Context>, C8004d3> hashtable = this.f38758a;
        if (hashtable != null) {
            hashtable.clear();
        }
        this.f38759b = null;
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void pause() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void resume() {
    }

    public void setContext(Context context) {
        this.f38759b = new WeakReference<>(context);
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void start() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void stop() {
    }
}
