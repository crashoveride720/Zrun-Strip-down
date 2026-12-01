package com.hjq.permissions;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public interface IFragmentCallback {
    default void onFragmentActivityResult(int i10, int i11, Intent intent) {
    }

    void onFragmentDestroy();

    default void onFragmentRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
    }

    void onFragmentResume();
}
