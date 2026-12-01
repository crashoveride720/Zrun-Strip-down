package com.jieli.jl_rcsp.model.parameter;

import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.util.CHexConver;

/* JADX INFO: loaded from: classes4.dex */
public class AIOperateParam extends BaseParameter {
    private Integer aiDialFunUIState;
    private String aiDialStyle;
    private int flag;

    /* JADX INFO: renamed from: op */
    private int f65109op;
    private Integer scaleZoomHeight;
    private Integer scaleZoomWidth;
    private String thumbPath;

    public static class AIOperateResultParam extends AIOperateParam {
        private final int result;

        public AIOperateResultParam(int i10) {
            this.result = i10;
        }

        @Override // com.jieli.jl_rcsp.model.parameter.AIOperateParam, com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return new byte[]{CHexConver.intToByte(this.result)};
        }

        public int getResult() {
            return this.result;
        }

        @Override // com.jieli.jl_rcsp.model.parameter.AIOperateParam, com.jieli.jl_rcsp.model.base.BaseParameter
        public String toString() {
            return "AIOperateResultParam{result=" + this.result + '}';
        }
    }

    private int getParamSize() {
        String str;
        int length;
        if (this.f65109op == 0) {
            int i10 = this.flag;
            if (i10 == 0) {
                String str2 = this.aiDialStyle;
                if (str2 != null) {
                    length = str2.getBytes().length;
                    return length + 2;
                }
            } else if (i10 == 1) {
                if (this.aiDialFunUIState != null) {
                    return 3;
                }
            } else if (i10 == 4 && (str = this.thumbPath) != null) {
                length = str.getBytes().length;
                return length + 2;
            }
        }
        return 2;
    }

    public Integer getAiDialFunUIState() {
        return this.aiDialFunUIState;
    }

    public String getAiDialStyle() {
        return this.aiDialStyle;
    }

    public int getFlag() {
        return this.flag;
    }

    public int getOp() {
        return this.f65109op;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
    public byte[] getParamData() {
        String str;
        byte[] bArr = new byte[getParamSize()];
        bArr[0] = CHexConver.intToByte(this.f65109op);
        bArr[1] = CHexConver.intToByte(this.flag);
        if (this.f65109op == 0) {
            int i10 = this.flag;
            if (i10 == 0) {
                String str2 = this.aiDialStyle;
                if (str2 != null) {
                    byte[] bytes = str2.getBytes();
                    System.arraycopy(bytes, 0, bArr, 2, bytes.length);
                    return bArr;
                }
            } else if (i10 == 1) {
                Integer num = this.aiDialFunUIState;
                if (num != null) {
                    bArr[2] = CHexConver.intToByte(num.intValue());
                    return bArr;
                }
            } else if (i10 == 4 && (str = this.thumbPath) != null) {
                byte[] bytes2 = str.getBytes();
                System.arraycopy(bytes2, 0, bArr, 2, bytes2.length);
            }
        }
        return bArr;
    }

    public Integer getScaleZoomHeight() {
        return this.scaleZoomHeight;
    }

    public Integer getScaleZoomWidth() {
        return this.scaleZoomWidth;
    }

    public String getThumbPath() {
        return this.thumbPath;
    }

    public AIOperateParam setAiDialFunUIState(Integer num) {
        this.aiDialFunUIState = num;
        return this;
    }

    public AIOperateParam setAiDialStyle(String str) {
        this.aiDialStyle = str;
        return this;
    }

    public AIOperateParam setFlag(int i10) {
        this.flag = i10;
        return this;
    }

    public AIOperateParam setOp(int i10) {
        this.f65109op = i10;
        return this;
    }

    public AIOperateParam setScaleZoomHeight(Integer num) {
        this.scaleZoomHeight = num;
        return this;
    }

    public AIOperateParam setScaleZoomWidth(Integer num) {
        this.scaleZoomWidth = num;
        return this;
    }

    public AIOperateParam setThumbPath(String str) {
        this.thumbPath = str;
        return this;
    }

    @Override // com.jieli.jl_rcsp.model.base.BaseParameter
    public String toString() {
        return "AIOperateParam{op=" + this.f65109op + ", flag=" + this.flag + ", aiDialStyle='" + this.aiDialStyle + "', aiDialFunUIState=" + this.aiDialFunUIState + ", thumbPath='" + this.thumbPath + "'}";
    }
}
