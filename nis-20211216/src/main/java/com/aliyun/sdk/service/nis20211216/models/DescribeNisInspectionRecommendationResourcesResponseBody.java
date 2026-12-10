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
 * {@link DescribeNisInspectionRecommendationResourcesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeNisInspectionRecommendationResourcesResponseBody</p>
 */
public class DescribeNisInspectionRecommendationResourcesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InspectionReportId")
    private String inspectionReportId;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResourceList")
    private java.util.List<ResourceList> resourceList;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeNisInspectionRecommendationResourcesResponseBody(Builder builder) {
        this.inspectionReportId = builder.inspectionReportId;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.resourceList = builder.resourceList;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeNisInspectionRecommendationResourcesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return resourceList
     */
    public java.util.List<ResourceList> getResourceList() {
        return this.resourceList;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String inspectionReportId; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<ResourceList> resourceList; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeNisInspectionRecommendationResourcesResponseBody model) {
            this.inspectionReportId = model.inspectionReportId;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.resourceList = model.resourceList;
            this.totalCount = model.totalCount;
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
         * <p>The maximum number of entries per page for a paged query. Maximum value: 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token used to start the next query.</p>
         * 
         * <strong>example:</strong>
         * <p>qt0DqY2lXxwBt9/ROQoS/7J9p90D1vF2vFbwzb/1oSWr3AxcM6/KpObZ7Z1PZdcV</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A7F0D6EC-E19E-58AC-AC9F-08036763960F</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of resources.</p>
         */
        public Builder resourceList(java.util.List<ResourceList> resourceList) {
            this.resourceList = resourceList;
            return this;
        }

        /**
         * <p>The total number of resources.</p>
         * 
         * <strong>example:</strong>
         * <p>192</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeNisInspectionRecommendationResourcesResponseBody build() {
            return new DescribeNisInspectionRecommendationResourcesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeNisInspectionRecommendationResourcesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeNisInspectionRecommendationResourcesResponseBody</p>
     */
    public static class ResourceList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AnalysisData")
        private String analysisData;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceName")
        private String resourceName;

        private ResourceList(Builder builder) {
            this.analysisData = builder.analysisData;
            this.resourceId = builder.resourceId;
            this.resourceName = builder.resourceName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourceList create() {
            return builder().build();
        }

        /**
         * @return analysisData
         */
        public String getAnalysisData() {
            return this.analysisData;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceName
         */
        public String getResourceName() {
            return this.resourceName;
        }

        public static final class Builder {
            private String analysisData; 
            private String resourceId; 
            private String resourceName; 

            private Builder() {
            } 

            private Builder(ResourceList model) {
                this.analysisData = model.analysisData;
                this.resourceId = model.resourceId;
                this.resourceName = model.resourceName;
            } 

            /**
             * <p>The details of the exception information.</p>
             * 
             * <strong>example:</strong>
             * <p>{ResourceId: &quot;ngw-p0wn04hi4****q2us6q7q&quot;}</p>
             */
            public Builder analysisData(String analysisData) {
                this.analysisData = analysisData;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ngw-p0wn04hi4****q2us6q7q</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The name of the instance.</p>
             * 
             * <strong>example:</strong>
             * <p>Internet NAT gateway</p>
             */
            public Builder resourceName(String resourceName) {
                this.resourceName = resourceName;
                return this;
            }

            public ResourceList build() {
                return new ResourceList(this);
            } 

        } 

    }
}
