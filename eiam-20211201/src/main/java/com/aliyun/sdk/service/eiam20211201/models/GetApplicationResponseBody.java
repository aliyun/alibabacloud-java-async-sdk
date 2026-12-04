// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eiam20211201.models;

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
 * {@link GetApplicationResponseBody} extends {@link TeaModel}
 *
 * <p>GetApplicationResponseBody</p>
 */
public class GetApplicationResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Application")
    private Application application;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetApplicationResponseBody(Builder builder) {
        this.application = builder.application;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetApplicationResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return application
     */
    public Application getApplication() {
        return this.application;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Application application; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetApplicationResponseBody model) {
            this.application = model.application;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The application information.</p>
         */
        public Builder application(Application application) {
            this.application = application;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0441BD79-92F3-53AA-8657-F8CE4A2B912A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetApplicationResponseBody build() {
            return new GetApplicationResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetApplicationResponseBody} extends {@link TeaModel}
     *
     * <p>GetApplicationResponseBody</p>
     */
    public static class ApplicationOwner extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GroupIds")
        private java.util.List<String> groupIds;

        @com.aliyun.core.annotation.NameInMap("UserIds")
        private java.util.List<String> userIds;

        private ApplicationOwner(Builder builder) {
            this.groupIds = builder.groupIds;
            this.userIds = builder.userIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApplicationOwner create() {
            return builder().build();
        }

        /**
         * @return groupIds
         */
        public java.util.List<String> getGroupIds() {
            return this.groupIds;
        }

        /**
         * @return userIds
         */
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

        public static final class Builder {
            private java.util.List<String> groupIds; 
            private java.util.List<String> userIds; 

            private Builder() {
            } 

            private Builder(ApplicationOwner model) {
                this.groupIds = model.groupIds;
                this.userIds = model.userIds;
            } 

            /**
             * <p>The list of group scopes for synchronization authorization.</p>
             */
            public Builder groupIds(java.util.List<String> groupIds) {
                this.groupIds = groupIds;
                return this;
            }

            /**
             * <p>The list of user IDs.</p>
             */
            public Builder userIds(java.util.List<String> userIds) {
                this.userIds = userIds;
                return this;
            }

            public ApplicationOwner build() {
                return new ApplicationOwner(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetApplicationResponseBody} extends {@link TeaModel}
     *
     * <p>GetApplicationResponseBody</p>
     */
    public static class CustomFields extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FieldName")
        private String fieldName;

        @com.aliyun.core.annotation.NameInMap("FieldValue")
        private String fieldValue;

        private CustomFields(Builder builder) {
            this.fieldName = builder.fieldName;
            this.fieldValue = builder.fieldValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomFields create() {
            return builder().build();
        }

        /**
         * @return fieldName
         */
        public String getFieldName() {
            return this.fieldName;
        }

        /**
         * @return fieldValue
         */
        public String getFieldValue() {
            return this.fieldValue;
        }

        public static final class Builder {
            private String fieldName; 
            private String fieldValue; 

            private Builder() {
            } 

            private Builder(CustomFields model) {
                this.fieldName = model.fieldName;
                this.fieldValue = model.fieldValue;
            } 

            /**
             * <p>The identifier of the extended field for the application.</p>
             * 
             * <strong>example:</strong>
             * <p>agent_source_id</p>
             */
            public Builder fieldName(String fieldName) {
                this.fieldName = fieldName;
                return this;
            }

            /**
             * <p>The value of the extended field for the application. If FieldName is set to agentType, valid values are bailian, pai, dify, and volcano. If FieldName is set to agentExternalId, enter the relevant value.</p>
             * 
             * <strong>example:</strong>
             * <p>38899</p>
             */
            public Builder fieldValue(String fieldValue) {
                this.fieldValue = fieldValue;
                return this;
            }

            public CustomFields build() {
                return new CustomFields(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetApplicationResponseBody} extends {@link TeaModel}
     *
     * <p>GetApplicationResponseBody</p>
     */
    public static class Application extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApiInvokeStatus")
        private String apiInvokeStatus;

        @com.aliyun.core.annotation.NameInMap("ApplicationCreationType")
        private String applicationCreationType;

        @com.aliyun.core.annotation.NameInMap("ApplicationId")
        private String applicationId;

        @com.aliyun.core.annotation.NameInMap("ApplicationIdentityType")
        private String applicationIdentityType;

        @com.aliyun.core.annotation.NameInMap("ApplicationName")
        private String applicationName;

        @com.aliyun.core.annotation.NameInMap("ApplicationOwner")
        private ApplicationOwner applicationOwner;

        @com.aliyun.core.annotation.NameInMap("ApplicationSceneType")
        @com.aliyun.core.annotation.Validation(maxLength = 32)
        private String applicationSceneType;

        @com.aliyun.core.annotation.NameInMap("ApplicationSourceType")
        private String applicationSourceType;

        @com.aliyun.core.annotation.NameInMap("ApplicationTemplateId")
        private String applicationTemplateId;

        @com.aliyun.core.annotation.NameInMap("ApplicationVisibility")
        private java.util.List<String> applicationVisibility;

        @com.aliyun.core.annotation.NameInMap("AuthorizationType")
        private String authorizationType;

        @com.aliyun.core.annotation.NameInMap("ClientId")
        private String clientId;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("CustomFields")
        private java.util.List<CustomFields> customFields;

        @com.aliyun.core.annotation.NameInMap("CustomSubjectStatus")
        private String customSubjectStatus;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Features")
        private String features;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("LogoUrl")
        private String logoUrl;

        @com.aliyun.core.annotation.NameInMap("M2MClientStatus")
        private String m2MClientStatus;

        @com.aliyun.core.annotation.NameInMap("ManagedServiceCode")
        private String managedServiceCode;

        @com.aliyun.core.annotation.NameInMap("ResourceServerIdentifier")
        private String resourceServerIdentifier;

        @com.aliyun.core.annotation.NameInMap("ResourceServerSourceType")
        private String resourceServerSourceType;

        @com.aliyun.core.annotation.NameInMap("ResourceServerStatus")
        private String resourceServerStatus;

        @com.aliyun.core.annotation.NameInMap("ServiceManaged")
        private Boolean serviceManaged;

        @com.aliyun.core.annotation.NameInMap("SmartConfigCapabilities")
        private java.util.List<String> smartConfigCapabilities;

        @com.aliyun.core.annotation.NameInMap("SsoType")
        private String ssoType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private Long updateTime;

        private Application(Builder builder) {
            this.apiInvokeStatus = builder.apiInvokeStatus;
            this.applicationCreationType = builder.applicationCreationType;
            this.applicationId = builder.applicationId;
            this.applicationIdentityType = builder.applicationIdentityType;
            this.applicationName = builder.applicationName;
            this.applicationOwner = builder.applicationOwner;
            this.applicationSceneType = builder.applicationSceneType;
            this.applicationSourceType = builder.applicationSourceType;
            this.applicationTemplateId = builder.applicationTemplateId;
            this.applicationVisibility = builder.applicationVisibility;
            this.authorizationType = builder.authorizationType;
            this.clientId = builder.clientId;
            this.createTime = builder.createTime;
            this.customFields = builder.customFields;
            this.customSubjectStatus = builder.customSubjectStatus;
            this.description = builder.description;
            this.features = builder.features;
            this.instanceId = builder.instanceId;
            this.logoUrl = builder.logoUrl;
            this.m2MClientStatus = builder.m2MClientStatus;
            this.managedServiceCode = builder.managedServiceCode;
            this.resourceServerIdentifier = builder.resourceServerIdentifier;
            this.resourceServerSourceType = builder.resourceServerSourceType;
            this.resourceServerStatus = builder.resourceServerStatus;
            this.serviceManaged = builder.serviceManaged;
            this.smartConfigCapabilities = builder.smartConfigCapabilities;
            this.ssoType = builder.ssoType;
            this.status = builder.status;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Application create() {
            return builder().build();
        }

        /**
         * @return apiInvokeStatus
         */
        public String getApiInvokeStatus() {
            return this.apiInvokeStatus;
        }

        /**
         * @return applicationCreationType
         */
        public String getApplicationCreationType() {
            return this.applicationCreationType;
        }

        /**
         * @return applicationId
         */
        public String getApplicationId() {
            return this.applicationId;
        }

        /**
         * @return applicationIdentityType
         */
        public String getApplicationIdentityType() {
            return this.applicationIdentityType;
        }

        /**
         * @return applicationName
         */
        public String getApplicationName() {
            return this.applicationName;
        }

        /**
         * @return applicationOwner
         */
        public ApplicationOwner getApplicationOwner() {
            return this.applicationOwner;
        }

        /**
         * @return applicationSceneType
         */
        public String getApplicationSceneType() {
            return this.applicationSceneType;
        }

        /**
         * @return applicationSourceType
         */
        public String getApplicationSourceType() {
            return this.applicationSourceType;
        }

        /**
         * @return applicationTemplateId
         */
        public String getApplicationTemplateId() {
            return this.applicationTemplateId;
        }

        /**
         * @return applicationVisibility
         */
        public java.util.List<String> getApplicationVisibility() {
            return this.applicationVisibility;
        }

        /**
         * @return authorizationType
         */
        public String getAuthorizationType() {
            return this.authorizationType;
        }

        /**
         * @return clientId
         */
        public String getClientId() {
            return this.clientId;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return customFields
         */
        public java.util.List<CustomFields> getCustomFields() {
            return this.customFields;
        }

        /**
         * @return customSubjectStatus
         */
        public String getCustomSubjectStatus() {
            return this.customSubjectStatus;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return features
         */
        public String getFeatures() {
            return this.features;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return logoUrl
         */
        public String getLogoUrl() {
            return this.logoUrl;
        }

        /**
         * @return m2MClientStatus
         */
        public String getM2MClientStatus() {
            return this.m2MClientStatus;
        }

        /**
         * @return managedServiceCode
         */
        public String getManagedServiceCode() {
            return this.managedServiceCode;
        }

        /**
         * @return resourceServerIdentifier
         */
        public String getResourceServerIdentifier() {
            return this.resourceServerIdentifier;
        }

        /**
         * @return resourceServerSourceType
         */
        public String getResourceServerSourceType() {
            return this.resourceServerSourceType;
        }

        /**
         * @return resourceServerStatus
         */
        public String getResourceServerStatus() {
            return this.resourceServerStatus;
        }

        /**
         * @return serviceManaged
         */
        public Boolean getServiceManaged() {
            return this.serviceManaged;
        }

        /**
         * @return smartConfigCapabilities
         */
        public java.util.List<String> getSmartConfigCapabilities() {
            return this.smartConfigCapabilities;
        }

        /**
         * @return ssoType
         */
        public String getSsoType() {
            return this.ssoType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updateTime
         */
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String apiInvokeStatus; 
            private String applicationCreationType; 
            private String applicationId; 
            private String applicationIdentityType; 
            private String applicationName; 
            private ApplicationOwner applicationOwner; 
            private String applicationSceneType; 
            private String applicationSourceType; 
            private String applicationTemplateId; 
            private java.util.List<String> applicationVisibility; 
            private String authorizationType; 
            private String clientId; 
            private Long createTime; 
            private java.util.List<CustomFields> customFields; 
            private String customSubjectStatus; 
            private String description; 
            private String features; 
            private String instanceId; 
            private String logoUrl; 
            private String m2MClientStatus; 
            private String managedServiceCode; 
            private String resourceServerIdentifier; 
            private String resourceServerSourceType; 
            private String resourceServerStatus; 
            private Boolean serviceManaged; 
            private java.util.List<String> smartConfigCapabilities; 
            private String ssoType; 
            private String status; 
            private Long updateTime; 

            private Builder() {
            } 

            private Builder(Application model) {
                this.apiInvokeStatus = model.apiInvokeStatus;
                this.applicationCreationType = model.applicationCreationType;
                this.applicationId = model.applicationId;
                this.applicationIdentityType = model.applicationIdentityType;
                this.applicationName = model.applicationName;
                this.applicationOwner = model.applicationOwner;
                this.applicationSceneType = model.applicationSceneType;
                this.applicationSourceType = model.applicationSourceType;
                this.applicationTemplateId = model.applicationTemplateId;
                this.applicationVisibility = model.applicationVisibility;
                this.authorizationType = model.authorizationType;
                this.clientId = model.clientId;
                this.createTime = model.createTime;
                this.customFields = model.customFields;
                this.customSubjectStatus = model.customSubjectStatus;
                this.description = model.description;
                this.features = model.features;
                this.instanceId = model.instanceId;
                this.logoUrl = model.logoUrl;
                this.m2MClientStatus = model.m2MClientStatus;
                this.managedServiceCode = model.managedServiceCode;
                this.resourceServerIdentifier = model.resourceServerIdentifier;
                this.resourceServerSourceType = model.resourceServerSourceType;
                this.resourceServerStatus = model.resourceServerStatus;
                this.serviceManaged = model.serviceManaged;
                this.smartConfigCapabilities = model.smartConfigCapabilities;
                this.ssoType = model.ssoType;
                this.status = model.status;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The status of the Developer API feature for the application. Valid values:</p>
             * <ul>
             * <li>enabled: Enabled.</li>
             * <li>disabled: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>disabled</p>
             */
            public Builder apiInvokeStatus(String apiInvokeStatus) {
                this.apiInvokeStatus = apiInvokeStatus;
                return this;
            }

            /**
             * <p>The creation type of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>user_custom</p>
             */
            public Builder applicationCreationType(String applicationCreationType) {
                this.applicationCreationType = applicationCreationType;
                return this;
            }

            /**
             * <p>The application ID.</p>
             * 
             * <strong>example:</strong>
             * <p>app_mkv7rgt4d7i4u7zqtzev2mxxxx</p>
             */
            public Builder applicationId(String applicationId) {
                this.applicationId = applicationId;
                return this;
            }

            /**
             * <p>The identity type of the application. Valid values:</p>
             * <ul>
             * <li>application: Application.</li>
             * <li>agent: Agent.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>application</p>
             */
            public Builder applicationIdentityType(String applicationIdentityType) {
                this.applicationIdentityType = applicationIdentityType;
                return this;
            }

            /**
             * <p>The name of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>SAML application</p>
             */
            public Builder applicationName(String applicationName) {
                this.applicationName = applicationName;
                return this;
            }

            /**
             * <p>The owner of the application.</p>
             */
            public Builder applicationOwner(ApplicationOwner applicationOwner) {
                this.applicationOwner = applicationOwner;
                return this;
            }

            /**
             * <p>The common scenarios. A value of standard indicates a standard application, and a value of model_service indicates a model service application. For existing applications, standard is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder applicationSceneType(String applicationSceneType) {
                this.applicationSceneType = applicationSceneType;
                return this;
            }

            /**
             * <p>The source from which the application is created. Valid values:</p>
             * <ul>
             * <li>urn:alibaba:idaas:app:source:template: Application template.</li>
             * <li>urn:alibaba:idaas:app:source:standard: Standard protocol.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>urn:alibaba:idaas:app:source:template</p>
             */
            public Builder applicationSourceType(String applicationSourceType) {
                this.applicationSourceType = applicationSourceType;
                return this;
            }

            /**
             * <p>The ID of the application template associated during creation. This value is returned only when the application is created from an application template.</p>
             * 
             * <strong>example:</strong>
             * <p>apt_rpa_tdsxxx</p>
             */
            public Builder applicationTemplateId(String applicationTemplateId) {
                this.applicationTemplateId = applicationTemplateId;
                return this;
            }

            /**
             * <p>The visibility of the application.</p>
             */
            public Builder applicationVisibility(java.util.List<String> applicationVisibility) {
                this.applicationVisibility = applicationVisibility;
                return this;
            }

            /**
             * <p>The access authorization type of the application. Valid values:</p>
             * <ul>
             * <li>authorize_required: Explicit authorization is required for access.</li>
             * <li>default_all: All members have access permissions by default.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>authorize_required</p>
             */
            public Builder authorizationType(String authorizationType) {
                this.authorizationType = authorizationType;
                return this;
            }

            /**
             * <p>The client ID of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>app_mkv7rgt4d7i4u7zqtzev2mxxxx</p>
             */
            public Builder clientId(String clientId) {
                this.clientId = clientId;
                return this;
            }

            /**
             * <p>The time when the application was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1649830226000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The list of extended fields for the application.</p>
             */
            public Builder customFields(java.util.List<CustomFields> customFields) {
                this.customFields = customFields;
                return this;
            }

            /**
             * <p>Indicates whether the Subject field in the custom token is enabled. After this feature is enabled, the issued access token changes from <clientld> to <clientld>:&lt;client.activeSubjectUrn&gt;, where client.activeSubjectUrn is configured in the attribute mapping of the federated credential for the application.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder customSubjectStatus(String customSubjectStatus) {
                this.customSubjectStatus = customSubjectStatus;
                return this;
            }

            /**
             * <p>The description of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>An application for the test environment</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The features supported by the application. The value is returned as a JSON array string. Valid values:</p>
             * <ul>
             * <li>sso: Single sign-on.</li>
             * <li>provision: Account synchronization.</li>
             * <li>api_invoke: API publication.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>[&quot;sso&quot;, &quot;provision&quot;]</p>
             */
            public Builder features(String features) {
                this.features = features;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The URL of the application logo.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://img.alicdn.com/imgextra/i4/O1CN01lvYwpv1aGowQXDML9_!!6000000003303-0-tps-580-580.jpg">https://img.alicdn.com/imgextra/i4/O1CN01lvYwpv1aGowQXDML9_!!6000000003303-0-tps-580-580.jpg</a></p>
             */
            public Builder logoUrl(String logoUrl) {
                this.logoUrl = logoUrl;
                return this;
            }

            /**
             * <p>The status of the M2M client.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder m2MClientStatus(String m2MClientStatus) {
                this.m2MClientStatus = m2MClientStatus;
                return this;
            }

            /**
             * <p>The service code of the cloud service that manages the application template.</p>
             * 
             * <strong>example:</strong>
             * <p>rpa</p>
             */
            public Builder managedServiceCode(String managedServiceCode) {
                this.managedServiceCode = managedServiceCode;
                return this;
            }

            /**
             * <p>The unique identifier of the resource server, which corresponds to the audience of the resource server.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.example.com">https://www.example.com</a></p>
             */
            public Builder resourceServerIdentifier(String resourceServerIdentifier) {
                this.resourceServerIdentifier = resourceServerIdentifier;
                return this;
            }

            /**
             * <p>The source type of the resource server.</p>
             * 
             * <strong>example:</strong>
             * <p>urn:cloud:idaas:resourceserver:source:custom</p>
             */
            public Builder resourceServerSourceType(String resourceServerSourceType) {
                this.resourceServerSourceType = resourceServerSourceType;
                return this;
            }

            /**
             * <p>The status of the resource server.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder resourceServerStatus(String resourceServerStatus) {
                this.resourceServerStatus = resourceServerStatus;
                return this;
            }

            /**
             * <p>Indicates whether the application template is managed by a cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder serviceManaged(Boolean serviceManaged) {
                this.serviceManaged = serviceManaged;
                return this;
            }

            /**
             * <p>The list of smart configuration capabilities.</p>
             */
            public Builder smartConfigCapabilities(java.util.List<String> smartConfigCapabilities) {
                this.smartConfigCapabilities = smartConfigCapabilities;
                return this;
            }

            /**
             * <p>The single sign-on protocol. Valid values:</p>
             * <ul>
             * <li>saml2: SAML 2.0 protocol.</li>
             * <li>oidc: OpenID Connect protocol.</li>
             * <li>oauth2/m2m: OAuth 2.0 protocol.</li>
             * <li>oidc+oauth2/m2m: OpenID Connect and OAuth 2.0 protocols.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>saml2</p>
             */
            public Builder ssoType(String ssoType) {
                this.ssoType = ssoType;
                return this;
            }

            /**
             * <p>The status of the application. Valid values:</p>
             * <ul>
             * <li>enabled: Enabled.</li>
             * <li>disabled: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the application was last updated. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1649830226000</p>
             */
            public Builder updateTime(Long updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Application build() {
                return new Application(this);
            } 

        } 

    }
}
