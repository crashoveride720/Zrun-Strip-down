package com.hjq.permissions;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
class StartActivityDelegateByContext implements IStartActivityDelegate {
    private final Context mContext;

    public StartActivityDelegateByContext(Context context) {
        this.mContext = context;
    }

    @Override // com.hjq.permissions.IStartActivityDelegate
    public void startActivity(Intent intent) {
        if (intent == null) {
            return;
        }
        this.mContext.startActivity(intent);
    }

    @Override // com.hjq.permissions.IStartActivityDelegate
    public void startActivityForResult(Intent intent, int i10) {
        if (intent == null) {
            return;
        }
        Activity activityFindActivity = PermissionUtils.findActivity(this.mContext);
        if (activityFindActivity != null) {
            activityFindActivity.startActivityForResult(intent, i10);
        } else {
            startActivity(intent);
        }
    }
}
