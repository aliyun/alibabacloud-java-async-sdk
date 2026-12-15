// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link EncryptConf} extends {@link TeaModel}
 *
 * <p>EncryptConf</p>
 */
public class EncryptConf extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("enable")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean enable;

    @com.aliyun.core.annotation.NameInMap("encrypt_type")
    private String encryptType;

    @com.aliyun.core.annotation.NameInMap("user_cmk_info")
    private EncryptUserCmkConf userCmkInfo;

    private EncryptConf(Builder builder) {
        this.enable = builder.enable;
        this.encryptType = builder.encryptType;
        this.userCmkInfo = builder.userCmkInfo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EncryptConf create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enable
     */
    public Boolean getEnable() {
        return this.enable;
    }

    /**
     * @return encryptType
     */
    public String getEncryptType() {
        return this.encryptType;
    }

    /**
     * @return userCmkInfo
     */
    public EncryptUserCmkConf getUserCmkInfo() {
        return this.userCmkInfo;
    }

    public static final class Builder {
        private Boolean enable; 
        private String encryptType; 
        private EncryptUserCmkConf userCmkInfo; 

        private Builder() {
        } 

        private Builder(EncryptConf model) {
            this.enable = model.enable;
            this.encryptType = model.encryptType;
            this.userCmkInfo = model.userCmkInfo;
        } 

        /**
         * <p>Specifies whether to enable data encryption. Valid values:</p>
         * <ul>
         * <li>true</li>
         * <li>false</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enable(Boolean enable) {
            this.enable = enable;
            return this;
        }

        /**
         * <p>The encryption algorithm. Valid values: default and sm4. If enable is set to true, you must configure this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder encryptType(String encryptType) {
            this.encryptType = encryptType;
            return this;
        }

        /**
         * <p>Optional. If you configure this parameter, the bring-your-own-key (BYOK) key is used. If you do not configure this parameter, the service key of Simple Log Service is used.</p>
         * 
         * <strong>example:</strong>
         * <p>{    &quot;cmk_key_id&quot; : &quot;f5136b95-2420-ab31-xxxxxxxxx&quot;    &quot;arn&quot; :  &quot;acs:ram::13234:role/logsource&quot;    &quot;region_id&quot; : &quot;cn-hangzhou&quot;  }</p>
         */
        public Builder userCmkInfo(EncryptUserCmkConf userCmkInfo) {
            this.userCmkInfo = userCmkInfo;
            return this;
        }

        public EncryptConf build() {
            return new EncryptConf(this);
        } 

    } 

}
