package androidx.appcompat.widget;

import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* JADX INFO: renamed from: androidx.appcompat.widget.m */
/* JADX INFO: loaded from: classes.dex */
public class C0625m {
    /* JADX INFO: renamed from: a */
    public static InputConnection m2666a(InputConnection inputConnection, EditorInfo editorInfo, View view) {
        if (inputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                if (parent instanceof InterfaceC0610e1) {
                    editorInfo.hintText = ((InterfaceC0610e1) parent).m2536a();
                    return inputConnection;
                }
            }
        }
        return inputConnection;
    }
}
