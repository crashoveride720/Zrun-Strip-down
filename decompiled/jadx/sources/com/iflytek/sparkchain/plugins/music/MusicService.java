package com.iflytek.sparkchain.plugins.music;

import android.accessibilityservice.AccessibilityService;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.baidu.p057b.p065d.C3573d;
import p712wn.C19778a;

/* JADX INFO: loaded from: classes4.dex */
public class MusicService extends AccessibilityService {

    /* JADX INFO: renamed from: a */
    private final String f64194a = "SparkChain";

    /* JADX INFO: renamed from: a */
    public static boolean m61772a(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (accessibilityNodeInfo == null) {
            return false;
        }
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.performAction(16);
            return true;
        }
        AccessibilityNodeInfo parent = accessibilityNodeInfo.getParent();
        if (parent == null) {
            return false;
        }
        boolean zM61772a = m61772a(parent);
        parent.recycle();
        return zM61772a;
    }

    /* JADX INFO: renamed from: b */
    public void m61773b(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence text = accessibilityNodeInfo.getText();
        if (text == null) {
            text = "";
        }
        Bundle bundle = new Bundle();
        bundle.putInt("ACTION_ARGUMENT_SELECTION_START_INT", 0);
        bundle.putInt("ACTION_ARGUMENT_SELECTION_END_INT", text.length());
        accessibilityNodeInfo.performAction(1);
        accessibilityNodeInfo.performAction(131072, bundle);
        accessibilityNodeInfo.performAction(32768);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        CharSequence packageName = accessibilityEvent.getPackageName();
        if (32 == accessibilityEvent.getEventType() && !TextUtils.isEmpty(packageName)) {
            Log.d("SparkChain", ((Object) packageName) + " ");
            if ("com.netease.cloudmusic".equals(packageName.toString())) {
                Log.d("SparkChain", accessibilityEvent.toString());
                AccessibilityNodeInfo accessibilityNodeInfoM94326a = C19778a.m94326a(this, "com.netease.cloudmusic:id/searchBar", "", "");
                if (accessibilityNodeInfoM94326a != null) {
                    m61772a(accessibilityNodeInfoM94326a);
                    accessibilityNodeInfoM94326a.recycle();
                } else {
                    Log.d("SparkChain", "searchBar not found");
                }
                AccessibilityNodeInfo accessibilityNodeInfoM94326a2 = C19778a.m94326a(this, "com.netease.cloudmusic:id/search_src_text", "", "");
                if (accessibilityNodeInfoM94326a2 == null) {
                    Log.d("SparkChain", "searchSrcText not found");
                    return;
                }
                m61773b(accessibilityNodeInfoM94326a2);
                AccessibilityNodeInfo accessibilityNodeInfoM94326a3 = C19778a.m94326a(this, "com.netease.cloudmusic:id/toSearch", "", "");
                if (accessibilityNodeInfoM94326a3 != null) {
                    if (m61772a(accessibilityNodeInfoM94326a3)) {
                        try {
                            Thread.sleep(3000L);
                            AccessibilityNodeInfo accessibilityNodeInfoM94326a4 = C19778a.m94326a(this, "com.netease.cloudmusic:id/actionView", "", "");
                            if (accessibilityNodeInfoM94326a4 != null) {
                                m61772a(accessibilityNodeInfoM94326a4);
                                accessibilityNodeInfoM94326a4.recycle();
                            } else {
                                Log.d("SparkChain", "playAll not found");
                            }
                        } catch (InterruptedException e10) {
                            C3573d.m15456a(e10);
                            return;
                        }
                    }
                    accessibilityNodeInfoM94326a3.recycle();
                } else {
                    Log.d("SparkChain", "toSearch not found");
                }
                accessibilityNodeInfoM94326a2.recycle();
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        Log.e("SparkChain", "MusicService Interrupted");
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onServiceConnected() {
        super.onServiceConnected();
        Log.e("SparkChain", "MusicService Connected");
    }
}
