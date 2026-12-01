package com.jieli.component.base;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.ActivityC0509d;
import androidx.fragment.app.AbstractC0994q0;
import androidx.fragment.app.Fragment;
import com.jieli.component.Logcat;

/* JADX INFO: loaded from: classes4.dex */
public class Jl_BaseActivity extends ActivityC0509d {
    public String TAG = getClass().getSimpleName();
    private CustomBackPress mCustomBackPress;

    public interface CustomBackPress {
        boolean onBack();
    }

    public void changeFragment(int i10, Fragment fragment, Fragment fragment2, String str) {
        if (fragment2 == null || isFinishing()) {
            return;
        }
        AbstractC0994q0 abstractC0994q0M4873p = getSupportFragmentManager().m4873p();
        if (!fragment2.isAdded()) {
            if (TextUtils.isEmpty(str)) {
                abstractC0994q0M4873p.m5113b(i10, fragment2);
            } else {
                abstractC0994q0M4873p.m5114c(i10, fragment2, str);
            }
        }
        if (fragment != null) {
            abstractC0994q0M4873p.mo4968n(fragment);
        }
        abstractC0994q0M4873p.m5118g(null);
        abstractC0994q0M4873p.mo4972v(fragment2);
        abstractC0994q0M4873p.mo4964i();
    }

    public CustomBackPress getCustomBackPress() {
        return this.mCustomBackPress;
    }

    public void onBack(View view) {
        m63284t0();
    }

    @Override // p269d.ActivityC12919j, android.app.Activity
    /* JADX INFO: renamed from: onBackPressed */
    public void m63284t0() {
        CustomBackPress customBackPress = this.mCustomBackPress;
        if (customBackPress == null || !customBackPress.onBack()) {
            setResult(-1);
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logcat.m61902i(this.TAG, "---------------------------onCreate----------------  ");
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Logcat.m61902i(this.TAG, "---------------------------onDestroy----------------  ");
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        Logcat.m61902i(this.TAG, "---------------------------onResume----------------  ");
        super.onResume();
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        Logcat.m61902i(this.TAG, "---------------------------onStart----------------  ");
        super.onStart();
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        Logcat.m61902i(this.TAG, "---------------------------onStop----------------  ");
        super.onStop();
    }

    public void setCustomBackPress(CustomBackPress customBackPress) {
        this.mCustomBackPress = customBackPress;
    }

    public void changeFragment(int i10, Fragment fragment, String str) {
        if (fragment == null || isFinishing()) {
            return;
        }
        changeFragment(i10, getSupportFragmentManager().m4859j0(i10), fragment, str);
    }

    public void changeFragment(int i10, Fragment fragment) {
        changeFragment(i10, fragment, null);
    }
}
