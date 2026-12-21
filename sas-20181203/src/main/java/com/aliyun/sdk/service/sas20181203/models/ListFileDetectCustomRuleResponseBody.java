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
 * {@link ListFileDetectCustomRuleResponseBody} extends {@link TeaModel}
 *
 * <p>ListFileDetectCustomRuleResponseBody</p>
 */
public class ListFileDetectCustomRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("PageInfo")
    private PageInfo pageInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListFileDetectCustomRuleResponseBody(Builder builder) {
        this.data = builder.data;
        this.pageInfo = builder.pageInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListFileDetectCustomRuleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return pageInfo
     */
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private PageInfo pageInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListFileDetectCustomRuleResponseBody model) {
            this.data = model.data;
            this.pageInfo = model.pageInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The data details.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The pagination information.</p>
         */
        public Builder pageInfo(PageInfo pageInfo) {
            this.pageInfo = pageInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>52870893-48A7-5A9E-9E05-6253E5B6****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListFileDetectCustomRuleResponseBody build() {
            return new ListFileDetectCustomRuleResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListFileDetectCustomRuleResponseBody} extends {@link TeaModel}
     *
     * <p>ListFileDetectCustomRuleResponseBody</p>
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
             * <p>The type of the matching item. Valid values:</p>
             * <ul>
             * <li><p><strong>MD5</strong>: file MD5 hash</p>
             * </li>
             * <li><p><strong>SHA256</strong>: file SHA-256 hash</p>
             * </li>
             * <li><p><strong>PATH</strong>: file path</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PATH</p>
             */
            public Builder itemType(String itemType) {
                this.itemType = itemType;
                return this;
            }

            /**
             * <p>The value of the matching item.</p>
             * 
             * <strong>example:</strong>
             * <p>wei</p>
             */
            public Builder itemValue(String itemValue) {
                this.itemValue = itemValue;
                return this;
            }

            /**
             * <p>The matching operator. Valid values:</p>
             * <ul>
             * <li><p><strong>str_equal</strong>: string equal</p>
             * </li>
             * <li><p><strong>str_not_equal</strong>: string not equal</p>
             * </li>
             * <li><p><strong>contains</strong>: contains</p>
             * </li>
             * <li><p><strong>not_contains</strong>: not contains</p>
             * </li>
             * <li><p><strong>regex</strong>: regular expression match</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>str_equal</p>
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
    /**
     * 
     * {@link ListFileDetectCustomRuleResponseBody} extends {@link TeaModel}
     *
     * <p>ListFileDetectCustomRuleResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AssetSelectionFlag")
        private String assetSelectionFlag;

        @com.aliyun.core.annotation.NameInMap("BucketList")
        private java.util.List<String> bucketList;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EventName")
        private String eventName;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private Long gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("RiskLevel")
        private String riskLevel;

        @com.aliyun.core.annotation.NameInMap("RuleContent")
        private java.util.List<RuleContent> ruleContent;

        @com.aliyun.core.annotation.NameInMap("Source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        private Data(Builder builder) {
            this.assetSelectionFlag = builder.assetSelectionFlag;
            this.bucketList = builder.bucketList;
            this.description = builder.description;
            this.eventName = builder.eventName;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.remark = builder.remark;
            this.riskLevel = builder.riskLevel;
            this.ruleContent = builder.ruleContent;
            this.source = builder.source;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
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
         * @return gmtModified
         */
        public Long getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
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

        public static final class Builder {
            private String assetSelectionFlag; 
            private java.util.List<String> bucketList; 
            private String description; 
            private String eventName; 
            private Long gmtModified; 
            private Long id; 
            private String remark; 
            private String riskLevel; 
            private java.util.List<RuleContent> ruleContent; 
            private String source; 
            private Integer status; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.assetSelectionFlag = model.assetSelectionFlag;
                this.bucketList = model.bucketList;
                this.description = model.description;
                this.eventName = model.eventName;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.remark = model.remark;
                this.riskLevel = model.riskLevel;
                this.ruleContent = model.ruleContent;
                this.source = model.source;
                this.status = model.status;
            } 

            /**
             * <p>The selected asset scope. Valid values:</p>
             * <ul>
             * <li><strong>all_bucket</strong>: all buckets</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>all_bucket</p>
             */
            public Builder assetSelectionFlag(String assetSelectionFlag) {
                this.assetSelectionFlag = assetSelectionFlag;
                return this;
            }

            /**
             * <p>The list of buckets to which the rule applies.</p>
             */
            public Builder bucketList(java.util.List<String> bucketList) {
                this.bucketList = bucketList;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Custom defense configuration</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the threat tag.</p>
             * 
             * <strong>example:</strong>
             * <p>WebShell</p>
             */
            public Builder eventName(String eventName) {
                this.eventName = eventName;
                return this;
            }

            /**
             * <p>The time when the rule was last modified. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1731290400000</p>
             */
            public Builder gmtModified(Long gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The rule IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>8199</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The remark.</p>
             * 
             * <strong>example:</strong>
             * <p>Core business directory detection rule</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * <p>The risk level. Valid values:</p>
             * <ul>
             * <li><p><strong>high</strong>: high risk</p>
             * </li>
             * <li><p><strong>medium</strong>: medium risk</p>
             * </li>
             * <li><p><strong>low</strong>: low risk</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>medium</p>
             */
            public Builder riskLevel(String riskLevel) {
                this.riskLevel = riskLevel;
                return this;
            }

            /**
             * <p>The rule content.</p>
             */
            public Builder ruleContent(java.util.List<RuleContent> ruleContent) {
                this.ruleContent = ruleContent;
                return this;
            }

            /**
             * <p>The product type for which the rule takes effect. Valid values:</p>
             * <ul>
             * <li><strong>OSS</strong>: Object Storage Service (OSS)</li>
             * <li><strong>NAS</strong>: File Storage NAS
             * This parameter may be empty for historical rules.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>OSS</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The rule status. Valid values:</p>
             * <ul>
             * <li><p><strong>0</strong>: disabled</p>
             * </li>
             * <li><p><strong>1</strong>: enabled</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListFileDetectCustomRuleResponseBody} extends {@link TeaModel}
     *
     * <p>ListFileDetectCustomRuleResponseBody</p>
     */
    public static class PageInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("CurrentPage")
        private Integer currentPage;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("TotalCount")
        private Integer totalCount;

        private PageInfo(Builder builder) {
            this.count = builder.count;
            this.currentPage = builder.currentPage;
            this.pageSize = builder.pageSize;
            this.totalCount = builder.totalCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PageInfo create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return currentPage
         */
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return totalCount
         */
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public static final class Builder {
            private Integer count; 
            private Integer currentPage; 
            private Integer pageSize; 
            private Integer totalCount; 

            private Builder() {
            } 

            private Builder(PageInfo model) {
                this.count = model.count;
                this.currentPage = model.currentPage;
                this.pageSize = model.pageSize;
                this.totalCount = model.totalCount;
            } 

            /**
             * <p>The number of entries returned on the current page.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The current page number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder currentPage(Integer currentPage) {
                this.currentPage = currentPage;
                return this;
            }

            /**
             * <p>The maximum number of entries returned per page during paging in a paged query.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder totalCount(Integer totalCount) {
                this.totalCount = totalCount;
                return this;
            }

            public PageInfo build() {
                return new PageInfo(this);
            } 

        } 

    }
}
