package androidx.databinding;

/* JADX INFO: renamed from: androidx.databinding.a */
/* JADX INFO: loaded from: classes.dex */
public class C0886a implements InterfaceC0893h {
    private transient C0900n mCallbacks;

    @Override // androidx.databinding.InterfaceC0893h
    public void addOnPropertyChangedCallback(InterfaceC0893h.a aVar) {
        synchronized (this) {
            try {
                if (this.mCallbacks == null) {
                    this.mCallbacks = new C0900n();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.mCallbacks.m4487a(aVar);
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                C0900n c0900n = this.mCallbacks;
                if (c0900n == null) {
                    return;
                }
                c0900n.m4490d(this, 0, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void notifyPropertyChanged(int i10) {
        synchronized (this) {
            try {
                C0900n c0900n = this.mCallbacks;
                if (c0900n == null) {
                    return;
                }
                c0900n.m4490d(this, i10, null);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.databinding.InterfaceC0893h
    public void removeOnPropertyChangedCallback(InterfaceC0893h.a aVar) {
        synchronized (this) {
            try {
                C0900n c0900n = this.mCallbacks;
                if (c0900n == null) {
                    return;
                }
                c0900n.m4495j(aVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
