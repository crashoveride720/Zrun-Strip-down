package com.hjq.permissions;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public interface IFragmentMethodNative<A extends Activity> extends IStartActivityDelegate {
    A getActivity();

    Bundle getArguments();

    boolean isAdded();

    boolean isRemoving();

    void requestPermissions(String[] strArr, int i10);

    void setArguments(Bundle bundle);

    void setRetainInstance(boolean z10);
}
