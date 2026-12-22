// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20211001.models;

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
 * {@link ModifyDefenseResourceXffRequest} extends {@link RequestModel}
 *
 * <p>ModifyDefenseResourceXffRequest</p>
 */
public class ModifyDefenseResourceXffRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcwCookieStatus")
    private Integer acwCookieStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcwSecureStatus")
    private Integer acwSecureStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AcwV3SecureStatus")
    private Integer acwV3SecureStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CookieConfig")
    private CookieConfig cookieConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomHeaders")
    private java.util.List<String> customHeaders;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Resource")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceManagerResourceGroupId")
    private String resourceManagerResourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResponseHeaders")
    private java.util.List<ResponseHeaders> responseHeaders;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("XffStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer xffStatus;

    private ModifyDefenseResourceXffRequest(Builder builder) {
        super(builder);
        this.acwCookieStatus = builder.acwCookieStatus;
        this.acwSecureStatus = builder.acwSecureStatus;
        this.acwV3SecureStatus = builder.acwV3SecureStatus;
        this.cookieConfig = builder.cookieConfig;
        this.customHeaders = builder.customHeaders;
        this.description = builder.description;
        this.instanceId = builder.instanceId;
        this.regionId = builder.regionId;
        this.resource = builder.resource;
        this.resourceManagerResourceGroupId = builder.resourceManagerResourceGroupId;
        this.responseHeaders = builder.responseHeaders;
        this.xffStatus = builder.xffStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyDefenseResourceXffRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return acwCookieStatus
     */
    public Integer getAcwCookieStatus() {
        return this.acwCookieStatus;
    }

    /**
     * @return acwSecureStatus
     */
    public Integer getAcwSecureStatus() {
        return this.acwSecureStatus;
    }

    /**
     * @return acwV3SecureStatus
     */
    public Integer getAcwV3SecureStatus() {
        return this.acwV3SecureStatus;
    }

    /**
     * @return cookieConfig
     */
    public CookieConfig getCookieConfig() {
        return this.cookieConfig;
    }

    /**
     * @return customHeaders
     */
    public java.util.List<String> getCustomHeaders() {
        return this.customHeaders;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resource
     */
    public String getResource() {
        return this.resource;
    }

    /**
     * @return resourceManagerResourceGroupId
     */
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    /**
     * @return responseHeaders
     */
    public java.util.List<ResponseHeaders> getResponseHeaders() {
        return this.responseHeaders;
    }

    /**
     * @return xffStatus
     */
    public Integer getXffStatus() {
        return this.xffStatus;
    }

    public static final class Builder extends Request.Builder<ModifyDefenseResourceXffRequest, Builder> {
        private Integer acwCookieStatus; 
        private Integer acwSecureStatus; 
        private Integer acwV3SecureStatus; 
        private CookieConfig cookieConfig; 
        private java.util.List<String> customHeaders; 
        private String description; 
        private String instanceId; 
        private String regionId; 
        private String resource; 
        private String resourceManagerResourceGroupId; 
        private java.util.List<ResponseHeaders> responseHeaders; 
        private Integer xffStatus; 

        private Builder() {
            super();
        } 

        private Builder(ModifyDefenseResourceXffRequest request) {
            super(request);
            this.acwCookieStatus = request.acwCookieStatus;
            this.acwSecureStatus = request.acwSecureStatus;
            this.acwV3SecureStatus = request.acwV3SecureStatus;
            this.cookieConfig = request.cookieConfig;
            this.customHeaders = request.customHeaders;
            this.description = request.description;
            this.instanceId = request.instanceId;
            this.regionId = request.regionId;
            this.resource = request.resource;
            this.resourceManagerResourceGroupId = request.resourceManagerResourceGroupId;
            this.responseHeaders = request.responseHeaders;
            this.xffStatus = request.xffStatus;
        } 

        /**
         * <p>The status of the tracking cookie switch. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: Disabled.</p>
         * </li>
         * <li><p><strong>1</strong> (default): Enabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder acwCookieStatus(Integer acwCookieStatus) {
            this.putQueryParameter("AcwCookieStatus", acwCookieStatus);
            this.acwCookieStatus = acwCookieStatus;
            return this;
        }

        /**
         * <p>The status of the Secure attribute for the tracking cookie. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong> (default): Disabled.</p>
         * </li>
         * <li><p><strong>1</strong>: Enabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder acwSecureStatus(Integer acwSecureStatus) {
            this.putQueryParameter("AcwSecureStatus", acwSecureStatus);
            this.acwSecureStatus = acwSecureStatus;
            return this;
        }

        /**
         * <p>The status of the Secure attribute for the slider cookie. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong> (default): Disabled.</p>
         * </li>
         * <li><p><strong>1</strong>: Enabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder acwV3SecureStatus(Integer acwV3SecureStatus) {
            this.putQueryParameter("AcwV3SecureStatus", acwV3SecureStatus);
            this.acwV3SecureStatus = acwV3SecureStatus;
            return this;
        }

        /**
         * <p>The aggregated configuration of cookie attributes.</p>
         */
        public Builder cookieConfig(CookieConfig cookieConfig) {
            String cookieConfigShrink = shrink(cookieConfig, "CookieConfig", "json");
            this.putQueryParameter("CookieConfig", cookieConfigShrink);
            this.cookieConfig = cookieConfig;
            return this;
        }

        /**
         * <p>The list of specified header fields.</p>
         * <blockquote>
         * <p>The first IP address in the specified header field is used as the source IP address of the client to prevent X-Forwarded-For (XFF) spoofing. If multiple headers are specified, the system attempts to obtain the source IP address in sequence. If the first header does not contain an IP address, the system checks the second header, and so on. If no IP address is found in any of the specified headers, the first IP address in the X-Forwarded-For header is used.</p>
         * </blockquote>
         */
        public Builder customHeaders(java.util.List<String> customHeaders) {
            this.putQueryParameter("CustomHeaders", customHeaders);
            this.customHeaders = customHeaders;
            return this;
        }

        /**
         * <p>The description of the protected object. The description can be up to 128 characters in length and can contain Chinese characters, English letters, digits, half-width spaces, underscores (_), colons (:), periods (.), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>test: Web_01.-</p>
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>Instance ID of the WAF instance.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query instance ID of the WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf_v2_public_cn-wwo****ek07</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The region where the WAF instance resides. Valid values:</p>
         * <ul>
         * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
         * </li>
         * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The name of the protected object.</p>
         * <blockquote>
         * <p>The protected object must be added to WAF. You can call the <a href="https://help.aliyun.com/document_detail/461612.html">DescribeDefenseResources</a> operation to query the name of the protected object.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>alb-4pxu81fgagx3h6y****-alb</p>
         */
        public Builder resource(String resource) {
            this.putQueryParameter("Resource", resource);
            this.resource = resource;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm2ki****miwq</p>
         */
        public Builder resourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
            this.putQueryParameter("ResourceManagerResourceGroupId", resourceManagerResourceGroupId);
            this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
            return this;
        }

        /**
         * <p>The response header parameters.</p>
         */
        public Builder responseHeaders(java.util.List<ResponseHeaders> responseHeaders) {
            this.putQueryParameter("ResponseHeaders", responseHeaders);
            this.responseHeaders = responseHeaders;
            return this;
        }

        /**
         * <p>Specifies whether a Layer 7 proxy, such as Anti-DDoS or CDN, is enabled before WAF. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong> (default): The proxy is disabled.</p>
         * </li>
         * <li><p><strong>1</strong>: The proxy is enabled.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder xffStatus(Integer xffStatus) {
            this.putQueryParameter("XffStatus", xffStatus);
            this.xffStatus = xffStatus;
            return this;
        }

        @Override
        public ModifyDefenseResourceXffRequest build() {
            return new ModifyDefenseResourceXffRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyDefenseResourceXffRequest} extends {@link TeaModel}
     *
     * <p>ModifyDefenseResourceXffRequest</p>
     */
    public static class CookieConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AcwScV3SameSite")
        private String acwScV3SameSite;

        @com.aliyun.core.annotation.NameInMap("AcwTcSameSite")
        private String acwTcSameSite;

        private CookieConfig(Builder builder) {
            this.acwScV3SameSite = builder.acwScV3SameSite;
            this.acwTcSameSite = builder.acwTcSameSite;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CookieConfig create() {
            return builder().build();
        }

        /**
         * @return acwScV3SameSite
         */
        public String getAcwScV3SameSite() {
            return this.acwScV3SameSite;
        }

        /**
         * @return acwTcSameSite
         */
        public String getAcwTcSameSite() {
            return this.acwTcSameSite;
        }

        public static final class Builder {
            private String acwScV3SameSite; 
            private String acwTcSameSite; 

            private Builder() {
            } 

            private Builder(CookieConfig model) {
                this.acwScV3SameSite = model.acwScV3SameSite;
                this.acwTcSameSite = model.acwTcSameSite;
            } 

            /**
             * <p>The SameSite policy of the slider cookie. Valid values:</p>
             * <ul>
             * <li><p><strong>None</strong>: None.</p>
             * </li>
             * <li><p><strong>Lax</strong>: Lax.</p>
             * </li>
             * <li><p><strong>Strict</strong>: Strict.</p>
             * </li>
             * </ul>
             * <blockquote>
             * <p>An empty string indicates that the SameSite attribute is not configured.<br>If the SameSite policy is set to None, the Secure attribute must be enabled for the cookie.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>None</p>
             */
            public Builder acwScV3SameSite(String acwScV3SameSite) {
                this.acwScV3SameSite = acwScV3SameSite;
                return this;
            }

            /**
             * <p>The SameSite policy of the tracking cookie. Valid values:</p>
             * <ul>
             * <li><p><strong>None</strong>: None.</p>
             * </li>
             * <li><p><strong>Lax</strong>: Lax.</p>
             * </li>
             * <li><p><strong>Strict</strong>: Strict.</p>
             * </li>
             * </ul>
             * <blockquote>
             * <p>An empty string indicates that the SameSite attribute is not configured.<br>If the SameSite policy is set to None, the Secure attribute must be enabled for the cookie.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>Lax</p>
             */
            public Builder acwTcSameSite(String acwTcSameSite) {
                this.acwTcSameSite = acwTcSameSite;
                return this;
            }

            public CookieConfig build() {
                return new CookieConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModifyDefenseResourceXffRequest} extends {@link TeaModel}
     *
     * <p>ModifyDefenseResourceXffRequest</p>
     */
    public static class ResponseHeaders extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        @com.aliyun.core.annotation.Validation(maxLength = 50)
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        @com.aliyun.core.annotation.Validation(maxLength = 50)
        private String value;

        private ResponseHeaders(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResponseHeaders create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(ResponseHeaders model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The key of the specified custom response header.</p>
             * 
             * <strong>example:</strong>
             * <p>Header-Key</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the specified custom response header.</p>
             * 
             * <strong>example:</strong>
             * <p>Header-Value</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public ResponseHeaders build() {
                return new ResponseHeaders(this);
            } 

        } 

    }
}
