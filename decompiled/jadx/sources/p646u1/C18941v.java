package p646u1;

import android.view.View;
import android.view.accessibility.AccessibilityRecord;

/* JADX INFO: renamed from: u1.v */
/* JADX INFO: loaded from: classes.dex */
public class C18941v {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m92044a(AccessibilityRecord accessibilityRecord, int i10) {
        accessibilityRecord.setMaxScrollX(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: b */
    public static void m92045b(AccessibilityRecord accessibilityRecord, int i10) {
        accessibilityRecord.setMaxScrollY(i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public static void m92046c(AccessibilityRecord accessibilityRecord, View view, int i10) {
        accessibilityRecord.setSource(view, i10);
    }
}
