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
 * {@link DownloadControlPolicy} extends {@link TeaModel}
 *
 * <p>DownloadControlPolicy</p>
 */
public class DownloadControlPolicy extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("DevTags")
    private java.util.List<String> devTags;

    @com.aliyun.core.annotation.NameInMap("DeviceGroupIds")
    private java.util.List<String> deviceGroupIds;

    @com.aliyun.core.annotation.NameInMap("DownloadAction")
    private String downloadAction;

    @com.aliyun.core.annotation.NameInMap("MatchExpression")
    private DownloadControlMatchExpression matchExpression;

    @com.aliyun.core.annotation.NameInMap("MatchMode")
    private String matchMode;

    @com.aliyun.core.annotation.NameInMap("PolicyId")
    private String policyId;

    @com.aliyun.core.annotation.NameInMap("PolicyName")
    private String policyName;

    @com.aliyun.core.annotation.NameInMap("PopHintConfig")
    private DownloadControlHintConfig popHintConfig;

    @com.aliyun.core.annotation.NameInMap("Priority")
    private Integer priority;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("TargetIds")
    private java.util.List<String> targetIds;

    @com.aliyun.core.annotation.NameInMap("TargetType")
    private String targetType;

    @com.aliyun.core.annotation.NameInMap("UserGroupIds")
    private java.util.List<String> userGroupIds;

    private DownloadControlPolicy(Builder builder) {
        this.description = builder.description;
        this.devTags = builder.devTags;
        this.deviceGroupIds = builder.deviceGroupIds;
        this.downloadAction = builder.downloadAction;
        this.matchExpression = builder.matchExpression;
        this.matchMode = builder.matchMode;
        this.policyId = builder.policyId;
        this.policyName = builder.policyName;
        this.popHintConfig = builder.popHintConfig;
        this.priority = builder.priority;
        this.status = builder.status;
        this.targetIds = builder.targetIds;
        this.targetType = builder.targetType;
        this.userGroupIds = builder.userGroupIds;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DownloadControlPolicy create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return devTags
     */
    public java.util.List<String> getDevTags() {
        return this.devTags;
    }

    /**
     * @return deviceGroupIds
     */
    public java.util.List<String> getDeviceGroupIds() {
        return this.deviceGroupIds;
    }

    /**
     * @return downloadAction
     */
    public String getDownloadAction() {
        return this.downloadAction;
    }

    /**
     * @return matchExpression
     */
    public DownloadControlMatchExpression getMatchExpression() {
        return this.matchExpression;
    }

    /**
     * @return matchMode
     */
    public String getMatchMode() {
        return this.matchMode;
    }

    /**
     * @return policyId
     */
    public String getPolicyId() {
        return this.policyId;
    }

    /**
     * @return policyName
     */
    public String getPolicyName() {
        return this.policyName;
    }

    /**
     * @return popHintConfig
     */
    public DownloadControlHintConfig getPopHintConfig() {
        return this.popHintConfig;
    }

    /**
     * @return priority
     */
    public Integer getPriority() {
        return this.priority;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return targetIds
     */
    public java.util.List<String> getTargetIds() {
        return this.targetIds;
    }

    /**
     * @return targetType
     */
    public String getTargetType() {
        return this.targetType;
    }

    /**
     * @return userGroupIds
     */
    public java.util.List<String> getUserGroupIds() {
        return this.userGroupIds;
    }

    public static final class Builder {
        private String description; 
        private java.util.List<String> devTags; 
        private java.util.List<String> deviceGroupIds; 
        private String downloadAction; 
        private DownloadControlMatchExpression matchExpression; 
        private String matchMode; 
        private String policyId; 
        private String policyName; 
        private DownloadControlHintConfig popHintConfig; 
        private Integer priority; 
        private String status; 
        private java.util.List<String> targetIds; 
        private String targetType; 
        private java.util.List<String> userGroupIds; 

        private Builder() {
        } 

        private Builder(DownloadControlPolicy model) {
            this.description = model.description;
            this.devTags = model.devTags;
            this.deviceGroupIds = model.deviceGroupIds;
            this.downloadAction = model.downloadAction;
            this.matchExpression = model.matchExpression;
            this.matchMode = model.matchMode;
            this.policyId = model.policyId;
            this.policyName = model.policyName;
            this.popHintConfig = model.popHintConfig;
            this.priority = model.priority;
            this.status = model.status;
            this.targetIds = model.targetIds;
            this.targetType = model.targetType;
            this.userGroupIds = model.userGroupIds;
        } 

        /**
         * Description.
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * DevTags.
         */
        public Builder devTags(java.util.List<String> devTags) {
            this.devTags = devTags;
            return this;
        }

        /**
         * DeviceGroupIds.
         */
        public Builder deviceGroupIds(java.util.List<String> deviceGroupIds) {
            this.deviceGroupIds = deviceGroupIds;
            return this;
        }

        /**
         * DownloadAction.
         */
        public Builder downloadAction(String downloadAction) {
            this.downloadAction = downloadAction;
            return this;
        }

        /**
         * MatchExpression.
         */
        public Builder matchExpression(DownloadControlMatchExpression matchExpression) {
            this.matchExpression = matchExpression;
            return this;
        }

        /**
         * MatchMode.
         */
        public Builder matchMode(String matchMode) {
            this.matchMode = matchMode;
            return this;
        }

        /**
         * PolicyId.
         */
        public Builder policyId(String policyId) {
            this.policyId = policyId;
            return this;
        }

        /**
         * PolicyName.
         */
        public Builder policyName(String policyName) {
            this.policyName = policyName;
            return this;
        }

        /**
         * PopHintConfig.
         */
        public Builder popHintConfig(DownloadControlHintConfig popHintConfig) {
            this.popHintConfig = popHintConfig;
            return this;
        }

        /**
         * Priority.
         */
        public Builder priority(Integer priority) {
            this.priority = priority;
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
         * TargetIds.
         */
        public Builder targetIds(java.util.List<String> targetIds) {
            this.targetIds = targetIds;
            return this;
        }

        /**
         * TargetType.
         */
        public Builder targetType(String targetType) {
            this.targetType = targetType;
            return this;
        }

        /**
         * UserGroupIds.
         */
        public Builder userGroupIds(java.util.List<String> userGroupIds) {
            this.userGroupIds = userGroupIds;
            return this;
        }

        public DownloadControlPolicy build() {
            return new DownloadControlPolicy(this);
        } 

    } 

}
