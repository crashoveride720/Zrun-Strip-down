package p582qi;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import com.luck.picture.lib.R$style;

/* JADX INFO: renamed from: qi.b */
/* JADX INFO: loaded from: classes2.dex */
public class DialogC17700b extends Dialog {
    public DialogC17700b(Context context, int i10) {
        super(context, R$style.Picture_Theme_Dialog);
        setContentView(i10);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -2;
            attributes.height = -2;
            attributes.gravity = 17;
            window.setAttributes(attributes);
        }
    }
}
