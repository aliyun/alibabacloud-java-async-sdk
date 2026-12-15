// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.accessanalyzer20240201.models;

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
 * {@link GetFindingResponseBody} extends {@link TeaModel}
 *
 * <p>GetFindingResponseBody</p>
 */
public class GetFindingResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Finding")
    private Finding finding;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetFindingResponseBody(Builder builder) {
        this.finding = builder.finding;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFindingResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return finding
     */
    public Finding getFinding() {
        return this.finding;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Finding finding; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetFindingResponseBody model) {
            this.finding = model.finding;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The finding information.</p>
         */
        public Builder finding(Finding finding) {
            this.finding = finding;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>DF8CE4A2-E2E8-57B5-B675-2E30416E9385</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetFindingResponseBody build() {
            return new GetFindingResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class AccessPointDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessPointArn")
        private String accessPointArn;

        private AccessPointDetail(Builder builder) {
            this.accessPointArn = builder.accessPointArn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessPointDetail create() {
            return builder().build();
        }

        /**
         * @return accessPointArn
         */
        public String getAccessPointArn() {
            return this.accessPointArn;
        }

        public static final class Builder {
            private String accessPointArn; 

            private Builder() {
            } 

            private Builder(AccessPointDetail model) {
                this.accessPointArn = model.accessPointArn;
            } 

            /**
             * <p>The ARN of the OSS access point. This field is populated when Type is set to ACCESS_POINT.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:oss:oss-cn-hangzhou:1234567890:accesspoint/my-ap</p>
             */
            public Builder accessPointArn(String accessPointArn) {
                this.accessPointArn = accessPointArn;
                return this;
            }

            public AccessPointDetail build() {
                return new AccessPointDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class Detail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessPointDetail")
        private AccessPointDetail accessPointDetail;

        @com.aliyun.core.annotation.NameInMap("AclDetail")
        private String aclDetail;

        private Detail(Builder builder) {
            this.accessPointDetail = builder.accessPointDetail;
            this.aclDetail = builder.aclDetail;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Detail create() {
            return builder().build();
        }

        /**
         * @return accessPointDetail
         */
        public AccessPointDetail getAccessPointDetail() {
            return this.accessPointDetail;
        }

        /**
         * @return aclDetail
         */
        public String getAclDetail() {
            return this.aclDetail;
        }

        public static final class Builder {
            private AccessPointDetail accessPointDetail; 
            private String aclDetail; 

            private Builder() {
            } 

            private Builder(Detail model) {
                this.accessPointDetail = model.accessPointDetail;
                this.aclDetail = model.aclDetail;
            } 

            /**
             * <p>The details of the Object Storage Service (OSS) access point.</p>
             */
            public Builder accessPointDetail(AccessPointDetail accessPointDetail) {
                this.accessPointDetail = accessPointDetail;
                return this;
            }

            /**
             * <p>The ACL type. This field is populated when Type is set to BUCKET_ACL.</p>
             * 
             * <strong>example:</strong>
             * <p>PUBLIC_READ</p>
             */
            public Builder aclDetail(String aclDetail) {
                this.aclDetail = aclDetail;
                return this;
            }

            public Detail build() {
                return new Detail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class Sources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Detail")
        private Detail detail;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private Sources(Builder builder) {
            this.detail = builder.detail;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sources create() {
            return builder().build();
        }

        /**
         * @return detail
         */
        public Detail getDetail() {
            return this.detail;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Detail detail; 
            private String type; 

            private Builder() {
            } 

            private Builder(Sources model) {
                this.detail = model.detail;
                this.type = model.type;
            } 

            /**
             * <p>The details of the external access source.</p>
             */
            public Builder detail(Detail detail) {
                this.detail = detail;
                return this;
            }

            /**
             * <p>The type of the external access source.</p>
             * 
             * <strong>example:</strong>
             * <p>BUCKET_ACL</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Sources build() {
                return new Sources(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class ExternalAccessDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private java.util.List<String> action;

        @com.aliyun.core.annotation.NameInMap("Condition")
        private java.util.Map<String, String> condition;

        @com.aliyun.core.annotation.NameInMap("IsPublic")
        private Boolean isPublic;

        @com.aliyun.core.annotation.NameInMap("Principal")
        private java.util.Map<String, String> principal;

        @com.aliyun.core.annotation.NameInMap("Sources")
        private java.util.List<Sources> sources;

        private ExternalAccessDetail(Builder builder) {
            this.action = builder.action;
            this.condition = builder.condition;
            this.isPublic = builder.isPublic;
            this.principal = builder.principal;
            this.sources = builder.sources;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExternalAccessDetail create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public java.util.List<String> getAction() {
            return this.action;
        }

        /**
         * @return condition
         */
        public java.util.Map<String, String> getCondition() {
            return this.condition;
        }

        /**
         * @return isPublic
         */
        public Boolean getIsPublic() {
            return this.isPublic;
        }

        /**
         * @return principal
         */
        public java.util.Map<String, String> getPrincipal() {
            return this.principal;
        }

        /**
         * @return sources
         */
        public java.util.List<Sources> getSources() {
            return this.sources;
        }

        public static final class Builder {
            private java.util.List<String> action; 
            private java.util.Map<String, String> condition; 
            private Boolean isPublic; 
            private java.util.Map<String, String> principal; 
            private java.util.List<Sources> sources; 

            private Builder() {
            } 

            private Builder(ExternalAccessDetail model) {
                this.action = model.action;
                this.condition = model.condition;
                this.isPublic = model.isPublic;
                this.principal = model.principal;
                this.sources = model.sources;
            } 

            /**
             * <p>The list of actions that external principals are allowed to perform.</p>
             */
            public Builder action(java.util.List<String> action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The condition key-value pairs that restrict the actions external principals are allowed to perform.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;acs:SourceIp&quot;:&quot;127.0.0.1/24&quot;}</p>
             */
            public Builder condition(java.util.Map<String, String> condition) {
                this.condition = condition;
                return this;
            }

            /**
             * <p>Indicates whether the resource is publicly accessible.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPublic(Boolean isPublic) {
                this.isPublic = isPublic;
                return this;
            }

            /**
             * <p>The information about the authorized external principals.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;RAM&quot;:&quot;*&quot;}</p>
             */
            public Builder principal(java.util.Map<String, String> principal) {
                this.principal = principal;
                return this;
            }

            /**
             * <p>The list of details about the sharing sources that allow external access.</p>
             */
            public Builder sources(java.util.List<Sources> sources) {
                this.sources = sources;
                return this;
            }

            public ExternalAccessDetail build() {
                return new ExternalAccessDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class IdentityDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastActiveTime")
        private String lastActiveTime;

        private IdentityDetail(Builder builder) {
            this.createdTime = builder.createdTime;
            this.id = builder.id;
            this.lastActiveTime = builder.lastActiveTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static IdentityDetail create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastActiveTime
         */
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

        public static final class Builder {
            private String createdTime; 
            private String id; 
            private String lastActiveTime; 

            private Builder() {
            } 

            private Builder(IdentityDetail model) {
                this.createdTime = model.createdTime;
                this.id = model.id;
                this.lastActiveTime = model.lastActiveTime;
            } 

            /**
             * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-01T10:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The unique ID of the identity.</p>
             * 
             * <strong>example:</strong>
             * <p>28877424550******</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-20T15:30:00Z</p>
             */
            public Builder lastActiveTime(String lastActiveTime) {
                this.lastActiveTime = lastActiveTime;
                return this;
            }

            public IdentityDetail build() {
                return new IdentityDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class ActionDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("IsPrivilege")
        private Boolean isPrivilege;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        private ActionDetails(Builder builder) {
            this.actionName = builder.actionName;
            this.isPrivilege = builder.isPrivilege;
            this.lastAccessedTime = builder.lastAccessedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ActionDetails create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return isPrivilege
         */
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public static final class Builder {
            private String actionName; 
            private Boolean isPrivilege; 
            private String lastAccessedTime; 

            private Builder() {
            } 

            private Builder(ActionDetails model) {
                this.actionName = model.actionName;
                this.isPrivilege = model.isPrivilege;
                this.lastAccessedTime = model.lastAccessedTime;
            } 

            /**
             * <p>The action information of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss:GetObject</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>Indicates whether the action is a privileged action.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrivilege(Boolean isPrivilege) {
                this.isPrivilege = isPrivilege;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-10T09:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            public ActionDetails build() {
                return new ActionDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class ActionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private ActionSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ActionSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(ActionSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of actions accessible to the RAM identity under the service.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public ActionSummary build() {
                return new ActionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class ServiceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionDetails")
        private java.util.List<ActionDetails> actionDetails;

        @com.aliyun.core.annotation.NameInMap("ActionSummary")
        private ActionSummary actionSummary;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        @com.aliyun.core.annotation.NameInMap("RAMCode")
        private String RAMCode;

        @com.aliyun.core.annotation.NameInMap("ServiceCodes")
        private java.util.List<String> serviceCodes;

        private ServiceDetails(Builder builder) {
            this.actionDetails = builder.actionDetails;
            this.actionSummary = builder.actionSummary;
            this.lastAccessedTime = builder.lastAccessedTime;
            this.RAMCode = builder.RAMCode;
            this.serviceCodes = builder.serviceCodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServiceDetails create() {
            return builder().build();
        }

        /**
         * @return actionDetails
         */
        public java.util.List<ActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        /**
         * @return actionSummary
         */
        public ActionSummary getActionSummary() {
            return this.actionSummary;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        /**
         * @return RAMCode
         */
        public String getRAMCode() {
            return this.RAMCode;
        }

        /**
         * @return serviceCodes
         */
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

        public static final class Builder {
            private java.util.List<ActionDetails> actionDetails; 
            private ActionSummary actionSummary; 
            private String lastAccessedTime; 
            private String RAMCode; 
            private java.util.List<String> serviceCodes; 

            private Builder() {
            } 

            private Builder(ServiceDetails model) {
                this.actionDetails = model.actionDetails;
                this.actionSummary = model.actionSummary;
                this.lastAccessedTime = model.lastAccessedTime;
                this.RAMCode = model.RAMCode;
                this.serviceCodes = model.serviceCodes;
            } 

            /**
             * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
             */
            public Builder actionDetails(java.util.List<ActionDetails> actionDetails) {
                this.actionDetails = actionDetails;
                return this;
            }

            /**
             * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
             */
            public Builder actionSummary(ActionSummary actionSummary) {
                this.actionSummary = actionSummary;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-15T12:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            /**
             * <p>The RAM code of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ram</p>
             */
            public Builder RAMCode(String RAMCode) {
                this.RAMCode = RAMCode;
                return this;
            }

            /**
             * <p>The list of associated cloud service codes.</p>
             */
            public Builder serviceCodes(java.util.List<String> serviceCodes) {
                this.serviceCodes = serviceCodes;
                return this;
            }

            public ServiceDetails build() {
                return new ServiceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class ServiceSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private ServiceSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServiceSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(ServiceSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of cloud services accessible to the RAM identity.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public ServiceSummary build() {
                return new ServiceSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class InactiveRoleDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentityDetail")
        private IdentityDetail identityDetail;

        @com.aliyun.core.annotation.NameInMap("ServiceDetails")
        private java.util.List<ServiceDetails> serviceDetails;

        @com.aliyun.core.annotation.NameInMap("ServiceSummary")
        private ServiceSummary serviceSummary;

        private InactiveRoleDetail(Builder builder) {
            this.identityDetail = builder.identityDetail;
            this.serviceDetails = builder.serviceDetails;
            this.serviceSummary = builder.serviceSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InactiveRoleDetail create() {
            return builder().build();
        }

        /**
         * @return identityDetail
         */
        public IdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        /**
         * @return serviceDetails
         */
        public java.util.List<ServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        /**
         * @return serviceSummary
         */
        public ServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

        public static final class Builder {
            private IdentityDetail identityDetail; 
            private java.util.List<ServiceDetails> serviceDetails; 
            private ServiceSummary serviceSummary; 

            private Builder() {
            } 

            private Builder(InactiveRoleDetail model) {
                this.identityDetail = model.identityDetail;
                this.serviceDetails = model.serviceDetails;
                this.serviceSummary = model.serviceSummary;
            } 

            /**
             * <p>The identity details.</p>
             */
            public Builder identityDetail(IdentityDetail identityDetail) {
                this.identityDetail = identityDetail;
                return this;
            }

            /**
             * <p>The list of details about the services accessible to the RAM identity.</p>
             */
            public Builder serviceDetails(java.util.List<ServiceDetails> serviceDetails) {
                this.serviceDetails = serviceDetails;
                return this;
            }

            /**
             * <p>The number of services accessible to and accessed by the RAM identity.</p>
             */
            public Builder serviceSummary(ServiceSummary serviceSummary) {
                this.serviceSummary = serviceSummary;
                return this;
            }

            public InactiveRoleDetail build() {
                return new InactiveRoleDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class InactiveUserDetailIdentityDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastActiveTime")
        private String lastActiveTime;

        private InactiveUserDetailIdentityDetail(Builder builder) {
            this.createdTime = builder.createdTime;
            this.id = builder.id;
            this.lastActiveTime = builder.lastActiveTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InactiveUserDetailIdentityDetail create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastActiveTime
         */
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

        public static final class Builder {
            private String createdTime; 
            private String id; 
            private String lastActiveTime; 

            private Builder() {
            } 

            private Builder(InactiveUserDetailIdentityDetail model) {
                this.createdTime = model.createdTime;
                this.id = model.id;
                this.lastActiveTime = model.lastActiveTime;
            } 

            /**
             * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-01T10:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The unique ID of the identity.</p>
             * 
             * <strong>example:</strong>
             * <p>28877424550****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-20T15:30:00Z</p>
             */
            public Builder lastActiveTime(String lastActiveTime) {
                this.lastActiveTime = lastActiveTime;
                return this;
            }

            public InactiveUserDetailIdentityDetail build() {
                return new InactiveUserDetailIdentityDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class ServiceDetailsActionDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("IsPrivilege")
        private Boolean isPrivilege;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        private ServiceDetailsActionDetails(Builder builder) {
            this.actionName = builder.actionName;
            this.isPrivilege = builder.isPrivilege;
            this.lastAccessedTime = builder.lastAccessedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServiceDetailsActionDetails create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return isPrivilege
         */
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public static final class Builder {
            private String actionName; 
            private Boolean isPrivilege; 
            private String lastAccessedTime; 

            private Builder() {
            } 

            private Builder(ServiceDetailsActionDetails model) {
                this.actionName = model.actionName;
                this.isPrivilege = model.isPrivilege;
                this.lastAccessedTime = model.lastAccessedTime;
            } 

            /**
             * <p>The action information of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss:GetObject</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>Indicates whether the action is a privileged action.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrivilege(Boolean isPrivilege) {
                this.isPrivilege = isPrivilege;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-10T09:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            public ServiceDetailsActionDetails build() {
                return new ServiceDetailsActionDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class ServiceDetailsActionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private ServiceDetailsActionSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServiceDetailsActionSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(ServiceDetailsActionSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of actions accessible to the RAM identity under the service.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public ServiceDetailsActionSummary build() {
                return new ServiceDetailsActionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class InactiveUserDetailServiceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionDetails")
        private java.util.List<ServiceDetailsActionDetails> actionDetails;

        @com.aliyun.core.annotation.NameInMap("ActionSummary")
        private ServiceDetailsActionSummary actionSummary;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        @com.aliyun.core.annotation.NameInMap("RAMCode")
        private String RAMCode;

        @com.aliyun.core.annotation.NameInMap("ServiceCodes")
        private java.util.List<String> serviceCodes;

        private InactiveUserDetailServiceDetails(Builder builder) {
            this.actionDetails = builder.actionDetails;
            this.actionSummary = builder.actionSummary;
            this.lastAccessedTime = builder.lastAccessedTime;
            this.RAMCode = builder.RAMCode;
            this.serviceCodes = builder.serviceCodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InactiveUserDetailServiceDetails create() {
            return builder().build();
        }

        /**
         * @return actionDetails
         */
        public java.util.List<ServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        /**
         * @return actionSummary
         */
        public ServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        /**
         * @return RAMCode
         */
        public String getRAMCode() {
            return this.RAMCode;
        }

        /**
         * @return serviceCodes
         */
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

        public static final class Builder {
            private java.util.List<ServiceDetailsActionDetails> actionDetails; 
            private ServiceDetailsActionSummary actionSummary; 
            private String lastAccessedTime; 
            private String RAMCode; 
            private java.util.List<String> serviceCodes; 

            private Builder() {
            } 

            private Builder(InactiveUserDetailServiceDetails model) {
                this.actionDetails = model.actionDetails;
                this.actionSummary = model.actionSummary;
                this.lastAccessedTime = model.lastAccessedTime;
                this.RAMCode = model.RAMCode;
                this.serviceCodes = model.serviceCodes;
            } 

            /**
             * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
             */
            public Builder actionDetails(java.util.List<ServiceDetailsActionDetails> actionDetails) {
                this.actionDetails = actionDetails;
                return this;
            }

            /**
             * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
             */
            public Builder actionSummary(ServiceDetailsActionSummary actionSummary) {
                this.actionSummary = actionSummary;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-15T12:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            /**
             * <p>The RAM code of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ram</p>
             */
            public Builder RAMCode(String RAMCode) {
                this.RAMCode = RAMCode;
                return this;
            }

            /**
             * <p>The list of associated cloud service codes.</p>
             */
            public Builder serviceCodes(java.util.List<String> serviceCodes) {
                this.serviceCodes = serviceCodes;
                return this;
            }

            public InactiveUserDetailServiceDetails build() {
                return new InactiveUserDetailServiceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class InactiveUserDetailServiceSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private InactiveUserDetailServiceSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InactiveUserDetailServiceSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(InactiveUserDetailServiceSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of cloud services accessible to the RAM identity.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public InactiveUserDetailServiceSummary build() {
                return new InactiveUserDetailServiceSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class InactiveUserDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentityDetail")
        private InactiveUserDetailIdentityDetail identityDetail;

        @com.aliyun.core.annotation.NameInMap("ServiceDetails")
        private java.util.List<InactiveUserDetailServiceDetails> serviceDetails;

        @com.aliyun.core.annotation.NameInMap("ServiceSummary")
        private InactiveUserDetailServiceSummary serviceSummary;

        private InactiveUserDetail(Builder builder) {
            this.identityDetail = builder.identityDetail;
            this.serviceDetails = builder.serviceDetails;
            this.serviceSummary = builder.serviceSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InactiveUserDetail create() {
            return builder().build();
        }

        /**
         * @return identityDetail
         */
        public InactiveUserDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        /**
         * @return serviceDetails
         */
        public java.util.List<InactiveUserDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        /**
         * @return serviceSummary
         */
        public InactiveUserDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

        public static final class Builder {
            private InactiveUserDetailIdentityDetail identityDetail; 
            private java.util.List<InactiveUserDetailServiceDetails> serviceDetails; 
            private InactiveUserDetailServiceSummary serviceSummary; 

            private Builder() {
            } 

            private Builder(InactiveUserDetail model) {
                this.identityDetail = model.identityDetail;
                this.serviceDetails = model.serviceDetails;
                this.serviceSummary = model.serviceSummary;
            } 

            /**
             * <p>The identity details.</p>
             */
            public Builder identityDetail(InactiveUserDetailIdentityDetail identityDetail) {
                this.identityDetail = identityDetail;
                return this;
            }

            /**
             * <p>The list of details about the services accessible to the RAM identity.</p>
             */
            public Builder serviceDetails(java.util.List<InactiveUserDetailServiceDetails> serviceDetails) {
                this.serviceDetails = serviceDetails;
                return this;
            }

            /**
             * <p>The number of services accessible to and accessed by the RAM identity.</p>
             */
            public Builder serviceSummary(InactiveUserDetailServiceSummary serviceSummary) {
                this.serviceSummary = serviceSummary;
                return this;
            }

            public InactiveUserDetail build() {
                return new InactiveUserDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedRoleDetailIdentityDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastActiveTime")
        private String lastActiveTime;

        private OverPrivilegedRoleDetailIdentityDetail(Builder builder) {
            this.createdTime = builder.createdTime;
            this.id = builder.id;
            this.lastActiveTime = builder.lastActiveTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedRoleDetailIdentityDetail create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastActiveTime
         */
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

        public static final class Builder {
            private String createdTime; 
            private String id; 
            private String lastActiveTime; 

            private Builder() {
            } 

            private Builder(OverPrivilegedRoleDetailIdentityDetail model) {
                this.createdTime = model.createdTime;
                this.id = model.id;
                this.lastActiveTime = model.lastActiveTime;
            } 

            /**
             * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-01T10:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The unique ID of the identity.</p>
             * 
             * <strong>example:</strong>
             * <p>28877424550****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-20T15:30:00Z</p>
             */
            public Builder lastActiveTime(String lastActiveTime) {
                this.lastActiveTime = lastActiveTime;
                return this;
            }

            public OverPrivilegedRoleDetailIdentityDetail build() {
                return new OverPrivilegedRoleDetailIdentityDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedRoleDetailServiceDetailsActionDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("IsPrivilege")
        private Boolean isPrivilege;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        private OverPrivilegedRoleDetailServiceDetailsActionDetails(Builder builder) {
            this.actionName = builder.actionName;
            this.isPrivilege = builder.isPrivilege;
            this.lastAccessedTime = builder.lastAccessedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedRoleDetailServiceDetailsActionDetails create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return isPrivilege
         */
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public static final class Builder {
            private String actionName; 
            private Boolean isPrivilege; 
            private String lastAccessedTime; 

            private Builder() {
            } 

            private Builder(OverPrivilegedRoleDetailServiceDetailsActionDetails model) {
                this.actionName = model.actionName;
                this.isPrivilege = model.isPrivilege;
                this.lastAccessedTime = model.lastAccessedTime;
            } 

            /**
             * <p>The action information of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss:GetObject</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>Indicates whether the action is a privileged action.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrivilege(Boolean isPrivilege) {
                this.isPrivilege = isPrivilege;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-10T09:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            public OverPrivilegedRoleDetailServiceDetailsActionDetails build() {
                return new OverPrivilegedRoleDetailServiceDetailsActionDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedRoleDetailServiceDetailsActionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private OverPrivilegedRoleDetailServiceDetailsActionSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedRoleDetailServiceDetailsActionSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(OverPrivilegedRoleDetailServiceDetailsActionSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of actions accessible to the RAM identity under the service.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public OverPrivilegedRoleDetailServiceDetailsActionSummary build() {
                return new OverPrivilegedRoleDetailServiceDetailsActionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedRoleDetailServiceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionDetails")
        private java.util.List<OverPrivilegedRoleDetailServiceDetailsActionDetails> actionDetails;

        @com.aliyun.core.annotation.NameInMap("ActionSummary")
        private OverPrivilegedRoleDetailServiceDetailsActionSummary actionSummary;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        @com.aliyun.core.annotation.NameInMap("RAMCode")
        private String RAMCode;

        @com.aliyun.core.annotation.NameInMap("ServiceCodes")
        private java.util.List<String> serviceCodes;

        private OverPrivilegedRoleDetailServiceDetails(Builder builder) {
            this.actionDetails = builder.actionDetails;
            this.actionSummary = builder.actionSummary;
            this.lastAccessedTime = builder.lastAccessedTime;
            this.RAMCode = builder.RAMCode;
            this.serviceCodes = builder.serviceCodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedRoleDetailServiceDetails create() {
            return builder().build();
        }

        /**
         * @return actionDetails
         */
        public java.util.List<OverPrivilegedRoleDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        /**
         * @return actionSummary
         */
        public OverPrivilegedRoleDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        /**
         * @return RAMCode
         */
        public String getRAMCode() {
            return this.RAMCode;
        }

        /**
         * @return serviceCodes
         */
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

        public static final class Builder {
            private java.util.List<OverPrivilegedRoleDetailServiceDetailsActionDetails> actionDetails; 
            private OverPrivilegedRoleDetailServiceDetailsActionSummary actionSummary; 
            private String lastAccessedTime; 
            private String RAMCode; 
            private java.util.List<String> serviceCodes; 

            private Builder() {
            } 

            private Builder(OverPrivilegedRoleDetailServiceDetails model) {
                this.actionDetails = model.actionDetails;
                this.actionSummary = model.actionSummary;
                this.lastAccessedTime = model.lastAccessedTime;
                this.RAMCode = model.RAMCode;
                this.serviceCodes = model.serviceCodes;
            } 

            /**
             * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
             */
            public Builder actionDetails(java.util.List<OverPrivilegedRoleDetailServiceDetailsActionDetails> actionDetails) {
                this.actionDetails = actionDetails;
                return this;
            }

            /**
             * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
             */
            public Builder actionSummary(OverPrivilegedRoleDetailServiceDetailsActionSummary actionSummary) {
                this.actionSummary = actionSummary;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-15T12:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            /**
             * <p>The RAM code of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ram</p>
             */
            public Builder RAMCode(String RAMCode) {
                this.RAMCode = RAMCode;
                return this;
            }

            /**
             * <p>The list of associated cloud service codes.</p>
             */
            public Builder serviceCodes(java.util.List<String> serviceCodes) {
                this.serviceCodes = serviceCodes;
                return this;
            }

            public OverPrivilegedRoleDetailServiceDetails build() {
                return new OverPrivilegedRoleDetailServiceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedRoleDetailServiceSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private OverPrivilegedRoleDetailServiceSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedRoleDetailServiceSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(OverPrivilegedRoleDetailServiceSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of cloud services accessible to the RAM identity.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public OverPrivilegedRoleDetailServiceSummary build() {
                return new OverPrivilegedRoleDetailServiceSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedRoleDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentityDetail")
        private OverPrivilegedRoleDetailIdentityDetail identityDetail;

        @com.aliyun.core.annotation.NameInMap("ServiceDetails")
        private java.util.List<OverPrivilegedRoleDetailServiceDetails> serviceDetails;

        @com.aliyun.core.annotation.NameInMap("ServiceSummary")
        private OverPrivilegedRoleDetailServiceSummary serviceSummary;

        private OverPrivilegedRoleDetail(Builder builder) {
            this.identityDetail = builder.identityDetail;
            this.serviceDetails = builder.serviceDetails;
            this.serviceSummary = builder.serviceSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedRoleDetail create() {
            return builder().build();
        }

        /**
         * @return identityDetail
         */
        public OverPrivilegedRoleDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        /**
         * @return serviceDetails
         */
        public java.util.List<OverPrivilegedRoleDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        /**
         * @return serviceSummary
         */
        public OverPrivilegedRoleDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

        public static final class Builder {
            private OverPrivilegedRoleDetailIdentityDetail identityDetail; 
            private java.util.List<OverPrivilegedRoleDetailServiceDetails> serviceDetails; 
            private OverPrivilegedRoleDetailServiceSummary serviceSummary; 

            private Builder() {
            } 

            private Builder(OverPrivilegedRoleDetail model) {
                this.identityDetail = model.identityDetail;
                this.serviceDetails = model.serviceDetails;
                this.serviceSummary = model.serviceSummary;
            } 

            /**
             * <p>The identity details.</p>
             */
            public Builder identityDetail(OverPrivilegedRoleDetailIdentityDetail identityDetail) {
                this.identityDetail = identityDetail;
                return this;
            }

            /**
             * <p>The list of details about the services accessible to the RAM identity.</p>
             */
            public Builder serviceDetails(java.util.List<OverPrivilegedRoleDetailServiceDetails> serviceDetails) {
                this.serviceDetails = serviceDetails;
                return this;
            }

            /**
             * <p>The number of services accessible to and accessed by the RAM identity.</p>
             */
            public Builder serviceSummary(OverPrivilegedRoleDetailServiceSummary serviceSummary) {
                this.serviceSummary = serviceSummary;
                return this;
            }

            public OverPrivilegedRoleDetail build() {
                return new OverPrivilegedRoleDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedUserDetailIdentityDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastActiveTime")
        private String lastActiveTime;

        private OverPrivilegedUserDetailIdentityDetail(Builder builder) {
            this.createdTime = builder.createdTime;
            this.id = builder.id;
            this.lastActiveTime = builder.lastActiveTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedUserDetailIdentityDetail create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastActiveTime
         */
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

        public static final class Builder {
            private String createdTime; 
            private String id; 
            private String lastActiveTime; 

            private Builder() {
            } 

            private Builder(OverPrivilegedUserDetailIdentityDetail model) {
                this.createdTime = model.createdTime;
                this.id = model.id;
                this.lastActiveTime = model.lastActiveTime;
            } 

            /**
             * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-01T10:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The unique ID of the identity.</p>
             * 
             * <strong>example:</strong>
             * <p>28877424550****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-20T15:30:00Z</p>
             */
            public Builder lastActiveTime(String lastActiveTime) {
                this.lastActiveTime = lastActiveTime;
                return this;
            }

            public OverPrivilegedUserDetailIdentityDetail build() {
                return new OverPrivilegedUserDetailIdentityDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedUserDetailServiceDetailsActionDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("IsPrivilege")
        private Boolean isPrivilege;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        private OverPrivilegedUserDetailServiceDetailsActionDetails(Builder builder) {
            this.actionName = builder.actionName;
            this.isPrivilege = builder.isPrivilege;
            this.lastAccessedTime = builder.lastAccessedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedUserDetailServiceDetailsActionDetails create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return isPrivilege
         */
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public static final class Builder {
            private String actionName; 
            private Boolean isPrivilege; 
            private String lastAccessedTime; 

            private Builder() {
            } 

            private Builder(OverPrivilegedUserDetailServiceDetailsActionDetails model) {
                this.actionName = model.actionName;
                this.isPrivilege = model.isPrivilege;
                this.lastAccessedTime = model.lastAccessedTime;
            } 

            /**
             * <p>The action information of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss:GetObject</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>Indicates whether the action is a privileged action.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrivilege(Boolean isPrivilege) {
                this.isPrivilege = isPrivilege;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-10T09:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            public OverPrivilegedUserDetailServiceDetailsActionDetails build() {
                return new OverPrivilegedUserDetailServiceDetailsActionDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedUserDetailServiceDetailsActionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private OverPrivilegedUserDetailServiceDetailsActionSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedUserDetailServiceDetailsActionSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(OverPrivilegedUserDetailServiceDetailsActionSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The operations that the RAM identity can access under this service.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public OverPrivilegedUserDetailServiceDetailsActionSummary build() {
                return new OverPrivilegedUserDetailServiceDetailsActionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedUserDetailServiceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionDetails")
        private java.util.List<OverPrivilegedUserDetailServiceDetailsActionDetails> actionDetails;

        @com.aliyun.core.annotation.NameInMap("ActionSummary")
        private OverPrivilegedUserDetailServiceDetailsActionSummary actionSummary;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        @com.aliyun.core.annotation.NameInMap("RAMCode")
        private String RAMCode;

        @com.aliyun.core.annotation.NameInMap("ServiceCodes")
        private java.util.List<String> serviceCodes;

        private OverPrivilegedUserDetailServiceDetails(Builder builder) {
            this.actionDetails = builder.actionDetails;
            this.actionSummary = builder.actionSummary;
            this.lastAccessedTime = builder.lastAccessedTime;
            this.RAMCode = builder.RAMCode;
            this.serviceCodes = builder.serviceCodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedUserDetailServiceDetails create() {
            return builder().build();
        }

        /**
         * @return actionDetails
         */
        public java.util.List<OverPrivilegedUserDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        /**
         * @return actionSummary
         */
        public OverPrivilegedUserDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        /**
         * @return RAMCode
         */
        public String getRAMCode() {
            return this.RAMCode;
        }

        /**
         * @return serviceCodes
         */
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

        public static final class Builder {
            private java.util.List<OverPrivilegedUserDetailServiceDetailsActionDetails> actionDetails; 
            private OverPrivilegedUserDetailServiceDetailsActionSummary actionSummary; 
            private String lastAccessedTime; 
            private String RAMCode; 
            private java.util.List<String> serviceCodes; 

            private Builder() {
            } 

            private Builder(OverPrivilegedUserDetailServiceDetails model) {
                this.actionDetails = model.actionDetails;
                this.actionSummary = model.actionSummary;
                this.lastAccessedTime = model.lastAccessedTime;
                this.RAMCode = model.RAMCode;
                this.serviceCodes = model.serviceCodes;
            } 

            /**
             * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
             */
            public Builder actionDetails(java.util.List<OverPrivilegedUserDetailServiceDetailsActionDetails> actionDetails) {
                this.actionDetails = actionDetails;
                return this;
            }

            /**
             * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
             */
            public Builder actionSummary(OverPrivilegedUserDetailServiceDetailsActionSummary actionSummary) {
                this.actionSummary = actionSummary;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-15T12:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            /**
             * <p>The RAM code of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ram</p>
             */
            public Builder RAMCode(String RAMCode) {
                this.RAMCode = RAMCode;
                return this;
            }

            /**
             * <p>The list of associated cloud service codes.</p>
             */
            public Builder serviceCodes(java.util.List<String> serviceCodes) {
                this.serviceCodes = serviceCodes;
                return this;
            }

            public OverPrivilegedUserDetailServiceDetails build() {
                return new OverPrivilegedUserDetailServiceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedUserDetailServiceSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private OverPrivilegedUserDetailServiceSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedUserDetailServiceSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(OverPrivilegedUserDetailServiceSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of cloud services accessible to the RAM identity.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public OverPrivilegedUserDetailServiceSummary build() {
                return new OverPrivilegedUserDetailServiceSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class OverPrivilegedUserDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentityDetail")
        private OverPrivilegedUserDetailIdentityDetail identityDetail;

        @com.aliyun.core.annotation.NameInMap("ServiceDetails")
        private java.util.List<OverPrivilegedUserDetailServiceDetails> serviceDetails;

        @com.aliyun.core.annotation.NameInMap("ServiceSummary")
        private OverPrivilegedUserDetailServiceSummary serviceSummary;

        private OverPrivilegedUserDetail(Builder builder) {
            this.identityDetail = builder.identityDetail;
            this.serviceDetails = builder.serviceDetails;
            this.serviceSummary = builder.serviceSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OverPrivilegedUserDetail create() {
            return builder().build();
        }

        /**
         * @return identityDetail
         */
        public OverPrivilegedUserDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        /**
         * @return serviceDetails
         */
        public java.util.List<OverPrivilegedUserDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        /**
         * @return serviceSummary
         */
        public OverPrivilegedUserDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

        public static final class Builder {
            private OverPrivilegedUserDetailIdentityDetail identityDetail; 
            private java.util.List<OverPrivilegedUserDetailServiceDetails> serviceDetails; 
            private OverPrivilegedUserDetailServiceSummary serviceSummary; 

            private Builder() {
            } 

            private Builder(OverPrivilegedUserDetail model) {
                this.identityDetail = model.identityDetail;
                this.serviceDetails = model.serviceDetails;
                this.serviceSummary = model.serviceSummary;
            } 

            /**
             * <p>The identity details.</p>
             */
            public Builder identityDetail(OverPrivilegedUserDetailIdentityDetail identityDetail) {
                this.identityDetail = identityDetail;
                return this;
            }

            /**
             * <p>The list of details about the services accessible to the RAM identity.</p>
             */
            public Builder serviceDetails(java.util.List<OverPrivilegedUserDetailServiceDetails> serviceDetails) {
                this.serviceDetails = serviceDetails;
                return this;
            }

            /**
             * <p>The number of services accessible to and accessed by the RAM identity.</p>
             */
            public Builder serviceSummary(OverPrivilegedUserDetailServiceSummary serviceSummary) {
                this.serviceSummary = serviceSummary;
                return this;
            }

            public OverPrivilegedUserDetail build() {
                return new OverPrivilegedUserDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationRoleDetailIdentityDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastActiveTime")
        private String lastActiveTime;

        private PrivilegeEscalationRoleDetailIdentityDetail(Builder builder) {
            this.createdTime = builder.createdTime;
            this.id = builder.id;
            this.lastActiveTime = builder.lastActiveTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationRoleDetailIdentityDetail create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastActiveTime
         */
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

        public static final class Builder {
            private String createdTime; 
            private String id; 
            private String lastActiveTime; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationRoleDetailIdentityDetail model) {
                this.createdTime = model.createdTime;
                this.id = model.id;
                this.lastActiveTime = model.lastActiveTime;
            } 

            /**
             * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-01T10:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The unique ID of the identity.</p>
             * 
             * <strong>example:</strong>
             * <p>28877424550****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-20T15:30:00Z</p>
             */
            public Builder lastActiveTime(String lastActiveTime) {
                this.lastActiveTime = lastActiveTime;
                return this;
            }

            public PrivilegeEscalationRoleDetailIdentityDetail build() {
                return new PrivilegeEscalationRoleDetailIdentityDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationRoleDetailServiceDetailsActionDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("IsPrivilege")
        private Boolean isPrivilege;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        private PrivilegeEscalationRoleDetailServiceDetailsActionDetails(Builder builder) {
            this.actionName = builder.actionName;
            this.isPrivilege = builder.isPrivilege;
            this.lastAccessedTime = builder.lastAccessedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationRoleDetailServiceDetailsActionDetails create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return isPrivilege
         */
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public static final class Builder {
            private String actionName; 
            private Boolean isPrivilege; 
            private String lastAccessedTime; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationRoleDetailServiceDetailsActionDetails model) {
                this.actionName = model.actionName;
                this.isPrivilege = model.isPrivilege;
                this.lastAccessedTime = model.lastAccessedTime;
            } 

            /**
             * <p>The action information of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss:GetObject</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>Indicates whether the action is a privileged action.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrivilege(Boolean isPrivilege) {
                this.isPrivilege = isPrivilege;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-10T09:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            public PrivilegeEscalationRoleDetailServiceDetailsActionDetails build() {
                return new PrivilegeEscalationRoleDetailServiceDetailsActionDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationRoleDetailServiceDetailsActionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private PrivilegeEscalationRoleDetailServiceDetailsActionSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationRoleDetailServiceDetailsActionSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationRoleDetailServiceDetailsActionSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The operations that the RAM identity can access under this service.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public PrivilegeEscalationRoleDetailServiceDetailsActionSummary build() {
                return new PrivilegeEscalationRoleDetailServiceDetailsActionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationRoleDetailServiceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionDetails")
        private java.util.List<PrivilegeEscalationRoleDetailServiceDetailsActionDetails> actionDetails;

        @com.aliyun.core.annotation.NameInMap("ActionSummary")
        private PrivilegeEscalationRoleDetailServiceDetailsActionSummary actionSummary;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        @com.aliyun.core.annotation.NameInMap("RAMCode")
        private String RAMCode;

        @com.aliyun.core.annotation.NameInMap("ServiceCodes")
        private java.util.List<String> serviceCodes;

        private PrivilegeEscalationRoleDetailServiceDetails(Builder builder) {
            this.actionDetails = builder.actionDetails;
            this.actionSummary = builder.actionSummary;
            this.lastAccessedTime = builder.lastAccessedTime;
            this.RAMCode = builder.RAMCode;
            this.serviceCodes = builder.serviceCodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationRoleDetailServiceDetails create() {
            return builder().build();
        }

        /**
         * @return actionDetails
         */
        public java.util.List<PrivilegeEscalationRoleDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        /**
         * @return actionSummary
         */
        public PrivilegeEscalationRoleDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        /**
         * @return RAMCode
         */
        public String getRAMCode() {
            return this.RAMCode;
        }

        /**
         * @return serviceCodes
         */
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

        public static final class Builder {
            private java.util.List<PrivilegeEscalationRoleDetailServiceDetailsActionDetails> actionDetails; 
            private PrivilegeEscalationRoleDetailServiceDetailsActionSummary actionSummary; 
            private String lastAccessedTime; 
            private String RAMCode; 
            private java.util.List<String> serviceCodes; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationRoleDetailServiceDetails model) {
                this.actionDetails = model.actionDetails;
                this.actionSummary = model.actionSummary;
                this.lastAccessedTime = model.lastAccessedTime;
                this.RAMCode = model.RAMCode;
                this.serviceCodes = model.serviceCodes;
            } 

            /**
             * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
             */
            public Builder actionDetails(java.util.List<PrivilegeEscalationRoleDetailServiceDetailsActionDetails> actionDetails) {
                this.actionDetails = actionDetails;
                return this;
            }

            /**
             * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
             */
            public Builder actionSummary(PrivilegeEscalationRoleDetailServiceDetailsActionSummary actionSummary) {
                this.actionSummary = actionSummary;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-15T12:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            /**
             * <p>The RAM code of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ram</p>
             */
            public Builder RAMCode(String RAMCode) {
                this.RAMCode = RAMCode;
                return this;
            }

            /**
             * <p>The list of associated cloud service codes.</p>
             */
            public Builder serviceCodes(java.util.List<String> serviceCodes) {
                this.serviceCodes = serviceCodes;
                return this;
            }

            public PrivilegeEscalationRoleDetailServiceDetails build() {
                return new PrivilegeEscalationRoleDetailServiceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationRoleDetailServiceSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private PrivilegeEscalationRoleDetailServiceSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationRoleDetailServiceSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationRoleDetailServiceSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of cloud services accessible to the RAM identity.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public PrivilegeEscalationRoleDetailServiceSummary build() {
                return new PrivilegeEscalationRoleDetailServiceSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationRoleDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentityDetail")
        private PrivilegeEscalationRoleDetailIdentityDetail identityDetail;

        @com.aliyun.core.annotation.NameInMap("ServiceDetails")
        private java.util.List<PrivilegeEscalationRoleDetailServiceDetails> serviceDetails;

        @com.aliyun.core.annotation.NameInMap("ServiceSummary")
        private PrivilegeEscalationRoleDetailServiceSummary serviceSummary;

        private PrivilegeEscalationRoleDetail(Builder builder) {
            this.identityDetail = builder.identityDetail;
            this.serviceDetails = builder.serviceDetails;
            this.serviceSummary = builder.serviceSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationRoleDetail create() {
            return builder().build();
        }

        /**
         * @return identityDetail
         */
        public PrivilegeEscalationRoleDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        /**
         * @return serviceDetails
         */
        public java.util.List<PrivilegeEscalationRoleDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        /**
         * @return serviceSummary
         */
        public PrivilegeEscalationRoleDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

        public static final class Builder {
            private PrivilegeEscalationRoleDetailIdentityDetail identityDetail; 
            private java.util.List<PrivilegeEscalationRoleDetailServiceDetails> serviceDetails; 
            private PrivilegeEscalationRoleDetailServiceSummary serviceSummary; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationRoleDetail model) {
                this.identityDetail = model.identityDetail;
                this.serviceDetails = model.serviceDetails;
                this.serviceSummary = model.serviceSummary;
            } 

            /**
             * <p>The identity details.</p>
             */
            public Builder identityDetail(PrivilegeEscalationRoleDetailIdentityDetail identityDetail) {
                this.identityDetail = identityDetail;
                return this;
            }

            /**
             * <p>The list of details about the services accessible to the RAM identity.</p>
             */
            public Builder serviceDetails(java.util.List<PrivilegeEscalationRoleDetailServiceDetails> serviceDetails) {
                this.serviceDetails = serviceDetails;
                return this;
            }

            /**
             * <p>The number of services accessible to and accessed by the RAM identity.</p>
             */
            public Builder serviceSummary(PrivilegeEscalationRoleDetailServiceSummary serviceSummary) {
                this.serviceSummary = serviceSummary;
                return this;
            }

            public PrivilegeEscalationRoleDetail build() {
                return new PrivilegeEscalationRoleDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationUserDetailIdentityDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastActiveTime")
        private String lastActiveTime;

        private PrivilegeEscalationUserDetailIdentityDetail(Builder builder) {
            this.createdTime = builder.createdTime;
            this.id = builder.id;
            this.lastActiveTime = builder.lastActiveTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationUserDetailIdentityDetail create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastActiveTime
         */
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

        public static final class Builder {
            private String createdTime; 
            private String id; 
            private String lastActiveTime; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationUserDetailIdentityDetail model) {
                this.createdTime = model.createdTime;
                this.id = model.id;
                this.lastActiveTime = model.lastActiveTime;
            } 

            /**
             * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-01T10:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The unique ID of the identity.</p>
             * 
             * <strong>example:</strong>
             * <p>28877424550****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-20T15:30:00Z</p>
             */
            public Builder lastActiveTime(String lastActiveTime) {
                this.lastActiveTime = lastActiveTime;
                return this;
            }

            public PrivilegeEscalationUserDetailIdentityDetail build() {
                return new PrivilegeEscalationUserDetailIdentityDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationUserDetailServiceDetailsActionDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("IsPrivilege")
        private Boolean isPrivilege;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        private PrivilegeEscalationUserDetailServiceDetailsActionDetails(Builder builder) {
            this.actionName = builder.actionName;
            this.isPrivilege = builder.isPrivilege;
            this.lastAccessedTime = builder.lastAccessedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationUserDetailServiceDetailsActionDetails create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return isPrivilege
         */
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public static final class Builder {
            private String actionName; 
            private Boolean isPrivilege; 
            private String lastAccessedTime; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationUserDetailServiceDetailsActionDetails model) {
                this.actionName = model.actionName;
                this.isPrivilege = model.isPrivilege;
                this.lastAccessedTime = model.lastAccessedTime;
            } 

            /**
             * <p>The action information of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss:GetObject</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>Indicates whether the action is a privileged action.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrivilege(Boolean isPrivilege) {
                this.isPrivilege = isPrivilege;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-10T09:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            public PrivilegeEscalationUserDetailServiceDetailsActionDetails build() {
                return new PrivilegeEscalationUserDetailServiceDetailsActionDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationUserDetailServiceDetailsActionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private PrivilegeEscalationUserDetailServiceDetailsActionSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationUserDetailServiceDetailsActionSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationUserDetailServiceDetailsActionSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The operations that the RAM identity can access under this service.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public PrivilegeEscalationUserDetailServiceDetailsActionSummary build() {
                return new PrivilegeEscalationUserDetailServiceDetailsActionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationUserDetailServiceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionDetails")
        private java.util.List<PrivilegeEscalationUserDetailServiceDetailsActionDetails> actionDetails;

        @com.aliyun.core.annotation.NameInMap("ActionSummary")
        private PrivilegeEscalationUserDetailServiceDetailsActionSummary actionSummary;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        @com.aliyun.core.annotation.NameInMap("RAMCode")
        private String RAMCode;

        @com.aliyun.core.annotation.NameInMap("ServiceCodes")
        private java.util.List<String> serviceCodes;

        private PrivilegeEscalationUserDetailServiceDetails(Builder builder) {
            this.actionDetails = builder.actionDetails;
            this.actionSummary = builder.actionSummary;
            this.lastAccessedTime = builder.lastAccessedTime;
            this.RAMCode = builder.RAMCode;
            this.serviceCodes = builder.serviceCodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationUserDetailServiceDetails create() {
            return builder().build();
        }

        /**
         * @return actionDetails
         */
        public java.util.List<PrivilegeEscalationUserDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        /**
         * @return actionSummary
         */
        public PrivilegeEscalationUserDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        /**
         * @return RAMCode
         */
        public String getRAMCode() {
            return this.RAMCode;
        }

        /**
         * @return serviceCodes
         */
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

        public static final class Builder {
            private java.util.List<PrivilegeEscalationUserDetailServiceDetailsActionDetails> actionDetails; 
            private PrivilegeEscalationUserDetailServiceDetailsActionSummary actionSummary; 
            private String lastAccessedTime; 
            private String RAMCode; 
            private java.util.List<String> serviceCodes; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationUserDetailServiceDetails model) {
                this.actionDetails = model.actionDetails;
                this.actionSummary = model.actionSummary;
                this.lastAccessedTime = model.lastAccessedTime;
                this.RAMCode = model.RAMCode;
                this.serviceCodes = model.serviceCodes;
            } 

            /**
             * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
             */
            public Builder actionDetails(java.util.List<PrivilegeEscalationUserDetailServiceDetailsActionDetails> actionDetails) {
                this.actionDetails = actionDetails;
                return this;
            }

            /**
             * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
             */
            public Builder actionSummary(PrivilegeEscalationUserDetailServiceDetailsActionSummary actionSummary) {
                this.actionSummary = actionSummary;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-15T12:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            /**
             * <p>The RAM code of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ram</p>
             */
            public Builder RAMCode(String RAMCode) {
                this.RAMCode = RAMCode;
                return this;
            }

            /**
             * <p>The list of associated cloud service codes.</p>
             */
            public Builder serviceCodes(java.util.List<String> serviceCodes) {
                this.serviceCodes = serviceCodes;
                return this;
            }

            public PrivilegeEscalationUserDetailServiceDetails build() {
                return new PrivilegeEscalationUserDetailServiceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationUserDetailServiceSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private PrivilegeEscalationUserDetailServiceSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationUserDetailServiceSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationUserDetailServiceSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of cloud services accessible to the RAM identity.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public PrivilegeEscalationUserDetailServiceSummary build() {
                return new PrivilegeEscalationUserDetailServiceSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class PrivilegeEscalationUserDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentityDetail")
        private PrivilegeEscalationUserDetailIdentityDetail identityDetail;

        @com.aliyun.core.annotation.NameInMap("ServiceDetails")
        private java.util.List<PrivilegeEscalationUserDetailServiceDetails> serviceDetails;

        @com.aliyun.core.annotation.NameInMap("ServiceSummary")
        private PrivilegeEscalationUserDetailServiceSummary serviceSummary;

        private PrivilegeEscalationUserDetail(Builder builder) {
            this.identityDetail = builder.identityDetail;
            this.serviceDetails = builder.serviceDetails;
            this.serviceSummary = builder.serviceSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivilegeEscalationUserDetail create() {
            return builder().build();
        }

        /**
         * @return identityDetail
         */
        public PrivilegeEscalationUserDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        /**
         * @return serviceDetails
         */
        public java.util.List<PrivilegeEscalationUserDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        /**
         * @return serviceSummary
         */
        public PrivilegeEscalationUserDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

        public static final class Builder {
            private PrivilegeEscalationUserDetailIdentityDetail identityDetail; 
            private java.util.List<PrivilegeEscalationUserDetailServiceDetails> serviceDetails; 
            private PrivilegeEscalationUserDetailServiceSummary serviceSummary; 

            private Builder() {
            } 

            private Builder(PrivilegeEscalationUserDetail model) {
                this.identityDetail = model.identityDetail;
                this.serviceDetails = model.serviceDetails;
                this.serviceSummary = model.serviceSummary;
            } 

            /**
             * <p>The identity details.</p>
             */
            public Builder identityDetail(PrivilegeEscalationUserDetailIdentityDetail identityDetail) {
                this.identityDetail = identityDetail;
                return this;
            }

            /**
             * <p>The list of details about the services accessible to the RAM identity.</p>
             */
            public Builder serviceDetails(java.util.List<PrivilegeEscalationUserDetailServiceDetails> serviceDetails) {
                this.serviceDetails = serviceDetails;
                return this;
            }

            /**
             * <p>The number of services accessible to and accessed by the RAM identity.</p>
             */
            public Builder serviceSummary(PrivilegeEscalationUserDetailServiceSummary serviceSummary) {
                this.serviceSummary = serviceSummary;
                return this;
            }

            public PrivilegeEscalationUserDetail build() {
                return new PrivilegeEscalationUserDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperRoleDetailIdentityDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastActiveTime")
        private String lastActiveTime;

        private SuperRoleDetailIdentityDetail(Builder builder) {
            this.createdTime = builder.createdTime;
            this.id = builder.id;
            this.lastActiveTime = builder.lastActiveTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperRoleDetailIdentityDetail create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastActiveTime
         */
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

        public static final class Builder {
            private String createdTime; 
            private String id; 
            private String lastActiveTime; 

            private Builder() {
            } 

            private Builder(SuperRoleDetailIdentityDetail model) {
                this.createdTime = model.createdTime;
                this.id = model.id;
                this.lastActiveTime = model.lastActiveTime;
            } 

            /**
             * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-01T10:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The unique ID of the identity.</p>
             * 
             * <strong>example:</strong>
             * <p>28877424550****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-20T15:30:00Z</p>
             */
            public Builder lastActiveTime(String lastActiveTime) {
                this.lastActiveTime = lastActiveTime;
                return this;
            }

            public SuperRoleDetailIdentityDetail build() {
                return new SuperRoleDetailIdentityDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperRoleDetailServiceDetailsActionDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("IsPrivilege")
        private Boolean isPrivilege;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        private SuperRoleDetailServiceDetailsActionDetails(Builder builder) {
            this.actionName = builder.actionName;
            this.isPrivilege = builder.isPrivilege;
            this.lastAccessedTime = builder.lastAccessedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperRoleDetailServiceDetailsActionDetails create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return isPrivilege
         */
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public static final class Builder {
            private String actionName; 
            private Boolean isPrivilege; 
            private String lastAccessedTime; 

            private Builder() {
            } 

            private Builder(SuperRoleDetailServiceDetailsActionDetails model) {
                this.actionName = model.actionName;
                this.isPrivilege = model.isPrivilege;
                this.lastAccessedTime = model.lastAccessedTime;
            } 

            /**
             * <p>The action information of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss:GetObject</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>Indicates whether the action is a privileged action.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrivilege(Boolean isPrivilege) {
                this.isPrivilege = isPrivilege;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-10T09:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            public SuperRoleDetailServiceDetailsActionDetails build() {
                return new SuperRoleDetailServiceDetailsActionDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperRoleDetailServiceDetailsActionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private SuperRoleDetailServiceDetailsActionSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperRoleDetailServiceDetailsActionSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(SuperRoleDetailServiceDetailsActionSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The operations that the RAM identity can access under this service.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public SuperRoleDetailServiceDetailsActionSummary build() {
                return new SuperRoleDetailServiceDetailsActionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperRoleDetailServiceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionDetails")
        private java.util.List<SuperRoleDetailServiceDetailsActionDetails> actionDetails;

        @com.aliyun.core.annotation.NameInMap("ActionSummary")
        private SuperRoleDetailServiceDetailsActionSummary actionSummary;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        @com.aliyun.core.annotation.NameInMap("RAMCode")
        private String RAMCode;

        @com.aliyun.core.annotation.NameInMap("ServiceCodes")
        private java.util.List<String> serviceCodes;

        private SuperRoleDetailServiceDetails(Builder builder) {
            this.actionDetails = builder.actionDetails;
            this.actionSummary = builder.actionSummary;
            this.lastAccessedTime = builder.lastAccessedTime;
            this.RAMCode = builder.RAMCode;
            this.serviceCodes = builder.serviceCodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperRoleDetailServiceDetails create() {
            return builder().build();
        }

        /**
         * @return actionDetails
         */
        public java.util.List<SuperRoleDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        /**
         * @return actionSummary
         */
        public SuperRoleDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        /**
         * @return RAMCode
         */
        public String getRAMCode() {
            return this.RAMCode;
        }

        /**
         * @return serviceCodes
         */
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

        public static final class Builder {
            private java.util.List<SuperRoleDetailServiceDetailsActionDetails> actionDetails; 
            private SuperRoleDetailServiceDetailsActionSummary actionSummary; 
            private String lastAccessedTime; 
            private String RAMCode; 
            private java.util.List<String> serviceCodes; 

            private Builder() {
            } 

            private Builder(SuperRoleDetailServiceDetails model) {
                this.actionDetails = model.actionDetails;
                this.actionSummary = model.actionSummary;
                this.lastAccessedTime = model.lastAccessedTime;
                this.RAMCode = model.RAMCode;
                this.serviceCodes = model.serviceCodes;
            } 

            /**
             * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
             */
            public Builder actionDetails(java.util.List<SuperRoleDetailServiceDetailsActionDetails> actionDetails) {
                this.actionDetails = actionDetails;
                return this;
            }

            /**
             * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
             */
            public Builder actionSummary(SuperRoleDetailServiceDetailsActionSummary actionSummary) {
                this.actionSummary = actionSummary;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-15T12:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            /**
             * <p>The RAM code of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ram</p>
             */
            public Builder RAMCode(String RAMCode) {
                this.RAMCode = RAMCode;
                return this;
            }

            /**
             * <p>The list of associated cloud service codes.</p>
             */
            public Builder serviceCodes(java.util.List<String> serviceCodes) {
                this.serviceCodes = serviceCodes;
                return this;
            }

            public SuperRoleDetailServiceDetails build() {
                return new SuperRoleDetailServiceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperRoleDetailServiceSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private SuperRoleDetailServiceSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperRoleDetailServiceSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(SuperRoleDetailServiceSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of cloud services accessible to the RAM identity.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public SuperRoleDetailServiceSummary build() {
                return new SuperRoleDetailServiceSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperRoleDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentityDetail")
        private SuperRoleDetailIdentityDetail identityDetail;

        @com.aliyun.core.annotation.NameInMap("ServiceDetails")
        private java.util.List<SuperRoleDetailServiceDetails> serviceDetails;

        @com.aliyun.core.annotation.NameInMap("ServiceSummary")
        private SuperRoleDetailServiceSummary serviceSummary;

        private SuperRoleDetail(Builder builder) {
            this.identityDetail = builder.identityDetail;
            this.serviceDetails = builder.serviceDetails;
            this.serviceSummary = builder.serviceSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperRoleDetail create() {
            return builder().build();
        }

        /**
         * @return identityDetail
         */
        public SuperRoleDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        /**
         * @return serviceDetails
         */
        public java.util.List<SuperRoleDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        /**
         * @return serviceSummary
         */
        public SuperRoleDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

        public static final class Builder {
            private SuperRoleDetailIdentityDetail identityDetail; 
            private java.util.List<SuperRoleDetailServiceDetails> serviceDetails; 
            private SuperRoleDetailServiceSummary serviceSummary; 

            private Builder() {
            } 

            private Builder(SuperRoleDetail model) {
                this.identityDetail = model.identityDetail;
                this.serviceDetails = model.serviceDetails;
                this.serviceSummary = model.serviceSummary;
            } 

            /**
             * <p>The identity details.</p>
             */
            public Builder identityDetail(SuperRoleDetailIdentityDetail identityDetail) {
                this.identityDetail = identityDetail;
                return this;
            }

            /**
             * <p>The list of details about the services accessible to the RAM identity.</p>
             */
            public Builder serviceDetails(java.util.List<SuperRoleDetailServiceDetails> serviceDetails) {
                this.serviceDetails = serviceDetails;
                return this;
            }

            /**
             * <p>The number of services accessible to and accessed by the RAM identity.</p>
             */
            public Builder serviceSummary(SuperRoleDetailServiceSummary serviceSummary) {
                this.serviceSummary = serviceSummary;
                return this;
            }

            public SuperRoleDetail build() {
                return new SuperRoleDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperUserDetailIdentityDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("LastActiveTime")
        private String lastActiveTime;

        private SuperUserDetailIdentityDetail(Builder builder) {
            this.createdTime = builder.createdTime;
            this.id = builder.id;
            this.lastActiveTime = builder.lastActiveTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperUserDetailIdentityDetail create() {
            return builder().build();
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return lastActiveTime
         */
        public String getLastActiveTime() {
            return this.lastActiveTime;
        }

        public static final class Builder {
            private String createdTime; 
            private String id; 
            private String lastActiveTime; 

            private Builder() {
            } 

            private Builder(SuperUserDetailIdentityDetail model) {
                this.createdTime = model.createdTime;
                this.id = model.id;
                this.lastActiveTime = model.lastActiveTime;
            } 

            /**
             * <p>The time when the identity (RAM user or role) was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-06-01T10:00:00Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The unique ID of the identity.</p>
             * 
             * <strong>example:</strong>
             * <p>28877424550******</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The time when the identity was last active. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-20T15:30:00Z</p>
             */
            public Builder lastActiveTime(String lastActiveTime) {
                this.lastActiveTime = lastActiveTime;
                return this;
            }

            public SuperUserDetailIdentityDetail build() {
                return new SuperUserDetailIdentityDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperUserDetailServiceDetailsActionDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionName")
        private String actionName;

        @com.aliyun.core.annotation.NameInMap("IsPrivilege")
        private Boolean isPrivilege;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        private SuperUserDetailServiceDetailsActionDetails(Builder builder) {
            this.actionName = builder.actionName;
            this.isPrivilege = builder.isPrivilege;
            this.lastAccessedTime = builder.lastAccessedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperUserDetailServiceDetailsActionDetails create() {
            return builder().build();
        }

        /**
         * @return actionName
         */
        public String getActionName() {
            return this.actionName;
        }

        /**
         * @return isPrivilege
         */
        public Boolean getIsPrivilege() {
            return this.isPrivilege;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        public static final class Builder {
            private String actionName; 
            private Boolean isPrivilege; 
            private String lastAccessedTime; 

            private Builder() {
            } 

            private Builder(SuperUserDetailServiceDetailsActionDetails model) {
                this.actionName = model.actionName;
                this.isPrivilege = model.isPrivilege;
                this.lastAccessedTime = model.lastAccessedTime;
            } 

            /**
             * <p>The action information of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>oss:GetObject</p>
             */
            public Builder actionName(String actionName) {
                this.actionName = actionName;
                return this;
            }

            /**
             * <p>Indicates whether the action is a privileged action.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrivilege(Boolean isPrivilege) {
                this.isPrivilege = isPrivilege;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the action. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-10T09:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            public SuperUserDetailServiceDetailsActionDetails build() {
                return new SuperUserDetailServiceDetailsActionDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperUserDetailServiceDetailsActionSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private SuperUserDetailServiceDetailsActionSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperUserDetailServiceDetailsActionSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(SuperUserDetailServiceDetailsActionSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of actions accessed by the RAM identity under the service within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The operations that the RAM identity can access under this service.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public SuperUserDetailServiceDetailsActionSummary build() {
                return new SuperUserDetailServiceDetailsActionSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperUserDetailServiceDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ActionDetails")
        private java.util.List<SuperUserDetailServiceDetailsActionDetails> actionDetails;

        @com.aliyun.core.annotation.NameInMap("ActionSummary")
        private SuperUserDetailServiceDetailsActionSummary actionSummary;

        @com.aliyun.core.annotation.NameInMap("LastAccessedTime")
        private String lastAccessedTime;

        @com.aliyun.core.annotation.NameInMap("RAMCode")
        private String RAMCode;

        @com.aliyun.core.annotation.NameInMap("ServiceCodes")
        private java.util.List<String> serviceCodes;

        private SuperUserDetailServiceDetails(Builder builder) {
            this.actionDetails = builder.actionDetails;
            this.actionSummary = builder.actionSummary;
            this.lastAccessedTime = builder.lastAccessedTime;
            this.RAMCode = builder.RAMCode;
            this.serviceCodes = builder.serviceCodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperUserDetailServiceDetails create() {
            return builder().build();
        }

        /**
         * @return actionDetails
         */
        public java.util.List<SuperUserDetailServiceDetailsActionDetails> getActionDetails() {
            return this.actionDetails;
        }

        /**
         * @return actionSummary
         */
        public SuperUserDetailServiceDetailsActionSummary getActionSummary() {
            return this.actionSummary;
        }

        /**
         * @return lastAccessedTime
         */
        public String getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        /**
         * @return RAMCode
         */
        public String getRAMCode() {
            return this.RAMCode;
        }

        /**
         * @return serviceCodes
         */
        public java.util.List<String> getServiceCodes() {
            return this.serviceCodes;
        }

        public static final class Builder {
            private java.util.List<SuperUserDetailServiceDetailsActionDetails> actionDetails; 
            private SuperUserDetailServiceDetailsActionSummary actionSummary; 
            private String lastAccessedTime; 
            private String RAMCode; 
            private java.util.List<String> serviceCodes; 

            private Builder() {
            } 

            private Builder(SuperUserDetailServiceDetails model) {
                this.actionDetails = model.actionDetails;
                this.actionSummary = model.actionSummary;
                this.lastAccessedTime = model.lastAccessedTime;
                this.RAMCode = model.RAMCode;
                this.serviceCodes = model.serviceCodes;
            } 

            /**
             * <p>The list of details about the actions accessible to the RAM identity under the service.</p>
             */
            public Builder actionDetails(java.util.List<SuperUserDetailServiceDetailsActionDetails> actionDetails) {
                this.actionDetails = actionDetails;
                return this;
            }

            /**
             * <p>The number of actions accessible to and accessed by the RAM identity under the service.</p>
             */
            public Builder actionSummary(SuperUserDetailServiceDetailsActionSummary actionSummary) {
                this.actionSummary = actionSummary;
                return this;
            }

            /**
             * <p>The date and time when the RAM identity last attempted to access the service. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-01-15T12:00:00Z</p>
             */
            public Builder lastAccessedTime(String lastAccessedTime) {
                this.lastAccessedTime = lastAccessedTime;
                return this;
            }

            /**
             * <p>The RAM code of the cloud service.</p>
             * 
             * <strong>example:</strong>
             * <p>ram</p>
             */
            public Builder RAMCode(String RAMCode) {
                this.RAMCode = RAMCode;
                return this;
            }

            /**
             * <p>The list of associated cloud service codes.</p>
             */
            public Builder serviceCodes(java.util.List<String> serviceCodes) {
                this.serviceCodes = serviceCodes;
                return this;
            }

            public SuperUserDetailServiceDetails build() {
                return new SuperUserDetailServiceDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperUserDetailServiceSummary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Accessed")
        private Integer accessed;

        @com.aliyun.core.annotation.NameInMap("Granted")
        private Integer granted;

        private SuperUserDetailServiceSummary(Builder builder) {
            this.accessed = builder.accessed;
            this.granted = builder.granted;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperUserDetailServiceSummary create() {
            return builder().build();
        }

        /**
         * @return accessed
         */
        public Integer getAccessed() {
            return this.accessed;
        }

        /**
         * @return granted
         */
        public Integer getGranted() {
            return this.granted;
        }

        public static final class Builder {
            private Integer accessed; 
            private Integer granted; 

            private Builder() {
            } 

            private Builder(SuperUserDetailServiceSummary model) {
                this.accessed = model.accessed;
                this.granted = model.granted;
            } 

            /**
             * <p>The number of cloud services accessed by the RAM identity within the calculation period.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder accessed(Integer accessed) {
                this.accessed = accessed;
                return this;
            }

            /**
             * <p>The number of cloud services accessible to the RAM identity.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder granted(Integer granted) {
                this.granted = granted;
                return this;
            }

            public SuperUserDetailServiceSummary build() {
                return new SuperUserDetailServiceSummary(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class SuperUserDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IdentityDetail")
        private SuperUserDetailIdentityDetail identityDetail;

        @com.aliyun.core.annotation.NameInMap("ServiceDetails")
        private java.util.List<SuperUserDetailServiceDetails> serviceDetails;

        @com.aliyun.core.annotation.NameInMap("ServiceSummary")
        private SuperUserDetailServiceSummary serviceSummary;

        private SuperUserDetail(Builder builder) {
            this.identityDetail = builder.identityDetail;
            this.serviceDetails = builder.serviceDetails;
            this.serviceSummary = builder.serviceSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SuperUserDetail create() {
            return builder().build();
        }

        /**
         * @return identityDetail
         */
        public SuperUserDetailIdentityDetail getIdentityDetail() {
            return this.identityDetail;
        }

        /**
         * @return serviceDetails
         */
        public java.util.List<SuperUserDetailServiceDetails> getServiceDetails() {
            return this.serviceDetails;
        }

        /**
         * @return serviceSummary
         */
        public SuperUserDetailServiceSummary getServiceSummary() {
            return this.serviceSummary;
        }

        public static final class Builder {
            private SuperUserDetailIdentityDetail identityDetail; 
            private java.util.List<SuperUserDetailServiceDetails> serviceDetails; 
            private SuperUserDetailServiceSummary serviceSummary; 

            private Builder() {
            } 

            private Builder(SuperUserDetail model) {
                this.identityDetail = model.identityDetail;
                this.serviceDetails = model.serviceDetails;
                this.serviceSummary = model.serviceSummary;
            } 

            /**
             * <p>The identity details.</p>
             */
            public Builder identityDetail(SuperUserDetailIdentityDetail identityDetail) {
                this.identityDetail = identityDetail;
                return this;
            }

            /**
             * <p>The list of details about the services accessible to the RAM identity.</p>
             */
            public Builder serviceDetails(java.util.List<SuperUserDetailServiceDetails> serviceDetails) {
                this.serviceDetails = serviceDetails;
                return this;
            }

            /**
             * <p>The number of services accessible to and accessed by the RAM identity.</p>
             */
            public Builder serviceSummary(SuperUserDetailServiceSummary serviceSummary) {
                this.serviceSummary = serviceSummary;
                return this;
            }

            public SuperUserDetail build() {
                return new SuperUserDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class FindingDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExternalAccessDetail")
        private ExternalAccessDetail externalAccessDetail;

        @com.aliyun.core.annotation.NameInMap("InactiveRoleDetail")
        private InactiveRoleDetail inactiveRoleDetail;

        @com.aliyun.core.annotation.NameInMap("InactiveUserDetail")
        private InactiveUserDetail inactiveUserDetail;

        @com.aliyun.core.annotation.NameInMap("OverPrivilegedRoleDetail")
        private OverPrivilegedRoleDetail overPrivilegedRoleDetail;

        @com.aliyun.core.annotation.NameInMap("OverPrivilegedUserDetail")
        private OverPrivilegedUserDetail overPrivilegedUserDetail;

        @com.aliyun.core.annotation.NameInMap("PrivilegeEscalationRoleDetail")
        private PrivilegeEscalationRoleDetail privilegeEscalationRoleDetail;

        @com.aliyun.core.annotation.NameInMap("PrivilegeEscalationUserDetail")
        private PrivilegeEscalationUserDetail privilegeEscalationUserDetail;

        @com.aliyun.core.annotation.NameInMap("SuperRoleDetail")
        private SuperRoleDetail superRoleDetail;

        @com.aliyun.core.annotation.NameInMap("SuperUserDetail")
        private SuperUserDetail superUserDetail;

        private FindingDetail(Builder builder) {
            this.externalAccessDetail = builder.externalAccessDetail;
            this.inactiveRoleDetail = builder.inactiveRoleDetail;
            this.inactiveUserDetail = builder.inactiveUserDetail;
            this.overPrivilegedRoleDetail = builder.overPrivilegedRoleDetail;
            this.overPrivilegedUserDetail = builder.overPrivilegedUserDetail;
            this.privilegeEscalationRoleDetail = builder.privilegeEscalationRoleDetail;
            this.privilegeEscalationUserDetail = builder.privilegeEscalationUserDetail;
            this.superRoleDetail = builder.superRoleDetail;
            this.superUserDetail = builder.superUserDetail;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FindingDetail create() {
            return builder().build();
        }

        /**
         * @return externalAccessDetail
         */
        public ExternalAccessDetail getExternalAccessDetail() {
            return this.externalAccessDetail;
        }

        /**
         * @return inactiveRoleDetail
         */
        public InactiveRoleDetail getInactiveRoleDetail() {
            return this.inactiveRoleDetail;
        }

        /**
         * @return inactiveUserDetail
         */
        public InactiveUserDetail getInactiveUserDetail() {
            return this.inactiveUserDetail;
        }

        /**
         * @return overPrivilegedRoleDetail
         */
        public OverPrivilegedRoleDetail getOverPrivilegedRoleDetail() {
            return this.overPrivilegedRoleDetail;
        }

        /**
         * @return overPrivilegedUserDetail
         */
        public OverPrivilegedUserDetail getOverPrivilegedUserDetail() {
            return this.overPrivilegedUserDetail;
        }

        /**
         * @return privilegeEscalationRoleDetail
         */
        public PrivilegeEscalationRoleDetail getPrivilegeEscalationRoleDetail() {
            return this.privilegeEscalationRoleDetail;
        }

        /**
         * @return privilegeEscalationUserDetail
         */
        public PrivilegeEscalationUserDetail getPrivilegeEscalationUserDetail() {
            return this.privilegeEscalationUserDetail;
        }

        /**
         * @return superRoleDetail
         */
        public SuperRoleDetail getSuperRoleDetail() {
            return this.superRoleDetail;
        }

        /**
         * @return superUserDetail
         */
        public SuperUserDetail getSuperUserDetail() {
            return this.superUserDetail;
        }

        public static final class Builder {
            private ExternalAccessDetail externalAccessDetail; 
            private InactiveRoleDetail inactiveRoleDetail; 
            private InactiveUserDetail inactiveUserDetail; 
            private OverPrivilegedRoleDetail overPrivilegedRoleDetail; 
            private OverPrivilegedUserDetail overPrivilegedUserDetail; 
            private PrivilegeEscalationRoleDetail privilegeEscalationRoleDetail; 
            private PrivilegeEscalationUserDetail privilegeEscalationUserDetail; 
            private SuperRoleDetail superRoleDetail; 
            private SuperUserDetail superUserDetail; 

            private Builder() {
            } 

            private Builder(FindingDetail model) {
                this.externalAccessDetail = model.externalAccessDetail;
                this.inactiveRoleDetail = model.inactiveRoleDetail;
                this.inactiveUserDetail = model.inactiveUserDetail;
                this.overPrivilegedRoleDetail = model.overPrivilegedRoleDetail;
                this.overPrivilegedUserDetail = model.overPrivilegedUserDetail;
                this.privilegeEscalationRoleDetail = model.privilegeEscalationRoleDetail;
                this.privilegeEscalationUserDetail = model.privilegeEscalationUserDetail;
                this.superRoleDetail = model.superRoleDetail;
                this.superUserDetail = model.superUserDetail;
            } 

            /**
             * <p>The details of the external access analysis type.</p>
             */
            public Builder externalAccessDetail(ExternalAccessDetail externalAccessDetail) {
                this.externalAccessDetail = externalAccessDetail;
                return this;
            }

            /**
             * <p>The details of the inactive role type.</p>
             */
            public Builder inactiveRoleDetail(InactiveRoleDetail inactiveRoleDetail) {
                this.inactiveRoleDetail = inactiveRoleDetail;
                return this;
            }

            /**
             * <p>The details of the inactive user type.</p>
             */
            public Builder inactiveUserDetail(InactiveUserDetail inactiveUserDetail) {
                this.inactiveUserDetail = inactiveUserDetail;
                return this;
            }

            /**
             * <p>The details of the over-privileged role type.</p>
             */
            public Builder overPrivilegedRoleDetail(OverPrivilegedRoleDetail overPrivilegedRoleDetail) {
                this.overPrivilegedRoleDetail = overPrivilegedRoleDetail;
                return this;
            }

            /**
             * <p>The details of the over-authorization user type.</p>
             */
            public Builder overPrivilegedUserDetail(OverPrivilegedUserDetail overPrivilegedUserDetail) {
                this.overPrivilegedUserDetail = overPrivilegedUserDetail;
                return this;
            }

            /**
             * <p>The details of the privilege escalation role type.</p>
             */
            public Builder privilegeEscalationRoleDetail(PrivilegeEscalationRoleDetail privilegeEscalationRoleDetail) {
                this.privilegeEscalationRoleDetail = privilegeEscalationRoleDetail;
                return this;
            }

            /**
             * <p>The details of the privilege escalation user type.</p>
             */
            public Builder privilegeEscalationUserDetail(PrivilegeEscalationUserDetail privilegeEscalationUserDetail) {
                this.privilegeEscalationUserDetail = privilegeEscalationUserDetail;
                return this;
            }

            /**
             * <p>The details of the super administrator role type.</p>
             */
            public Builder superRoleDetail(SuperRoleDetail superRoleDetail) {
                this.superRoleDetail = superRoleDetail;
                return this;
            }

            /**
             * <p>The details of the super administrator user type.</p>
             */
            public Builder superUserDetail(SuperUserDetail superUserDetail) {
                this.superUserDetail = superUserDetail;
                return this;
            }

            public FindingDetail build() {
                return new FindingDetail(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetFindingResponseBody} extends {@link TeaModel}
     *
     * <p>GetFindingResponseBody</p>
     */
    public static class Finding extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnalyzedTime")
        private String analyzedTime;

        @com.aliyun.core.annotation.NameInMap("CreatedTime")
        private String createdTime;

        @com.aliyun.core.annotation.NameInMap("Error")
        private String error;

        @com.aliyun.core.annotation.NameInMap("FindingDetail")
        private FindingDetail findingDetail;

        @com.aliyun.core.annotation.NameInMap("FindingType")
        private String findingType;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("ResourceArn")
        private String resourceArn;

        @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
        private String resourceOwnerAccount;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdatedTime")
        private String updatedTime;

        private Finding(Builder builder) {
            this.analyzedTime = builder.analyzedTime;
            this.createdTime = builder.createdTime;
            this.error = builder.error;
            this.findingDetail = builder.findingDetail;
            this.findingType = builder.findingType;
            this.id = builder.id;
            this.resourceArn = builder.resourceArn;
            this.resourceOwnerAccount = builder.resourceOwnerAccount;
            this.resourceType = builder.resourceType;
            this.status = builder.status;
            this.updatedTime = builder.updatedTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Finding create() {
            return builder().build();
        }

        /**
         * @return analyzedTime
         */
        public String getAnalyzedTime() {
            return this.analyzedTime;
        }

        /**
         * @return createdTime
         */
        public String getCreatedTime() {
            return this.createdTime;
        }

        /**
         * @return error
         */
        public String getError() {
            return this.error;
        }

        /**
         * @return findingDetail
         */
        public FindingDetail getFindingDetail() {
            return this.findingDetail;
        }

        /**
         * @return findingType
         */
        public String getFindingType() {
            return this.findingType;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return resourceArn
         */
        public String getResourceArn() {
            return this.resourceArn;
        }

        /**
         * @return resourceOwnerAccount
         */
        public String getResourceOwnerAccount() {
            return this.resourceOwnerAccount;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updatedTime
         */
        public String getUpdatedTime() {
            return this.updatedTime;
        }

        public static final class Builder {
            private String analyzedTime; 
            private String createdTime; 
            private String error; 
            private FindingDetail findingDetail; 
            private String findingType; 
            private String id; 
            private String resourceArn; 
            private String resourceOwnerAccount; 
            private String resourceType; 
            private String status; 
            private String updatedTime; 

            private Builder() {
            } 

            private Builder(Finding model) {
                this.analyzedTime = model.analyzedTime;
                this.createdTime = model.createdTime;
                this.error = model.error;
                this.findingDetail = model.findingDetail;
                this.findingType = model.findingType;
                this.id = model.id;
                this.resourceArn = model.resourceArn;
                this.resourceOwnerAccount = model.resourceOwnerAccount;
                this.resourceType = model.resourceType;
                this.status = model.status;
                this.updatedTime = model.updatedTime;
            } 

            /**
             * <p>The time when the resource was last analyzed. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18T10:35:36Z</p>
             */
            public Builder analyzedTime(String analyzedTime) {
                this.analyzedTime = analyzedTime;
                return this;
            }

            /**
             * <p>The time when the finding for the resource was created. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-18T10:35:36Z</p>
             */
            public Builder createdTime(String createdTime) {
                this.createdTime = createdTime;
                return this;
            }

            /**
             * <p>The error message during the analysis process. The value is null if no error occurs.</p>
             * 
             * <strong>example:</strong>
             * <p>ACCESS_DENIED</p>
             */
            public Builder error(String error) {
                this.error = error;
                return this;
            }

            /**
             * <p>The finding details.</p>
             */
            public Builder findingDetail(FindingDetail findingDetail) {
                this.findingDetail = findingDetail;
                return this;
            }

            /**
             * <p>The type of the finding.</p>
             * 
             * <strong>example:</strong>
             * <p>PrivilegeEscalationUser</p>
             */
            public Builder findingType(String findingType) {
                this.findingType = findingType;
                return this;
            }

            /**
             * <p>Finding Id</p>
             * 
             * <strong>example:</strong>
             * <p>da167948-446e-4df8-b8cb-159a3930f148</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ARN of the resource.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1234567890123:user/user-example</p>
             */
            public Builder resourceArn(String resourceArn) {
                this.resourceArn = resourceArn;
                return this;
            }

            /**
             * <p>The ID of the account that owns the resource analyzed by the finding.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123</p>
             */
            public Builder resourceOwnerAccount(String resourceOwnerAccount) {
                this.resourceOwnerAccount = resourceOwnerAccount;
                return this;
            }

            /**
             * <p>The type of the resource, formatted as the unified identifier definition for Alibaba Cloud resources.</p>
             * 
             * <strong>example:</strong>
             * <p>ACS::RAM::User</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            /**
             * <p>The status of the finding.</p>
             * 
             * <strong>example:</strong>
             * <p>Active</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the finding for the resource was updated. The time is in ISO 8601 format and the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-05-19T02:25:51Z</p>
             */
            public Builder updatedTime(String updatedTime) {
                this.updatedTime = updatedTime;
                return this;
            }

            public Finding build() {
                return new Finding(this);
            } 

        } 

    }
}
