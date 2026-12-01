package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import p278d8.C13026c;
import p320f2.C13488c;
import p447l1.C15622q;
import p566q1.C17547q;
import p592r1.C17969e;
import p592r1.C17971g;
import p630t1.C18595i;

/* JADX INFO: renamed from: androidx.emoji2.text.e */
/* JADX INFO: loaded from: classes.dex */
public class C0920e extends C0918c.c {

    /* JADX INFO: renamed from: k */
    public static final a f4067k = new a();

    /* JADX INFO: renamed from: androidx.emoji2.text.e$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public Typeface m4725a(Context context, C17971g.b bVar) throws PackageManager.NameNotFoundException {
            return C17971g.m87609a(context, null, new C17971g.b[]{bVar});
        }

        /* JADX INFO: renamed from: b */
        public C17971g.a m4726b(Context context, C17969e c17969e) throws PackageManager.NameNotFoundException {
            return C17971g.m87610b(context, null, c17969e);
        }

        /* JADX INFO: renamed from: c */
        public void m4727c(Context context, ContentObserver contentObserver) {
            context.getContentResolver().unregisterContentObserver(contentObserver);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.e$b */
    public static class b implements C0918c.h {

        /* JADX INFO: renamed from: a */
        public final Context f4068a;

        /* JADX INFO: renamed from: b */
        public final C17969e f4069b;

        /* JADX INFO: renamed from: c */
        public final a f4070c;

        /* JADX INFO: renamed from: d */
        public final Object f4071d = new Object();

        /* JADX INFO: renamed from: e */
        public Handler f4072e;

        /* JADX INFO: renamed from: f */
        public Executor f4073f;

        /* JADX INFO: renamed from: g */
        public ThreadPoolExecutor f4074g;

        /* JADX INFO: renamed from: h */
        public C0918c.i f4075h;

        /* JADX INFO: renamed from: i */
        public ContentObserver f4076i;

        /* JADX INFO: renamed from: j */
        public Runnable f4077j;

        public b(Context context, C17969e c17969e, a aVar) {
            C18595i.m90008h(context, "Context cannot be null");
            C18595i.m90008h(c17969e, "FontRequest cannot be null");
            this.f4068a = context.getApplicationContext();
            this.f4069b = c17969e;
            this.f4070c = aVar;
        }

        @Override // androidx.emoji2.text.C0918c.h
        /* JADX INFO: renamed from: a */
        public void mo4653a(C0918c.i iVar) {
            C18595i.m90008h(iVar, "LoaderCallback cannot be null");
            synchronized (this.f4071d) {
                this.f4075h = iVar;
            }
            m4730d();
        }

        /* JADX INFO: renamed from: b */
        public final void m4728b() {
            synchronized (this.f4071d) {
                try {
                    this.f4075h = null;
                    ContentObserver contentObserver = this.f4076i;
                    if (contentObserver != null) {
                        this.f4070c.m4727c(this.f4068a, contentObserver);
                        this.f4076i = null;
                    }
                    Handler handler = this.f4072e;
                    if (handler != null) {
                        handler.removeCallbacks(this.f4077j);
                    }
                    this.f4072e = null;
                    ThreadPoolExecutor threadPoolExecutor = this.f4074g;
                    if (threadPoolExecutor != null) {
                        threadPoolExecutor.shutdown();
                    }
                    this.f4073f = null;
                    this.f4074g = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m4729c() {
            synchronized (this.f4071d) {
                try {
                    if (this.f4075h == null) {
                        return;
                    }
                    try {
                        C17971g.b bVarM4731e = m4731e();
                        int iM87619b = bVarM4731e.m87619b();
                        if (iM87619b == 2) {
                            synchronized (this.f4071d) {
                            }
                        }
                        if (iM87619b != 0) {
                            throw new RuntimeException("fetchFonts result is not OK. (" + iM87619b + ")");
                        }
                        try {
                            C17547q.m85597a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                            Typeface typefaceM4725a = this.f4070c.m4725a(this.f4068a, bVarM4731e);
                            ByteBuffer byteBufferM80210e = C15622q.m80210e(this.f4068a, null, bVarM4731e.m87621d());
                            if (byteBufferM80210e == null || typefaceM4725a == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            C0921f c0921fM4733b = C0921f.m4733b(typefaceM4725a, byteBufferM80210e);
                            C17547q.m85598b();
                            synchronized (this.f4071d) {
                                try {
                                    C0918c.i iVar = this.f4075h;
                                    if (iVar != null) {
                                        iVar.mo4656b(c0921fM4733b);
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            m4728b();
                        } catch (Throwable th3) {
                            C17547q.m85598b();
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        synchronized (this.f4071d) {
                            try {
                                C0918c.i iVar2 = this.f4075h;
                                if (iVar2 != null) {
                                    iVar2.mo4655a(th4);
                                }
                                m4728b();
                            } catch (Throwable th5) {
                                throw th5;
                            }
                        }
                    }
                } catch (Throwable th6) {
                    throw th6;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m4730d() {
            synchronized (this.f4071d) {
                try {
                    if (this.f4075h == null) {
                        return;
                    }
                    if (this.f4073f == null) {
                        ThreadPoolExecutor threadPoolExecutorM72182b = C13488c.m72182b("emojiCompat");
                        this.f4074g = threadPoolExecutorM72182b;
                        this.f4073f = threadPoolExecutorM72182b;
                    }
                    this.f4073f.execute(new Runnable() { // from class: f2.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f75540a.m4729c();
                        }
                    });
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final C17971g.b m4731e() {
            try {
                C17971g.a aVarM4726b = this.f4070c.m4726b(this.f4068a, this.f4069b);
                if (aVarM4726b.m87616e() != 0) {
                    throw new RuntimeException("fetchFonts failed (" + aVarM4726b.m87616e() + ")");
                }
                C17971g.b[] bVarArrM87614c = aVarM4726b.m87614c();
                if (bVarArrM87614c != null && bVarArrM87614c.length != 0) {
                    return bVarArrM87614c[0];
                }
                C3552j.m15396a("fetchFonts failed (empty result)");
                return null;
            } catch (PackageManager.NameNotFoundException e10) {
                C13026c.m70180a("provider not found", e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m4732f(Executor executor) {
            synchronized (this.f4071d) {
                this.f4073f = executor;
            }
        }
    }

    public C0920e(Context context, C17969e c17969e) {
        super(new b(context, c17969e, f4067k));
    }

    /* JADX INFO: renamed from: c */
    public C0920e m4724c(Executor executor) {
        ((b) m4697a()).m4732f(executor);
        return this;
    }
}
