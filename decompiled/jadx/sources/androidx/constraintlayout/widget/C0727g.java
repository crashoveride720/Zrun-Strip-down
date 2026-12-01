package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import p294e1.C13245e;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.g */
/* JADX INFO: loaded from: classes.dex */
public class C0727g extends View {

    /* JADX INFO: renamed from: a */
    public int f3604a;

    /* JADX INFO: renamed from: b */
    public View f3605b;

    /* JADX INFO: renamed from: c */
    public int f3606c;

    /* JADX INFO: renamed from: a */
    public void m3645a(ConstraintLayout constraintLayout) {
        if (this.f3605b == null) {
            return;
        }
        ConstraintLayout.C0718b c0718b = (ConstraintLayout.C0718b) getLayoutParams();
        ConstraintLayout.C0718b c0718b2 = (ConstraintLayout.C0718b) this.f3605b.getLayoutParams();
        c0718b2.f3394v0.m71158o1(0);
        C13245e.b bVarM71072C = c0718b.f3394v0.m71072C();
        C13245e.b bVar = C13245e.b.FIXED;
        if (bVarM71072C != bVar) {
            c0718b.f3394v0.m71160p1(c0718b2.f3394v0.m71116Y());
        }
        if (c0718b.f3394v0.m71110V() != bVar) {
            c0718b.f3394v0.m71101Q0(c0718b2.f3394v0.m71184z());
        }
        c0718b2.f3394v0.m71158o1(8);
    }

    /* JADX INFO: renamed from: b */
    public void m3646b(ConstraintLayout constraintLayout) {
        if (this.f3604a == -1 && !isInEditMode()) {
            setVisibility(this.f3606c);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f3604a);
        this.f3605b = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.C0718b) viewFindViewById.getLayoutParams()).f3370j0 = true;
            this.f3605b.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.f3605b;
    }

    public int getEmptyVisibility() {
        return this.f3606c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f3604a == i10) {
            return;
        }
        View view = this.f3605b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.C0718b) this.f3605b.getLayoutParams()).f3370j0 = false;
            this.f3605b = null;
        }
        this.f3604a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f3606c = i10;
    }
}
