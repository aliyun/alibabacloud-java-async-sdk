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
 * {@link UpdatePrivateAccessApplicationRequest} extends {@link RequestModel}
 *
 * <p>UpdatePrivateAccessApplicationRequest</p>
 */
public class UpdatePrivateAccessApplicationRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AddressGroups")
    private java.util.List<AddressGroup> addressGroups;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Addresses")
    private java.util.List<String> addresses;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ApplicationId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String applicationId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ConfigMode")
    private String configMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("HealthCheckConfig")
    private HealthCheckConfig healthCheckConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("HealthCheckMode")
    private String healthCheckMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("L7Config")
    private PAL7Config l7Config;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("L7ProxyDomainAutomaticPrefix")
    private String l7ProxyDomainAutomaticPrefix;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("L7ProxyDomainCustom")
    private String l7ProxyDomainCustom;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("L7ProxyDomainPrivate")
    @Deprecated
    private String l7ProxyDomainPrivate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ModifyType")
    private String modifyType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PortRanges")
    private java.util.List<PortRanges> portRanges;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PortalDisplay")
    private PortalDisplay portalDisplay;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Protocol")
    private String protocol;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TagIds")
    private java.util.List<String> tagIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UnauthorizedAccessConfig")
    private PAApplicationUnauthorizedAccessConfig unauthorizedAccessConfig;

    private UpdatePrivateAccessApplicationRequest(Builder builder) {
        super(builder);
        this.addressGroups = builder.addressGroups;
        this.addresses = builder.addresses;
        this.applicationId = builder.applicationId;
        this.configMode = builder.configMode;
        this.description = builder.description;
        this.healthCheckConfig = builder.healthCheckConfig;
        this.healthCheckMode = builder.healthCheckMode;
        this.l7Config = builder.l7Config;
        this.l7ProxyDomainAutomaticPrefix = builder.l7ProxyDomainAutomaticPrefix;
        this.l7ProxyDomainCustom = builder.l7ProxyDomainCustom;
        this.l7ProxyDomainPrivate = builder.l7ProxyDomainPrivate;
        this.modifyType = builder.modifyType;
        this.name = builder.name;
        this.portRanges = builder.portRanges;
        this.portalDisplay = builder.portalDisplay;
        this.protocol = builder.protocol;
        this.status = builder.status;
        this.tagIds = builder.tagIds;
        this.unauthorizedAccessConfig = builder.unauthorizedAccessConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdatePrivateAccessApplicationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addressGroups
     */
    public java.util.List<AddressGroup> getAddressGroups() {
        return this.addressGroups;
    }

    /**
     * @return addresses
     */
    public java.util.List<String> getAddresses() {
        return this.addresses;
    }

    /**
     * @return applicationId
     */
    public String getApplicationId() {
        return this.applicationId;
    }

    /**
     * @return configMode
     */
    public String getConfigMode() {
        return this.configMode;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return healthCheckConfig
     */
    public HealthCheckConfig getHealthCheckConfig() {
        return this.healthCheckConfig;
    }

    /**
     * @return healthCheckMode
     */
    public String getHealthCheckMode() {
        return this.healthCheckMode;
    }

    /**
     * @return l7Config
     */
    public PAL7Config getL7Config() {
        return this.l7Config;
    }

    /**
     * @return l7ProxyDomainAutomaticPrefix
     */
    public String getL7ProxyDomainAutomaticPrefix() {
        return this.l7ProxyDomainAutomaticPrefix;
    }

    /**
     * @return l7ProxyDomainCustom
     */
    public String getL7ProxyDomainCustom() {
        return this.l7ProxyDomainCustom;
    }

    /**
     * @return l7ProxyDomainPrivate
     */
    public String getL7ProxyDomainPrivate() {
        return this.l7ProxyDomainPrivate;
    }

    /**
     * @return modifyType
     */
    public String getModifyType() {
        return this.modifyType;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return portRanges
     */
    public java.util.List<PortRanges> getPortRanges() {
        return this.portRanges;
    }

    /**
     * @return portalDisplay
     */
    public PortalDisplay getPortalDisplay() {
        return this.portalDisplay;
    }

    /**
     * @return protocol
     */
    public String getProtocol() {
        return this.protocol;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tagIds
     */
    public java.util.List<String> getTagIds() {
        return this.tagIds;
    }

    /**
     * @return unauthorizedAccessConfig
     */
    public PAApplicationUnauthorizedAccessConfig getUnauthorizedAccessConfig() {
        return this.unauthorizedAccessConfig;
    }

    public static final class Builder extends Request.Builder<UpdatePrivateAccessApplicationRequest, Builder> {
        private java.util.List<AddressGroup> addressGroups; 
        private java.util.List<String> addresses; 
        private String applicationId; 
        private String configMode; 
        private String description; 
        private HealthCheckConfig healthCheckConfig; 
        private String healthCheckMode; 
        private PAL7Config l7Config; 
        private String l7ProxyDomainAutomaticPrefix; 
        private String l7ProxyDomainCustom; 
        private String l7ProxyDomainPrivate; 
        private String modifyType; 
        private String name; 
        private java.util.List<PortRanges> portRanges; 
        private PortalDisplay portalDisplay; 
        private String protocol; 
        private String status; 
        private java.util.List<String> tagIds; 
        private PAApplicationUnauthorizedAccessConfig unauthorizedAccessConfig; 

        private Builder() {
            super();
        } 

        private Builder(UpdatePrivateAccessApplicationRequest request) {
            super(request);
            this.addressGroups = request.addressGroups;
            this.addresses = request.addresses;
            this.applicationId = request.applicationId;
            this.configMode = request.configMode;
            this.description = request.description;
            this.healthCheckConfig = request.healthCheckConfig;
            this.healthCheckMode = request.healthCheckMode;
            this.l7Config = request.l7Config;
            this.l7ProxyDomainAutomaticPrefix = request.l7ProxyDomainAutomaticPrefix;
            this.l7ProxyDomainCustom = request.l7ProxyDomainCustom;
            this.l7ProxyDomainPrivate = request.l7ProxyDomainPrivate;
            this.modifyType = request.modifyType;
            this.name = request.name;
            this.portRanges = request.portRanges;
            this.portalDisplay = request.portalDisplay;
            this.protocol = request.protocol;
            this.status = request.status;
            this.tagIds = request.tagIds;
            this.unauthorizedAccessConfig = request.unauthorizedAccessConfig;
        } 

        /**
         * <p>The application address groups. You can specify this parameter when ConfigMode is set to Precise. You cannot specify this parameter when ConfigMode is an empty string.</p>
         */
        public Builder addressGroups(java.util.List<AddressGroup> addressGroups) {
            this.putBodyParameter("AddressGroups", addressGroups);
            this.addressGroups = addressGroups;
            return this;
        }

        /**
         * <p>The addresses of the private access application. You can specify up to 1,000 addresses.</p>
         */
        public Builder addresses(java.util.List<String> addresses) {
            this.putBodyParameter("Addresses", addresses);
            this.addresses = addresses;
            return this;
        }

        /**
         * <p>The ID of the private access application. Valid values:</p>
         * <ul>
         * <li><a href="~~ListPrivateAccessApplications~~">ListPrivateAccessApplications</a>: Queries private access applications.</li>
         * <li><a href="~~CreatePrivateAccessApplication~~">CreatePrivateAccessApplication</a>: Creates a private access application.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pa-application-e12860ef6c48****</p>
         */
        public Builder applicationId(String applicationId) {
            this.putBodyParameter("ApplicationId", applicationId);
            this.applicationId = applicationId;
            return this;
        }

        /**
         * <p>The configuration mode. Valid values:</p>
         * <ul>
         * <li>Empty string: the default mode.</li>
         * <li>Precise: the precise mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Precise</p>
         */
        public Builder configMode(String configMode) {
            this.putBodyParameter("ConfigMode", configMode);
            this.configMode = configMode;
            return this;
        }

        /**
         * <p>The description of the private access application. The description must be 1 to 128 characters in length, and can contain Chinese characters, uppercase and lowercase letters, digits, periods (.), underscores (_), hyphens (-), and spaces.</p>
         * 
         * <strong>example:</strong>
         * <p>This is a private access application</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The health check configuration. This parameter is valid only when HealthCheckMode is set to Continuous. You cannot specify this parameter when HealthCheckMode is set to OnAccess.</p>
         */
        public Builder healthCheckConfig(HealthCheckConfig healthCheckConfig) {
            String healthCheckConfigShrink = shrink(healthCheckConfig, "HealthCheckConfig", "json");
            this.putBodyParameter("HealthCheckConfig", healthCheckConfigShrink);
            this.healthCheckConfig = healthCheckConfig;
            return this;
        }

        /**
         * <p>The health check mode. Valid values:</p>
         * <ul>
         * <li>OnAccess: checks upon access without active probing.</li>
         * <li>Continuous: checks continuously and probes periodically based on the configurations in HealthCheckConfig.
         * If this parameter is not specified, the default value is OnAccess. When the application addresses include wildcard domain names or CIDR blocks, or when the number of application addresses exceeds 10, only OnAccess is supported.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OnAccess</p>
         */
        public Builder healthCheckMode(String healthCheckMode) {
            this.putBodyParameter("HealthCheckMode", healthCheckMode);
            this.healthCheckMode = healthCheckMode;
            return this;
        }

        /**
         * <p>The browser access mode parameter: the Layer 7 application configuration.</p>
         */
        public Builder l7Config(PAL7Config l7Config) {
            String l7ConfigShrink = shrink(l7Config, "L7Config", "json");
            this.putBodyParameter("L7Config", l7ConfigShrink);
            this.l7Config = l7Config;
            return this;
        }

        /**
         * <p>The browser access mode parameter: the prefix of the mapped proxy domain name. The prefix must be 3 to 20 characters in length, and can contain lowercase letters, digits, and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>app1-xxx</p>
         */
        public Builder l7ProxyDomainAutomaticPrefix(String l7ProxyDomainAutomaticPrefix) {
            this.putBodyParameter("L7ProxyDomainAutomaticPrefix", l7ProxyDomainAutomaticPrefix);
            this.l7ProxyDomainAutomaticPrefix = l7ProxyDomainAutomaticPrefix;
            return this;
        }

        /**
         * <p>The browser access mode parameter: the custom proxy domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>app1.example.com</p>
         */
        public Builder l7ProxyDomainCustom(String l7ProxyDomainCustom) {
            this.putBodyParameter("L7ProxyDomainCustom", l7ProxyDomainCustom);
            this.l7ProxyDomainCustom = l7ProxyDomainCustom;
            return this;
        }

        /**
         * <p>The browser access mode parameter: the private proxy domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>app1.example.com</p>
         */
        public Builder l7ProxyDomainPrivate(String l7ProxyDomainPrivate) {
            this.putBodyParameter("L7ProxyDomainPrivate", l7ProxyDomainPrivate);
            this.l7ProxyDomainPrivate = l7ProxyDomainPrivate;
            return this;
        }

        /**
         * <p>The modification type of the private access application. Valid values:</p>
         * <ul>
         * <li><strong>Cover</strong> (default): overwrites the original addresses, port ranges, and tag IDs with the values of the <strong>Addresses</strong>, <strong>PortRanges</strong>, and <strong>TagIds</strong> parameters.</li>
         * <li><strong>Append</strong>: appends the values of the <strong>Addresses</strong>, <strong>PortRanges</strong>, and <strong>TagIds</strong> parameters to the original addresses, port ranges, and tag IDs.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Cover</p>
         */
        public Builder modifyType(String modifyType) {
            this.putBodyParameter("ModifyType", modifyType);
            this.modifyType = modifyType;
            return this;
        }

        /**
         * <p>The name of the application.</p>
         * 
         * <strong>example:</strong>
         * <p>private_access_application_name</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The port ranges of the private access application. You can specify up to 65,535 port ranges. Multiple port ranges cannot be duplicate or overlap.</p>
         */
        public Builder portRanges(java.util.List<PortRanges> portRanges) {
            this.putBodyParameter("PortRanges", portRanges);
            this.portRanges = portRanges;
            return this;
        }

        /**
         * <p>The display tags of the application portal by client type. If Web is selected, the application must be configured with only one address and one port.</p>
         */
        public Builder portalDisplay(PortalDisplay portalDisplay) {
            String portalDisplayShrink = shrink(portalDisplay, "PortalDisplay", "json");
            this.putBodyParameter("PortalDisplay", portalDisplayShrink);
            this.portalDisplay = portalDisplay;
            return this;
        }

        /**
         * <p>The protocol of the private access application. Valid values:</p>
         * <ul>
         * <li><strong>All</strong>: all protocols.</li>
         * <li><strong>TCP</strong></li>
         * <li><strong>UDP</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>All</p>
         */
        public Builder protocol(String protocol) {
            this.putBodyParameter("Protocol", protocol);
            this.protocol = protocol;
            return this;
        }

        /**
         * <p>The status of the private access application. Valid values:</p>
         * <ul>
         * <li><strong>Enabled</strong>: enabled.</li>
         * <li><strong>Disabled</strong>: disabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        public Builder status(String status) {
            this.putBodyParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The IDs of the private access tags. You can associate up to six custom private access tags with a private access application.</p>
         */
        public Builder tagIds(java.util.List<String> tagIds) {
            this.putBodyParameter("TagIds", tagIds);
            this.tagIds = tagIds;
            return this;
        }

        /**
         * <p>The configuration for unauthorized application access requests.</p>
         */
        public Builder unauthorizedAccessConfig(PAApplicationUnauthorizedAccessConfig unauthorizedAccessConfig) {
            String unauthorizedAccessConfigShrink = shrink(unauthorizedAccessConfig, "UnauthorizedAccessConfig", "json");
            this.putBodyParameter("UnauthorizedAccessConfig", unauthorizedAccessConfigShrink);
            this.unauthorizedAccessConfig = unauthorizedAccessConfig;
            return this;
        }

        @Override
        public UpdatePrivateAccessApplicationRequest build() {
            return new UpdatePrivateAccessApplicationRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdatePrivateAccessApplicationRequest} extends {@link TeaModel}
     *
     * <p>UpdatePrivateAccessApplicationRequest</p>
     */
    public static class PortRanges extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Begin")
        @com.aliyun.core.annotation.Validation(maximum = 65535, minimum = 1)
        private Integer begin;

        @com.aliyun.core.annotation.NameInMap("End")
        @com.aliyun.core.annotation.Validation(maximum = 65535, minimum = 1)
        private Integer end;

        private PortRanges(Builder builder) {
            this.begin = builder.begin;
            this.end = builder.end;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PortRanges create() {
            return builder().build();
        }

        /**
         * @return begin
         */
        public Integer getBegin() {
            return this.begin;
        }

        /**
         * @return end
         */
        public Integer getEnd() {
            return this.end;
        }

        public static final class Builder {
            private Integer begin; 
            private Integer end; 

            private Builder() {
            } 

            private Builder(PortRanges model) {
                this.begin = model.begin;
                this.end = model.end;
            } 

            /**
             * <p>The start port. The value must be less than or equal to the end port.</p>
             * 
             * <strong>example:</strong>
             * <p>80</p>
             */
            public Builder begin(Integer begin) {
                this.begin = begin;
                return this;
            }

            /**
             * <p>The end port. The value must be greater than or equal to the start port.</p>
             * 
             * <strong>example:</strong>
             * <p>81</p>
             */
            public Builder end(Integer end) {
                this.end = end;
                return this;
            }

            public PortRanges build() {
                return new PortRanges(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdatePrivateAccessApplicationRequest} extends {@link TeaModel}
     *
     * <p>UpdatePrivateAccessApplicationRequest</p>
     */
    public static class PortalDisplay extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Client")
        private Boolean client;

        @com.aliyun.core.annotation.NameInMap("Mobile")
        private Boolean mobile;

        @com.aliyun.core.annotation.NameInMap("Web")
        private Boolean web;

        private PortalDisplay(Builder builder) {
            this.client = builder.client;
            this.mobile = builder.mobile;
            this.web = builder.web;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PortalDisplay create() {
            return builder().build();
        }

        /**
         * @return client
         */
        public Boolean getClient() {
            return this.client;
        }

        /**
         * @return mobile
         */
        public Boolean getMobile() {
            return this.mobile;
        }

        /**
         * @return web
         */
        public Boolean getWeb() {
            return this.web;
        }

        public static final class Builder {
            private Boolean client; 
            private Boolean mobile; 
            private Boolean web; 

            private Builder() {
            } 

            private Builder(PortalDisplay model) {
                this.client = model.client;
                this.mobile = model.mobile;
                this.web = model.web;
            } 

            /**
             * <p>Specifies whether to display the application on the desktop client portal.</p>
             */
            public Builder client(Boolean client) {
                this.client = client;
                return this;
            }

            /**
             * <p>Specifies whether to display the application on the mobile client portal.</p>
             */
            public Builder mobile(Boolean mobile) {
                this.mobile = mobile;
                return this;
            }

            /**
             * <p>Specifies whether to display the application on the web portal.</p>
             */
            public Builder web(Boolean web) {
                this.web = web;
                return this;
            }

            public PortalDisplay build() {
                return new PortalDisplay(this);
            } 

        } 

    }
}
