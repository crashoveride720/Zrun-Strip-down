package p491n7;

import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.airbnb.lottie.C2531b;
import java.util.HashMap;
import java.util.Map;
import p509o7.C16695c;
import p509o7.C16701i;
import p676v7.C19220e;

/* JADX INFO: renamed from: n7.a */
/* JADX INFO: loaded from: classes.dex */
public class C16433a {

    /* JADX INFO: renamed from: d */
    public final AssetManager f85825d;

    /* JADX INFO: renamed from: a */
    public final C16701i<String> f85822a = new C16701i<>();

    /* JADX INFO: renamed from: b */
    public final Map<C16701i<String>, Typeface> f85823b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map<String, Typeface> f85824c = new HashMap();

    /* JADX INFO: renamed from: e */
    public String f85826e = ".ttf";

    public C16433a(Drawable.Callback callback, C2531b c2531b) {
        if (callback instanceof View) {
            this.f85825d = ((View) callback).getContext().getAssets();
        } else {
            C19220e.m92798c("LottieDrawable must be inside of a view for images to work.");
            this.f85825d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final Typeface m82680a(C16695c c16695c) {
        String strM83552a = c16695c.m83552a();
        Typeface typeface = this.f85824c.get(strM83552a);
        if (typeface != null) {
            return typeface;
        }
        c16695c.m83554c();
        c16695c.m83553b();
        if (c16695c.m83555d() != null) {
            return c16695c.m83555d();
        }
        Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.f85825d, "fonts/" + strM83552a + this.f85826e);
        this.f85824c.put(strM83552a, typefaceCreateFromAsset);
        return typefaceCreateFromAsset;
    }

    /* JADX INFO: renamed from: b */
    public Typeface m82681b(C16695c c16695c) {
        this.f85822a.m83575b(c16695c.m83552a(), c16695c.m83554c());
        Typeface typeface = this.f85823b.get(this.f85822a);
        if (typeface != null) {
            return typeface;
        }
        Typeface typefaceM82684e = m82684e(m82680a(c16695c), c16695c.m83554c());
        this.f85823b.put(this.f85822a, typefaceM82684e);
        return typefaceM82684e;
    }

    /* JADX INFO: renamed from: c */
    public void m82682c(String str) {
        this.f85826e = str;
    }

    /* JADX INFO: renamed from: d */
    public void m82683d(C2531b c2531b) {
    }

    /* JADX INFO: renamed from: e */
    public final Typeface m82684e(Typeface typeface, String str) {
        int i10;
        boolean zContains = str.contains("Italic");
        boolean zContains2 = str.contains("Bold");
        if (zContains && zContains2) {
            i10 = 3;
        } else if (zContains) {
            i10 = 2;
        } else {
            i10 = zContains2 ? 1 : 0;
        }
        return typeface.getStyle() == i10 ? typeface : Typeface.create(typeface, i10);
    }
}
