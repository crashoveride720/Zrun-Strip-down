package p781zd;

import android.annotation.TargetApi;
import android.app.Activity;
import android.graphics.Rect;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.b40;
import java.util.Locale;
import p657ud.C19070s;
import p680vd.C19327a0;

/* JADX INFO: renamed from: zd.k2 */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(28)
public class C21176k2 extends C21160g2 {
    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ WindowInsets m98894k(Activity activity, View view, WindowInsets windowInsets) {
        if (C19070s.m92446l().m57519t().mo98935m() == null) {
            DisplayCutout displayCutout = windowInsets.getDisplayCutout();
            String strConcat = "";
            if (displayCutout != null) {
                InterfaceC21190o1 interfaceC21190o1M57519t = C19070s.m92446l().m57519t();
                for (Rect rect : displayCutout.getBoundingRects()) {
                    String str = String.format(Locale.US, "%d,%d,%d,%d", Integer.valueOf(rect.left), Integer.valueOf(rect.top), Integer.valueOf(rect.right), Integer.valueOf(rect.bottom));
                    if (!TextUtils.isEmpty(strConcat)) {
                        strConcat = strConcat.concat("|");
                    }
                    strConcat = strConcat.concat(str);
                }
                interfaceC21190o1M57519t.mo98916Q(strConcat);
            } else {
                C19070s.m92446l().m57519t().mo98916Q("");
            }
        }
        m98895l(false, activity);
        return view.onApplyWindowInsets(windowInsets);
    }

    /* JADX INFO: renamed from: l */
    public static final void m98895l(boolean z10, Activity activity) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        int i10 = attributes.layoutInDisplayCutoutMode;
        int i11 = true != z10 ? 2 : 1;
        if (i11 != i10) {
            attributes.layoutInDisplayCutoutMode = i11;
            window.setAttributes(attributes);
        }
    }

    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: h */
    public final void mo98896h(final Activity activity) {
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43777Z1)).booleanValue() && C19070s.m92446l().m57519t().mo98935m() == null && !activity.isInMultiWindowMode()) {
            m98895l(true, activity);
            activity.getWindow().getDecorView().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener(this) { // from class: zd.h2
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final /* synthetic */ WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return C21176k2.m98894k(activity, view, windowInsets);
                }
            });
        }
    }

    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: i */
    public final int mo98897i(AudioManager audioManager) {
        return audioManager.getStreamMinVolume(3);
    }
}
