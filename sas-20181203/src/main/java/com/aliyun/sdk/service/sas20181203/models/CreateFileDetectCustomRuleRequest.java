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
 * {@link CreateFileDetectCustomRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateFileDetectCustomRuleRequest</p>
 */
public class CreateFileDetectCustomRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetSelectionFlag")
    private String assetSelectionFlag;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BucketList")
    private java.util.List<String> bucketList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EventName")
    private String eventName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RiskLevel")
    private String riskLevel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleContent")
    private java.util.List<RuleContent> ruleContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    private Integer status;

    private CreateFileDetectCustomRuleRequest(Builder builder) {
        super(builder);
        this.assetSelectionFlag = builder.assetSelectionFlag;
        this.bucketList = builder.bucketList;
        this.description = builder.description;
        this.eventName = builder.eventName;
        this.remark = builder.remark;
        this.riskLevel = builder.riskLevel;
        this.ruleContent = builder.ruleContent;
        this.source = builder.source;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateFileDetectCustomRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetSelectionFlag
     */
    public String getAssetSelectionFlag() {
        return this.assetSelectionFlag;
    }

    /**
     * @return bucketList
     */
    public java.util.List<String> getBucketList() {
        return this.bucketList;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return eventName
     */
    public String getEventName() {
        return this.eventName;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return riskLevel
     */
    public String getRiskLevel() {
        return this.riskLevel;
    }

    /**
     * @return ruleContent
     */
    public java.util.List<RuleContent> getRuleContent() {
        return this.ruleContent;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return status
     */
    public Integer getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<CreateFileDetectCustomRuleRequest, Builder> {
        private String assetSelectionFlag; 
        private java.util.List<String> bucketList; 
        private String description; 
        private String eventName; 
        private String remark; 
        private String riskLevel; 
        private java.util.List<RuleContent> ruleContent; 
        private String source; 
        private Integer status; 

        private Builder() {
            super();
        } 

        private Builder(CreateFileDetectCustomRuleRequest request) {
            super(request);
            this.assetSelectionFlag = request.assetSelectionFlag;
            this.bucketList = request.bucketList;
            this.description = request.description;
            this.eventName = request.eventName;
            this.remark = request.remark;
            this.riskLevel = request.riskLevel;
            this.ruleContent = request.ruleContent;
            this.source = request.source;
            this.status = request.status;
        } 

        /**
         * AssetSelectionFlag.
         */
        public Builder assetSelectionFlag(String assetSelectionFlag) {
            this.putQueryParameter("AssetSelectionFlag", assetSelectionFlag);
            this.assetSelectionFlag = assetSelectionFlag;
            return this;
        }

        /**
         * BucketList.
         */
        public Builder bucketList(java.util.List<String> bucketList) {
            this.putQueryParameter("BucketList", bucketList);
            this.bucketList = bucketList;
            return this;
        }

        /**
         * Description.
         */
        public Builder description(String description) {
            this.putQueryParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * EventName.
         */
        public Builder eventName(String eventName) {
            this.putQueryParameter("EventName", eventName);
            this.eventName = eventName;
            return this;
        }

        /**
         * Remark.
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * RiskLevel.
         */
        public Builder riskLevel(String riskLevel) {
            this.putQueryParameter("RiskLevel", riskLevel);
            this.riskLevel = riskLevel;
            return this;
        }

        /**
         * RuleContent.
         */
        public Builder ruleContent(java.util.List<RuleContent> ruleContent) {
            this.putQueryParameter("RuleContent", ruleContent);
            this.ruleContent = ruleContent;
            return this;
        }

        /**
         * Source.
         */
        public Builder source(String source) {
            this.putQueryParameter("Source", source);
            this.source = source;
            return this;
        }

        /**
         * Status.
         */
        public Builder status(Integer status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        @Override
        public CreateFileDetectCustomRuleRequest build() {
            return new CreateFileDetectCustomRuleRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateFileDetectCustomRuleRequest} extends {@link TeaModel}
     *
     * <p>CreateFileDetectCustomRuleRequest</p>
     */
    public static class RuleContent extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ItemType")
        private String itemType;

        @com.aliyun.core.annotation.NameInMap("ItemValue")
        private String itemValue;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        private RuleContent(Builder builder) {
            this.itemType = builder.itemType;
            this.itemValue = builder.itemValue;
            this.operator = builder.operator;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleContent create() {
            return builder().build();
        }

        /**
         * @return itemType
         */
        public String getItemType() {
            return this.itemType;
        }

        /**
         * @return itemValue
         */
        public String getItemValue() {
            return this.itemValue;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        public static final class Builder {
            private String itemType; 
            private String itemValue; 
            private String operator; 

            private Builder() {
            } 

            private Builder(RuleContent model) {
                this.itemType = model.itemType;
                this.itemValue = model.itemValue;
                this.operator = model.operator;
            } 

            /**
             * ItemType.
             */
            public Builder itemType(String itemType) {
                this.itemType = itemType;
                return this;
            }

            /**
             * ItemValue.
             */
            public Builder itemValue(String itemValue) {
                this.itemValue = itemValue;
                return this;
            }

            /**
             * Operator.
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            public RuleContent build() {
                return new RuleContent(this);
            } 

        } 

    }
}
