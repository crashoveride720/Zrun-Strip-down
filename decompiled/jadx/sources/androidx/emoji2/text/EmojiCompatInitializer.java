package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1022d;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import p320f2.C13488c;
import p566q1.C17547q;
import p570q5.C17596a;
import p570q5.InterfaceC17597b;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements InterfaceC17597b<Boolean> {

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$a */
    public class C0912a implements InterfaceC1022d {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC1035j f4008a;

        public C0912a(AbstractC1035j abstractC1035j) {
            this.f4008a = abstractC1035j;
        }

        @Override // androidx.lifecycle.InterfaceC1022d
        public void onResume(LifecycleOwner lifecycleOwner) {
            EmojiCompatInitializer.this.m4651e();
            this.f4008a.mo5296d(this);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$b */
    public static class C0913b extends C0918c.c {
        public C0913b(Context context) {
            super(new C0914c(context));
            m4698b(1);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$c */
    public static class C0914c implements C0918c.h {

        /* JADX INFO: renamed from: a */
        public final Context f4010a;

        /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$c$a */
        public class a extends C0918c.i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C0918c.i f4011a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ThreadPoolExecutor f4012b;

            public a(C0918c.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f4011a = iVar;
                this.f4012b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.C0918c.i
            /* JADX INFO: renamed from: a */
            public void mo4655a(Throwable th2) {
                try {
                    this.f4011a.mo4655a(th2);
                } finally {
                    this.f4012b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.C0918c.i
            /* JADX INFO: renamed from: b */
            public void mo4656b(C0921f c0921f) {
                try {
                    this.f4011a.mo4656b(c0921f);
                } finally {
                    this.f4012b.shutdown();
                }
            }
        }

        public C0914c(Context context) {
            this.f4010a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.C0918c.h
        /* JADX INFO: renamed from: a */
        public void mo4653a(final C0918c.i iVar) {
            final ThreadPoolExecutor threadPoolExecutorM72182b = C13488c.m72182b("EmojiCompatInitializer");
            threadPoolExecutorM72182b.execute(new Runnable() { // from class: f2.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75532a.m4654c(iVar, threadPoolExecutorM72182b);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public void m4654c(C0918c.i iVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                C0920e c0920eM4657a = C0916a.m4657a(this.f4010a);
                if (c0920eM4657a == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                c0920eM4657a.m4724c(threadPoolExecutor);
                c0920eM4657a.m4697a().mo4653a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th2) {
                iVar.mo4655a(th2);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.EmojiCompatInitializer$d */
    public static class RunnableC0915d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                C17547q.m85597a("EmojiCompat.EmojiCompatInitializer.run");
                if (C0918c.m4677i()) {
                    C0918c.m4673c().m4682l();
                }
            } finally {
                C17547q.m85598b();
            }
        }
    }

    @Override // p570q5.InterfaceC17597b
    /* JADX INFO: renamed from: a */
    public List<Class<? extends InterfaceC17597b<?>>> mo4647a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // p570q5.InterfaceC17597b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean mo4648b(Context context) {
        C0918c.m4676h(new C0913b(context));
        m4650d(context);
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: d */
    public void m4650d(Context context) {
        AbstractC1035j lifecycle = ((LifecycleOwner) C17596a.m85993e(context).m85998f(ProcessLifecycleInitializer.class)).getLifecycle();
        lifecycle.mo5293a(new C0912a(lifecycle));
    }

    /* JADX INFO: renamed from: e */
    public void m4651e() {
        C13488c.m72183c().postDelayed(new RunnableC0915d(), 500L);
    }
}
