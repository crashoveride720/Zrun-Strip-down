package p302e9;

/* JADX INFO: renamed from: e9.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C13311b implements InterfaceC13315f, InterfaceC13314e {

    /* JADX INFO: renamed from: a */
    public final Object f74990a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC13315f f74991b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC13314e f74992c;

    /* JADX INFO: renamed from: d */
    public volatile InterfaceC13314e f74993d;

    /* JADX INFO: renamed from: e */
    public InterfaceC13315f.a f74994e;

    /* JADX INFO: renamed from: f */
    public InterfaceC13315f.a f74995f;

    public C13311b(Object obj, InterfaceC13315f interfaceC13315f) {
        InterfaceC13315f.a aVar = InterfaceC13315f.a.CLEARED;
        this.f74994e = aVar;
        this.f74995f = aVar;
        this.f74990a = obj;
        this.f74991b = interfaceC13315f;
    }

    @Override // p302e9.InterfaceC13315f, p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: a */
    public boolean mo71644a() {
        boolean z10;
        synchronized (this.f74990a) {
            try {
                z10 = this.f74992c.mo71644a() || this.f74993d.mo71644a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: b */
    public void mo71645b(InterfaceC13314e interfaceC13314e) {
        synchronized (this.f74990a) {
            try {
                if (interfaceC13314e.equals(this.f74993d)) {
                    this.f74995f = InterfaceC13315f.a.FAILED;
                    InterfaceC13315f interfaceC13315f = this.f74991b;
                    if (interfaceC13315f != null) {
                        interfaceC13315f.mo71645b(this);
                    }
                    return;
                }
                this.f74994e = InterfaceC13315f.a.FAILED;
                InterfaceC13315f.a aVar = this.f74995f;
                InterfaceC13315f.a aVar2 = InterfaceC13315f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f74995f = aVar2;
                    this.f74993d.begin();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p302e9.InterfaceC13314e
    public void begin() {
        synchronized (this.f74990a) {
            try {
                InterfaceC13315f.a aVar = this.f74994e;
                InterfaceC13315f.a aVar2 = InterfaceC13315f.a.RUNNING;
                if (aVar != aVar2) {
                    this.f74994e = aVar2;
                    this.f74992c.begin();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: c */
    public void mo71646c(InterfaceC13314e interfaceC13314e) {
        synchronized (this.f74990a) {
            try {
                if (interfaceC13314e.equals(this.f74992c)) {
                    this.f74994e = InterfaceC13315f.a.SUCCESS;
                } else if (interfaceC13314e.equals(this.f74993d)) {
                    this.f74995f = InterfaceC13315f.a.SUCCESS;
                }
                InterfaceC13315f interfaceC13315f = this.f74991b;
                if (interfaceC13315f != null) {
                    interfaceC13315f.mo71646c(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p302e9.InterfaceC13314e
    public void clear() {
        synchronized (this.f74990a) {
            try {
                InterfaceC13315f.a aVar = InterfaceC13315f.a.CLEARED;
                this.f74994e = aVar;
                this.f74992c.clear();
                if (this.f74995f != aVar) {
                    this.f74995f = aVar;
                    this.f74993d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: d */
    public boolean mo71647d(InterfaceC13314e interfaceC13314e) {
        if (interfaceC13314e instanceof C13311b) {
            C13311b c13311b = (C13311b) interfaceC13314e;
            if (this.f74992c.mo71647d(c13311b.f74992c) && this.f74993d.mo71647d(c13311b.f74993d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: e */
    public boolean mo71648e(InterfaceC13314e interfaceC13314e) {
        boolean z10;
        synchronized (this.f74990a) {
            try {
                z10 = m71655l() && m71653j(interfaceC13314e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: f */
    public boolean mo71649f(InterfaceC13314e interfaceC13314e) {
        boolean zM71656m;
        synchronized (this.f74990a) {
            zM71656m = m71656m();
        }
        return zM71656m;
    }

    @Override // p302e9.InterfaceC13314e
    /* JADX INFO: renamed from: g */
    public boolean mo71650g() {
        boolean z10;
        synchronized (this.f74990a) {
            try {
                InterfaceC13315f.a aVar = this.f74994e;
                InterfaceC13315f.a aVar2 = InterfaceC13315f.a.CLEARED;
                z10 = aVar == aVar2 && this.f74995f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13315f
    public InterfaceC13315f getRoot() {
        InterfaceC13315f root;
        synchronized (this.f74990a) {
            try {
                InterfaceC13315f interfaceC13315f = this.f74991b;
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
        synchronized (this.f74990a) {
            try {
                InterfaceC13315f.a aVar = this.f74994e;
                InterfaceC13315f.a aVar2 = InterfaceC13315f.a.SUCCESS;
                z10 = aVar == aVar2 || this.f74995f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13315f
    /* JADX INFO: renamed from: i */
    public boolean mo71652i(InterfaceC13314e interfaceC13314e) {
        boolean z10;
        synchronized (this.f74990a) {
            try {
                z10 = m71654k() && interfaceC13314e.equals(this.f74992c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    @Override // p302e9.InterfaceC13314e
    public boolean isRunning() {
        boolean z10;
        synchronized (this.f74990a) {
            try {
                InterfaceC13315f.a aVar = this.f74994e;
                InterfaceC13315f.a aVar2 = InterfaceC13315f.a.RUNNING;
                z10 = aVar == aVar2 || this.f74995f == aVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m71653j(InterfaceC13314e interfaceC13314e) {
        InterfaceC13315f.a aVar = this.f74994e;
        InterfaceC13315f.a aVar2 = InterfaceC13315f.a.FAILED;
        if (aVar != aVar2) {
            return interfaceC13314e.equals(this.f74992c);
        }
        if (!interfaceC13314e.equals(this.f74993d)) {
            return false;
        }
        InterfaceC13315f.a aVar3 = this.f74995f;
        return aVar3 == InterfaceC13315f.a.SUCCESS || aVar3 == aVar2;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m71654k() {
        InterfaceC13315f interfaceC13315f = this.f74991b;
        return interfaceC13315f == null || interfaceC13315f.mo71652i(this);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m71655l() {
        InterfaceC13315f interfaceC13315f = this.f74991b;
        return interfaceC13315f == null || interfaceC13315f.mo71648e(this);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m71656m() {
        InterfaceC13315f interfaceC13315f = this.f74991b;
        return interfaceC13315f == null || interfaceC13315f.mo71649f(this);
    }

    /* JADX INFO: renamed from: n */
    public void m71657n(InterfaceC13314e interfaceC13314e, InterfaceC13314e interfaceC13314e2) {
        this.f74992c = interfaceC13314e;
        this.f74993d = interfaceC13314e2;
    }

    @Override // p302e9.InterfaceC13314e
    public void pause() {
        synchronized (this.f74990a) {
            try {
                InterfaceC13315f.a aVar = this.f74994e;
                InterfaceC13315f.a aVar2 = InterfaceC13315f.a.RUNNING;
                if (aVar == aVar2) {
                    this.f74994e = InterfaceC13315f.a.PAUSED;
                    this.f74992c.pause();
                }
                if (this.f74995f == aVar2) {
                    this.f74995f = InterfaceC13315f.a.PAUSED;
                    this.f74993d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
