package p029b7;

import android.view.View;
import coil3.core.R$id;

/* JADX INFO: renamed from: b7.y */
/* JADX INFO: loaded from: classes.dex */
public final class C1544y {
    /* JADX INFO: renamed from: a */
    public static final ViewOnAttachStateChangeListenerC1543x m8141a(View view) {
        ViewOnAttachStateChangeListenerC1543x viewOnAttachStateChangeListenerC1543x;
        Object tag = view.getTag(R$id.coil3_request_manager);
        ViewOnAttachStateChangeListenerC1543x viewOnAttachStateChangeListenerC1543x2 = tag instanceof ViewOnAttachStateChangeListenerC1543x ? (ViewOnAttachStateChangeListenerC1543x) tag : null;
        if (viewOnAttachStateChangeListenerC1543x2 != null) {
            return viewOnAttachStateChangeListenerC1543x2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(R$id.coil3_request_manager);
                viewOnAttachStateChangeListenerC1543x = tag2 instanceof ViewOnAttachStateChangeListenerC1543x ? (ViewOnAttachStateChangeListenerC1543x) tag2 : null;
                if (viewOnAttachStateChangeListenerC1543x == null) {
                    viewOnAttachStateChangeListenerC1543x = new ViewOnAttachStateChangeListenerC1543x(view);
                    view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1543x);
                    view.setTag(R$id.coil3_request_manager, viewOnAttachStateChangeListenerC1543x);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return viewOnAttachStateChangeListenerC1543x;
    }
}
