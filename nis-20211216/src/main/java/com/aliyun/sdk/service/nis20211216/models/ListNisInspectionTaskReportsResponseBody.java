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
 * {@link ListNisInspectionTaskReportsResponseBody} extends {@link TeaModel}
 *
 * <p>ListNisInspectionTaskReportsResponseBody</p>
 */
public class ListNisInspectionTaskReportsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("InspectionReportList")
    private java.util.List<InspectionReportList> inspectionReportList;

    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private ListNisInspectionTaskReportsResponseBody(Builder builder) {
        this.inspectionReportList = builder.inspectionReportList;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListNisInspectionTaskReportsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return inspectionReportList
     */
    public java.util.List<InspectionReportList> getInspectionReportList() {
        return this.inspectionReportList;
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
        private java.util.List<InspectionReportList> inspectionReportList; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListNisInspectionTaskReportsResponseBody model) {
            this.inspectionReportList = model.inspectionReportList;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of inspection reports.</p>
         */
        public Builder inspectionReportList(java.util.List<InspectionReportList> inspectionReportList) {
            this.inspectionReportList = inspectionReportList;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next query. This field is empty if it is the first query or no more results are available. If more results are available, this field contains the NextToken value returned from the previous API call.</p>
         * 
         * <strong>example:</strong>
         * <p>hKrS+MVXkuOgztXnvdml194Cz/lMNdmr+DEh0th6dVlNEo/F148UPCh2itDku7Qj</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>0D213AF9-7B8A-51A8-B411-2D797A1A447B</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of returned entries.</p>
         * 
         * <strong>example:</strong>
         * <p>34</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListNisInspectionTaskReportsResponseBody build() {
            return new ListNisInspectionTaskReportsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListNisInspectionTaskReportsResponseBody} extends {@link TeaModel}
     *
     * <p>ListNisInspectionTaskReportsResponseBody</p>
     */
    public static class InspectionReportList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InspectionReportId")
        private String inspectionReportId;

        private InspectionReportList(Builder builder) {
            this.inspectionReportId = builder.inspectionReportId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InspectionReportList create() {
            return builder().build();
        }

        /**
         * @return inspectionReportId
         */
        public String getInspectionReportId() {
            return this.inspectionReportId;
        }

        public static final class Builder {
            private String inspectionReportId; 

            private Builder() {
            } 

            private Builder(InspectionReportList model) {
                this.inspectionReportId = model.inspectionReportId;
            } 

            /**
             * <p>The ID of the inspection report.</p>
             * 
             * <strong>example:</strong>
             * <p>nir-7c3dd178738a429abe6d</p>
             */
            public Builder inspectionReportId(String inspectionReportId) {
                this.inspectionReportId = inspectionReportId;
                return this;
            }

            public InspectionReportList build() {
                return new InspectionReportList(this);
            } 

        } 

    }
}
