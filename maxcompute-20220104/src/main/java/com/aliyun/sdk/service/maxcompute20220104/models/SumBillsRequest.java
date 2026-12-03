// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link SumBillsRequest} extends {@link RequestModel}
 *
 * <p>SumBillsRequest</p>
 */
public class SumBillsRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("endDate")
    private Long endDate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("projectNames")
    private java.util.List<String> projectNames;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("startDate")
    private Long startDate;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("statsType")
    private String statsType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("topN")
    private Integer topN;

    private SumBillsRequest(Builder builder) {
        super(builder);
        this.endDate = builder.endDate;
        this.projectNames = builder.projectNames;
        this.startDate = builder.startDate;
        this.statsType = builder.statsType;
        this.topN = builder.topN;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SumBillsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endDate
     */
    public Long getEndDate() {
        return this.endDate;
    }

    /**
     * @return projectNames
     */
    public java.util.List<String> getProjectNames() {
        return this.projectNames;
    }

    /**
     * @return startDate
     */
    public Long getStartDate() {
        return this.startDate;
    }

    /**
     * @return statsType
     */
    public String getStatsType() {
        return this.statsType;
    }

    /**
     * @return topN
     */
    public Integer getTopN() {
        return this.topN;
    }

    public static final class Builder extends Request.Builder<SumBillsRequest, Builder> {
        private Long endDate; 
        private java.util.List<String> projectNames; 
        private Long startDate; 
        private String statsType; 
        private Integer topN; 

        private Builder() {
            super();
        } 

        private Builder(SumBillsRequest request) {
            super(request);
            this.endDate = request.endDate;
            this.projectNames = request.projectNames;
            this.startDate = request.startDate;
            this.statsType = request.statsType;
            this.topN = request.topN;
        } 

        /**
         * <p>The end time of the cost statistics epoch. The value is a UNIX timestamp in milliseconds. This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1776232895313</p>
         */
        public Builder endDate(Long endDate) {
            this.putBodyParameter("endDate", endDate);
            this.endDate = endDate;
            return this;
        }

        /**
         * <p>The list of instance names. If statsType is set to FEE_ITEM, you do not need to specify this parameter.</p>
         */
        public Builder projectNames(java.util.List<String> projectNames) {
            this.putBodyParameter("projectNames", projectNames);
            this.projectNames = projectNames;
            return this;
        }

        /**
         * <p>The start time of the cost statistics epoch. The value is a UNIX timestamp in milliseconds. This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1715393576201</p>
         */
        public Builder startDate(Long startDate) {
            this.putBodyParameter("startDate", startDate);
            this.startDate = startDate;
            return this;
        }

        /**
         * <p>The statistics type. Valid values: PROJECT (instance) and FEE_ITEM (billable item).</p>
         * 
         * <strong>example:</strong>
         * <p>PROJECT</p>
         */
        public Builder statsType(String statsType) {
            this.putBodyParameter("statsType", statsType);
            this.statsType = statsType;
            return this;
        }

        /**
         * <p>The number of top items to return after the costs are sorted.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder topN(Integer topN) {
            this.putBodyParameter("topN", topN);
            this.topN = topN;
            return this;
        }

        @Override
        public SumBillsRequest build() {
            return new SumBillsRequest(this);
        } 

    } 

}
