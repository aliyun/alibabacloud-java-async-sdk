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
 * {@link EncryptUserCmkConf} extends {@link TeaModel}
 *
 * <p>EncryptUserCmkConf</p>
 */
public class EncryptUserCmkConf extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("arn")
    @com.aliyun.core.annotation.Validation(required = true)
    private String arn;

    @com.aliyun.core.annotation.NameInMap("cmk_key_id")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cmkKeyId;

    @com.aliyun.core.annotation.NameInMap("region_id")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private EncryptUserCmkConf(Builder builder) {
        this.arn = builder.arn;
        this.cmkKeyId = builder.cmkKeyId;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EncryptUserCmkConf create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return arn
     */
    public String getArn() {
        return this.arn;
    }

    /**
     * @return cmkKeyId
     */
    public String getCmkKeyId() {
        return this.cmkKeyId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder {
        private String arn; 
        private String cmkKeyId; 
        private String regionId; 

        private Builder() {
        } 

        private Builder(EncryptUserCmkConf model) {
            this.arn = model.arn;
            this.cmkKeyId = model.cmkKeyId;
            this.regionId = model.regionId;
        } 

        /**
         * <p>The Alibaba Cloud Resource Name (ARN) of the Resource Access Management (RAM) role.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::13234:role/logsource</p>
         */
        public Builder arn(String arn) {
            this.arn = arn;
            return this;
        }

        /**
         * <p>The ID of the customer master key (CMK) if you use the bring-your-own-key (BYOK) key.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f5136b95-2420-ab31-xxxxxxxxx</p>
         */
        public Builder cmkKeyId(String cmkKeyId) {
            this.cmkKeyId = cmkKeyId;
            return this;
        }

        /**
         * <p>The ID of the region where the CMK resides.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        public EncryptUserCmkConf build() {
            return new EncryptUserCmkConf(this);
        } 

    } 

}
