package com.baidu.navisdk.utils;

import android.text.Layout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.baidu.navisdk.utils.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7432b {
    /* JADX INFO: renamed from: a */
    public static boolean m39145a(TextView textView) {
        int lineCount;
        Layout layout = textView.getLayout();
        return layout != null && (lineCount = layout.getLineCount()) > 0 && layout.getEllipsisCount(lineCount - 1) > 0;
    }
}
