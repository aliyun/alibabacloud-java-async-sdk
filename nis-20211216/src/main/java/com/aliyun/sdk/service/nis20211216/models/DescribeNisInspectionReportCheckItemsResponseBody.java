// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.nis20211216.models;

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
 * {@link DescribeNisInspectionReportCheckItemsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeNisInspectionReportCheckItemsResponseBody</p>
 */
public class DescribeNisInspectionReportCheckItemsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CheckItemList")
    private java.util.List<CheckItemList> checkItemList;

    @com.aliyun.core.annotation.NameInMap("InspectionReportId")
    private String inspectionReportId;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeNisInspectionReportCheckItemsResponseBody(Builder builder) {
        this.checkItemList = builder.checkItemList;
        this.inspectionReportId = builder.inspectionReportId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNisInspectionReportCheckItemsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return checkItemList
     */
    public java.util.List<CheckItemList> getCheckItemList() {
        return this.checkItemList;
    }

    /**
     * @return inspectionReportId
     */
    public String getInspectionReportId() {
        return this.inspectionReportId;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<CheckItemList> checkItemList; 
        private String inspectionReportId; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeNisInspectionReportCheckItemsResponseBody model) {
            this.checkItemList = model.checkItemList;
            this.inspectionReportId = model.inspectionReportId;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of check items in the inspection report.</p>
         */
        public Builder checkItemList(java.util.List<CheckItemList> checkItemList) {
            this.checkItemList = checkItemList;
            return this;
        }

        /**
         * <p>The ID of the inspection report.</p>
         * 
         * <strong>example:</strong>
         * <p>nir-ffd1af****196d0</p>
         */
        public Builder inspectionReportId(String inspectionReportId) {
            this.inspectionReportId = inspectionReportId;
            return this;
        }

        /**
         * <p>The page size. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next query. If NextToken is empty, no subsequent queries are available. If NextToken is returned, the value is the token used to start the next query.</p>
         * 
         * <strong>example:</strong>
         * <p>hKrS+MVXkuOgztXnvdml194Cz/lMNdmr+DEh0th6dVlNEo/F148UPCh2itDku7Qj</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D5E98683-355B-5867-8D3D-A24755F6895B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of returned entries.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeNisInspectionReportCheckItemsResponseBody build() {
            return new DescribeNisInspectionReportCheckItemsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeNisInspectionReportCheckItemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNisInspectionReportCheckItemsResponseBody</p>
     */
    public static class CheckResultList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Count")
        private Integer count;

        @com.aliyun.core.annotation.NameInMap("RiskLevel")
        private String riskLevel;

        private CheckResultList(Builder builder) {
            this.count = builder.count;
            this.riskLevel = builder.riskLevel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CheckResultList create() {
            return builder().build();
        }

        /**
         * @return count
         */
        public Integer getCount() {
            return this.count;
        }

        /**
         * @return riskLevel
         */
        public String getRiskLevel() {
            return this.riskLevel;
        }

        public static final class Builder {
            private Integer count; 
            private String riskLevel; 

            private Builder() {
            } 

            private Builder(CheckResultList model) {
                this.count = model.count;
                this.riskLevel = model.riskLevel;
            } 

            /**
             * <p>The number of risks at the corresponding level in the inspection report.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder count(Integer count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The risk level. Valid values:</p>
             * <ul>
             * <li><strong>HighRisk</strong>: High risk.</li>
             * <li><strong>MediumRisk</strong>: Medium risk.</li>
             * <li><strong>LowRisk</strong>: Low risk.</li>
             * <li><strong>NoRisk</strong>: No risk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>LowRisk</p>
             */
            public Builder riskLevel(String riskLevel) {
                this.riskLevel = riskLevel;
                return this;
            }

            public CheckResultList build() {
                return new CheckResultList(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeNisInspectionReportCheckItemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNisInspectionReportCheckItemsResponseBody</p>
     */
    public static class RecommendationList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Abnormality")
        private String abnormality;

        @com.aliyun.core.annotation.NameInMap("Metadata")
        private String metadata;

        @com.aliyun.core.annotation.NameInMap("Reason")
        private String reason;

        @com.aliyun.core.annotation.NameInMap("ReasonCode")
        private String reasonCode;

        @com.aliyun.core.annotation.NameInMap("RecommendationCode")
        private String recommendationCode;

        @com.aliyun.core.annotation.NameInMap("RiskLevel")
        private String riskLevel;

        @com.aliyun.core.annotation.NameInMap("Suggestion")
        private String suggestion;

        @com.aliyun.core.annotation.NameInMap("SuggestionCode")
        private String suggestionCode;

        private RecommendationList(Builder builder) {
            this.abnormality = builder.abnormality;
            this.metadata = builder.metadata;
            this.reason = builder.reason;
            this.reasonCode = builder.reasonCode;
            this.recommendationCode = builder.recommendationCode;
            this.riskLevel = builder.riskLevel;
            this.suggestion = builder.suggestion;
            this.suggestionCode = builder.suggestionCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecommendationList create() {
            return builder().build();
        }

        /**
         * @return abnormality
         */
        public String getAbnormality() {
            return this.abnormality;
        }

        /**
         * @return metadata
         */
        public String getMetadata() {
            return this.metadata;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        /**
         * @return reasonCode
         */
        public String getReasonCode() {
            return this.reasonCode;
        }

        /**
         * @return recommendationCode
         */
        public String getRecommendationCode() {
            return this.recommendationCode;
        }

        /**
         * @return riskLevel
         */
        public String getRiskLevel() {
            return this.riskLevel;
        }

        /**
         * @return suggestion
         */
        public String getSuggestion() {
            return this.suggestion;
        }

        /**
         * @return suggestionCode
         */
        public String getSuggestionCode() {
            return this.suggestionCode;
        }

        public static final class Builder {
            private String abnormality; 
            private String metadata; 
            private String reason; 
            private String reasonCode; 
            private String recommendationCode; 
            private String riskLevel; 
            private String suggestion; 
            private String suggestionCode; 

            private Builder() {
            } 

            private Builder(RecommendationList model) {
                this.abnormality = model.abnormality;
                this.metadata = model.metadata;
                this.reason = model.reason;
                this.reasonCode = model.reasonCode;
                this.recommendationCode = model.recommendationCode;
                this.riskLevel = model.riskLevel;
                this.suggestion = model.suggestion;
                this.suggestionCode = model.suggestionCode;
            } 

            /**
             * <p>The description of the abnormal item.</p>
             * 
             * <strong>example:</strong>
             * <p>Multiple cross-zone resources share a single NAT gateway</p>
             */
            public Builder abnormality(String abnormality) {
                this.abnormality = abnormality;
                return this;
            }

            /**
             * <p>The metadata of the resources corresponding to the abnormal item.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Columns&quot;:[{&quot;ColumnType&quot;:&quot;id&quot;,&quot;ColumnTitle&quot;:&quot;Resource ID&quot;,&quot;ColumnValue&quot;:&quot;ResourceId&quot;},{&quot;ColumnType&quot;:&quot;az&quot;,&quot;ColumnTitle&quot;:&quot;NAT deployment zone&quot;,&quot;ColumnValue&quot;:&quot;NatAZ&quot;},{&quot;ColumnType&quot;:&quot;array.az&quot;,&quot;ColumnTitle&quot;:&quot;Resource deployment zone&quot;,&quot;ColumnValue&quot;:&quot;ForwardsAZs&quot;},{&quot;ColumnType&quot;:&quot;region&quot;,&quot;ColumnTitle&quot;:&quot;Region&quot;,&quot;ColumnValue&quot;:&quot;RegionNo&quot;}]}</p>
             */
            public Builder metadata(String metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>The cause of the abnormality.</p>
             * 
             * <strong>example:</strong>
             * <p>Multiple cross-zone resources share a single NAT gateway</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            /**
             * <p>The code of the cause.</p>
             * 
             * <strong>example:</strong>
             * <p>vbr_bgp_status_fail_reason</p>
             */
            public Builder reasonCode(String reasonCode) {
                this.reasonCode = reasonCode;
                return this;
            }

            /**
             * <p>The code of the recommendation.</p>
             * 
             * <strong>example:</strong>
             * <p>nat_snat_cross_az_warn</p>
             */
            public Builder recommendationCode(String recommendationCode) {
                this.recommendationCode = recommendationCode;
                return this;
            }

            /**
             * <p>The risk level. Valid values:</p>
             * <ul>
             * <li><strong>HighRisk</strong>: High risk.</li>
             * <li><strong>MediumRisk</strong>: Medium risk.</li>
             * <li><strong>LowRisk</strong>: Low risk.</li>
             * <li><strong>NoRisk</strong>: No risk.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>LowRisk</p>
             */
            public Builder riskLevel(String riskLevel) {
                this.riskLevel = riskLevel;
                return this;
            }

            /**
             * <p>The optimization suggestions.</p>
             * 
             * <strong>example:</strong>
             * <p>Deploy a NAT gateway in each zone where your resources reside and configure your SNAT and DNAT rules to ensure that resources use the NAT gateway in the same zone. This ensures that resources in other zones can maintain network communication even if a zone fails</p>
             */
            public Builder suggestion(String suggestion) {
                this.suggestion = suggestion;
                return this;
            }

            /**
             * <p>The code of the suggestion.</p>
             * 
             * <strong>example:</strong>
             * <p>vbr_bgp_status_fail_suggestion</p>
             */
            public Builder suggestionCode(String suggestionCode) {
                this.suggestionCode = suggestionCode;
                return this;
            }

            public RecommendationList build() {
                return new RecommendationList(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeNisInspectionReportCheckItemsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNisInspectionReportCheckItemsResponseBody</p>
     */
    public static class CheckItemList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CategoryCode")
        private String categoryCode;

        @com.aliyun.core.annotation.NameInMap("CheckItemCode")
        private String checkItemCode;

        @com.aliyun.core.annotation.NameInMap("CheckItemName")
        private String checkItemName;

        @com.aliyun.core.annotation.NameInMap("CheckResultList")
        private java.util.List<CheckResultList> checkResultList;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("DescriptionCode")
        private String descriptionCode;

        @com.aliyun.core.annotation.NameInMap("RecommendationList")
        private java.util.List<RecommendationList> recommendationList;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        private CheckItemList(Builder builder) {
            this.categoryCode = builder.categoryCode;
            this.checkItemCode = builder.checkItemCode;
            this.checkItemName = builder.checkItemName;
            this.checkResultList = builder.checkResultList;
            this.description = builder.description;
            this.descriptionCode = builder.descriptionCode;
            this.recommendationList = builder.recommendationList;
            this.resourceType = builder.resourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CheckItemList create() {
            return builder().build();
        }

        /**
         * @return categoryCode
         */
        public String getCategoryCode() {
            return this.categoryCode;
        }

        /**
         * @return checkItemCode
         */
        public String getCheckItemCode() {
            return this.checkItemCode;
        }

        /**
         * @return checkItemName
         */
        public String getCheckItemName() {
            return this.checkItemName;
        }

        /**
         * @return checkResultList
         */
        public java.util.List<CheckResultList> getCheckResultList() {
            return this.checkResultList;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return descriptionCode
         */
        public String getDescriptionCode() {
            return this.descriptionCode;
        }

        /**
         * @return recommendationList
         */
        public java.util.List<RecommendationList> getRecommendationList() {
            return this.recommendationList;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        public static final class Builder {
            private String categoryCode; 
            private String checkItemCode; 
            private String checkItemName; 
            private java.util.List<CheckResultList> checkResultList; 
            private String description; 
            private String descriptionCode; 
            private java.util.List<RecommendationList> recommendationList; 
            private String resourceType; 

            private Builder() {
            } 

            private Builder(CheckItemList model) {
                this.categoryCode = model.categoryCode;
                this.checkItemCode = model.checkItemCode;
                this.checkItemName = model.checkItemName;
                this.checkResultList = model.checkResultList;
                this.description = model.description;
                this.descriptionCode = model.descriptionCode;
                this.recommendationList = model.recommendationList;
                this.resourceType = model.resourceType;
            } 

            /**
             * <p>The category of the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>stability</p>
             */
            public Builder categoryCode(String categoryCode) {
                this.categoryCode = categoryCode;
                return this;
            }

            /**
             * <p>The code of the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>item_nat_water_level_check</p>
             */
            public Builder checkItemCode(String checkItemCode) {
                this.checkItemCode = checkItemCode;
                return this;
            }

            /**
             * <p>The name of the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>NAT gateway high-availability deployment check</p>
             */
            public Builder checkItemName(String checkItemName) {
                this.checkItemName = checkItemName;
                return this;
            }

            /**
             * <p>The list of check results grouped by risk level.</p>
             */
            public Builder checkResultList(java.util.List<CheckResultList> checkResultList) {
                this.checkResultList = checkResultList;
                return this;
            }

            /**
             * <p>The description of the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>None</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The description code of the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>item_ep_high_availability_check_description</p>
             */
            public Builder descriptionCode(String descriptionCode) {
                this.descriptionCode = descriptionCode;
                return this;
            }

            /**
             * <p>The list of recommendations for abnormal items.</p>
             */
            public Builder recommendationList(java.util.List<RecommendationList> recommendationList) {
                this.recommendationList = recommendationList;
                return this;
            }

            /**
             * <p>The resource type associated with the check item.</p>
             * 
             * <strong>example:</strong>
             * <p>NAT</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            public CheckItemList build() {
                return new CheckItemList(this);
            } 

        } 

    }
}
