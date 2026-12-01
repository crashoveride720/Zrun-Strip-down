package com.baidu.p055ar.arplay.representation;

import android.util.Log;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class Matrixf4x4 {
    public static final String TAG = "Matrixf4x4";
    public static final int[] MAT_IND_COL_IN9_WITH3X3 = {0, 1, 2, 3, 4, 5, 6, 7, 8};
    public static final int[] MAT_IND_COL_IN16_WITH3X3 = {0, 1, 2, 4, 5, 6, 8, 9, 10};
    public static final int[] MAT_IND_ROW_IN9_WITH3X3 = {0, 3, 6, 1, 4, 7, 3, 5, 8};
    public static final int[] MAT_IND_ROW_IN16_WITH3X3 = {0, 4, 8, 1, 5, 9, 2, 6, 10};
    public static final int[] MAT_IND_COL_IN16_WITH4X4 = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static final int[] MAT_IND_ROW_IN16_WITH4X4 = {0, 4, 8, 12, 1, 5, 9, 13, 2, 6, 10, 14, 3, 7, 11, 15};
    private boolean colMaj = true;
    private boolean matrixValid = false;
    public float[] matrix = new float[16];

    public Matrixf4x4() {
        loadIndentity();
    }

    public static Matrixf4x4 lookAtLH(Vector3f vector3f, Vector3f vector3f2, Vector3f vector3f3) {
        if (vector3f == null || vector3f2 == null || vector3f3 == null) {
            return null;
        }
        Vector3f vector3f4 = new Vector3f(vector3f2);
        vector3f4.subtract(vector3f);
        vector3f4.normalize();
        Vector3f vector3f5 = new Vector3f();
        new Vector3f(vector3f3).crossProduct(vector3f4, vector3f5);
        vector3f5.normalize();
        Vector3f vector3f6 = new Vector3f();
        new Vector3f(vector3f4).crossProduct(vector3f5, vector3f6);
        Matrixf4x4 matrixf4x4 = new Matrixf4x4();
        matrixf4x4.setX0(vector3f5.getX());
        matrixf4x4.setY0(vector3f5.getY());
        matrixf4x4.setZ0(vector3f5.getZ());
        matrixf4x4.setX1(vector3f6.getX());
        matrixf4x4.setY1(vector3f6.getY());
        matrixf4x4.setZ1(vector3f6.getZ());
        matrixf4x4.setX2(vector3f4.getX());
        matrixf4x4.setY2(vector3f4.getY());
        matrixf4x4.setZ2(vector3f4.getZ());
        matrixf4x4.setW0(-vector3f5.dotProduct(vector3f));
        matrixf4x4.setW1(-vector3f6.dotProduct(vector3f));
        matrixf4x4.setW2(-vector3f4.dotProduct(vector3f));
        return matrixf4x4;
    }

    public float[] getMatrix() {
        return this.matrix;
    }

    public boolean isColumnMajor() {
        return this.colMaj;
    }

    public boolean isMatrixValid() {
        return this.matrixValid;
    }

    public final void loadIndentity() {
        Matrix.setIdentityM(this.matrix, 0);
        this.matrixValid = true;
    }

    public void multiplyMatrix(float[] fArr, int i10, float[] fArr2, int i11) {
        for (int i12 = 0; i12 < 4; i12++) {
            for (int i13 = 0; i13 < 4; i13++) {
                int i14 = i11 + i13;
                float f10 = fArr2[i14];
                float[] fArr3 = this.matrix;
                int i15 = (i12 * 4) + i13;
                fArr2[i14] = f10 + (fArr3[i15] * fArr[i10 + i12]);
                int i16 = i11 + 4 + i13;
                fArr2[i16] = fArr2[i16] + (fArr3[i15] * fArr[i10 + 4 + i12]);
                int i17 = i11 + 8 + i13;
                fArr2[i17] = fArr2[i17] + (fArr3[i15] * fArr[i10 + 8 + i12]);
                int i18 = i11 + 12 + i13;
                fArr2[i18] = fArr2[i18] + (fArr3[i15] * fArr[i10 + 12 + i12]);
            }
        }
    }

    public void multiplyMatrix4x4ByMatrix(Matrixf4x4 matrixf4x4) {
        if (this.matrixValid && matrixf4x4.isMatrixValid()) {
            float[] fArr = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
            multiplyMatrix(matrixf4x4.getMatrix(), 0, fArr, 0);
            matrixf4x4.setMatrix(fArr);
            return;
        }
        Log.e(TAG, "matrixMatrix is invalid, internal is " + this.matrix.length + " long , input matrix is " + matrixf4x4.getMatrix().length + " long");
    }

    @Deprecated
    public void multiplyVector3fByMatrix(Vector3f vector3f) {
        float f10;
        float f11;
        if (!this.matrixValid || this.matrix.length != 9) {
            Log.e(TAG, "matrixMatrix is invalid, is " + this.matrix.length + " long, this function expects the internal matrix to be of size 9");
            return;
        }
        float[] array = vector3f.toArray();
        boolean z10 = this.colMaj;
        int i10 = 0;
        float f12 = LlmConfig.TEMPERATURE_MIN;
        if (z10) {
            f10 = 0.0f;
            float f13 = 0.0f;
            while (i10 < 3) {
                float[] fArr = this.matrix;
                float f14 = fArr[i10];
                float f15 = array[i10];
                f13 += f14 * f15;
                f10 += fArr[i10 + 3] * f15;
                f12 += fArr[i10 + 6] * f15;
                i10++;
            }
            float f16 = f13;
            f11 = f12;
            f12 = f16;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
            while (i10 < 3) {
                int i11 = i10 * 3;
                float[] fArr2 = this.matrix;
                float f17 = fArr2[i11];
                float f18 = array[i10];
                f12 += f17 * f18;
                f10 += fArr2[i11 + 1] * f18;
                f11 += fArr2[i11 + 2] * f18;
                i10++;
            }
        }
        vector3f.setX(f12);
        vector3f.setY(f10);
        vector3f.setZ(f11);
    }

    public void multiplyVector4fByMatrix(Vector4f vector4f) {
        float f10;
        float f11;
        float f12;
        if (!this.matrixValid || this.matrix.length != 16) {
            Log.e(TAG, "matrixMatrix is invalid, is " + this.matrix.length + " long, this equation expects a 16 value matrix");
            return;
        }
        float[] array = vector4f.toArray();
        boolean z10 = this.colMaj;
        int i10 = 0;
        float f13 = LlmConfig.TEMPERATURE_MIN;
        if (z10) {
            f11 = 0.0f;
            f10 = 0.0f;
            f12 = 0.0f;
            while (i10 < 4) {
                int i11 = i10 * 4;
                float[] fArr = this.matrix;
                float f14 = fArr[i11];
                float f15 = array[i10];
                f13 += f14 * f15;
                f11 += fArr[i11 + 1] * f15;
                f10 += fArr[i11 + 2] * f15;
                f12 += fArr[i11 + 3] * f15;
                i10++;
            }
        } else {
            float f16 = 0.0f;
            float f17 = 0.0f;
            float f18 = 0.0f;
            while (i10 < 4) {
                float[] fArr2 = this.matrix;
                float f19 = fArr2[i10];
                float f20 = array[i10];
                f18 += f19 * f20;
                f17 += fArr2[i10 + 4] * f20;
                f16 += fArr2[i10 + 8] * f20;
                f13 += fArr2[i10 + 12] * f20;
                i10++;
            }
            float f21 = f17;
            f10 = f16;
            f11 = f21;
            float f22 = f18;
            f12 = f13;
            f13 = f22;
        }
        vector4f.setX(f13);
        vector4f.setY(f11);
        vector4f.setZ(f10);
        vector4f.setW(f12);
    }

    public void setColumnMajor(boolean z10) {
        this.colMaj = z10;
    }

    public void setMatrix(float[] fArr) {
        this.matrix = fArr;
        if (fArr.length == 16 || fArr.length == 9) {
            this.matrixValid = true;
            return;
        }
        this.matrixValid = false;
        Log.e(TAG, "matrixMatrix set is invalid, size is " + fArr.length + " expected 9 or 16");
    }

    public void setMatrixValues(float[] fArr) {
        if (this.matrix.length != fArr.length) {
            Log.e(TAG, "matrixMatrix set is invalid, size is " + fArr.length + " expected 9 or 16");
        }
        for (int i10 = 0; i10 < fArr.length; i10++) {
            this.matrix[i10] = fArr[i10];
        }
    }

    public void setW0(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            if (fArr.length == 16) {
                if (this.colMaj) {
                    fArr[MAT_IND_COL_IN16_WITH4X4[12]] = f10;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH4X4[12]] = f10;
                }
            }
        }
    }

    public void setW1(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            if (fArr.length == 16) {
                if (this.colMaj) {
                    fArr[MAT_IND_COL_IN16_WITH4X4[13]] = f10;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH4X4[13]] = f10;
                }
            }
        }
    }

    public void setW2(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            if (fArr.length == 16) {
                if (this.colMaj) {
                    fArr[MAT_IND_COL_IN16_WITH4X4[14]] = f10;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH4X4[14]] = f10;
                }
            }
        }
    }

    public void setW3(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            if (fArr.length == 16) {
                if (this.colMaj) {
                    fArr[MAT_IND_COL_IN16_WITH4X4[15]] = f10;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH4X4[15]] = f10;
                }
            }
        }
    }

    public void setX0(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[0]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[0]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[0]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[0]] = f10;
            }
        }
    }

    public void setX1(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[1]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[1]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[1]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[1]] = f10;
            }
        }
    }

    public void setX2(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[2]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[2]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[2]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[2]] = f10;
            }
        }
    }

    public void setX3(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            if (fArr.length == 16) {
                if (this.colMaj) {
                    fArr[MAT_IND_COL_IN16_WITH4X4[3]] = f10;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH4X4[3]] = f10;
                }
            }
        }
    }

    public void setY0(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[3]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[3]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[3]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[3]] = f10;
            }
        }
    }

    public void setY1(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[4]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[4]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[4]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[4]] = f10;
            }
        }
    }

    public void setY2(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[5]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[5]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[5]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[5]] = f10;
            }
        }
    }

    public void setY3(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            if (fArr.length == 16) {
                if (this.colMaj) {
                    fArr[MAT_IND_COL_IN16_WITH4X4[7]] = f10;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH4X4[7]] = f10;
                }
            }
        }
    }

    public void setZ0(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[6]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[6]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[6]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[6]] = f10;
            }
        }
    }

    public void setZ1(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[7]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[7]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[7]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[7]] = f10;
            }
        }
    }

    public void setZ2(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            int length = fArr.length;
            boolean z10 = this.colMaj;
            if (length == 16) {
                if (z10) {
                    fArr[MAT_IND_COL_IN16_WITH3X3[8]] = f10;
                    return;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH3X3[8]] = f10;
                    return;
                }
            }
            if (z10) {
                fArr[MAT_IND_COL_IN9_WITH3X3[8]] = f10;
            } else {
                fArr[MAT_IND_ROW_IN9_WITH3X3[8]] = f10;
            }
        }
    }

    public void setZ3(float f10) {
        if (this.matrixValid) {
            float[] fArr = this.matrix;
            if (fArr.length == 16) {
                if (this.colMaj) {
                    fArr[MAT_IND_COL_IN16_WITH4X4[11]] = f10;
                } else {
                    fArr[MAT_IND_ROW_IN16_WITH4X4[11]] = f10;
                }
            }
        }
    }

    public int size() {
        return this.matrix.length;
    }

    public void transpose() {
        if (this.matrixValid) {
            int i10 = 0;
            if (this.matrix.length != 16) {
                float[] fArr = new float[9];
                while (i10 < 3) {
                    int i11 = i10 * 3;
                    float[] fArr2 = this.matrix;
                    fArr[i11] = fArr2[i10];
                    fArr[i11 + 1] = fArr2[i10 + 3];
                    fArr[i11 + 2] = fArr2[i10 + 6];
                    i10++;
                }
                this.matrix = fArr;
                return;
            }
            float[] fArr3 = new float[16];
            while (i10 < 4) {
                int i12 = i10 * 4;
                float[] fArr4 = this.matrix;
                fArr3[i12] = fArr4[i10];
                fArr3[i12 + 1] = fArr4[i10 + 4];
                fArr3[i12 + 2] = fArr4[i10 + 8];
                fArr3[i12 + 3] = fArr4[i10 + 12];
                i10++;
            }
            this.matrix = fArr3;
        }
    }
}
