// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link GetGlobalConfigRequest} extends {@link RequestModel}
 *
 * <p>GetGlobalConfigRequest</p>
 */
public class GetGlobalConfigRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GlobalConfigName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String globalConfigName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RoleFor")
    private String roleFor;

    private GetGlobalConfigRequest(Builder builder) {
        super(builder);
        this.globalConfigName = builder.globalConfigName;
        this.lang = builder.lang;
        this.regionId = builder.regionId;
        this.roleFor = builder.roleFor;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGlobalConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return globalConfigName
     */
    public String getGlobalConfigName() {
        return this.globalConfigName;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return roleFor
     */
    public String getRoleFor() {
        return this.roleFor;
    }

    public static final class Builder extends Request.Builder<GetGlobalConfigRequest, Builder> {
        private String globalConfigName; 
        private String lang; 
        private String regionId; 
        private String roleFor; 

        private Builder() {
            super();
        } 

        private Builder(GetGlobalConfigRequest request) {
            super(request);
            this.globalConfigName = request.globalConfigName;
            this.lang = request.lang;
            this.regionId = request.regionId;
            this.roleFor = request.roleFor;
        } 

        /**
         * <p>The name of the global configuration item. For example, observability_config indicates the observability configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>observability_config</p>
         */
        public Builder globalConfigName(String globalConfigName) {
            this.putBodyParameter("GlobalConfigName", globalConfigName);
            this.globalConfigName = globalConfigName;
            return this;
        }

        /**
         * <p>The language of the returned message. Set this parameter to zh for Chinese or en for English. Explicitly specify this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putBodyParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The region where the data management center of Cloud Threat Detection and Response (CTDR) is located. Set this parameter to cn-hangzhou for the Chinese mainland or ap-southeast-1 for regions outside the Chinese mainland.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The UID of the member accounts specified when the administrator switches to the member accounts perspective.</p>
         * 
         * <strong>example:</strong>
         * <p>113091674488****</p>
         */
        public Builder roleFor(String roleFor) {
            this.putBodyParameter("RoleFor", roleFor);
            this.roleFor = roleFor;
            return this;
        }

        @Override
        public GetGlobalConfigRequest build() {
            return new GetGlobalConfigRequest(this);
        } 

    } 

}
