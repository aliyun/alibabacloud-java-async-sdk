// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dms20250414.models;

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
 * {@link DataAgentApplication} extends {@link TeaModel}
 *
 * <p>DataAgentApplication</p>
 */
public class DataAgentApplication extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AgentId")
    private String agentId;

    @com.aliyun.core.annotation.NameInMap("AppId")
    private String appId;

    @com.aliyun.core.annotation.NameInMap("AppName")
    private String appName;

    @com.aliyun.core.annotation.NameInMap("AppUrl")
    private String appUrl;

    @com.aliyun.core.annotation.NameInMap("ApplicationExtraInfo")
    private String applicationExtraInfo;

    @com.aliyun.core.annotation.NameInMap("ApplicationRevision")
    private Long applicationRevision;

    @com.aliyun.core.annotation.NameInMap("AvailabilityErrorCode")
    private String availabilityErrorCode;

    @com.aliyun.core.annotation.NameInMap("AvailabilityErrorMessage")
    private String availabilityErrorMessage;

    @com.aliyun.core.annotation.NameInMap("CreatorName")
    private String creatorName;

    @com.aliyun.core.annotation.NameInMap("CreatorUid")
    private String creatorUid;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("GmtCreated")
    private String gmtCreated;

    @com.aliyun.core.annotation.NameInMap("GmtModified")
    private String gmtModified;

    @com.aliyun.core.annotation.NameInMap("LastRequest")
    private LastRequest lastRequest;

    @com.aliyun.core.annotation.NameInMap("MainUid")
    private String mainUid;

    @com.aliyun.core.annotation.NameInMap("NetworkMode")
    private String networkMode;

    @com.aliyun.core.annotation.NameInMap("ObservationStale")
    private Boolean observationStale;

    @com.aliyun.core.annotation.NameInMap("PublicAccessEnabled")
    private Boolean publicAccessEnabled;

    @com.aliyun.core.annotation.NameInMap("Ready")
    private Boolean ready;

    @com.aliyun.core.annotation.NameInMap("Region")
    private String region;

    @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
    private String securityGroupId;

    @com.aliyun.core.annotation.NameInMap("SessionId")
    private String sessionId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("VSwitchId")
    private String vSwitchId;

    @com.aliyun.core.annotation.NameInMap("VersionNo")
    private String versionNo;

    @com.aliyun.core.annotation.NameInMap("VpcId")
    private String vpcId;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private DataAgentApplication(Builder builder) {
        this.agentId = builder.agentId;
        this.appId = builder.appId;
        this.appName = builder.appName;
        this.appUrl = builder.appUrl;
        this.applicationExtraInfo = builder.applicationExtraInfo;
        this.applicationRevision = builder.applicationRevision;
        this.availabilityErrorCode = builder.availabilityErrorCode;
        this.availabilityErrorMessage = builder.availabilityErrorMessage;
        this.creatorName = builder.creatorName;
        this.creatorUid = builder.creatorUid;
        this.description = builder.description;
        this.gmtCreated = builder.gmtCreated;
        this.gmtModified = builder.gmtModified;
        this.lastRequest = builder.lastRequest;
        this.mainUid = builder.mainUid;
        this.networkMode = builder.networkMode;
        this.observationStale = builder.observationStale;
        this.publicAccessEnabled = builder.publicAccessEnabled;
        this.ready = builder.ready;
        this.region = builder.region;
        this.securityGroupId = builder.securityGroupId;
        this.sessionId = builder.sessionId;
        this.status = builder.status;
        this.vSwitchId = builder.vSwitchId;
        this.versionNo = builder.versionNo;
        this.vpcId = builder.vpcId;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DataAgentApplication create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentId
     */
    public String getAgentId() {
        return this.agentId;
    }

    /**
     * @return appId
     */
    public String getAppId() {
        return this.appId;
    }

    /**
     * @return appName
     */
    public String getAppName() {
        return this.appName;
    }

    /**
     * @return appUrl
     */
    public String getAppUrl() {
        return this.appUrl;
    }

    /**
     * @return applicationExtraInfo
     */
    public String getApplicationExtraInfo() {
        return this.applicationExtraInfo;
    }

    /**
     * @return applicationRevision
     */
    public Long getApplicationRevision() {
        return this.applicationRevision;
    }

    /**
     * @return availabilityErrorCode
     */
    public String getAvailabilityErrorCode() {
        return this.availabilityErrorCode;
    }

    /**
     * @return availabilityErrorMessage
     */
    public String getAvailabilityErrorMessage() {
        return this.availabilityErrorMessage;
    }

    /**
     * @return creatorName
     */
    public String getCreatorName() {
        return this.creatorName;
    }

    /**
     * @return creatorUid
     */
    public String getCreatorUid() {
        return this.creatorUid;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return gmtCreated
     */
    public String getGmtCreated() {
        return this.gmtCreated;
    }

    /**
     * @return gmtModified
     */
    public String getGmtModified() {
        return this.gmtModified;
    }

    /**
     * @return lastRequest
     */
    public LastRequest getLastRequest() {
        return this.lastRequest;
    }

    /**
     * @return mainUid
     */
    public String getMainUid() {
        return this.mainUid;
    }

    /**
     * @return networkMode
     */
    public String getNetworkMode() {
        return this.networkMode;
    }

    /**
     * @return observationStale
     */
    public Boolean getObservationStale() {
        return this.observationStale;
    }

    /**
     * @return publicAccessEnabled
     */
    public Boolean getPublicAccessEnabled() {
        return this.publicAccessEnabled;
    }

    /**
     * @return ready
     */
    public Boolean getReady() {
        return this.ready;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return securityGroupId
     */
    public String getSecurityGroupId() {
        return this.securityGroupId;
    }

    /**
     * @return sessionId
     */
    public String getSessionId() {
        return this.sessionId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return vSwitchId
     */
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    /**
     * @return versionNo
     */
    public String getVersionNo() {
        return this.versionNo;
    }

    /**
     * @return vpcId
     */
    public String getVpcId() {
        return this.vpcId;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder {
        private String agentId; 
        private String appId; 
        private String appName; 
        private String appUrl; 
        private String applicationExtraInfo; 
        private Long applicationRevision; 
        private String availabilityErrorCode; 
        private String availabilityErrorMessage; 
        private String creatorName; 
        private String creatorUid; 
        private String description; 
        private String gmtCreated; 
        private String gmtModified; 
        private LastRequest lastRequest; 
        private String mainUid; 
        private String networkMode; 
        private Boolean observationStale; 
        private Boolean publicAccessEnabled; 
        private Boolean ready; 
        private String region; 
        private String securityGroupId; 
        private String sessionId; 
        private String status; 
        private String vSwitchId; 
        private String versionNo; 
        private String vpcId; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(DataAgentApplication model) {
            this.agentId = model.agentId;
            this.appId = model.appId;
            this.appName = model.appName;
            this.appUrl = model.appUrl;
            this.applicationExtraInfo = model.applicationExtraInfo;
            this.applicationRevision = model.applicationRevision;
            this.availabilityErrorCode = model.availabilityErrorCode;
            this.availabilityErrorMessage = model.availabilityErrorMessage;
            this.creatorName = model.creatorName;
            this.creatorUid = model.creatorUid;
            this.description = model.description;
            this.gmtCreated = model.gmtCreated;
            this.gmtModified = model.gmtModified;
            this.lastRequest = model.lastRequest;
            this.mainUid = model.mainUid;
            this.networkMode = model.networkMode;
            this.observationStale = model.observationStale;
            this.publicAccessEnabled = model.publicAccessEnabled;
            this.ready = model.ready;
            this.region = model.region;
            this.securityGroupId = model.securityGroupId;
            this.sessionId = model.sessionId;
            this.status = model.status;
            this.vSwitchId = model.vSwitchId;
            this.versionNo = model.versionNo;
            this.vpcId = model.vpcId;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * AgentId.
         */
        public Builder agentId(String agentId) {
            this.agentId = agentId;
            return this;
        }

        /**
         * AppId.
         */
        public Builder appId(String appId) {
            this.appId = appId;
            return this;
        }

        /**
         * AppName.
         */
        public Builder appName(String appName) {
            this.appName = appName;
            return this;
        }

        /**
         * AppUrl.
         */
        public Builder appUrl(String appUrl) {
            this.appUrl = appUrl;
            return this;
        }

        /**
         * ApplicationExtraInfo.
         */
        public Builder applicationExtraInfo(String applicationExtraInfo) {
            this.applicationExtraInfo = applicationExtraInfo;
            return this;
        }

        /**
         * ApplicationRevision.
         */
        public Builder applicationRevision(Long applicationRevision) {
            this.applicationRevision = applicationRevision;
            return this;
        }

        /**
         * AvailabilityErrorCode.
         */
        public Builder availabilityErrorCode(String availabilityErrorCode) {
            this.availabilityErrorCode = availabilityErrorCode;
            return this;
        }

        /**
         * AvailabilityErrorMessage.
         */
        public Builder availabilityErrorMessage(String availabilityErrorMessage) {
            this.availabilityErrorMessage = availabilityErrorMessage;
            return this;
        }

        /**
         * CreatorName.
         */
        public Builder creatorName(String creatorName) {
            this.creatorName = creatorName;
            return this;
        }

        /**
         * CreatorUid.
         */
        public Builder creatorUid(String creatorUid) {
            this.creatorUid = creatorUid;
            return this;
        }

        /**
         * Description.
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * GmtCreated.
         */
        public Builder gmtCreated(String gmtCreated) {
            this.gmtCreated = gmtCreated;
            return this;
        }

        /**
         * GmtModified.
         */
        public Builder gmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }

        /**
         * LastRequest.
         */
        public Builder lastRequest(LastRequest lastRequest) {
            this.lastRequest = lastRequest;
            return this;
        }

        /**
         * MainUid.
         */
        public Builder mainUid(String mainUid) {
            this.mainUid = mainUid;
            return this;
        }

        /**
         * NetworkMode.
         */
        public Builder networkMode(String networkMode) {
            this.networkMode = networkMode;
            return this;
        }

        /**
         * ObservationStale.
         */
        public Builder observationStale(Boolean observationStale) {
            this.observationStale = observationStale;
            return this;
        }

        /**
         * PublicAccessEnabled.
         */
        public Builder publicAccessEnabled(Boolean publicAccessEnabled) {
            this.publicAccessEnabled = publicAccessEnabled;
            return this;
        }

        /**
         * Ready.
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * Region.
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * SecurityGroupId.
         */
        public Builder securityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }

        /**
         * SessionId.
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }

        /**
         * Status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * VSwitchId.
         */
        public Builder vSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }

        /**
         * VersionNo.
         */
        public Builder versionNo(String versionNo) {
            this.versionNo = versionNo;
            return this;
        }

        /**
         * VpcId.
         */
        public Builder vpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }

        /**
         * WorkspaceId.
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public DataAgentApplication build() {
            return new DataAgentApplication(this);
        } 

    } 

    /**
     * 
     * {@link DataAgentApplication} extends {@link TeaModel}
     *
     * <p>DataAgentApplication</p>
     */
    public static class LastRequest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private String action;

        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        private LastRequest(Builder builder) {
            this.action = builder.action;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LastRequest create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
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

        public static final class Builder {
            private String action; 
            private String errorCode; 
            private String errorMessage; 

            private Builder() {
            } 

            private Builder(LastRequest model) {
                this.action = model.action;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
            } 

            /**
             * Action.
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * ErrorCode.
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * ErrorMessage.
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            public LastRequest build() {
                return new LastRequest(this);
            } 

        } 

    }
}
