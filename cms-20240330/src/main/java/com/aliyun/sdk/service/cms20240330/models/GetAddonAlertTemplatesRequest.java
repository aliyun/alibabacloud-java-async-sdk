// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link GetAddonAlertTemplatesRequest} extends {@link RequestModel}
 *
 * <p>GetAddonAlertTemplatesRequest</p>
 */
public class GetAddonAlertTemplatesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("addonName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String addonName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("addonVersion")
    private String addonVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("aliyunLang")
    private String aliyunLang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("environmentType")
    private String environmentType;

    private GetAddonAlertTemplatesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.addonName = builder.addonName;
        this.addonVersion = builder.addonVersion;
        this.aliyunLang = builder.aliyunLang;
        this.environmentType = builder.environmentType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAddonAlertTemplatesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return addonName
     */
    public String getAddonName() {
        return this.addonName;
    }

    /**
     * @return addonVersion
     */
    public String getAddonVersion() {
        return this.addonVersion;
    }

    /**
     * @return aliyunLang
     */
    public String getAliyunLang() {
        return this.aliyunLang;
    }

    /**
     * @return environmentType
     */
    public String getEnvironmentType() {
        return this.environmentType;
    }

    public static final class Builder extends Request.Builder<GetAddonAlertTemplatesRequest, Builder> {
        private String regionId; 
        private String addonName; 
        private String addonVersion; 
        private String aliyunLang; 
        private String environmentType; 

        private Builder() {
            super();
        } 

        private Builder(GetAddonAlertTemplatesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.addonName = request.addonName;
            this.addonVersion = request.addonVersion;
            this.aliyunLang = request.aliyunLang;
            this.environmentType = request.environmentType;
        } 

        /**
         * regionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The name of the add-on.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud-rds</p>
         */
        public Builder addonName(String addonName) {
            this.putPathParameter("addonName", addonName);
            this.addonName = addonName;
            return this;
        }

        /**
         * <p>The version of the add-on.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.29</p>
         */
        public Builder addonVersion(String addonVersion) {
            this.putQueryParameter("addonVersion", addonVersion);
            this.addonVersion = addonVersion;
            return this;
        }

        /**
         * <p>The language. Default value: zh. Valid values: zh, en.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder aliyunLang(String aliyunLang) {
            this.putQueryParameter("aliyunLang", aliyunLang);
            this.aliyunLang = aliyunLang;
            return this;
        }

        /**
         * <p>The environment.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud</p>
         */
        public Builder environmentType(String environmentType) {
            this.putQueryParameter("environmentType", environmentType);
            this.environmentType = environmentType;
            return this;
        }

        @Override
        public GetAddonAlertTemplatesRequest build() {
            return new GetAddonAlertTemplatesRequest(this);
        } 

    } 

}
