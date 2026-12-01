package com.blankj.utilcode.util;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.appcompat.app.ActivityC0509d;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class UtilsTransActivity extends ActivityC0509d {

    /* JADX INFO: renamed from: a */
    public static final Map<UtilsTransActivity, AbstractC8188a> f39647a = new HashMap();

    /* JADX INFO: renamed from: com.blankj.utilcode.util.UtilsTransActivity$a */
    public static abstract class AbstractC8188a implements Serializable {
        /* JADX INFO: renamed from: a */
        public boolean m43354a(UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void m43355b(UtilsTransActivity utilsTransActivity, int i10, int i11, Intent intent) {
        }

        /* JADX INFO: renamed from: c */
        public void m43356c(UtilsTransActivity utilsTransActivity, Bundle bundle) {
        }

        /* JADX INFO: renamed from: d */
        public void m43357d(UtilsTransActivity utilsTransActivity, Bundle bundle) {
        }

        /* JADX INFO: renamed from: e */
        public void m43358e(UtilsTransActivity utilsTransActivity) {
        }

        /* JADX INFO: renamed from: f */
        public void m43359f(UtilsTransActivity utilsTransActivity) {
        }

        /* JADX INFO: renamed from: g */
        public void m43360g(UtilsTransActivity utilsTransActivity, int i10, String[] strArr, int[] iArr) {
        }

        /* JADX INFO: renamed from: h */
        public void m43361h(UtilsTransActivity utilsTransActivity) {
        }

        /* JADX INFO: renamed from: i */
        public void m43362i(UtilsTransActivity utilsTransActivity, Bundle bundle) {
        }

        /* JADX INFO: renamed from: j */
        public void m43363j(UtilsTransActivity utilsTransActivity) {
        }

        /* JADX INFO: renamed from: k */
        public void m43364k(UtilsTransActivity utilsTransActivity) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC8188a abstractC8188a = f39647a.get(this);
        if (abstractC8188a != null && abstractC8188a.m43354a(this, motionEvent)) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        AbstractC8188a abstractC8188a = f39647a.get(this);
        if (abstractC8188a == null) {
            return;
        }
        abstractC8188a.m43355b(this, i10, i11, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onCreate(Bundle bundle) {
        overridePendingTransition(0, 0);
        Serializable serializableExtra = getIntent().getSerializableExtra("extra_delegate");
        if (!(serializableExtra instanceof AbstractC8188a)) {
            super.onCreate(bundle);
            finish();
            return;
        }
        AbstractC8188a abstractC8188a = (AbstractC8188a) serializableExtra;
        f39647a.put(this, abstractC8188a);
        abstractC8188a.m43356c(this, bundle);
        super.onCreate(bundle);
        abstractC8188a.m43357d(this, bundle);
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Map<UtilsTransActivity, AbstractC8188a> map = f39647a;
        AbstractC8188a abstractC8188a = map.get(this);
        if (abstractC8188a == null) {
            return;
        }
        abstractC8188a.m43358e(this);
        map.remove(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        overridePendingTransition(0, 0);
        super.onPause();
        AbstractC8188a abstractC8188a = f39647a.get(this);
        if (abstractC8188a == null) {
            return;
        }
        abstractC8188a.m43359f(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, p269d.ActivityC12919j, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        AbstractC8188a abstractC8188a = f39647a.get(this);
        if (abstractC8188a == null) {
            return;
        }
        abstractC8188a.m43360g(this, i10, strArr, iArr);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        AbstractC8188a abstractC8188a = f39647a.get(this);
        if (abstractC8188a == null) {
            return;
        }
        abstractC8188a.m43361h(this);
    }

    @Override // p269d.ActivityC12919j, p382i1.ActivityC14444j, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        AbstractC8188a abstractC8188a = f39647a.get(this);
        if (abstractC8188a == null) {
            return;
        }
        abstractC8188a.m43362i(this, bundle);
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        AbstractC8188a abstractC8188a = f39647a.get(this);
        if (abstractC8188a == null) {
            return;
        }
        abstractC8188a.m43363j(this);
    }

    @Override // androidx.appcompat.app.ActivityC0509d, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        AbstractC8188a abstractC8188a = f39647a.get(this);
        if (abstractC8188a == null) {
            return;
        }
        abstractC8188a.m43364k(this);
    }
}
