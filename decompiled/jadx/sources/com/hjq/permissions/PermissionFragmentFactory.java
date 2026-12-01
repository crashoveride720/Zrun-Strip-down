package com.hjq.permissions;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PermissionFragmentFactory<A extends Activity, F> {
    private final A mActivity;
    private final F mFragmentManager;

    public PermissionFragmentFactory(A a10, F f10) {
        this.mActivity = a10;
        this.mFragmentManager = f10;
    }

    public abstract void createAndCommitFragment(List<String> list, PermissionType permissionType, OnPermissionFlowCallback onPermissionFlowCallback);

    public Bundle generatePermissionArguments(List<String> list, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("request_code", i10);
        if (list instanceof ArrayList) {
            bundle.putStringArrayList("request_permissions", (ArrayList) list);
            return bundle;
        }
        bundle.putStringArrayList("request_permissions", new ArrayList<>(list));
        return bundle;
    }

    public A getActivity() {
        return this.mActivity;
    }

    public F getFragmentManager() {
        return this.mFragmentManager;
    }
}
