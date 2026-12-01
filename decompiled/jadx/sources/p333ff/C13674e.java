package p333ff;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: ff.e */
/* JADX INFO: loaded from: classes4.dex */
public class C13674e extends Property<Drawable, Integer> {

    /* JADX INFO: renamed from: b */
    public static final Property<Drawable, Integer> f76480b = new C13674e();

    /* JADX INFO: renamed from: a */
    public final WeakHashMap<Drawable, Integer> f76481a;

    public C13674e() {
        super(Integer.class, "drawableAlphaCompat");
        this.f76481a = new WeakHashMap<>();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer get(Drawable drawable) {
        return Integer.valueOf(drawable.getAlpha());
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(Drawable drawable, Integer num) {
        drawable.setAlpha(num.intValue());
    }
}
