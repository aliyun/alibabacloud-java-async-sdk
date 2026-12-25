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
 * {@link GetCloudPermissionTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>GetCloudPermissionTemplateResponseBody</p>
 */
public class GetCloudPermissionTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplate")
    private CloudPermissionTemplate cloudPermissionTemplate;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetCloudPermissionTemplateResponseBody(Builder builder) {
        this.cloudPermissionTemplate = builder.cloudPermissionTemplate;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCloudPermissionTemplateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cloudPermissionTemplate
     */
    public CloudPermissionTemplate getCloudPermissionTemplate() {
        return this.cloudPermissionTemplate;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private CloudPermissionTemplate cloudPermissionTemplate; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetCloudPermissionTemplateResponseBody model) {
            this.cloudPermissionTemplate = model.cloudPermissionTemplate;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The permission template.</p>
         */
        public Builder cloudPermissionTemplate(CloudPermissionTemplate cloudPermissionTemplate) {
            this.cloudPermissionTemplate = cloudPermissionTemplate;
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

        public GetCloudPermissionTemplateResponseBody build() {
            return new GetCloudPermissionTemplateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetCloudPermissionTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetCloudPermissionTemplateResponseBody</p>
     */
    public static class ApplicableScope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GroupIds")
        private java.util.List<String> groupIds;

        @com.aliyun.core.annotation.NameInMap("OrganizationalUnitIds")
        private java.util.List<String> organizationalUnitIds;

        @com.aliyun.core.annotation.NameInMap("ScopeType")
        private String scopeType;

        @com.aliyun.core.annotation.NameInMap("UserIds")
        private java.util.List<String> userIds;

        private ApplicableScope(Builder builder) {
            this.groupIds = builder.groupIds;
            this.organizationalUnitIds = builder.organizationalUnitIds;
            this.scopeType = builder.scopeType;
            this.userIds = builder.userIds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ApplicableScope create() {
            return builder().build();
        }

        /**
         * @return groupIds
         */
        public java.util.List<String> getGroupIds() {
            return this.groupIds;
        }

        /**
         * @return organizationalUnitIds
         */
        public java.util.List<String> getOrganizationalUnitIds() {
            return this.organizationalUnitIds;
        }

        /**
         * @return scopeType
         */
        public String getScopeType() {
            return this.scopeType;
        }

        /**
         * @return userIds
         */
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

        public static final class Builder {
            private java.util.List<String> groupIds; 
            private java.util.List<String> organizationalUnitIds; 
            private String scopeType; 
            private java.util.List<String> userIds; 

            private Builder() {
            } 

            private Builder(ApplicableScope model) {
                this.groupIds = model.groupIds;
                this.organizationalUnitIds = model.organizationalUnitIds;
                this.scopeType = model.scopeType;
                this.userIds = model.userIds;
            } 

            /**
             * <p>The list of specified group IDs. This parameter has a value only when ScopeType is set to custom.</p>
             */
            public Builder groupIds(java.util.List<String> groupIds) {
                this.groupIds = groupIds;
                return this;
            }

            /**
             * <p>The list of specified organizational unit IDs. This parameter has a value only when ScopeType is set to custom.</p>
             */
            public Builder organizationalUnitIds(java.util.List<String> organizationalUnitIds) {
                this.organizationalUnitIds = organizationalUnitIds;
                return this;
            }

            /**
             * <p>The type of the applicable scope. Valid values: global and custom.</p>
             * 
             * <strong>example:</strong>
             * <p>global</p>
             */
            public Builder scopeType(String scopeType) {
                this.scopeType = scopeType;
                return this;
            }

            /**
             * <p>The list of specified user IDs. This parameter has a value only when ScopeType is set to custom.</p>
             */
            public Builder userIds(java.util.List<String> userIds) {
                this.userIds = userIds;
                return this;
            }

            public ApplicableScope build() {
                return new ApplicableScope(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCloudPermissionTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetCloudPermissionTemplateResponseBody</p>
     */
    public static class CloudPermissionTemplateCreator extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatorId")
        private String creatorId;

        @com.aliyun.core.annotation.NameInMap("CreatorName")
        private String creatorName;

        @com.aliyun.core.annotation.NameInMap("CreatorType")
        private String creatorType;

        private CloudPermissionTemplateCreator(Builder builder) {
            this.creatorId = builder.creatorId;
            this.creatorName = builder.creatorName;
            this.creatorType = builder.creatorType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloudPermissionTemplateCreator create() {
            return builder().build();
        }

        /**
         * @return creatorId
         */
        public String getCreatorId() {
            return this.creatorId;
        }

        /**
         * @return creatorName
         */
        public String getCreatorName() {
            return this.creatorName;
        }

        /**
         * @return creatorType
         */
        public String getCreatorType() {
            return this.creatorType;
        }

        public static final class Builder {
            private String creatorId; 
            private String creatorName; 
            private String creatorType; 

            private Builder() {
            } 

            private Builder(CloudPermissionTemplateCreator model) {
                this.creatorId = model.creatorId;
                this.creatorName = model.creatorName;
                this.creatorType = model.creatorType;
            } 

            /**
             * <p>The identity identifier of the creator.</p>
             * 
             * <strong>example:</strong>
             * <p>8645321</p>
             */
            public Builder creatorId(String creatorId) {
                this.creatorId = creatorId;
                return this;
            }

            /**
             * <p>The name of the creator.</p>
             * 
             * <strong>example:</strong>
             * <p>root</p>
             */
            public Builder creatorName(String creatorName) {
                this.creatorName = creatorName;
                return this;
            }

            /**
             * <p>The type of the creator. Valid values:</p>
             * <ul>
             * <li>idaas_admin: Created by an administrator.</li>
             * <li>idaas_user: Created by a user.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>idaas_user</p>
             */
            public Builder creatorType(String creatorType) {
                this.creatorType = creatorType;
                return this;
            }

            public CloudPermissionTemplateCreator build() {
                return new CloudPermissionTemplateCreator(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCloudPermissionTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetCloudPermissionTemplateResponseBody</p>
     */
    public static class CloudPermissionTemplateInitResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("Result")
        private String result;

        private CloudPermissionTemplateInitResult(Builder builder) {
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.result = builder.result;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloudPermissionTemplateInitResult create() {
            return builder().build();
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return result
         */
        public String getResult() {
            return this.result;
        }

        public static final class Builder {
            private String errorCode; 
            private String errorMessage; 
            private String result; 

            private Builder() {
            } 

            private Builder(CloudPermissionTemplateInitResult model) {
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.result = model.result;
            } 

            /**
             * <p>The error code returned when the initialization fails.</p>
             * 
             * <strong>example:</strong>
             * <p>CloudPermissionTemplate.AsyncInitError</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The error message returned when the initialization fails.</p>
             * 
             * <strong>example:</strong>
             * <p>server error</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The initialization result. Valid values: success and failed.</p>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder result(String result) {
                this.result = result;
                return this;
            }

            public CloudPermissionTemplateInitResult build() {
                return new CloudPermissionTemplateInitResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetCloudPermissionTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetCloudPermissionTemplateResponseBody</p>
     */
    public static class CloudPermissionTemplate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllowRequest")
        private Boolean allowRequest;

        @com.aliyun.core.annotation.NameInMap("ApplicableScope")
        private ApplicableScope applicableScope;

        @com.aliyun.core.annotation.NameInMap("ApprovalExemptStatus")
        private String approvalExemptStatus;

        @com.aliyun.core.annotation.NameInMap("CloudAccountId")
        private String cloudAccountId;

        @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplateCreator")
        private CloudPermissionTemplateCreator cloudPermissionTemplateCreator;

        @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplateId")
        private String cloudPermissionTemplateId;

        @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplateInitResult")
        private CloudPermissionTemplateInitResult cloudPermissionTemplateInitResult;

        @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplateName")
        private String cloudPermissionTemplateName;

        @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplateOwnerId")
        private String cloudPermissionTemplateOwnerId;

        @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplateOwnerType")
        private String cloudPermissionTemplateOwnerType;

        @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplateSharingMode")
        private String cloudPermissionTemplateSharingMode;

        @com.aliyun.core.annotation.NameInMap("CloudPermissionTemplateUsageType")
        private String cloudPermissionTemplateUsageType;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("PermissionEntityExternalId")
        private String permissionEntityExternalId;

        @com.aliyun.core.annotation.NameInMap("PermissionEntityId")
        private String permissionEntityId;

        @com.aliyun.core.annotation.NameInMap("PermissionEntityType")
        private String permissionEntityType;

        @com.aliyun.core.annotation.NameInMap("RoleMaxSessionDurationSeconds")
        private Integer roleMaxSessionDurationSeconds;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("StsTokenDefaultDurationSeconds")
        private Integer stsTokenDefaultDurationSeconds;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private Long updateTime;

        private CloudPermissionTemplate(Builder builder) {
            this.allowRequest = builder.allowRequest;
            this.applicableScope = builder.applicableScope;
            this.approvalExemptStatus = builder.approvalExemptStatus;
            this.cloudAccountId = builder.cloudAccountId;
            this.cloudPermissionTemplateCreator = builder.cloudPermissionTemplateCreator;
            this.cloudPermissionTemplateId = builder.cloudPermissionTemplateId;
            this.cloudPermissionTemplateInitResult = builder.cloudPermissionTemplateInitResult;
            this.cloudPermissionTemplateName = builder.cloudPermissionTemplateName;
            this.cloudPermissionTemplateOwnerId = builder.cloudPermissionTemplateOwnerId;
            this.cloudPermissionTemplateOwnerType = builder.cloudPermissionTemplateOwnerType;
            this.cloudPermissionTemplateSharingMode = builder.cloudPermissionTemplateSharingMode;
            this.cloudPermissionTemplateUsageType = builder.cloudPermissionTemplateUsageType;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.instanceId = builder.instanceId;
            this.permissionEntityExternalId = builder.permissionEntityExternalId;
            this.permissionEntityId = builder.permissionEntityId;
            this.permissionEntityType = builder.permissionEntityType;
            this.roleMaxSessionDurationSeconds = builder.roleMaxSessionDurationSeconds;
            this.status = builder.status;
            this.stsTokenDefaultDurationSeconds = builder.stsTokenDefaultDurationSeconds;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CloudPermissionTemplate create() {
            return builder().build();
        }

        /**
         * @return allowRequest
         */
        public Boolean getAllowRequest() {
            return this.allowRequest;
        }

        /**
         * @return applicableScope
         */
        public ApplicableScope getApplicableScope() {
            return this.applicableScope;
        }

        /**
         * @return approvalExemptStatus
         */
        public String getApprovalExemptStatus() {
            return this.approvalExemptStatus;
        }

        /**
         * @return cloudAccountId
         */
        public String getCloudAccountId() {
            return this.cloudAccountId;
        }

        /**
         * @return cloudPermissionTemplateCreator
         */
        public CloudPermissionTemplateCreator getCloudPermissionTemplateCreator() {
            return this.cloudPermissionTemplateCreator;
        }

        /**
         * @return cloudPermissionTemplateId
         */
        public String getCloudPermissionTemplateId() {
            return this.cloudPermissionTemplateId;
        }

        /**
         * @return cloudPermissionTemplateInitResult
         */
        public CloudPermissionTemplateInitResult getCloudPermissionTemplateInitResult() {
            return this.cloudPermissionTemplateInitResult;
        }

        /**
         * @return cloudPermissionTemplateName
         */
        public String getCloudPermissionTemplateName() {
            return this.cloudPermissionTemplateName;
        }

        /**
         * @return cloudPermissionTemplateOwnerId
         */
        public String getCloudPermissionTemplateOwnerId() {
            return this.cloudPermissionTemplateOwnerId;
        }

        /**
         * @return cloudPermissionTemplateOwnerType
         */
        public String getCloudPermissionTemplateOwnerType() {
            return this.cloudPermissionTemplateOwnerType;
        }

        /**
         * @return cloudPermissionTemplateSharingMode
         */
        public String getCloudPermissionTemplateSharingMode() {
            return this.cloudPermissionTemplateSharingMode;
        }

        /**
         * @return cloudPermissionTemplateUsageType
         */
        public String getCloudPermissionTemplateUsageType() {
            return this.cloudPermissionTemplateUsageType;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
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
         * @return permissionEntityExternalId
         */
        public String getPermissionEntityExternalId() {
            return this.permissionEntityExternalId;
        }

        /**
         * @return permissionEntityId
         */
        public String getPermissionEntityId() {
            return this.permissionEntityId;
        }

        /**
         * @return permissionEntityType
         */
        public String getPermissionEntityType() {
            return this.permissionEntityType;
        }

        /**
         * @return roleMaxSessionDurationSeconds
         */
        public Integer getRoleMaxSessionDurationSeconds() {
            return this.roleMaxSessionDurationSeconds;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return stsTokenDefaultDurationSeconds
         */
        public Integer getStsTokenDefaultDurationSeconds() {
            return this.stsTokenDefaultDurationSeconds;
        }

        /**
         * @return updateTime
         */
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private Boolean allowRequest; 
            private ApplicableScope applicableScope; 
            private String approvalExemptStatus; 
            private String cloudAccountId; 
            private CloudPermissionTemplateCreator cloudPermissionTemplateCreator; 
            private String cloudPermissionTemplateId; 
            private CloudPermissionTemplateInitResult cloudPermissionTemplateInitResult; 
            private String cloudPermissionTemplateName; 
            private String cloudPermissionTemplateOwnerId; 
            private String cloudPermissionTemplateOwnerType; 
            private String cloudPermissionTemplateSharingMode; 
            private String cloudPermissionTemplateUsageType; 
            private Long createTime; 
            private String description; 
            private String instanceId; 
            private String permissionEntityExternalId; 
            private String permissionEntityId; 
            private String permissionEntityType; 
            private Integer roleMaxSessionDurationSeconds; 
            private String status; 
            private Integer stsTokenDefaultDurationSeconds; 
            private Long updateTime; 

            private Builder() {
            } 

            private Builder(CloudPermissionTemplate model) {
                this.allowRequest = model.allowRequest;
                this.applicableScope = model.applicableScope;
                this.approvalExemptStatus = model.approvalExemptStatus;
                this.cloudAccountId = model.cloudAccountId;
                this.cloudPermissionTemplateCreator = model.cloudPermissionTemplateCreator;
                this.cloudPermissionTemplateId = model.cloudPermissionTemplateId;
                this.cloudPermissionTemplateInitResult = model.cloudPermissionTemplateInitResult;
                this.cloudPermissionTemplateName = model.cloudPermissionTemplateName;
                this.cloudPermissionTemplateOwnerId = model.cloudPermissionTemplateOwnerId;
                this.cloudPermissionTemplateOwnerType = model.cloudPermissionTemplateOwnerType;
                this.cloudPermissionTemplateSharingMode = model.cloudPermissionTemplateSharingMode;
                this.cloudPermissionTemplateUsageType = model.cloudPermissionTemplateUsageType;
                this.createTime = model.createTime;
                this.description = model.description;
                this.instanceId = model.instanceId;
                this.permissionEntityExternalId = model.permissionEntityExternalId;
                this.permissionEntityId = model.permissionEntityId;
                this.permissionEntityType = model.permissionEntityType;
                this.roleMaxSessionDurationSeconds = model.roleMaxSessionDurationSeconds;
                this.status = model.status;
                this.stsTokenDefaultDurationSeconds = model.stsTokenDefaultDurationSeconds;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>Specifies whether users are allowed to apply for the permission template.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder allowRequest(Boolean allowRequest) {
                this.allowRequest = allowRequest;
                return this;
            }

            /**
             * <p>The applicable scope of the permission template.</p>
             */
            public Builder applicableScope(ApplicableScope applicableScope) {
                this.applicableScope = applicableScope;
                return this;
            }

            /**
             * <p>The approval exemption status for the template. Valid values: enabled and disabled. Default value: disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>disabled</p>
             */
            public Builder approvalExemptStatus(String approvalExemptStatus) {
                this.approvalExemptStatus = approvalExemptStatus;
                return this;
            }

            /**
             * <p>The ID of the cloud account.</p>
             * 
             * <strong>example:</strong>
             * <p>ca_01kq1us6frlbo3rr8m216vj3bkak2</p>
             */
            public Builder cloudAccountId(String cloudAccountId) {
                this.cloudAccountId = cloudAccountId;
                return this;
            }

            /**
             * <p>The creator information of the permission template.</p>
             */
            public Builder cloudPermissionTemplateCreator(CloudPermissionTemplateCreator cloudPermissionTemplateCreator) {
                this.cloudPermissionTemplateCreator = cloudPermissionTemplateCreator;
                return this;
            }

            /**
             * <p>The unique identifier of the permission template.</p>
             * 
             * <strong>example:</strong>
             * <p>cpt_01l8dagf2iablhigj75l1n99xxxxx</p>
             */
            public Builder cloudPermissionTemplateId(String cloudPermissionTemplateId) {
                this.cloudPermissionTemplateId = cloudPermissionTemplateId;
                return this;
            }

            /**
             * <p>The initialization result. This parameter is returned only when the status is init_failed.</p>
             */
            public Builder cloudPermissionTemplateInitResult(CloudPermissionTemplateInitResult cloudPermissionTemplateInitResult) {
                this.cloudPermissionTemplateInitResult = cloudPermissionTemplateInitResult;
                return this;
            }

            /**
             * <p>The name of the permission template.</p>
             * 
             * <strong>example:</strong>
             * <p>testName</p>
             */
            public Builder cloudPermissionTemplateName(String cloudPermissionTemplateName) {
                this.cloudPermissionTemplateName = cloudPermissionTemplateName;
                return this;
            }

            /**
             * <p>The ID of the application to which the exclusive template belongs. This parameter is empty for shared templates.</p>
             * 
             * <strong>example:</strong>
             * <p>user_01kexamplexxxx</p>
             */
            public Builder cloudPermissionTemplateOwnerId(String cloudPermissionTemplateOwnerId) {
                this.cloudPermissionTemplateOwnerId = cloudPermissionTemplateOwnerId;
                return this;
            }

            /**
             * <p>The owner type of the exclusive template. Valid values:</p>
             * <ul>
             * <li>application: M2M application.</li>
             * <li>user: Human user.
             * This parameter is empty for shared templates.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder cloudPermissionTemplateOwnerType(String cloudPermissionTemplateOwnerType) {
                this.cloudPermissionTemplateOwnerType = cloudPermissionTemplateOwnerType;
                return this;
            }

            /**
             * <p>The sharing mode of the permission template. Valid values:</p>
             * <ul>
             * <li>shared: Shared.</li>
             * <li>exclusive: Exclusive.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>shared</p>
             */
            public Builder cloudPermissionTemplateSharingMode(String cloudPermissionTemplateSharingMode) {
                this.cloudPermissionTemplateSharingMode = cloudPermissionTemplateSharingMode;
                return this;
            }

            /**
             * <p>The usage type of the permission template. Valid values:</p>
             * <ul>
             * <li>user: Privilege escalation for human users.</li>
             * <li>application: Privilege escalation for M2M applications.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>user</p>
             */
            public Builder cloudPermissionTemplateUsageType(String cloudPermissionTemplateUsageType) {
                this.cloudPermissionTemplateUsageType = cloudPermissionTemplateUsageType;
                return this;
            }

            /**
             * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1776239357000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the permission template.</p>
             * 
             * <strong>example:</strong>
             * <p>this is a test.</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>idaas_ki6hd7ihir4ybawogqk6kqsfjm</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The external unique identifier of the associated cloud role, which is the role ARN on the cloud provider side.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::123456:role/idaas-test</p>
             */
            public Builder permissionEntityExternalId(String permissionEntityExternalId) {
                this.permissionEntityExternalId = permissionEntityExternalId;
                return this;
            }

            /**
             * <p>The ID of the associated CloudAccountRole.</p>
             * 
             * <strong>example:</strong>
             * <p>carole_01kmek49aqxxxx</p>
             */
            public Builder permissionEntityId(String permissionEntityId) {
                this.permissionEntityId = permissionEntityId;
                return this;
            }

            /**
             * <p>The type of the permission entity. Valid value: cloud_account_role.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_account_role</p>
             */
            public Builder permissionEntityType(String permissionEntityType) {
                this.permissionEntityType = permissionEntityType;
                return this;
            }

            /**
             * <p>The maximum session duration of the role, in seconds. For human users, it specifies the upper limit for the role SSO session duration and the cloud role session duration. For machine users, it specifies the upper limit for the STS role session duration. This parameter may not be returned if it is not configured.</p>
             * 
             * <strong>example:</strong>
             * <p>43200</p>
             */
            public Builder roleMaxSessionDurationSeconds(Integer roleMaxSessionDurationSeconds) {
                this.roleMaxSessionDurationSeconds = roleMaxSessionDurationSeconds;
                return this;
            }

            /**
             * <p>The status of the permission template. Valid values: initializing, init_failed, enabled, and disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The default validity duration of the STS token for machine users, in seconds. This parameter applies only to machine user templates and must not exceed the maximum role session duration. This parameter may not be returned if it is not configured.</p>
             * 
             * <strong>example:</strong>
             * <p>7200</p>
             */
            public Builder stsTokenDefaultDurationSeconds(Integer stsTokenDefaultDurationSeconds) {
                this.stsTokenDefaultDurationSeconds = stsTokenDefaultDurationSeconds;
                return this;
            }

            /**
             * <p>The last update time. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1776239357000</p>
             */
            public Builder updateTime(Long updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public CloudPermissionTemplate build() {
                return new CloudPermissionTemplate(this);
            } 

        } 

    }
}
