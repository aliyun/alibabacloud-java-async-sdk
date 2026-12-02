// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link AddAssetSelectionCriteriaRequest} extends {@link RequestModel}
 *
 * <p>AddAssetSelectionCriteriaRequest</p>
 */
public class AddAssetSelectionCriteriaRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    @com.aliyun.core.annotation.Validation(maxLength = 64)
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Criteria")
    private String criteria;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CriteriaOperation")
    private String criteriaOperation;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SelectionKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String selectionKey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetOperationList")
    private java.util.List<TargetOperationList> targetOperationList;

    private AddAssetSelectionCriteriaRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.criteria = builder.criteria;
        this.criteriaOperation = builder.criteriaOperation;
        this.dryRun = builder.dryRun;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.selectionKey = builder.selectionKey;
        this.targetOperationList = builder.targetOperationList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddAssetSelectionCriteriaRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return criteria
     */
    public String getCriteria() {
        return this.criteria;
    }

    /**
     * @return criteriaOperation
     */
    public String getCriteriaOperation() {
        return this.criteriaOperation;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return selectionKey
     */
    public String getSelectionKey() {
        return this.selectionKey;
    }

    /**
     * @return targetOperationList
     */
    public java.util.List<TargetOperationList> getTargetOperationList() {
        return this.targetOperationList;
    }

    public static final class Builder extends Request.Builder<AddAssetSelectionCriteriaRequest, Builder> {
        private String clientToken; 
        private String criteria; 
        private String criteriaOperation; 
        private Boolean dryRun; 
        private Long resourceDirectoryAccountId; 
        private String selectionKey; 
        private java.util.List<TargetOperationList> targetOperationList; 

        private Builder() {
            super();
        } 

        private Builder(AddAssetSelectionCriteriaRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.criteria = request.criteria;
            this.criteriaOperation = request.criteriaOperation;
            this.dryRun = request.dryRun;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.selectionKey = request.selectionKey;
            this.targetOperationList = request.targetOperationList;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request. Different requests must use different tokens. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies the conditions for searching assets. This parameter is in JSON format and is case-sensitive.</p>
         * <blockquote>
         * <p>You can search for assets by using conditions such as the instance ID, instance name, VPC ID, region, and public IP address of the asset. You can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation to query the supported search conditions.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;LogicalExp&quot;:&quot;AND&quot;,&quot;Criteria&quot;:&quot;[{&quot;name&quot;:&quot;osType&quot;,&quot;value&quot;:&quot;linux&quot;,&quot;logicalExp&quot;:&quot;AND&quot;},{&quot;name&quot;:&quot;alarmStatus&quot;,&quot;value&quot;:&quot;YES&quot;,&quot;logicalExp&quot;:&quot;AND&quot;}]&quot;}</p>
         */
        public Builder criteria(String criteria) {
            this.putQueryParameter("Criteria", criteria);
            this.criteria = criteria;
            return this;
        }

        /**
         * <p>The operation type for the criteria. Valid values:</p>
         * <ul>
         * <li><strong>add</strong>: Adds assets.</li>
         * <li><strong>del</strong>: Deletes assets.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>add</p>
         */
        public Builder criteriaOperation(String criteriaOperation) {
            this.putQueryParameter("CriteriaOperation", criteriaOperation);
            this.criteriaOperation = criteriaOperation;
            return this;
        }

        /**
         * <p>Specifies whether to only precheck the request. A value of true indicates that only the request is checked and no actual operation is performed. A value of false indicates that the request is executed. Default value: false.</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The unique identifier for the current asset selection.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5196d280-5bfa-496a-ba70-8a3935e3****</p>
         */
        public Builder selectionKey(String selectionKey) {
            this.putQueryParameter("SelectionKey", selectionKey);
            this.selectionKey = selectionKey;
            return this;
        }

        /**
         * <p>The list of assets.</p>
         */
        public Builder targetOperationList(java.util.List<TargetOperationList> targetOperationList) {
            this.putQueryParameter("TargetOperationList", targetOperationList);
            this.targetOperationList = targetOperationList;
            return this;
        }

        @Override
        public AddAssetSelectionCriteriaRequest build() {
            return new AddAssetSelectionCriteriaRequest(this);
        } 

    } 

    /**
     * 
     * {@link AddAssetSelectionCriteriaRequest} extends {@link TeaModel}
     *
     * <p>AddAssetSelectionCriteriaRequest</p>
     */
    public static class TargetOperationList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Operation")
        private String operation;

        @com.aliyun.core.annotation.NameInMap("Target")
        private String target;

        private TargetOperationList(Builder builder) {
            this.operation = builder.operation;
            this.target = builder.target;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetOperationList create() {
            return builder().build();
        }

        /**
         * @return operation
         */
        public String getOperation() {
            return this.operation;
        }

        /**
         * @return target
         */
        public String getTarget() {
            return this.target;
        }

        public static final class Builder {
            private String operation; 
            private String target; 

            private Builder() {
            } 

            private Builder(TargetOperationList model) {
                this.operation = model.operation;
                this.target = model.target;
            } 

            /**
             * <p>The operation type. Valid values:</p>
             * <ul>
             * <li><strong>add</strong>: Adds.</li>
             * <li><strong>del</strong>: Deletes.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>del</p>
             */
            public Builder operation(String operation) {
                this.operation = operation;
                return this;
            }

            /**
             * <p>The asset ID. If you select assets by machine, the value is the UUID of the machine. If you select assets by group, the value is the group ID. If you select assets by VPC, the value is the VPC ID.</p>
             * 
             * <strong>example:</strong>
             * <p>1188****</p>
             */
            public Builder target(String target) {
                this.target = target;
                return this;
            }

            public TargetOperationList build() {
                return new TargetOperationList(this);
            } 

        } 

    }
}
