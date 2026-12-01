package p616s0;

import android.annotation.SuppressLint;
import androidx.lifecycle.AbstractC1035j;
import androidx.lifecycle.InterfaceC1020c0;
import androidx.lifecycle.InterfaceC1047p;
import androidx.lifecycle.LifecycleOwner;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import p318f0.C13460f;
import p742y.AbstractC20312j2;
import p742y.InterfaceC20317l;
import p742y.InterfaceC20321m;
import p742y.InterfaceC20336r;

/* JADX INFO: renamed from: s0.b */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"UsesNonDefaultVisibleForTesting"})
public final class C18314b implements InterfaceC1047p, InterfaceC20317l {

    /* JADX INFO: renamed from: b */
    public final LifecycleOwner f93521b;

    /* JADX INFO: renamed from: c */
    public final C13460f f93522c;

    /* JADX INFO: renamed from: a */
    public final Object f93520a = new Object();

    /* JADX INFO: renamed from: d */
    public volatile boolean f93523d = false;

    /* JADX INFO: renamed from: e */
    public boolean f93524e = false;

    /* JADX INFO: renamed from: f */
    public boolean f93525f = false;

    public C18314b(LifecycleOwner lifecycleOwner, C13460f c13460f) {
        this.f93521b = lifecycleOwner;
        this.f93522c = c13460f;
        if (lifecycleOwner.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
            c13460f.m72052q();
        } else {
            c13460f.m72036A();
        }
        lifecycleOwner.getLifecycle().mo5293a(this);
    }

    @Override // p742y.InterfaceC20317l
    /* JADX INFO: renamed from: a */
    public InterfaceC20321m mo7291a() {
        return this.f93522c.mo7291a();
    }

    @Override // p742y.InterfaceC20317l
    /* JADX INFO: renamed from: b */
    public InterfaceC20336r mo7292b() {
        return this.f93522c.mo7292b();
    }

    /* JADX INFO: renamed from: d */
    public void m88894d(Collection<AbstractC20312j2> collection) throws C13460f.a {
        synchronized (this.f93520a) {
            this.f93522c.m72051l(collection);
        }
    }

    /* JADX INFO: renamed from: l */
    public C13460f m88895l() {
        return this.f93522c;
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_DESTROY)
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93520a) {
            C13460f c13460f = this.f93522c;
            c13460f.m72044X(c13460f.m72041J());
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_PAUSE)
    public void onPause(LifecycleOwner lifecycleOwner) {
        this.f93522c.m72050g(false);
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_RESUME)
    public void onResume(LifecycleOwner lifecycleOwner) {
        this.f93522c.m72050g(true);
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_START)
    public void onStart(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93520a) {
            try {
                if (!this.f93524e && !this.f93525f) {
                    this.f93522c.m72052q();
                    this.f93523d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @InterfaceC1020c0(AbstractC1035j.a.ON_STOP)
    public void onStop(LifecycleOwner lifecycleOwner) {
        synchronized (this.f93520a) {
            try {
                if (!this.f93524e && !this.f93525f) {
                    this.f93522c.m72036A();
                    this.f93523d = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public LifecycleOwner m88896q() {
        LifecycleOwner lifecycleOwner;
        synchronized (this.f93520a) {
            lifecycleOwner = this.f93521b;
        }
        return lifecycleOwner;
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC20336r m88897r() {
        return this.f93522c.m72038G();
    }

    /* JADX INFO: renamed from: s */
    public List<AbstractC20312j2> m88898s() {
        List<AbstractC20312j2> listUnmodifiableList;
        synchronized (this.f93520a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f93522c.m72041J());
        }
        return listUnmodifiableList;
    }

    /* JADX INFO: renamed from: t */
    public boolean m88899t(AbstractC20312j2 abstractC20312j2) {
        boolean zContains;
        synchronized (this.f93520a) {
            zContains = this.f93522c.m72041J().contains(abstractC20312j2);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: u */
    public void m88900u() {
        synchronized (this.f93520a) {
            try {
                if (this.f93524e) {
                    return;
                }
                onStop(this.f93521b);
                this.f93524e = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public void m88901v() {
        synchronized (this.f93520a) {
            C13460f c13460f = this.f93522c;
            c13460f.m72044X(c13460f.m72041J());
        }
    }

    /* JADX INFO: renamed from: w */
    public void m88902w() {
        synchronized (this.f93520a) {
            try {
                if (this.f93524e) {
                    this.f93524e = false;
                    if (this.f93521b.getLifecycle().mo5294b().m5305b(AbstractC1035j.b.STARTED)) {
                        onStart(this.f93521b);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
