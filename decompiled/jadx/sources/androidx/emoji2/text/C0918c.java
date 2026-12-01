package androidx.emoji2.text;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p320f2.AbstractC13491f;
import p320f2.C13490e;
import p320f2.C13495j;
import p320f2.C13496k;
import p630t1.C18595i;
import p743y0.C20365c;

/* JADX INFO: renamed from: androidx.emoji2.text.c */
/* JADX INFO: loaded from: classes.dex */
public class C0918c {

    /* JADX INFO: renamed from: o */
    public static final Object f4017o = new Object();

    /* JADX INFO: renamed from: p */
    public static final Object f4018p = new Object();

    /* JADX INFO: renamed from: q */
    public static volatile C0918c f4019q;

    /* JADX INFO: renamed from: b */
    public final Set<f> f4021b;

    /* JADX INFO: renamed from: e */
    public final b f4024e;

    /* JADX INFO: renamed from: f */
    public final h f4025f;

    /* JADX INFO: renamed from: g */
    public final j f4026g;

    /* JADX INFO: renamed from: h */
    public final boolean f4027h;

    /* JADX INFO: renamed from: i */
    public final boolean f4028i;

    /* JADX INFO: renamed from: j */
    public final int[] f4029j;

    /* JADX INFO: renamed from: k */
    public final boolean f4030k;

    /* JADX INFO: renamed from: l */
    public final int f4031l;

    /* JADX INFO: renamed from: m */
    public final int f4032m;

    /* JADX INFO: renamed from: n */
    public final e f4033n;

    /* JADX INFO: renamed from: a */
    public final ReadWriteLock f4020a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: c */
    public volatile int f4022c = 3;

    /* JADX INFO: renamed from: d */
    public final Handler f4023d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: androidx.emoji2.text.c$a */
    public static final class a extends b {

        /* JADX INFO: renamed from: b */
        public volatile C0919d f4034b;

        /* JADX INFO: renamed from: c */
        public volatile C0921f f4035c;

        /* JADX INFO: renamed from: androidx.emoji2.text.c$a$a, reason: collision with other inner class name */
        public class C21414a extends i {
            public C21414a() {
            }

            @Override // androidx.emoji2.text.C0918c.i
            /* JADX INFO: renamed from: a */
            public void mo4655a(Throwable th2) {
                a.this.f4037a.m4684n(th2);
            }

            @Override // androidx.emoji2.text.C0918c.i
            /* JADX INFO: renamed from: b */
            public void mo4656b(C0921f c0921f) {
                a.this.m4696d(c0921f);
            }
        }

        public a(C0918c c0918c) {
            super(c0918c);
        }

        @Override // androidx.emoji2.text.C0918c.b
        /* JADX INFO: renamed from: a */
        public void mo4693a() {
            try {
                this.f4037a.f4025f.mo4653a(new C21414a());
            } catch (Throwable th2) {
                this.f4037a.m4684n(th2);
            }
        }

        @Override // androidx.emoji2.text.C0918c.b
        /* JADX INFO: renamed from: b */
        public CharSequence mo4694b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            return this.f4034b.m4709h(charSequence, i10, i11, i12, z10);
        }

        @Override // androidx.emoji2.text.C0918c.b
        /* JADX INFO: renamed from: c */
        public void mo4695c(EditorInfo editorInfo) {
            editorInfo.extras.putInt("android.support.text.emoji.emojiCompat_metadataVersion", this.f4035c.m4737e());
            editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", this.f4037a.f4027h);
        }

        /* JADX INFO: renamed from: d */
        public void m4696d(C0921f c0921f) {
            if (c0921f == null) {
                this.f4037a.m4684n(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.f4035c = c0921f;
            C0921f c0921f2 = this.f4035c;
            j jVar = this.f4037a.f4026g;
            e eVar = this.f4037a.f4033n;
            C0918c c0918c = this.f4037a;
            this.f4034b = new C0919d(c0921f2, jVar, eVar, c0918c.f4028i, c0918c.f4029j, C13490e.m72185a());
            this.f4037a.m4685o();
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final C0918c f4037a;

        public b(C0918c c0918c) {
            this.f4037a = c0918c;
        }

        /* JADX INFO: renamed from: a */
        public void mo4693a() {
            throw null;
        }

        /* JADX INFO: renamed from: b */
        public CharSequence mo4694b(CharSequence charSequence, int i10, int i11, int i12, boolean z10) {
            throw null;
        }

        /* JADX INFO: renamed from: c */
        public void mo4695c(EditorInfo editorInfo) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c */
    public static abstract class c {

        /* JADX INFO: renamed from: a */
        public final h f4038a;

        /* JADX INFO: renamed from: b */
        public j f4039b;

        /* JADX INFO: renamed from: c */
        public boolean f4040c;

        /* JADX INFO: renamed from: d */
        public boolean f4041d;

        /* JADX INFO: renamed from: e */
        public int[] f4042e;

        /* JADX INFO: renamed from: f */
        public Set<f> f4043f;

        /* JADX INFO: renamed from: g */
        public boolean f4044g;

        /* JADX INFO: renamed from: h */
        public int f4045h = -16711936;

        /* JADX INFO: renamed from: i */
        public int f4046i = 0;

        /* JADX INFO: renamed from: j */
        public e f4047j = new C0917b();

        public c(h hVar) {
            C18595i.m90008h(hVar, "metadataLoader cannot be null.");
            this.f4038a = hVar;
        }

        /* JADX INFO: renamed from: a */
        public final h m4697a() {
            return this.f4038a;
        }

        /* JADX INFO: renamed from: b */
        public c m4698b(int i10) {
            this.f4046i = i10;
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$d */
    public static class d implements j {
        @Override // androidx.emoji2.text.C0918c.j
        /* JADX INFO: renamed from: a */
        public AbstractC13491f mo4699a(C13495j c13495j) {
            return new C13496k(c13495j);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$e */
    public interface e {
        /* JADX INFO: renamed from: a */
        boolean mo4670a(CharSequence charSequence, int i10, int i11, int i12);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$f */
    public static abstract class f {
        /* JADX INFO: renamed from: a */
        public void m4700a(Throwable th2) {
        }

        /* JADX INFO: renamed from: b */
        public void mo4701b() {
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$h */
    public interface h {
        /* JADX INFO: renamed from: a */
        void mo4653a(i iVar);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$i */
    public static abstract class i {
        /* JADX INFO: renamed from: a */
        public abstract void mo4655a(Throwable th2);

        /* JADX INFO: renamed from: b */
        public abstract void mo4656b(C0921f c0921f);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        AbstractC13491f mo4699a(C13495j c13495j);
    }

    public C0918c(c cVar) {
        this.f4027h = cVar.f4040c;
        this.f4028i = cVar.f4041d;
        this.f4029j = cVar.f4042e;
        this.f4030k = cVar.f4044g;
        this.f4031l = cVar.f4045h;
        this.f4025f = cVar.f4038a;
        this.f4032m = cVar.f4046i;
        this.f4033n = cVar.f4047j;
        C20365c c20365c = new C20365c();
        this.f4021b = c20365c;
        j jVar = cVar.f4039b;
        this.f4026g = jVar == null ? new d() : jVar;
        Set<f> set = cVar.f4043f;
        if (set != null && !set.isEmpty()) {
            c20365c.addAll(cVar.f4043f);
        }
        this.f4024e = new a(this);
        m4683m();
    }

    /* JADX INFO: renamed from: c */
    public static C0918c m4673c() {
        C0918c c0918c;
        synchronized (f4017o) {
            c0918c = f4019q;
            C18595i.m90010j(c0918c != null, "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return c0918c;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m4674f(InputConnection inputConnection, Editable editable, int i10, int i11, boolean z10) {
        return C0919d.m4703b(inputConnection, editable, i10, i11, z10);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m4675g(Editable editable, int i10, KeyEvent keyEvent) {
        return C0919d.m4704c(editable, i10, keyEvent);
    }

    /* JADX INFO: renamed from: h */
    public static C0918c m4676h(c cVar) {
        C0918c c0918c;
        C0918c c0918c2 = f4019q;
        if (c0918c2 != null) {
            return c0918c2;
        }
        synchronized (f4017o) {
            try {
                c0918c = f4019q;
                if (c0918c == null) {
                    c0918c = new C0918c(cVar);
                    f4019q = c0918c;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c0918c;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m4677i() {
        return f4019q != null;
    }

    /* JADX INFO: renamed from: d */
    public int m4678d() {
        return this.f4031l;
    }

    /* JADX INFO: renamed from: e */
    public int m4679e() {
        this.f4020a.readLock().lock();
        try {
            return this.f4022c;
        } finally {
            this.f4020a.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean m4680j() {
        return this.f4030k;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m4681k() {
        return m4679e() == 1;
    }

    /* JADX INFO: renamed from: l */
    public void m4682l() {
        C18595i.m90010j(this.f4032m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (m4681k()) {
            return;
        }
        this.f4020a.writeLock().lock();
        try {
            if (this.f4022c == 0) {
                this.f4020a.writeLock().unlock();
                return;
            }
            this.f4022c = 0;
            this.f4020a.writeLock().unlock();
            this.f4024e.mo4693a();
        } catch (Throwable th2) {
            this.f4020a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4683m() {
        this.f4020a.writeLock().lock();
        try {
            if (this.f4032m == 0) {
                this.f4022c = 0;
            }
            this.f4020a.writeLock().unlock();
            if (m4679e() == 0) {
                this.f4024e.mo4693a();
            }
        } catch (Throwable th2) {
            this.f4020a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m4684n(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        this.f4020a.writeLock().lock();
        try {
            this.f4022c = 2;
            arrayList.addAll(this.f4021b);
            this.f4021b.clear();
            this.f4020a.writeLock().unlock();
            this.f4023d.post(new g(arrayList, this.f4022c, th2));
        } catch (Throwable th3) {
            this.f4020a.writeLock().unlock();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: o */
    public void m4685o() {
        ArrayList arrayList = new ArrayList();
        this.f4020a.writeLock().lock();
        try {
            this.f4022c = 1;
            arrayList.addAll(this.f4021b);
            this.f4021b.clear();
            this.f4020a.writeLock().unlock();
            this.f4023d.post(new g(arrayList, this.f4022c));
        } catch (Throwable th2) {
            this.f4020a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m4686p(CharSequence charSequence) {
        return m4687q(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: q */
    public CharSequence m4687q(CharSequence charSequence, int i10, int i11) {
        return m4688r(charSequence, i10, i11, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: r */
    public CharSequence m4688r(CharSequence charSequence, int i10, int i11, int i12) {
        return m4689s(charSequence, i10, i11, i12, 0);
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m4689s(CharSequence charSequence, int i10, int i11, int i12, int i13) {
        boolean z10;
        C18595i.m90010j(m4681k(), "Not initialized yet");
        C18595i.m90005e(i10, "start cannot be negative");
        C18595i.m90005e(i11, "end cannot be negative");
        C18595i.m90005e(i12, "maxEmojiCount cannot be negative");
        C18595i.m90002b(i10 <= i11, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        C18595i.m90002b(i10 <= charSequence.length(), "start should be < than charSequence length");
        C18595i.m90002b(i11 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i10 == i11) {
            return charSequence;
        }
        if (i13 != 1) {
            z10 = i13 != 2 ? this.f4027h : false;
        } else {
            z10 = true;
        }
        return this.f4024e.mo4694b(charSequence, i10, i11, i12, z10);
    }

    /* JADX INFO: renamed from: t */
    public void m4690t(f fVar) {
        C18595i.m90008h(fVar, "initCallback cannot be null");
        this.f4020a.writeLock().lock();
        try {
            if (this.f4022c == 1 || this.f4022c == 2) {
                this.f4023d.post(new g(fVar, this.f4022c));
            } else {
                this.f4021b.add(fVar);
            }
        } finally {
            this.f4020a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m4691u(f fVar) {
        C18595i.m90008h(fVar, "initCallback cannot be null");
        this.f4020a.writeLock().lock();
        try {
            this.f4021b.remove(fVar);
        } finally {
            this.f4020a.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: v */
    public void m4692v(EditorInfo editorInfo) {
        if (!m4681k() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.f4024e.mo4695c(editorInfo);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$g */
    public static class g implements Runnable {

        /* JADX INFO: renamed from: a */
        public final List<f> f4048a;

        /* JADX INFO: renamed from: b */
        public final Throwable f4049b;

        /* JADX INFO: renamed from: c */
        public final int f4050c;

        public g(f fVar, int i10) {
            this(Arrays.asList((f) C18595i.m90008h(fVar, "initCallback cannot be null")), i10, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.f4048a.size();
            int i10 = 0;
            if (this.f4050c != 1) {
                while (i10 < size) {
                    this.f4048a.get(i10).m4700a(this.f4049b);
                    i10++;
                }
            } else {
                while (i10 < size) {
                    this.f4048a.get(i10).mo4701b();
                    i10++;
                }
            }
        }

        public g(Collection<f> collection, int i10) {
            this(collection, i10, null);
        }

        public g(Collection<f> collection, int i10, Throwable th2) {
            C18595i.m90008h(collection, "initCallbacks cannot be null");
            this.f4048a = new ArrayList(collection);
            this.f4050c = i10;
            this.f4049b = th2;
        }
    }
}
