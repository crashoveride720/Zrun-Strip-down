package com.baidu.tts;

import android.content.Context;
import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import com.baidu.tts.tools.FileTools;
import com.baidu.tts.tools.ResourceTools;
import com.baidu.tts.tools.StringTool;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.baidu.tts.j */
/* JADX INFO: loaded from: classes3.dex */
public class C8042j {

    /* JADX INFO: renamed from: c */
    public static volatile C8042j f38900c;

    /* JADX INFO: renamed from: a */
    public C8059l3<C8073o, C8073o.a> f38901a = new C8059l3<>();

    /* JADX INFO: renamed from: b */
    public C8059l3<C8061m, C8061m.a> f38902b = new C8059l3<>();

    /* JADX INFO: renamed from: com.baidu.tts.j$a */
    public class a implements Callable<C8061m.a> {

        /* JADX INFO: renamed from: a */
        public C8001d0.b f38903a;

        public a(C8001d0.b bVar) {
            this.f38903a = bVar;
        }

        @Override // java.util.concurrent.Callable
        public C8061m.a call() throws Exception {
            C8061m.a aVar = new C8061m.a();
            C8004d3 c8004d3M42904b = C8011e3.m42903e().m42904b();
            if (c8004d3M42904b == null) {
                aVar.m42992a(C7997c3.m42859a().m42860a(EnumC8131x2.f39333F0));
                return aVar;
            }
            C8001d0.b bVar = this.f38903a;
            String str = bVar.f38659p;
            String str2 = bVar.f39267f;
            String str3 = bVar.f38660q;
            String str4 = bVar.f38658o;
            if (StringTool.isEmpty(str4)) {
                if (c8004d3M42904b.f38684c == null) {
                    WeakReference<Context> weakReference = c8004d3M42904b.f38682a;
                    c8004d3M42904b.f38684c = FileTools.jointPathAndName(ResourceTools.getAppFilesDirPath(weakReference == null ? null : weakReference.get()), "baidu_tts_license");
                }
                str4 = c8004d3M42904b.f38684c;
            }
            LoggerProxy.m42870d("AuthClient", "appCode=" + str);
            LoggerProxy.m42870d("AuthClient", "licenseFilePath=" + str4);
            C8061m c8061m = new C8061m();
            c8061m.f39003a = str;
            c8061m.f39004b = str2;
            c8061m.f39005c = str3;
            c8061m.f39006d = str4;
            return (C8061m.a) C8042j.this.f38902b.m42988a(c8061m);
        }
    }

    /* JADX INFO: renamed from: com.baidu.tts.j$b */
    public class b implements Callable<C8073o.a> {

        /* JADX INFO: renamed from: a */
        public C8008e0 f38905a;

        public b(C8008e0 c8008e0) {
            this.f38905a = c8008e0;
        }

        @Override // java.util.concurrent.Callable
        public C8073o.a call() throws Exception {
            C8008e0 c8008e0 = this.f38905a;
            String str = c8008e0.f38729g;
            String str2 = c8008e0.f38733k;
            String str3 = c8008e0.f38734l;
            String str4 = c8008e0.f38735m;
            String str5 = c8008e0.f38739q;
            LoggerProxy.m42870d("AuthClient", "pid=" + str);
            LoggerProxy.m42870d("AuthClient", "key=" + str4);
            LoggerProxy.m42870d("AuthClient", "ak=" + str2);
            LoggerProxy.m42870d("AuthClient", "sk=" + str3);
            C8073o c8073o = new C8073o();
            c8073o.f39045a = str;
            c8073o.f39046b = str2;
            c8073o.f39047c = str3;
            c8073o.f39048d = str5;
            return (C8073o.a) C8042j.this.f38901a.m42988a(c8073o);
        }
    }

    /* JADX INFO: renamed from: a */
    public C8073o.a m42959a(C8008e0 c8008e0) {
        C8073o.a aVar = new C8073o.a();
        try {
            return (C8073o.a) m42960a(new b(c8008e0), 6000L);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39377g);
            ttsErrorM42860a.setThrowable(e10);
            aVar.m43004a(ttsErrorM42860a);
            return aVar;
        } catch (CancellationException e11) {
            TtsError ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39401s);
            ttsErrorM42860a2.setThrowable(e11);
            aVar.m43004a(ttsErrorM42860a2);
            return aVar;
        } catch (ExecutionException e12) {
            C7997c3 c7997c3M42859a = C7997c3.m42859a();
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39379h;
            Throwable cause = e12.getCause();
            TtsError ttsErrorM42860a3 = c7997c3M42859a.m42860a(enumC8131x2);
            ttsErrorM42860a3.setThrowable(cause);
            aVar.m43004a(ttsErrorM42860a3);
            return aVar;
        } catch (TimeoutException e13) {
            TtsError ttsErrorM42860a4 = C7997c3.m42859a().m42860a(EnumC8131x2.f39381i);
            ttsErrorM42860a4.setThrowable(e13);
            aVar.m43004a(ttsErrorM42860a4);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8042j m42957a() {
        if (f38900c == null) {
            synchronized (C8042j.class) {
                try {
                    if (f38900c == null) {
                        f38900c = new C8042j();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f38900c;
    }

    /* JADX INFO: renamed from: a */
    public C8061m.a m42958a(C8001d0.b bVar) {
        C8061m.a aVar = new C8061m.a();
        try {
            return (C8061m.a) m42960a(new a(bVar), 6000L);
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            TtsError ttsErrorM42860a = C7997c3.m42859a().m42860a(EnumC8131x2.f39358S);
            ttsErrorM42860a.setThrowable(e10);
            aVar.m42992a(ttsErrorM42860a);
            return aVar;
        } catch (CancellationException e11) {
            TtsError ttsErrorM42860a2 = C7997c3.m42859a().m42860a(EnumC8131x2.f39376f0);
            ttsErrorM42860a2.setThrowable(e11);
            aVar.m42992a(ttsErrorM42860a2);
            return aVar;
        } catch (ExecutionException e12) {
            C7997c3 c7997c3M42859a = C7997c3.m42859a();
            EnumC8131x2 enumC8131x2 = EnumC8131x2.f39360T;
            Throwable cause = e12.getCause();
            TtsError ttsErrorM42860a3 = c7997c3M42859a.m42860a(enumC8131x2);
            ttsErrorM42860a3.setThrowable(cause);
            aVar.m42992a(ttsErrorM42860a3);
            return aVar;
        } catch (TimeoutException e13) {
            TtsError ttsErrorM42860a4 = C7997c3.m42859a().m42860a(EnumC8131x2.f39362U);
            ttsErrorM42860a4.setThrowable(e13);
            aVar.m42992a(ttsErrorM42860a4);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m42960a(Callable<T> callable, long j10) throws ExecutionException, InterruptedException, TimeoutException {
        FutureTask futureTask = new FutureTask(callable);
        Thread thread = new Thread(futureTask);
        thread.setName("bdtts-AuthClient");
        thread.start();
        return (T) futureTask.get(j10, TimeUnit.MILLISECONDS);
    }
}
