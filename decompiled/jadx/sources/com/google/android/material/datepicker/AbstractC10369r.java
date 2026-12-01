package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.google.android.material.datepicker.r */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10369r<S> extends Fragment {

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet<AbstractC10368q<S>> f62915d = new LinkedHashSet<>();

    /* JADX INFO: renamed from: k */
    public boolean mo60371k(AbstractC10368q<S> abstractC10368q) {
        return this.f62915d.add(abstractC10368q);
    }

    /* JADX INFO: renamed from: l */
    public void m60430l() {
        this.f62915d.clear();
    }
}
