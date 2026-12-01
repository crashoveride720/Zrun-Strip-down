package com.baidu.mapapi.map.bmsdk.p080ui;

import com.baidu.mapapi.animation.Animation;
import com.baidu.mapapi.map.CollisionBehavior;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmRichView;
import com.baidu.platform.comapi.bmsdk.xmlui.BmXmlParse;
import com.baidu.platform.comapi.bmsdk.xmlui.C7598a;
import org.w3c.dom.Document;

/* JADX INFO: loaded from: classes2.dex */
public class RichView {

    /* JADX INFO: renamed from: a */
    private BmRichView f19182a = new BmRichView();

    /* JADX INFO: renamed from: b */
    private BmBaseUI f19183b;

    public BmRichView getBmRichView() {
        return this.f19182a;
    }

    public BmBaseUI getView() {
        return this.f19183b;
    }

    public void setAnimation(Animation animation) {
        BmAnimation bmAnimation;
        if (animation == null || (bmAnimation = animation.bmAnimation) == null) {
            return;
        }
        this.f19182a.m40605a(bmAnimation);
    }

    public void setCollisionBehavior(CollisionBehavior collisionBehavior) {
        this.f19182a.m40603a(collisionBehavior.getNumber());
    }

    public void setCollisionPriority(short s10) {
        BmRichView bmRichView = this.f19182a;
        if (s10 < 0) {
            s10 = 0;
        }
        bmRichView.m40607a(s10);
    }

    public void setLocated(Located located) {
        this.f19182a.m40609b(located.getNumber());
    }

    public void setScale(float f10) {
        this.f19182a.m40602a(f10);
    }

    public void setScaleX(float f10) {
        this.f19182a.m40608b(f10);
    }

    public void setScaleY(float f10) {
        this.f19182a.m40610c(f10);
    }

    public void setShowLevel(int i10, int i11) {
        this.f19182a.m40604a(i10, i11);
    }

    public void setView(BaseUI baseUI) {
        this.f19182a.m40606a(baseUI.getBmBaseUI());
    }

    public void setVisibility(int i10) {
        this.f19182a.m40611c(i10);
    }

    public void setXmlView(String str) {
        Document documentM40612a = BmXmlParse.m40612a(str.getBytes());
        if (documentM40612a != null) {
            this.f19182a = new C7598a().m40626a(documentM40612a);
        }
    }
}
