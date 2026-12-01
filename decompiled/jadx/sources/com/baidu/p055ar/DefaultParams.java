package com.baidu.p055ar;

import android.opengl.EGLContext;
import com.baidu.p055ar.obr.OBRConfig;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DefaultParams {

    /* JADX INFO: renamed from: aX */
    private String f13702aX;

    /* JADX INFO: renamed from: aY */
    private String f13703aY;

    /* JADX INFO: renamed from: bk */
    private String f13716bk;

    /* JADX INFO: renamed from: bl */
    private boolean f13717bl;

    /* JADX INFO: renamed from: aZ */
    private boolean f13704aZ = true;

    /* JADX INFO: renamed from: ba */
    private boolean f13706ba = true;

    /* JADX INFO: renamed from: bb */
    private boolean f13707bb = true;

    /* JADX INFO: renamed from: bc */
    private boolean f13708bc = true;

    /* JADX INFO: renamed from: bd */
    private boolean f13709bd = false;

    /* JADX INFO: renamed from: be */
    private EGLContext f13710be = null;

    /* JADX INFO: renamed from: bf */
    private String f13711bf = null;

    /* JADX INFO: renamed from: bg */
    private JSONObject f13712bg = null;

    /* JADX INFO: renamed from: bh */
    private boolean f13713bh = true;

    /* JADX INFO: renamed from: bi */
    private boolean f13714bi = false;

    /* JADX INFO: renamed from: bj */
    private boolean f13715bj = true;

    /* JADX INFO: renamed from: au */
    private boolean f13705au = true;

    /* JADX INFO: renamed from: bm */
    private String f13718bm = "wss://dusee.baidu.com/digitalhuman-ws";

    /* JADX INFO: renamed from: bn */
    private String f13719bn = "i-kgqiz7g0gv22a";

    /* JADX INFO: renamed from: bo */
    private String f13720bo = "app_key";

    /* JADX INFO: renamed from: bp */
    private OBRConfig f13721bp = null;

    public void enableLog(boolean z10) {
        this.f13713bh = z10;
    }

    public String get3dShaderDBPath() {
        return this.f13716bk;
    }

    public String getDigitalSocketUrl() {
        return this.f13718bm;
    }

    public String getDigitalUnitAppId() {
        return this.f13719bn;
    }

    public String getDigitalUnitAppKey() {
        return this.f13720bo;
    }

    public String getFaceAlgoModelPath() {
        return this.f13702aX;
    }

    public JSONObject getGradingConfig() {
        return this.f13712bg;
    }

    public String getMdlAlgoModelPath() {
        return this.f13703aY;
    }

    public OBRConfig getOBRConfig() {
        return this.f13721bp;
    }

    public String getRenderPipeline() {
        return this.f13711bf;
    }

    public EGLContext getShareContext() {
        return this.f13710be;
    }

    public boolean isDigitalArEnable() {
        return this.f13717bl;
    }

    public boolean isDigitalSocketEnable() {
        return this.f13705au;
    }

    public boolean isLogEnable() {
        return this.f13713bh;
    }

    public boolean isRecordAutoCrop() {
        return this.f13715bj;
    }

    public boolean isUseBeautyFilter() {
        return this.f13706ba;
    }

    public boolean isUseFaceFilter() {
        return this.f13707bb;
    }

    public boolean isUseInputSizeInEngine() {
        return this.f13704aZ;
    }

    public boolean isUseMakeupFilter() {
        return this.f13708bc;
    }

    public boolean isUseTextureIO() {
        return this.f13709bd;
    }

    public boolean isUserPlayAudio() {
        return this.f13714bi;
    }

    public void set3dShaderPath(String str) {
        this.f13716bk = str;
    }

    public void setDigitalArEnable(boolean z10) {
        this.f13717bl = z10;
    }

    public void setDigitalSocketEnable(boolean z10) {
        this.f13705au = z10;
    }

    public void setDigitalSocketUrl(String str) {
        this.f13718bm = str;
    }

    public void setDigitalUnitAppId(String str) {
        this.f13719bn = str;
    }

    public void setDigitalUnitAppKey(String str) {
        this.f13720bo = str;
    }

    public void setFaceAlgoModelPath(String str) {
        this.f13702aX = str;
    }

    public void setGradingConfig(JSONObject jSONObject) {
        this.f13712bg = jSONObject;
    }

    public void setMdlAlgoModelPath(String str) {
        this.f13703aY = str;
    }

    public void setOBRConfig(OBRConfig oBRConfig) {
        this.f13721bp = oBRConfig;
    }

    public void setRecordAutoCrop(boolean z10) {
        this.f13715bj = z10;
    }

    public void setRenderPipeline(String str) {
        this.f13711bf = str;
    }

    public void setShareContext(EGLContext eGLContext) {
        this.f13710be = eGLContext;
    }

    public void setUseBeautyFilter(boolean z10) {
        this.f13706ba = z10;
    }

    public void setUseFaceFilter(boolean z10) {
        this.f13707bb = z10;
    }

    public void setUseInputSizeInEngine(boolean z10) {
        this.f13704aZ = z10;
    }

    public void setUseMakeupFilter(boolean z10) {
        this.f13708bc = z10;
    }

    public void setUseTextureIO(boolean z10) {
        this.f13709bd = z10;
    }

    public void setUserPlayAudio(boolean z10) {
        this.f13714bi = z10;
    }
}
