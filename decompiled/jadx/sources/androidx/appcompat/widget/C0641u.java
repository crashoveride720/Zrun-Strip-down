package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.C0762c1;
import androidx.core.view.C0765d;

/* JADX INFO: renamed from: androidx.appcompat.widget.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0641u {

    /* JADX INFO: renamed from: androidx.appcompat.widget.u$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m2765a(DragEvent dragEvent, TextView textView, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                C0762c1.m3999e0(textView, new C0765d.a(dragEvent.getClipData(), 3).m4120a());
                return true;
            } finally {
                textView.endBatchEdit();
            }
        }

        /* JADX INFO: renamed from: b */
        public static boolean m2766b(DragEvent dragEvent, View view, Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            C0762c1.m3999e0(view, new C0765d.a(dragEvent.getClipData(), 3).m4120a());
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2762a(View view, DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && C0762c1.m3958D(view) != null) {
            Activity activityM2764c = m2764c(view);
            if (activityM2764c == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? a.m2765a(dragEvent, (TextView) view, activityM2764c) : a.m2766b(dragEvent, view, activityM2764c);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2763b(TextView textView, int i10) {
        if (Build.VERSION.SDK_INT >= 31 || C0762c1.m3958D(textView) == null || !(i10 == 16908322 || i10 == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            C0762c1.m3999e0(textView, new C0765d.a(primaryClip, 1).m4122c(i10 != 16908322 ? 1 : 0).m4120a());
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static Activity m2764c(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
