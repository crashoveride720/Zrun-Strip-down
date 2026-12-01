package p621s5;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: renamed from: s5.f */
/* JADX INFO: loaded from: classes.dex */
public class C18374f {

    /* JADX INFO: renamed from: s5.f$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static <T, V> ObjectAnimator m89205a(T t10, Property<T, V> property, Path path) {
            return ObjectAnimator.ofObject(t10, property, (TypeConverter) null, path);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> ObjectAnimator m89204a(T t10, Property<T, PointF> property, Path path) {
        return a.m89205a(t10, property, path);
    }
}
