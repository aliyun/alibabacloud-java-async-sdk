// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link ConfigSetCreateRequest} extends {@link RequestModel}
 *
 * <p>ConfigSetCreateRequest</p>
 */
public class ConfigSetCreateRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IpPoolId")
    private String ipPoolId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsPublicChannelBackoff")
    private Boolean isPublicChannelBackoff;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ValidationOption")
    private ValidationOption validationOption;

    private ConfigSetCreateRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.description = builder.description;
        this.ipPoolId = builder.ipPoolId;
        this.isPublicChannelBackoff = builder.isPublicChannelBackoff;
        this.name = builder.name;
        this.validationOption = builder.validationOption;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ConfigSetCreateRequest create() {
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
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return ipPoolId
     */
    public String getIpPoolId() {
        return this.ipPoolId;
    }

    /**
     * @return isPublicChannelBackoff
     */
    public Boolean getIsPublicChannelBackoff() {
        return this.isPublicChannelBackoff;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return validationOption
     */
    public ValidationOption getValidationOption() {
        return this.validationOption;
    }

    public static final class Builder extends Request.Builder<ConfigSetCreateRequest, Builder> {
        private String regionId; 
        private String description; 
        private String ipPoolId; 
        private Boolean isPublicChannelBackoff; 
        private String name; 
        private ValidationOption validationOption; 

        private Builder() {
            super();
        } 

        private Builder(ConfigSetCreateRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.description = request.description;
            this.ipPoolId = request.ipPoolId;
            this.isPublicChannelBackoff = request.isPublicChannelBackoff;
            this.name = request.name;
            this.validationOption = request.validationOption;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The description of the configuration set. The description can be up to 50 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a sample configuration set</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The ID of the associated IP pool. This parameter is optional.</p>
         * 
         * <strong>example:</strong>
         * <p>55xxxcff-ff22-4c00-854b-899xxxxxxe3a</p>
         */
        public Builder ipPoolId(String ipPoolId) {
            this.putQueryParameter("IpPoolId", ipPoolId);
            this.ipPoolId = ipPoolId;
            return this;
        }

        /**
         * <p>Specifies whether to fall back to the public channel when an issue occurs with the associated dedicated IP pool.</p>
         * <ul>
         * <li>true: Falls back to the public channel. During each delivery attempt, the system excludes dedicated IPs that are throttled or blacklisted by the target mailbox provider and prioritizes other available IPs in the pool. If all IPs in the pool are throttled or blacklisted by the mailbox provider, the system automatically uses the public channel to ensure the delivery success rate. The system automatically resumes using dedicated IPs after the throttling or blacklisting is lifted.</li>
         * <li>false: Does not fall back to the public channel. The system uses only the associated dedicated IP pool. If IPs in the pool are throttled or blacklisted, the system continues to use them, which may cause delivery failures or delays but ensures that the sender IP is always your dedicated IP.</li>
         * </ul>
         */
        public Builder isPublicChannelBackoff(Boolean isPublicChannelBackoff) {
            this.putQueryParameter("IsPublicChannelBackoff", isPublicChannelBackoff);
            this.isPublicChannelBackoff = isPublicChannelBackoff;
            return this;
        }

        /**
         * <p>The name of the configuration set. This parameter is required. The name can be up to 50 characters in length and must be unique.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-config</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The options for the email address validation feature.</p>
         */
        public Builder validationOption(ValidationOption validationOption) {
            String validationOptionShrink = shrink(validationOption, "ValidationOption", "json");
            this.putQueryParameter("ValidationOption", validationOptionShrink);
            this.validationOption = validationOption;
            return this;
        }

        @Override
        public ConfigSetCreateRequest build() {
            return new ConfigSetCreateRequest(this);
        } 

    } 

    /**
     * 
     * {@link ConfigSetCreateRequest} extends {@link TeaModel}
     *
     * <p>ConfigSetCreateRequest</p>
     */
    public static class ValidationOption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("ForbiddenStatusList")
        private java.util.List<String> forbiddenStatusList;

        @com.aliyun.core.annotation.NameInMap("ForbiddenSubStatusList")
        private java.util.List<String> forbiddenSubStatusList;

        private ValidationOption(Builder builder) {
            this.enabled = builder.enabled;
            this.forbiddenStatusList = builder.forbiddenStatusList;
            this.forbiddenSubStatusList = builder.forbiddenSubStatusList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ValidationOption create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return forbiddenStatusList
         */
        public java.util.List<String> getForbiddenStatusList() {
            return this.forbiddenStatusList;
        }

        /**
         * @return forbiddenSubStatusList
         */
        public java.util.List<String> getForbiddenSubStatusList() {
            return this.forbiddenSubStatusList;
        }

        public static final class Builder {
            private Boolean enabled; 
            private java.util.List<String> forbiddenStatusList; 
            private java.util.List<String> forbiddenSubStatusList; 

            private Builder() {
            } 

            private Builder(ValidationOption model) {
                this.enabled = model.enabled;
                this.forbiddenStatusList = model.forbiddenStatusList;
                this.forbiddenSubStatusList = model.forbiddenSubStatusList;
            } 

            /**
             * <p>Specifies whether to enable the email address validation feature.</p>
             * <ul>
             * <li>true: Enables the feature. This is equivalent to the BASIC_ONLY mode of the ValidateEmail operation.</li>
             * <li>false: Disables the feature.</li>
             * </ul>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The list of primary validation statuses for recipient addresses to block. The system pre-validates recipient addresses before sending emails. Emails with a primary validation status in this list are rejected.</p>
             */
            public Builder forbiddenStatusList(java.util.List<String> forbiddenStatusList) {
                this.forbiddenStatusList = forbiddenStatusList;
                return this;
            }

            /**
             * <p>The list of sub-validation statuses for recipient addresses to block. This list provides finer-grained blocking control than the primary status list. It takes effect as a union with ForbiddenStatusList. An email is blocked if its status matches any value in either list.</p>
             */
            public Builder forbiddenSubStatusList(java.util.List<String> forbiddenSubStatusList) {
                this.forbiddenSubStatusList = forbiddenSubStatusList;
                return this;
            }

            public ValidationOption build() {
                return new ValidationOption(this);
            } 

        } 

    }
}
