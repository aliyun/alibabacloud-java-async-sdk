// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rds20140815.models;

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
 * {@link ModifySQLCatalogProfileRequest} extends {@link RequestModel}
 *
 * <p>ModifySQLCatalogProfileRequest</p>
 */
public class ModifySQLCatalogProfileRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBInstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBInstanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedProfileVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long expectedProfileVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ManualProfile")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> manualProfile;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Tags")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> tags;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateId;

    private ModifySQLCatalogProfileRequest(Builder builder) {
        super(builder);
        this.DBInstanceId = builder.DBInstanceId;
        this.expectedProfileVersion = builder.expectedProfileVersion;
        this.manualProfile = builder.manualProfile;
        this.regionId = builder.regionId;
        this.tags = builder.tags;
        this.templateId = builder.templateId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifySQLCatalogProfileRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBInstanceId
     */
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    /**
     * @return expectedProfileVersion
     */
    public Long getExpectedProfileVersion() {
        return this.expectedProfileVersion;
    }

    /**
     * @return manualProfile
     */
    public java.util.Map<String, ?> getManualProfile() {
        return this.manualProfile;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return tags
     */
    public java.util.List<String> getTags() {
        return this.tags;
    }

    /**
     * @return templateId
     */
    public String getTemplateId() {
        return this.templateId;
    }

    public static final class Builder extends Request.Builder<ModifySQLCatalogProfileRequest, Builder> {
        private String DBInstanceId; 
        private Long expectedProfileVersion; 
        private java.util.Map<String, ?> manualProfile; 
        private String regionId; 
        private java.util.List<String> tags; 
        private String templateId; 

        private Builder() {
            super();
        } 

        private Builder(ModifySQLCatalogProfileRequest request) {
            super(request);
            this.DBInstanceId = request.DBInstanceId;
            this.expectedProfileVersion = request.expectedProfileVersion;
            this.manualProfile = request.manualProfile;
            this.regionId = request.regionId;
            this.tags = request.tags;
            this.templateId = request.templateId;
        } 

        /**
         * <p>The RDS instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example</p>
         */
        public Builder DBInstanceId(String DBInstanceId) {
            this.putQueryParameter("DBInstanceId", DBInstanceId);
            this.DBInstanceId = DBInstanceId;
            return this;
        }

        /**
         * <p>The profile version that was read, which is used for concurrent update checks.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder expectedProfileVersion(Long expectedProfileVersion) {
            this.putQueryParameter("ExpectedProfileVersion", expectedProfileVersion);
            this.expectedProfileVersion = expectedProfileVersion;
            return this;
        }

        /**
         * <p>The manually confirmed or revised profile fields. Pass an empty object to clear the manual profile.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        public Builder manualProfile(java.util.Map<String, ?> manualProfile) {
            String manualProfileShrink = shrink(manualProfile, "ManualProfile", "json");
            this.putQueryParameter("ManualProfile", manualProfileShrink);
            this.manualProfile = manualProfile;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The tags of the template. A maximum of 20 tags are allowed. Pass an empty array to clear the tags.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;example&quot;]</p>
         */
        public Builder tags(java.util.List<String> tags) {
            String tagsShrink = shrink(tags, "Tags", "json");
            this.putQueryParameter("Tags", tagsShrink);
            this.tags = tags;
            return this;
        }

        /**
         * <p>The ID of the SQL template.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>t2_aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        public Builder templateId(String templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        @Override
        public ModifySQLCatalogProfileRequest build() {
            return new ModifySQLCatalogProfileRequest(this);
        } 

    } 

}
