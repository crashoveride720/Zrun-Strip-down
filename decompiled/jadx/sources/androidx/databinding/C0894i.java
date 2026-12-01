package androidx.databinding;

import java.io.Serializable;

/* JADX INFO: renamed from: androidx.databinding.i */
/* JADX INFO: loaded from: classes.dex */
public class C0894i<T> extends AbstractC0887b implements Serializable {
    static final long serialVersionUID = 1;
    private T mValue;

    public C0894i(T t10) {
        this.mValue = t10;
    }

    public T get() {
        return this.mValue;
    }

    public void set(T t10) {
        if (t10 != this.mValue) {
            this.mValue = t10;
            notifyChange();
        }
    }

    public C0894i() {
    }

    public C0894i(InterfaceC0893h... interfaceC0893hArr) {
        super(interfaceC0893hArr);
    }
}
