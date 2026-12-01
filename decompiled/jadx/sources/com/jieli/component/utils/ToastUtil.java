package com.jieli.component.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.baidu.p057b.p060c.p061a.C3552j;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class ToastUtil {
    private static WeakReference<Context> contextWeakReference;
    private static Toast mToast;

    public static void init(Context context) {
        contextWeakReference = new WeakReference<>(context);
    }

    @SuppressLint({"ShowToast"})
    public static void showToast(String str, int i10) {
        WeakReference<Context> weakReference = contextWeakReference;
        if (weakReference == null) {
            C3552j.m15396a("u have not init toast utils");
            return;
        }
        if (weakReference.get() == null || TextUtils.isEmpty(str) || i10 < 0) {
            return;
        }
        Toast toast = mToast;
        if (toast == null) {
            mToast = Toast.makeText(contextWeakReference.get(), str, i10);
        } else {
            toast.setText(str);
            mToast.setDuration(i10);
        }
        mToast.show();
    }

    public static void showToastLong(int i10) {
        WeakReference<Context> weakReference = contextWeakReference;
        if (weakReference == null) {
            C3552j.m15396a("u have not init toast utils");
        } else {
            if (weakReference.get() == null) {
                return;
            }
            showToastLong(contextWeakReference.get().getResources().getString(i10));
        }
    }

    public static void showToastShort(int i10) {
        WeakReference<Context> weakReference = contextWeakReference;
        if (weakReference == null) {
            C3552j.m15396a("u have not init toast utils");
        } else {
            if (weakReference.get() == null) {
                return;
            }
            showToastShort(contextWeakReference.get().getResources().getString(i10));
        }
    }

    @SuppressLint({"ShowToast"})
    public static void showToastTop(String str, int i10) {
        WeakReference<Context> weakReference = contextWeakReference;
        if (weakReference == null) {
            C3552j.m15396a("u have not init toast utils");
            return;
        }
        if (weakReference.get() == null || TextUtils.isEmpty(str) || i10 < 0) {
            return;
        }
        Toast toast = mToast;
        if (toast == null) {
            mToast = Toast.makeText(contextWeakReference.get(), str, i10);
        } else {
            toast.setText(str);
            mToast.setDuration(i10);
        }
        mToast.show();
    }

    public static void showToastLong(String str) {
        showToast(str, 1);
    }

    public static void showToastShort(String str) {
        showToast(str, 0);
    }
}
