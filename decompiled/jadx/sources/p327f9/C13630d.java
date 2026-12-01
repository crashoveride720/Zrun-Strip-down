package p327f9;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: renamed from: f9.d */
/* JADX INFO: loaded from: classes3.dex */
public class C13630d implements InterfaceC13632f<Drawable> {

    /* JADX INFO: renamed from: a */
    public final int f76185a;

    /* JADX INFO: renamed from: b */
    public final boolean f76186b;

    public C13630d(int i10, boolean z10) {
        this.f76185a = i10;
        this.f76186b = z10;
    }

    @Override // p327f9.InterfaceC13632f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean mo72700a(Drawable drawable, InterfaceC13632f.a aVar) {
        Drawable currentDrawable = aVar.getCurrentDrawable();
        if (currentDrawable == null) {
            currentDrawable = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{currentDrawable, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f76186b);
        transitionDrawable.startTransition(this.f76185a);
        aVar.setDrawable(transitionDrawable);
        return true;
    }
}
