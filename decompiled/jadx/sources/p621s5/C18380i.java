package p621s5;

import android.view.ViewGroup;
import androidx.transition.R$id;

/* JADX INFO: renamed from: s5.i */
/* JADX INFO: loaded from: classes.dex */
public class C18380i {

    /* JADX INFO: renamed from: a */
    public ViewGroup f93822a;

    /* JADX INFO: renamed from: b */
    public Runnable f93823b;

    /* JADX INFO: renamed from: b */
    public static C18380i m89213b(ViewGroup viewGroup) {
        return (C18380i) viewGroup.getTag(R$id.transition_current_scene);
    }

    /* JADX INFO: renamed from: c */
    public static void m89214c(ViewGroup viewGroup, C18380i c18380i) {
        viewGroup.setTag(R$id.transition_current_scene, c18380i);
    }

    /* JADX INFO: renamed from: a */
    public void m89215a() {
        Runnable runnable;
        if (m89213b(this.f93822a) != this || (runnable = this.f93823b) == null) {
            return;
        }
        runnable.run();
    }
}
