// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112.models;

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
 * {@link AssumeUserInfo} extends {@link TeaModel}
 *
 * <p>AssumeUserInfo</p>
 */
public class AssumeUserInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessKeyId")
    private String accessKeyId;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("SecurityToken")
    private String securityToken;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private AssumeUserInfo(Builder builder) {
        this.accessKeyId = builder.accessKeyId;
        this.id = builder.id;
        this.securityToken = builder.securityToken;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AssumeUserInfo create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessKeyId
     */
    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return securityToken
     */
    public String getSecurityToken() {
        return this.securityToken;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private String accessKeyId; 
        private String id; 
        private String securityToken; 
        private String type; 

        private Builder() {
        } 

        private Builder(AssumeUserInfo model) {
            this.accessKeyId = model.accessKeyId;
            this.id = model.id;
            this.securityToken = model.securityToken;
            this.type = model.type;
        } 

        /**
         * <p>The AccessKey ID of the temporary access credential.</p>
         * 
         * <strong>example:</strong>
         * <p>STS.L4aBSCSJVMuKg5U1****</p>
         */
        public Builder accessKeyId(String accessKeyId) {
            this.accessKeyId = accessKeyId;
            return this;
        }

        /**
         * <p>The ID of the assumed user.</p>
         * 
         * <strong>example:</strong>
         * <p>123456***</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The temporary security token.</p>
         * 
         * <strong>example:</strong>
         * <p>CAISggJ1q6Ft5B2yf***************aAaDf+bmceH2MNtNe9XtmTXJytadQ2T0RT8uOA+4kSypOPxSHjdjmnQjbdA/Q9MyNtTErQ/m45RNsg==</p>
         */
        public Builder securityToken(String securityToken) {
            this.securityToken = securityToken;
            return this;
        }

        /**
         * <p>The identity type of the assumed user.</p>
         * 
         * <strong>example:</strong>
         * <p>C</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public AssumeUserInfo build() {
            return new AssumeUserInfo(this);
        } 

    } 

}
