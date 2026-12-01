package com.hjq.permissions;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes4.dex */
class StartActivityDelegateByFragmentSupport implements IStartActivityDelegate {
    private final Fragment mFragment;

    public StartActivityDelegateByFragmentSupport(Fragment fragment) {
        this.mFragment = fragment;
    }

    @Override // com.hjq.permissions.IStartActivityDelegate
    public void startActivity(Intent intent) {
        if (intent == null) {
            return;
        }
        this.mFragment.startActivity(intent);
    }

    @Override // com.hjq.permissions.IStartActivityDelegate
    public void startActivityForResult(Intent intent, int i10) {
        if (intent == null) {
            return;
        }
        this.mFragment.startActivityForResult(intent, i10);
    }
}
