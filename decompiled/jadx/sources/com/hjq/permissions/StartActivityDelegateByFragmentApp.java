package com.hjq.permissions;

import android.app.Fragment;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
class StartActivityDelegateByFragmentApp implements IStartActivityDelegate {
    private final Fragment mFragment;

    public StartActivityDelegateByFragmentApp(Fragment fragment) {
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
