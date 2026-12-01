package p302e9;

/* JADX INFO: renamed from: e9.l */
/* JADX INFO: loaded from: classes3.dex */
public class C13321l implements InterfaceC13315f, InterfaceC13314e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13315f f75054a;

    /* JADX INFO: renamed from: b */
    public final Object f75055b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC13314e f75056c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC13314e f75057d;

    /* JADX INFO: renamed from: e */
    public InterfaceC13315f.a f75058e;

    /* JADX INFO: renamed from: f */
    public InterfaceC13315f.a f75059f;

    /* JADX INFO: renamed from: g */
    public boolean f75060g;

    public C13321l(Object obj, InterfaceC13315f interfaceC13315f) {
        InterfaceC13315f.a aVar = InterfaceC13315f.a.CLEARED;
        this.f75058e = aVar;
        this.f75059f = aVar;
        this.f75055b = obj;
        this.f75054a = interfaceC13315f;
    }

    /* JADX INFO: renamed from: j */
    private boolean m71692j() {
        InterfaceC13315f interfaceC13315f = this.f75054a;
        return interfaceC13315f == null || interfaceC13315f.mo71652i(this);
    }

    /* JADX INFO: renamed from: k */
    private boolean m71693k() {
        InterfaceC13315f interfaceC13315f = this.f75054a;
        return interfaceC13315f == null || interfaceC13315f.mo71648e(this);
    }

    /* JADX INFO: renamed from: l */
    private boolean m71694l() {
        InterfaceC13315f interfaceC13315f = this.f75054a;
        return interfaceC13315f == null || interfaceC13315f.mo71649f(this);
    }

    @Override // p302e9.InterfaceC13315f, p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: a */
    public boolean mo71644a() {
        boolean z10;
        synchronized (this.f75055b) {
            try {
                z10 = this.f75057d.mo71644a() || this.f75056c.mo71644a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: b */
    public void mo71645b(InterfaceC13314e interfaceC13314e) {
        synchronized (this.f75055b) {
            try {
                if (!interfaceC13314e.equals(this.f75056c)) {
                    this.f75059f = InterfaceC13315f.a.FAILED;
                    return;
                }
                this.f75058e = InterfaceC13315f.a.FAILED;
                InterfaceC13315f interfaceC13315f = this.f75054a;
                if (interfaceC13315f != null) {
                    interfaceC13315f.mo71645b(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p302e9.InterfaceC13314e
    public void begin() {
        synchronized (this.f75055b) {
            try {
                this.f75060g = true;
                try {
                    if (this.f75058e != InterfaceC13315f.a.SUCCESS) {
                        InterfaceC13315f.a aVar = this.f75059f;
                        InterfaceC13315f.a aVar2 = InterfaceC13315f.a.RUNNING;
                        if (aVar != aVar2) {
                            this.f75059f = aVar2;
                            this.f75057d.begin();
                        }
                    }
                    if (this.f75060g) {
                        InterfaceC13315f.a aVar3 = this.f75058e;
                        InterfaceC13315f.a aVar4 = InterfaceC13315f.a.RUNNING;
                        if (aVar3 != aVar4) {
                            this.f75058e = aVar4;
                            this.f75056c.begin();
                        }
                    }
                    this.f75060g = false;
                } catch (Throwable th2) {
                    this.f75060g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: c */
    public void mo71646c(InterfaceC13314e interfaceC13314e) {
        synchronized (this.f75055b) {
            try {
                if (interfaceC13314e.equals(this.f75057d)) {
                    this.f75059f = InterfaceC13315f.a.SUCCESS;
                    return;
                }
                this.f75058e = InterfaceC13315f.a.SUCCESS;
                InterfaceC13315f interfaceC13315f = this.f75054a;
                if (interfaceC13315f != null) {
                    interfaceC13315f.mo71646c(this);
                }
                if (!this.f75059f.m71661b()) {
                    this.f75057d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p302e9.InterfaceC13314e
    public void clear() {
        synchronized (this.f75055b) {
            this.f75060g = false;
            InterfaceC13315f.a aVar = InterfaceC13315f.a.CLEARED;
            this.f75058e = aVar;
            this.f75059f = aVar;
            this.f75057d.clear();
            this.f75056c.clear();
        }
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: d */
    public boolean mo71647d(InterfaceC13314e interfaceC13314e) {
        if (interfaceC13314e instanceof C13321l) {
            C13321l c13321l = (C13321l) interfaceC13314e;
            if (this.f75056c != null ? this.f75056c.mo71647d(c13321l.f75056c) : c13321l.f75056c == null) {
                if (this.f75057d == null) {
                    if (c13321l.f75057d == null) {
                        return true;
                    }
                } else if (this.f75057d.mo71647d(c13321l.f75057d)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: e */
    public boolean mo71648e(InterfaceC13314e interfaceC13314e) {
        boolean z10;
        synchronized (this.f75055b) {
            try {
                z10 = m71693k() && interfaceC13314e.equals(this.f75056c) && !mo71644a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: f */
    public boolean mo71649f(InterfaceC13314e interfaceC13314e) {
        boolean z10;
        synchronized (this.f75055b) {
            try {
                z10 = m71694l() && (interfaceC13314e.equals(this.f75056c) || this.f75058e != InterfaceC13315f.a.SUCCESS);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: g */
    public boolean mo71650g() {
        boolean z10;
        synchronized (this.f75055b) {
            z10 = this.f75058e == InterfaceC13315f.a.CLEARED;
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13315f
    public InterfaceC13315f getRoot() {
        InterfaceC13315f root;
        synchronized (this.f75055b) {
            try {
                InterfaceC13315f interfaceC13315f = this.f75054a;
                root = interfaceC13315f != null ? interfaceC13315f.getRoot() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: h */
    public boolean mo71651h() {
        boolean z10;
        synchronized (this.f75055b) {
            z10 = this.f75058e == InterfaceC13315f.a.SUCCESS;
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: i */
    public boolean mo71652i(InterfaceC13314e interfaceC13314e) {
        boolean z10;
        synchronized (this.f75055b) {
            try {
                z10 = m71692j() && interfaceC13314e.equals(this.f75056c) && this.f75058e != InterfaceC13315f.a.PAUSED;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13314e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f75055b) {
            z10 = this.f75058e == InterfaceC13315f.a.RUNNING;
        }
        return z10;
    }

    /* JADX INFO: renamed from: m */
    public void m71695m(InterfaceC13314e interfaceC13314e, InterfaceC13314e interfaceC13314e2) {
        this.f75056c = interfaceC13314e;
        this.f75057d = interfaceC13314e2;
    }

    @Override // p302e9.InterfaceC13314e
    public void pause() {
        synchronized (this.f75055b) {
            try {
                if (!this.f75059f.m71661b()) {
                    this.f75059f = InterfaceC13315f.a.PAUSED;
                    this.f75057d.pause();
                }
                if (!this.f75058e.m71661b()) {
                    this.f75058e = InterfaceC13315f.a.PAUSED;
                    this.f75056c.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
