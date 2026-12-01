package cm;

import com.zijun.zrun.p266ui.view.DialShapeImageView;
import p508o6.C16666h;

/* JADX INFO: renamed from: cm.y */
/* JADX INFO: loaded from: classes5.dex */
public final class C2303y {

    /* JADX INFO: renamed from: cm.y$a */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10369a;

        static {
            int[] iArr = new int[EnumC2301x.values().length];
            try {
                iArr[EnumC2301x.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2301x.RECTANGLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10369a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final DialShapeImageView.EnumC12871b m9632a(EnumC2301x enumC2301x) {
        int i10 = enumC2301x == null ? -1 : a.f10369a[enumC2301x.ordinal()];
        if (i10 == -1) {
            return DialShapeImageView.EnumC12871b.RECTANGLE;
        }
        if (i10 == 1) {
            return DialShapeImageView.EnumC12871b.CIRCLE;
        }
        if (i10 == 2) {
            return DialShapeImageView.EnumC12871b.RECTANGLE;
        }
        C16666h.m83504a();
        return null;
    }
}
