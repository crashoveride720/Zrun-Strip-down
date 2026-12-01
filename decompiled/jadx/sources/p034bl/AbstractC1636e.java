package p034bl;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.AbstractC0901o;

/* JADX INFO: renamed from: bl.e */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1636e<T extends AbstractC0901o> extends AbstractC1634c<T> {

    /* JADX INFO: renamed from: g */
    public int f7349g = 10;

    /* JADX INFO: renamed from: h */
    public boolean f7350h = true;

    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f7350h) {
            this.f7350h = false;
            mo8336q();
        }
    }

    @Override // p034bl.AbstractC1634c, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        mo1279r();
        mo1278p();
    }

    /* JADX INFO: renamed from: p */
    public abstract void mo1278p();

    /* JADX INFO: renamed from: q */
    public void mo8336q() {
    }

    /* JADX INFO: renamed from: r */
    public abstract void mo1279r();
}
