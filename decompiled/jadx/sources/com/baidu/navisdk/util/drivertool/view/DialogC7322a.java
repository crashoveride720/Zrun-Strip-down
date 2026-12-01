package com.baidu.navisdk.util.drivertool.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.util.drivertool.view.a */
/* JADX INFO: loaded from: classes3.dex */
public class DialogC7322a extends Dialog {

    /* JADX INFO: renamed from: a */
    private ImageView f34992a;

    public DialogC7322a(Context context) {
        super(context, C4662R.style.BNDialog);
        this.f34992a = null;
        View viewInflate = JarUtils.inflate(context, C4662R.layout.nsdk_layout_driving_tool_image_show, null);
        setContentView(viewInflate);
        this.f34992a = (ImageView) viewInflate.findViewById(C4662R.id.image_show);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = ScreenUtil.getInstance().getWidthPixels() / 2;
        attributes.height = ScreenUtil.getInstance().getHeightPixels() / 2;
        window.setAttributes(attributes);
        window.setGravity(17);
    }

    /* JADX INFO: renamed from: a */
    public void m38511a(Bitmap bitmap) {
        ImageView imageView = this.f34992a;
        if (imageView != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}
