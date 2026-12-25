// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DownloadControlMatchExpressionCondition} extends {@link TeaModel}
 *
 * <p>DownloadControlMatchExpressionCondition</p>
 */
public class DownloadControlMatchExpressionCondition extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("EleId")
    private String eleId;

    @com.aliyun.core.annotation.NameInMap("EleItemNo")
    private String eleItemNo;

    @com.aliyun.core.annotation.NameInMap("EleName")
    private String eleName;

    @com.aliyun.core.annotation.NameInMap("Key")
    private String key;

    @com.aliyun.core.annotation.NameInMap("Operate")
    private String operate;

    @com.aliyun.core.annotation.NameInMap("ValStr")
    private String valStr;

    @com.aliyun.core.annotation.NameInMap("ValType")
    private String valType;

    private DownloadControlMatchExpressionCondition(Builder builder) {
        this.eleId = builder.eleId;
        this.eleItemNo = builder.eleItemNo;
        this.eleName = builder.eleName;
        this.key = builder.key;
        this.operate = builder.operate;
        this.valStr = builder.valStr;
        this.valType = builder.valType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DownloadControlMatchExpressionCondition create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eleId
     */
    public String getEleId() {
        return this.eleId;
    }

    /**
     * @return eleItemNo
     */
    public String getEleItemNo() {
        return this.eleItemNo;
    }

    /**
     * @return eleName
     */
    public String getEleName() {
        return this.eleName;
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return operate
     */
    public String getOperate() {
        return this.operate;
    }

    /**
     * @return valStr
     */
    public String getValStr() {
        return this.valStr;
    }

    /**
     * @return valType
     */
    public String getValType() {
        return this.valType;
    }

    public static final class Builder {
        private String eleId; 
        private String eleItemNo; 
        private String eleName; 
        private String key; 
        private String operate; 
        private String valStr; 
        private String valType; 

        private Builder() {
        } 

        private Builder(DownloadControlMatchExpressionCondition model) {
            this.eleId = model.eleId;
            this.eleItemNo = model.eleItemNo;
            this.eleName = model.eleName;
            this.key = model.key;
            this.operate = model.operate;
            this.valStr = model.valStr;
            this.valType = model.valType;
        } 

        /**
         * EleId.
         */
        public Builder eleId(String eleId) {
            this.eleId = eleId;
            return this;
        }

        /**
         * EleItemNo.
         */
        public Builder eleItemNo(String eleItemNo) {
            this.eleItemNo = eleItemNo;
            return this;
        }

        /**
         * EleName.
         */
        public Builder eleName(String eleName) {
            this.eleName = eleName;
            return this;
        }

        /**
         * Key.
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * Operate.
         */
        public Builder operate(String operate) {
            this.operate = operate;
            return this;
        }

        /**
         * ValStr.
         */
        public Builder valStr(String valStr) {
            this.valStr = valStr;
            return this;
        }

        /**
         * ValType.
         */
        public Builder valType(String valType) {
            this.valType = valType;
            return this;
        }

        public DownloadControlMatchExpressionCondition build() {
            return new DownloadControlMatchExpressionCondition(this);
        } 

    } 

}
