package com.jieli.component.base;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.Fragment;
import com.jieli.component.callbacks.OnFragmentLifeCircle;

/* JADX INFO: loaded from: classes4.dex */
public class Jl_BaseFragment extends Fragment {
    protected String TAG = getClass().getSimpleName();
    private Bundle bundle;
    private OnFragmentLifeCircle mOnFragmentLifeCircle;

    public void changeFragment(int i10, Fragment fragment, String str) {
        if (fragment == null || !isAdded() || isDetached()) {
            return;
        }
        AbstractC0994q0 abstractC0994q0M4873p = getChildFragmentManager().m4873p();
        if (TextUtils.isEmpty(str)) {
            abstractC0994q0M4873p.m5120q(i10, fragment);
        } else {
            abstractC0994q0M4873p.m5121r(i10, fragment, str);
        }
        abstractC0994q0M4873p.m5118g(null);
        abstractC0994q0M4873p.mo4964i();
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        OnFragmentLifeCircle onFragmentLifeCircle = this.mOnFragmentLifeCircle;
        if (onFragmentLifeCircle != null) {
            onFragmentLifeCircle.onDestroyView(this, getActivity());
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        OnFragmentLifeCircle onFragmentLifeCircle = this.mOnFragmentLifeCircle;
        if (onFragmentLifeCircle != null) {
            if (z10) {
                onFragmentLifeCircle.onHidden(this, getActivity());
            } else {
                onFragmentLifeCircle.onShow(this, getActivity());
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        OnFragmentLifeCircle onFragmentLifeCircle = this.mOnFragmentLifeCircle;
        if (onFragmentLifeCircle != null) {
            onFragmentLifeCircle.onActivityCreated(this, getActivity());
        }
    }

    public void setBundle(Bundle bundle) {
        this.bundle = bundle;
    }

    public void setOnFragmentLifeCircle(OnFragmentLifeCircle onFragmentLifeCircle) {
        this.mOnFragmentLifeCircle = onFragmentLifeCircle;
    }

    public void changeFragment(int i10, Fragment fragment) {
        changeFragment(i10, fragment, null);
    }
}
