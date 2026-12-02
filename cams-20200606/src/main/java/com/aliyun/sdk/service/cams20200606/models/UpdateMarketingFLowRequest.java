// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cams20200606.models;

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
 * {@link UpdateMarketingFLowRequest} extends {@link RequestModel}
 *
 * <p>UpdateMarketingFLowRequest</p>
 */
public class UpdateMarketingFLowRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActivityCode")
    private String activityCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActivityDesc")
    private String activityDesc;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActivityId")
    private String activityId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ActivityName")
    private String activityName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CronExpression")
    private String cronExpression;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EndDate")
    private String endDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExecutionType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String executionType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ParamFlag")
    private String paramFlag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Params")
    private java.util.Map<String, ?> params;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelatedFlowCode")
    private String relatedFlowCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelatedFlowName")
    private String relatedFlowName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelatedGroupId")
    private Long relatedGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StartDate")
    private String startDate;

    private UpdateMarketingFLowRequest(Builder builder) {
        super(builder);
        this.activityCode = builder.activityCode;
        this.activityDesc = builder.activityDesc;
        this.activityId = builder.activityId;
        this.activityName = builder.activityName;
        this.cronExpression = builder.cronExpression;
        this.endDate = builder.endDate;
        this.executionType = builder.executionType;
        this.ownerId = builder.ownerId;
        this.paramFlag = builder.paramFlag;
        this.params = builder.params;
        this.relatedFlowCode = builder.relatedFlowCode;
        this.relatedFlowName = builder.relatedFlowName;
        this.relatedGroupId = builder.relatedGroupId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.startDate = builder.startDate;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateMarketingFLowRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return activityCode
     */
    public String getActivityCode() {
        return this.activityCode;
    }

    /**
     * @return activityDesc
     */
    public String getActivityDesc() {
        return this.activityDesc;
    }

    /**
     * @return activityId
     */
    public String getActivityId() {
        return this.activityId;
    }

    /**
     * @return activityName
     */
    public String getActivityName() {
        return this.activityName;
    }

    /**
     * @return cronExpression
     */
    public String getCronExpression() {
        return this.cronExpression;
    }

    /**
     * @return endDate
     */
    public String getEndDate() {
        return this.endDate;
    }

    /**
     * @return executionType
     */
    public String getExecutionType() {
        return this.executionType;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return paramFlag
     */
    public String getParamFlag() {
        return this.paramFlag;
    }

    /**
     * @return params
     */
    public java.util.Map<String, ?> getParams() {
        return this.params;
    }

    /**
     * @return relatedFlowCode
     */
    public String getRelatedFlowCode() {
        return this.relatedFlowCode;
    }

    /**
     * @return relatedFlowName
     */
    public String getRelatedFlowName() {
        return this.relatedFlowName;
    }

    /**
     * @return relatedGroupId
     */
    public Long getRelatedGroupId() {
        return this.relatedGroupId;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return startDate
     */
    public String getStartDate() {
        return this.startDate;
    }

    public static final class Builder extends Request.Builder<UpdateMarketingFLowRequest, Builder> {
        private String activityCode; 
        private String activityDesc; 
        private String activityId; 
        private String activityName; 
        private String cronExpression; 
        private String endDate; 
        private String executionType; 
        private Long ownerId; 
        private String paramFlag; 
        private java.util.Map<String, ?> params; 
        private String relatedFlowCode; 
        private String relatedFlowName; 
        private Long relatedGroupId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String startDate; 

        private Builder() {
            super();
        } 

        private Builder(UpdateMarketingFLowRequest request) {
            super(request);
            this.activityCode = request.activityCode;
            this.activityDesc = request.activityDesc;
            this.activityId = request.activityId;
            this.activityName = request.activityName;
            this.cronExpression = request.cronExpression;
            this.endDate = request.endDate;
            this.executionType = request.executionType;
            this.ownerId = request.ownerId;
            this.paramFlag = request.paramFlag;
            this.params = request.params;
            this.relatedFlowCode = request.relatedFlowCode;
            this.relatedFlowName = request.relatedFlowName;
            this.relatedGroupId = request.relatedGroupId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.startDate = request.startDate;
        } 

        /**
         * <p>The code of the campaign to be updated.</p>
         * 
         * <strong>example:</strong>
         * <p>115311507XXXX49888</p>
         */
        public Builder activityCode(String activityCode) {
            this.putQueryParameter("ActivityCode", activityCode);
            this.activityCode = activityCode;
            return this;
        }

        /**
         * <p>The description of the campaign.</p>
         * 
         * <strong>example:</strong>
         * <p>Campaign description</p>
         */
        public Builder activityDesc(String activityDesc) {
            this.putQueryParameter("ActivityDesc", activityDesc);
            this.activityDesc = activityDesc;
            return this;
        }

        /**
         * <p>The ID of the campaign to be updated.</p>
         * 
         * <strong>example:</strong>
         * <p>674574575658675XX</p>
         */
        public Builder activityId(String activityId) {
            this.putQueryParameter("ActivityId", activityId);
            this.activityId = activityId;
            return this;
        }

        /**
         * <p>The name of the campaign.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder activityName(String activityName) {
            this.putQueryParameter("ActivityName", activityName);
            this.activityName = activityName;
            return this;
        }

        /**
         * <p>The cron expression for periodic scheduling.</p>
         */
        public Builder cronExpression(String cronExpression) {
            this.putQueryParameter("CronExpression", cronExpression);
            this.cronExpression = cronExpression;
            return this;
        }

        /**
         * <p>The end time in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-11-26 09:59:00</p>
         */
        public Builder endDate(String endDate) {
            this.putQueryParameter("EndDate", endDate);
            this.endDate = endDate;
            return this;
        }

        /**
         * <p>The execution method. Set the value to 1, which indicates cron.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder executionType(String executionType) {
            this.putQueryParameter("ExecutionType", executionType);
            this.executionType = executionType;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>Specifies whether to pass custom parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>Y: Pass custom parameters. N: Do not pass parameters</p>
         */
        public Builder paramFlag(String paramFlag) {
            this.putQueryParameter("ParamFlag", paramFlag);
            this.paramFlag = paramFlag;
            return this;
        }

        /**
         * <p>The custom parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;testEmail&quot;:&quot;wy****<a href="mailto:999@alibaba-inc.com">999@alibaba-inc.com</a>&quot;}</p>
         */
        public Builder params(java.util.Map<String, ?> params) {
            String paramsShrink = shrink(params, "Params", "json");
            this.putQueryParameter("Params", paramsShrink);
            this.params = params;
            return this;
        }

        /**
         * <p>The code of the associated flow.</p>
         * 
         * <strong>example:</strong>
         * <p>cf-kr3k31**mfeir8w</p>
         */
        public Builder relatedFlowCode(String relatedFlowCode) {
            this.putQueryParameter("RelatedFlowCode", relatedFlowCode);
            this.relatedFlowCode = relatedFlowCode;
            return this;
        }

        /**
         * <p>The name of the associated flow.</p>
         * 
         * <strong>example:</strong>
         * <p>testflow</p>
         */
        public Builder relatedFlowName(String relatedFlowName) {
            this.putQueryParameter("RelatedFlowName", relatedFlowName);
            this.relatedFlowName = relatedFlowName;
            return this;
        }

        /**
         * <p>The ID of the associated group.</p>
         * 
         * <strong>example:</strong>
         * <p>114345654645XX</p>
         */
        public Builder relatedGroupId(Long relatedGroupId) {
            this.putQueryParameter("RelatedGroupId", relatedGroupId);
            this.relatedGroupId = relatedGroupId;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The start time in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-11-25 09:59:00</p>
         */
        public Builder startDate(String startDate) {
            this.putQueryParameter("StartDate", startDate);
            this.startDate = startDate;
            return this;
        }

        @Override
        public UpdateMarketingFLowRequest build() {
            return new UpdateMarketingFLowRequest(this);
        } 

    } 

}
