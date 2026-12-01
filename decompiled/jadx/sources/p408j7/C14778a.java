package p408j7;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import p676v7.C19226k;

/* JADX INFO: renamed from: j7.a */
/* JADX INFO: loaded from: classes.dex */
public class C14778a extends Paint {
    public C14778a(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i10) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(C19226k.m92831c(i10, 0, 255));
        } else {
            setColor((C19226k.m92831c(i10, 0, 255) << 24) | (getColor() & 16777215));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }

    public C14778a(int i10) {
        super(i10);
    }

    public C14778a() {
    }

    public C14778a(int i10, PorterDuff.Mode mode) {
        super(i10);
        setXfermode(new PorterDuffXfermode(mode));
    }
}
